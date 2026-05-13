package saturn.exu

import chisel3._
import chisel3.util._
import org.chipsalliance.cde.config._
import freechips.rocketchip.rocket._
import freechips.rocketchip.util._
import freechips.rocketchip.tile._
import saturn.common._
import saturn.insns._


class TandemFMAPipe(depth: Int, buildFP64: Boolean, buildFP32: Boolean = true)(implicit p: Parameters) extends FPUModule()(p) {
  require (depth >= 4)
  val io = IO(new Bundle {
    val valid = Input(Bool())
    val frm = Input(UInt(3.W))
    val addsub = Input(Bool())
    val mul = Input(Bool())
    val op = Input(UInt(2.W))
    val a_eew = Input(UInt(2.W))
    val b_eew = Input(UInt(2.W))
    val c_eew = Input(UInt(2.W))
    val out_eew = Input(UInt(2.W))
    val a = Input(UInt(64.W))
    val b = Input(UInt(64.W))
    val c = Input(UInt(64.W))

    val out = Output(UInt(64.W))
    val exc = Output(Vec(8, UInt(5.W)))
  })

  val out_eew_pipe = Pipe(io.valid, io.out_eew, depth-1)
  val frm_pipe = Pipe(io.valid, io.frm, depth-1)

  // Recoded operands.  D/S buses are kept as Seqs (length 1 or 2) for
  // structural compatibility with the rest of the body, but become Nil
  // when the precision is gated out so no e11_s53 / e8_s24 logic emits.
  val da = if (buildFP64) io.a.asTypeOf(Vec(1, UInt(64.W))).map(f => FType.D.recode(f)) else Nil
  val db = if (buildFP64) io.b.asTypeOf(Vec(1, UInt(64.W))).map(f => FType.D.recode(f)) else Nil
  val dc = if (buildFP64) io.c.asTypeOf(Vec(1, UInt(64.W))).map(f => FType.D.recode(f)) else Nil
  val sa = if (buildFP32) io.a.asTypeOf(Vec(2, UInt(32.W))).map(f => FType.S.recode(f)) else Nil
  val sb = if (buildFP32) io.b.asTypeOf(Vec(2, UInt(32.W))).map(f => FType.S.recode(f)) else Nil
  val sc = if (buildFP32) io.c.asTypeOf(Vec(2, UInt(32.W))).map(f => FType.S.recode(f)) else Nil
  val ha = io.a.asTypeOf(Vec(4, UInt(16.W))).map(f => FType.H.recode(f))
  val hb = io.b.asTypeOf(Vec(4, UInt(16.W))).map(f => FType.H.recode(f))
  val hc = io.c.asTypeOf(Vec(4, UInt(16.W))).map(f => FType.H.recode(f))

  def widen(in: UInt, inT: FType, outT: FType, active: Bool): UInt = {
    val widen = Module(new hardfloat.RecFNToRecFN(inT.exp, inT.sig, outT.exp, outT.sig))
    widen.io.in := Mux(active, in, 0.U)
    widen.io.roundingMode := io.frm
    widen.io.detectTininess := hardfloat.consts.tininess_afterRounding
    widen.io.out
  }

  val dfma_valid = io.valid && io.out_eew === 3.U
  val sfma_valid = io.valid && io.out_eew === 2.U
  val hfma_valid = io.valid && io.out_eew === 1.U

  // FP32→FP64 widen modules: only needed when an FP64 datapath exists
  // and is fed from an FP32 source.  Gate on buildFP64 && buildFP32.
  val swa = if (buildFP64 && buildFP32) Seq(widen(sa(0), FType.S, FType.D, io.out_eew === 3.U && io.a_eew === 2.U)) else Nil
  val swb = if (buildFP64 && buildFP32) Seq(widen(sb(0), FType.S, FType.D, io.out_eew === 3.U && io.b_eew === 2.U)) else Nil
  val swc = if (buildFP64 && buildFP32) Seq(widen(sc(0), FType.S, FType.D, io.out_eew === 3.U && io.c_eew === 2.U)) else Nil
  // FP16→FP32 widen modules: only needed when an FP32 datapath exists.
  val hwa = if (buildFP32) Seq(
    widen(ha(0), FType.H, FType.S, io.out_eew === 2.U && io.a_eew === 1.U),
    widen(ha(2), FType.H, FType.S, io.out_eew === 2.U && io.a_eew === 1.U)) else Nil
  val hwb = if (buildFP32) Seq(
    widen(hb(0), FType.H, FType.S, io.out_eew === 2.U && io.b_eew === 1.U),
    widen(hb(2), FType.H, FType.S, io.out_eew === 2.U && io.b_eew === 1.U)) else Nil
  val hwc = if (buildFP32) Seq(
    widen(hc(0), FType.H, FType.S, io.out_eew === 2.U && io.c_eew === 1.U),
    widen(hc(2), FType.H, FType.S, io.out_eew === 2.U && io.c_eew === 1.U)) else Nil

