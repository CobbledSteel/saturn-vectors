package chipyard

import org.chipsalliance.cde.config.{Config}
import saturn.common.{VectorParams}

// Rocket-integrated configs
class MINV64D64RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(64, 64, VectorParams.minParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class MINV128D64RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 64, VectorParams.minParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class MINV256D64RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 64, VectorParams.minParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV128D128RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV256D64RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 64, VectorParams.refParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV256D128RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV256D128M64RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.refParams, mLen = Some(64)) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV512D128RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(512, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV512D256RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(512, 256, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class DMAV256D256RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 256, VectorParams.dmaParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class MXV256D128RocketConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.mxParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

// Shuttle-integrated configs
class GENV128D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(128, 128, VectorParams.genParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV256D64ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(256, 64, VectorParams.refParams) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV256D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class DSPV256D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.dspParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithSGTCM(address=0x78000000, size=(8L << 10), banks=16) ++
  new shuttle.common.WithTCM ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class GENV256D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.genParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class MXV256D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.mxParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV512D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class DSPV512D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 128, VectorParams.dspParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class GENV512D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 128, VectorParams.genParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class GENV512D256ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 256, VectorParams.genParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new shuttle.common.WithShuttleTileBeatBytes(32) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class GENV1024D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(1024, 128, VectorParams.genParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV256D256ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(256, 256, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new shuttle.common.WithShuttleTileBeatBytes(32) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV512D256M128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 256, VectorParams.refParams, mLen = Some(128)) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV512D256ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 256, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new shuttle.common.WithShuttleTileBeatBytes(32) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV512D512ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(512, 512, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new shuttle.common.WithShuttleTileBeatBytes(64) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)


// Cosim configs

class MINV128D64RocketCosimConfig extends Config(
  new chipyard.harness.WithCospike ++
  new chipyard.config.WithTraceIO ++
  new saturn.rocket.WithRocketVectorUnit(128, 64, VectorParams.minParams) ++
  new freechips.rocketchip.rocket.WithCease(false) ++
  new freechips.rocketchip.rocket.WithDebugROB ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

class GENV256D128ShuttleCosimConfig extends Config(
  new chipyard.harness.WithCospike ++
  new chipyard.config.WithTraceIO ++
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.genParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleDebugROB ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class MXV256D128ShuttleCosimConfig extends Config(
  new chipyard.harness.WithCospike ++
  new chipyard.config.WithTraceIO ++
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.mxParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleDebugROB ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class MXV512D256ShuttleCosimConfig extends Config(
  new chipyard.harness.WithCospike ++
  new chipyard.config.WithTraceIO ++
  new saturn.shuttle.WithShuttleVectorUnit(512, 256, VectorParams.mxParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new shuttle.common.WithShuttleDebugROB ++
  new shuttle.common.WithShuttleTileBeatBytes(32) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

// ============================================================================
// Saturn + int8 OPU configs (ported from chipyard-fsim 2026-05-16)
// ============================================================================

// Vanilla V128D128 Saturn + int8 OPU (Outer Product Unit, the Saturn-
// compatible matrix extension). Uses opuParams which sets useOpu=true
// (without useMxOPU, so the OPU is configured for its default INT32
// accumulator over INT8 inputs):
//   aWidth=8, bWidth=8, cWidth=32 -> clusterXdim=clusterYdim=4
//   yDim = (dLen/aWidth)/clusterYdim = (128/8)/4 = 4
//   xDim = (dLen/bWidth)/clusterXdim = (128/8)/4 = 4
//   Total PEs = xDim * yDim * clusterXdim * clusterYdim = 4*4*4*4 = 256
// This is *comparable to a Gemmini 16x16 = 256 INT8 PE mesh*.
class REFV128D128RocketOPUConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.opuParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

// Dual-core heterogeneous-accelerator FireSim target.  Each of 2 Rocket
// tiles has:
//   * V256D128 Saturn vector unit + int8 OPU (useOpu=true).
//     At dLen=128: OPU has 4x4 clusters of 4x4 PEs = 256 INT8 PEs per
//     tile. OPU sizing is driven by dLen, not VLEN -- V256 vs V128 only
//     enlarges the VRF, not the OPU PE count.
//   * Q0.31 / WS-only / 32x32 Gemmini with 128 KB acc (1024 INT8 PEs).
// Per-tile compute ~= 1280 INT8 PEs. Two tiles fit comfortably on
// U250 (12K DSPs) and F1 / VU9P (6.8K DSPs). NOT a KU040 target.
//
// Build pre-requisites (see freshscheduler_chipyard_port_plan.md):
//   1. saturn submodule on opu-fp8 (provides OuterProductUnit + opuParams).
//   2. gemmini submodule with Q31Ws32x32AccGemminiConfig.
//   3. run_synth_only_with_report.tcl SED injections for use_dsp on
//      MacUnit + OuterProductCell + MulAddRecFNPipe* (FireSim adopts the
//      relevant TCL hooks during bitstream build).
//   4. Saturn RegisterFile.scala byte-split VRF -> LUTRAM (in this commit).
class REFV256D128DualRocketSaturnOPUGemmini32x32Q31WsConfig extends Config(
  new gemmini.Q31Ws32x32AccGemminiConfig ++   // tile 1 Gemmini Q31 WS 32x32 acc=128KB
  new gemmini.Q31Ws32x32AccGemminiConfig ++   // tile 0 Gemmini
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.opuParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(2) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new chipyard.config.AbstractConfig)

// ============================================================================
// 4 dual-core Saturn + Q31Ws Gemmini configs for FireSim sweep (2026-05-18)
// ============================================================================
// Pure-int matrix engine targets: NO OPU.  Each tile carries one Q31Ws
// (WS-only, int8 Q0.31 acc_scale) Gemmini.  Cores: Rocket or Shuttle.
// Targeted for FireSim U250 builds at 20 MHz for fast timing closure.

// Rocket dual + V256D128 Saturn + 32x32 Gemmini per tile (1024 INT8 PE)
class REFV256D128DualRocketGemmini32x32Q31WsConfig extends Config(
  new gemmini.Q31Ws32x32AccGemminiConfig ++
  new gemmini.Q31Ws32x32AccGemminiConfig ++
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.refParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(2) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new chipyard.config.AbstractConfig)

// Rocket dual + V128D128 Saturn + 16x16 Gemmini per tile (256 INT8 PE)
class REFV128D128DualRocketGemmini16x16Q31WsConfig extends Config(
  new gemmini.Q31WsGemminiConfig ++
  new gemmini.Q31WsGemminiConfig ++
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.refParams) ++
  new freechips.rocketchip.rocket.WithNHugeCores(2) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

// Shuttle dual + V256D128 Saturn + 32x32 Gemmini per tile
class REFV256D128DualShuttleGemmini32x32Q31WsConfig extends Config(
  new gemmini.Q31Ws32x32AccGemminiConfig ++
  new gemmini.Q31Ws32x32AccGemminiConfig ++
  new saturn.shuttle.WithShuttleVectorUnit(256, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(256) ++
  new shuttle.common.WithShuttleTileBeatBytes(32) ++
  new shuttle.common.WithNShuttleCores(2) ++
  new chipyard.config.AbstractConfig)

// Shuttle dual + V128D128 Saturn + 16x16 Gemmini per tile
class REFV128D128DualShuttleGemmini16x16Q31WsConfig extends Config(
  new gemmini.Q31WsGemminiConfig ++
  new gemmini.Q31WsGemminiConfig ++
  new saturn.shuttle.WithShuttleVectorUnit(128, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(2) ++
  new chipyard.config.AbstractConfig)

// ============================================================================
// FP-stripped Saturn configs (2026-05-16; Rocket FPU strip added 2026-05-19)
// ============================================================================
// intOnlyParams: drop all FP units in Saturn (noFP=true). Currently paired
// with `WithRocketFPU16` rather than `WithoutFPU` because dropping the Rocket
// FPU completely leaves Saturn's `io.fp_req`/`io.fp_resp` ports unwired
// ("sink not fully initialized" in HasFpuOpt.foreach), which would need a
// rocket-chip-side patch to tie off when fpuOpt = None. This matches what
// garden chipyard-fsim's IntOnly bitstreams did (fpuOpt ≈ 3.4K LUT residual).
// TODO: patch rocket-chip RocketTile.HasFpuOpt to tie off Saturn FP ports
// when fpuOpt is None; then switch this back to WithoutFPU for the full
// ~14K LUT savings instead of ~10.6K.
// robotMpcParams: FP16-only Saturn (noFP64=true, noFP32=true). Paired with
// `WithRocketFPU16` to match — FP16-only Rocket FPU.
class REFV128D128RocketIntOnlyConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.intOnlyParams) ++
  new freechips.rocketchip.rocket.WithRocketFPU16 ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

class REFV256D128RocketIntOnlyConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.intOnlyParams) ++
  new freechips.rocketchip.rocket.WithRocketFPU16 ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

class REFV128D128RocketRobotMpcConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.robotMpcParams) ++
  new freechips.rocketchip.rocket.WithRocketFPU16 ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

class REFV256D128RocketRobotMpcConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(256, 128, VectorParams.robotMpcParams) ++
  new freechips.rocketchip.rocket.WithRocketFPU16 ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

// FP-stripping waterfall step 1: drop FP64 only (keep FP32 + FP16).
// Pairs with WithRocketFPU32 to also drop FP64 from the Rocket scalar FPU.
class REFV128D128RocketNoFP64Config extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.noFP64Params) ++
  new freechips.rocketchip.rocket.WithRocketFPU32 ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

// FP-stripping waterfall step 3: FP16-only + drop permute lane.
class REFV128D128RocketRobotMpcNoPermuteConfig extends Config(
  new saturn.rocket.WithRocketVectorUnit(128, 128, VectorParams.robotMpcNoPermuteParams) ++
  new freechips.rocketchip.rocket.WithRocketFPU16 ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new chipyard.config.AbstractConfig)

// Shuttle (in-order 2-issue) + Saturn at V128D128.
class REFV128D128ShuttleConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(128, 128, VectorParams.refParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV128D128ShuttleIntOnlyConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(128, 128, VectorParams.intOnlyParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)

class REFV128D128ShuttleRobotMpcConfig extends Config(
  new saturn.shuttle.WithShuttleVectorUnit(128, 128, VectorParams.robotMpcParams) ++
  new chipyard.config.WithSystemBusWidth(128) ++
  new shuttle.common.WithShuttleTileBeatBytes(16) ++
  new shuttle.common.WithNShuttleCores(1) ++
  new chipyard.config.AbstractConfig)