  val da_in = if (buildFP64) {
    if (buildFP32) da.zip(swa).map(t => Mux(io.out_eew =/= io.a_eew, t._2, t._1))
    else da
  } else Nil
  val db_in = if (buildFP64) {
    if (buildFP32) db.zip(swb).map(t => Mux(io.out_eew =/= io.b_eew, t._2, t._1))
    else db
  } else Nil
  val dc_in = if (buildFP64) {
    if (buildFP32) dc.zip(swc).map(t => Mux(io.out_eew =/= io.c_eew, t._2, t._1))
    else dc
  } else Nil

  val sa_in = if (buildFP32) sa.zip(hwa).map(t => Mux(io.out_eew =/= io.a_eew, t._2, t._1)) else Nil
  val sb_in = if (buildFP32) sb.zip(hwb).map(t => Mux(io.out_eew =/= io.b_eew, t._2, t._1)) else Nil
  val sc_in = if (buildFP32) sc.zip(hwc).map(t => Mux(io.out_eew =/= io.c_eew, t._2, t._1)) else Nil

  val ha_in = ha
  val hb_in = hb
  val hc_in = hc

  val s1_op = RegEnable(io.op, io.valid)
  val s1_frm = RegEnable(io.frm, io.valid)

  io.out := DontCare
  io.exc := DontCare

  (buildFP64.option((dfma_valid, FType.D, da_in, db_in, dc_in)) ++
   buildFP32.option((sfma_valid, FType.S, sa_in, sb_in, sc_in)) ++
   Seq(
    (hfma_valid, FType.H, ha_in, hb_in, hc_in)
  )).foreach { case (fma_valid, ftype, a, b, c) => {
    val n = 64 / ftype.ieeeWidth
    val s1_valid = RegNext(fma_valid, false.B)
    val res = (0 until n).map { i =>
      val fma = Module(new MulAddRecFNPipe(depth-2, ftype.exp, ftype.sig))
      fma.io.validin      := s1_valid
      fma.io.op           := Mux(s1_valid, s1_op, 0.U)
      fma.io.roundingMode := Mux(s1_valid, s1_frm, 0.U)
      fma.io.detectTininess := hardfloat.consts.tininess_afterRounding
      fma.io.a := RegEnable(a(i), fma_valid)
      fma.io.b := RegEnable(Mux(io.addsub, 1.U << (ftype.ieeeWidth - 1), b(i)), fma_valid)
      fma.io.c := RegEnable(Mux(io.mul, (a(i) ^ b(i)) & (1.U << ftype.ieeeWidth), c(i)), fma_valid)

      val out = Pipe(fma.io.validout, ftype.ieee(fma.io.out), depth-4).bits
      val exc = Pipe(fma.io.validout, fma.io.exceptionFlags, depth-4).bits
      (out, Seq.fill(ftype.ieeeWidth / 8)(exc))
    }
    when (out_eew_pipe.bits === log2Ceil(ftype.ieeeWidth >> 3).U) {
      io.out := res.map(_._1).asUInt
      io.exc := res.map(_._2).flatten
    }
  }}
}

trait FMAFactory extends FunctionalUnitFactory {
  def depth: Int
  // Widening ops (FW*) require an output 1 step wider than the input,
  // so removing SEW=3 ALSO has to remove SEW=2 widening forms.  Keep
  // the non-widening list separately so we can apply the correct sew
  // mask to each.
  def sews: Seq[Int] = Seq(1, 2, 3)
  def widen_sews: Seq[Int] = sews.filter(s => sews.contains(s + 1))
  def base_insns = (Seq(
    FADD.VV, FADD.VF, FSUB.VV, FSUB.VF, FRSUB.VF,
    FMUL.VV, FMUL.VF,
    FMACC.VV, FMACC.VF, FNMACC.VV, FNMACC.VF,
    FMSAC.VV, FMSAC.VF, FNMSAC.VV, FNMSAC.VF,
    FMADD.VV, FMADD.VF, FNMADD.VV, FNMADD.VF,
    FMSUB.VV, FMSUB.VF, FNMSUB.VV, FNMSUB.VF,
    FREDOSUM.VV, FREDUSUM.VV
  ).map(_.pipelined(depth)).map(_.restrictSEW(sews:_*)).flatten
  ++ Seq(
    FWADD.VV, FWADD.VF, FWSUB.VV, FWSUB.VF,
    FWADDW.VV, FWADDW.VF, FWSUBW.VV, FWSUBW.VF,
    FWMUL.VV, FWMUL.VF,
    FWMACC.VV, FWMACC.VF, FWNMACC.VV, FWNMACC.VF,
    FWMSAC.VV, FWMSAC.VF, FWNMSAC.VV, FWNMSAC.VF,
    FWREDOSUM.VV, FWREDUSUM.VV
  ).map(_.pipelined(depth)).map(_.restrictSEW(widen_sews:_*)).flatten)
}

case class SIMDFPFMAFactory(depth: Int, elementWiseFP64: Boolean = false, noFP64: Boolean = false, noFP32: Boolean = false) extends FMAFactory {
  override def sews = (if (noFP64) Seq(1, 2) else Seq(1, 2, 3)).filter(s => !(noFP32 && s == 2))
  def insns = if (elementWiseFP64) {
    base_insns.map { insn =>
      if (insn.lookup(SEW).value == 3 || (insn.lookup(SEW).value == 2 && insn.lookup(Wide2VD).value == 1)) {
        insn.elementWise
      } else {
        insn
      }
    }
  } else {
    base_insns
  }
  def generate(implicit p: Parameters) = new FPFMAPipe(depth, elementWiseFP64, noFP64, noFP32)(p)
}

class FPFMAPipe(depth: Int, elementwiseFP64: Boolean, noFP64: Boolean = false, noFP32: Boolean = false)(implicit p: Parameters) extends PipelinedFunctionalUnit(depth)(p) with HasFPUParameters {
  val supported_insns = SIMDFPFMAFactory(depth, elementwiseFP64, noFP64, noFP32).insns

  io.stall := false.B
  io.set_vxsat := false.B

  val ctrl = new VectorDecoder(io.pipe(0).bits, supported_insns, Seq(
    FPAdd, FPMul, FPSwapVdV2, FPFMACmd))

  val vs1_eew = io.pipe(0).bits.rvs1_eew
  val vs2_eew = io.pipe(0).bits.rvs2_eew
  val vd_eew  = io.pipe(0).bits.vd_eew
  val ctrl_widen_vs2 = vs2_eew =/= vd_eew
  val ctrl_widen_vs1 = vs1_eew =/= vd_eew
  val wmask = io.pipe(0).bits.wmask

  val nTandemFMA = dLenB / 8

  val eidx = Mux(io.pipe(0).bits.acc, 0.U, io.pipe(0).bits.eidx)
  val one_bits = Mux1H(Seq(vd_eew === 3.U, vd_eew === 2.U, vd_eew === 1.U),
                       Seq("h3FF0000000000000".U, "h3F8000003F800000".U, "h3C003C003C003C00".U))
  val fmaCmd = ctrl.uint(FPFMACmd)

  val vec_rvs1 = io.pipe(0).bits.rvs1_data.asTypeOf(Vec(nTandemFMA, UInt(64.W)))
  val vec_rvs2 = io.pipe(0).bits.rvs2_data.asTypeOf(Vec(nTandemFMA, UInt(64.W)))
  val vec_rvd = io.pipe(0).bits.rvd_data.asTypeOf(Vec(nTandemFMA, UInt(64.W)))

  val pipe_out = (0 until nTandemFMA).map { i =>
    // noFP64=true: never build FP64 lanes (drops the e11_s53
    // MulAddRecFNPipe inside TandemFMAPipe entirely).  Otherwise
    // preserve the original "lane 0 always; others only if not
    // elementwise" gating.
    // noFP32=true: also never build FP32 lanes (drops e8_s24
    // MulAddRecFNPipe).  FP16 lane is always built.
    val fma_pipe = Module(new TandemFMAPipe(depth, !noFP64 && (i == 0 || !elementwiseFP64), !noFP32))
    val widening_vs1_bits = Mux(vd_eew === 3.U,
      0.U(32.W) ## extractElem(io.pipe(0).bits.rvs1_data, 2.U, eidx + i.U)(31,0),
      Cat(
        0.U(16.W),
        extractElem(io.pipe(0).bits.rvs1_data, 1.U, eidx + (i << 1).U + 1.U)(15,0),
        0.U(16.W),
        extractElem(io.pipe(0).bits.rvs1_data, 1.U, eidx + (i << 1).U + 0.U)(15,0)
      )
    )
    val vs1_bits = Mux((i == 0 && elementwiseFP64).B && vd_eew === 3.U,
      Mux(ctrl_widen_vs1, 0.U(32.W) ## io.pipe(0).bits.rvs1_elem(31,0), io.pipe(0).bits.rvs1_elem),
      Mux(ctrl_widen_vs1, widening_vs1_bits, vec_rvs1(i))
    )

    val widening_vs2_bits = Mux(vd_eew === 3.U,
      0.U(32.W) ## extractElem(io.pipe(0).bits.rvs2_data, 2.U, eidx + i.U)(31,0),
      Cat(
        0.U(16.W),
        extractElem(io.pipe(0).bits.rvs2_data, 1.U, eidx + (i << 1).U + 1.U)(15,0),
        0.U(16.W),
        extractElem(io.pipe(0).bits.rvs2_data, 1.U, eidx + (i << 1).U + 0.U)(15,0)
      )
    )
    val vs2_bits = Mux((i == 0 && elementwiseFP64).B && vd_eew === 3.U,
      Mux(ctrl_widen_vs2, 0.U(32.W) ## io.pipe(0).bits.rvs2_elem(32,0), io.pipe(0).bits.rvs2_elem),
      Mux(ctrl_widen_vs2, widening_vs2_bits, vec_rvs2(i))
    )

    val vs3_bits = Mux((i == 0 && elementwiseFP64).B && vd_eew === 3.U,
      io.pipe(0).bits.rvd_elem,
      vec_rvd(i)
    )

    fma_pipe.io.addsub := ctrl.bool(FPAdd) && !ctrl.bool(FPMul)
    fma_pipe.io.mul := ctrl.bool(FPMul) && !ctrl.bool(FPAdd)
    fma_pipe.io.out_eew := vd_eew

    // FMA
    when (ctrl.bool(FPMul) && ctrl.bool(FPAdd)) {
      fma_pipe.io.b     := vs1_bits
      fma_pipe.io.b_eew := vs1_eew
      when (ctrl.bool(FPSwapVdV2)) {
        fma_pipe.io.a     := vs3_bits
        fma_pipe.io.a_eew := vd_eew
        fma_pipe.io.c     := vs2_bits
        fma_pipe.io.c_eew := vs2_eew
      } .otherwise {
        fma_pipe.io.a     := vs2_bits
        fma_pipe.io.a_eew := vs2_eew
        fma_pipe.io.c     := vs3_bits
        fma_pipe.io.c_eew := vd_eew
      }
    }
    // Multiply
    .elsewhen (ctrl.bool(FPMul)) {
      fma_pipe.io.a     := vs2_bits
      fma_pipe.io.a_eew := vs2_eew
      fma_pipe.io.b     := vs1_bits
      fma_pipe.io.b_eew := vs1_eew
      fma_pipe.io.c     := 0.U
      fma_pipe.io.c_eew := vs2_eew
    }
    // Add type
    .elsewhen (ctrl.bool(FPAdd)) {
      fma_pipe.io.a     := vs2_bits
      fma_pipe.io.a_eew := vs2_eew
      fma_pipe.io.b     := one_bits
      fma_pipe.io.b_eew := vd_eew
      fma_pipe.io.c     := vs1_bits
      fma_pipe.io.c_eew := vs1_eew
    } .otherwise {
      fma_pipe.io.a     := 0.U
      fma_pipe.io.a_eew := 0.U
      fma_pipe.io.b     := 0.U
      fma_pipe.io.b_eew := 0.U
      fma_pipe.io.c     := 0.U
      fma_pipe.io.c_eew := 0.U
    }


    fma_pipe.io.valid := io.pipe(0).valid
    fma_pipe.io.frm := io.pipe(0).bits.frm
    fma_pipe.io.op := fmaCmd

    fma_pipe.io
  }

  io.write.valid := io.pipe(depth-1).valid
  io.write.bits.eg := io.pipe(depth-1).bits.wvd_eg
  io.write.bits.mask := FillInterleaved(8, io.pipe(depth-1).bits.wmask)
  io.write.bits.data := pipe_out.map(_.out).asUInt

  when (elementwiseFP64.B && io.pipe(depth-1).bits.vd_eew === 3.U) {
    io.write.bits.data := Fill(dLenB >> 3, pipe_out(0).out)
  }

  io.set_fflags.valid := io.write.valid
  io.set_fflags.bits := pipe_out.map(_.exc).flatten.zipWithIndex.map {
    case (e,i) => Mux(io.pipe(depth-1).bits.wmask(i), e, 0.U)
  }.reduce(_|_)
  io.scalar_write.valid := false.B
  io.scalar_write.bits := DontCare
}
