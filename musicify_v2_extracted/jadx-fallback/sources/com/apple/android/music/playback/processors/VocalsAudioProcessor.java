package com.apple.android.music.playback.processors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\n\n\u0002\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0014J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0016J\b\u00106\u001a\u00020\u0007H\u0016J\b\u00107\u001a\u000204H\u0014J\b\u00108\u001a\u000204H\u0014J\b\u00109\u001a\u00020\u0007H\u0016J\u0010\u0010:\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010;\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010<\u001a\u00020\r2\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010=\u001a\u00020\r2\u0006\u00105\u001a\u00020-H\u0002J\u0018\u0010>\u001a\u0002042\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\u0002042\u0006\u00105\u001a\u00020-2\u0006\u0010B\u001a\u00020-H\u0002J\u0010\u0010C\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u0013H\u0002J\u0010\u0010G\u001a\u0002042\u0006\u0010B\u001a\u00020-H\u0002J\u0018\u0010H\u001a\u0002042\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020-H\u0002J\b\u0010L\u001a\u000204H\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010\u00052\u0006\u0010N\u001a\u00020\u0005H\u0002J\n\u0010O\u001a\u00020\r*\u00020-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u0010\u0010/\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;", "Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;", "<init>", "()V", "TAG", "", "FORCE_DISABLE", "", "LOG_METRICS", "USE_VA_LEVEL", "powerManager", "Landroid/os/PowerManager;", "MIN_TIME_BETWEEN_METRIC_LOG_MS", "", "lastMetricLogMS", "", "sumInferenceTime", "numInference", "level", "", "getLevel", "()F", "setLevel", "(F)V", "playerVocalAttenuationState", "getPlayerVocalAttenuationState", "()I", "setPlayerVocalAttenuationState", "(I)V", "mode", "getMode", "setMode", "modelName", "getModelName", "()Ljava/lang/String;", "setModelName", "(Ljava/lang/String;)V", "vocalAttenuationStateProvider", "Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "getVocalAttenuationStateProvider", "()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "setVocalAttenuationStateProvider", "(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V", "resampledChannels", "", "Ljava/nio/ByteBuffer;", "[Ljava/nio/ByteBuffer;", "stereoFrameBuffer", "onConfigure", "Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "queueInput", "", "inputBuffer", "isActive", "onQueueEndOfStream", "onFlush", "isEnded", "processInputBuffer", "passThroughInputAsFloat", "resampledOutputBufferSize", "resampledChannelBufferSize", "allocateChannelBuffersIfNeeded", "bufferSizePerChannel", "numOfChannels", "resampleToFloat", "outputBuffer", "separateAndResampleChannels", "balanceVocalSamples", "originalSample", "attenuatedSample", "mixResampledChannels", "writePcm16BitFloat", "pcm16BitInt", "", "buffer", "logMetrics", "assetFilePath", "assetName", "size", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VocalsAudioProcessor extends com.google.android.exoplayer2.audio.BaseAudioProcessor {
    public static final com.apple.android.music.playback.processors.VocalsAudioProcessor.Companion Companion = null;
    private static final int FLOAT_NAN_AS_INT = 0;
    private static final float PCM_16_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR = 3.0517578E-5f;
    private final boolean FORCE_DISABLE;
    private final boolean LOG_METRICS;
    private final int MIN_TIME_BETWEEN_METRIC_LOG_MS;
    private final java.lang.String TAG;
    private final boolean USE_VA_LEVEL;
    private long lastMetricLogMS;
    private float level;
    private int mode;
    private java.lang.String modelName;
    private int numInference;
    private int playerVocalAttenuationState;
    private final android.os.PowerManager powerManager;
    private java.nio.ByteBuffer[] resampledChannels;
    private java.nio.ByteBuffer stereoFrameBuffer;
    private long sumInferenceTime;
    public com.apple.android.music.playback.player.VocalAttenuationStateProvider vocalAttenuationStateProvider;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/processors/VocalsAudioProcessor$Companion;", "", "<init>", "()V", "FLOAT_NAN_AS_INT", "", "PCM_16_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.processors.VocalsAudioProcessor$Companion r0 = new com.apple.android.music.playback.processors.VocalsAudioProcessor$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.processors.VocalsAudioProcessor.Companion = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            int r0 = java.lang.Float.floatToIntBits(r0)
            com.apple.android.music.playback.processors.VocalsAudioProcessor.FLOAT_NAN_AS_INT = r0
            return
    }

    public VocalsAudioProcessor() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "VocalsAudioProcessor"
            r2.TAG = r0
            r0 = 1
            r2.FORCE_DISABLE = r0
            r2.LOG_METRICS = r0
            r2.USE_VA_LEVEL = r0
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = "power"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.os.PowerManager"
            kotlin.jvm.internal.l.e(r0, r1)
            android.os.PowerManager r0 = (android.os.PowerManager) r0
            r2.powerManager = r0
            r0 = 5000(0x1388, float:7.006E-42)
            r2.MIN_TIME_BETWEEN_METRIC_LOG_MS = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.level = r0
            r0 = 2
            r2.playerVocalAttenuationState = r0
            java.lang.String r0 = ""
            r2.modelName = r0
            return
    }

    private final void allocateChannelBuffersIfNeeded(int r5, int r6) {
            r4 = this;
            java.nio.ByteBuffer[] r0 = r4.resampledChannels
            r1 = 0
            if (r0 == 0) goto Le
            r0 = r0[r1]
            if (r0 == 0) goto Le
            int r0 = r0.limit()
            goto Lf
        Le:
            r0 = r1
        Lf:
            java.nio.ByteBuffer[] r2 = r4.resampledChannels
            if (r2 == 0) goto L15
            int r3 = r2.length
            goto L16
        L15:
            r3 = r1
        L16:
            if (r0 < r5) goto L29
            if (r3 == r6) goto L1b
            goto L29
        L1b:
            if (r2 == 0) goto L28
            int r4 = r2.length
        L1e:
            if (r1 >= r4) goto L28
            r5 = r2[r1]
            r5.clear()
            int r1 = r1 + 1
            goto L1e
        L28:
            return
        L29:
            java.nio.ByteBuffer[] r0 = new java.nio.ByteBuffer[r6]
        L2b:
            if (r1 >= r6) goto L43
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocateDirect(r5)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r2 = r2.order(r3)
            java.lang.String r3 = "order(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L2b
        L43:
            r4.resampledChannels = r0
            return
    }

    private final java.lang.String assetFilePath(java.lang.String r6) {
            r5 = this;
            lb.a r5 = Oc.c.h()
            Ck.b0 r5 = r5.a()
            java.lang.Object r5 = r5.f2301a
            android.content.Context r5 = (android.content.Context) r5
            java.io.File r0 = new java.io.File
            java.io.File r1 = r5.getFilesDir()
            r0.<init>(r1, r6)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L2a
            long r1 = r0.length()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L2a
            java.lang.String r5 = r0.getAbsolutePath()
            return r5
        L2a:
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch: java.io.IOException -> L67
            java.io.InputStream r5 = r5.open(r6)     // Catch: java.io.IOException -> L67
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L59
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L59
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L47
        L3b:
            int r2 = r5.read(r1)     // Catch: java.lang.Throwable -> L47
            r3 = -1
            if (r2 == r3) goto L49
            r3 = 0
            r6.write(r1, r3, r2)     // Catch: java.lang.Throwable -> L47
            goto L3b
        L47:
            r0 = move-exception
            goto L5b
        L49:
            r6.flush()     // Catch: java.lang.Throwable -> L47
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L47
            r6.close()     // Catch: java.lang.Throwable -> L59
            java.lang.String r6 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L59
            r5.close()     // Catch: java.io.IOException -> L67
            return r6
        L59:
            r6 = move-exception
            goto L61
        L5b:
            throw r0     // Catch: java.lang.Throwable -> L5c
        L5c:
            r1 = move-exception
            Bd.c.g(r6, r0)     // Catch: java.lang.Throwable -> L59
            throw r1     // Catch: java.lang.Throwable -> L59
        L61:
            throw r6     // Catch: java.lang.Throwable -> L62
        L62:
            r0 = move-exception
            Bd.c.g(r5, r6)     // Catch: java.io.IOException -> L67
            throw r0     // Catch: java.io.IOException -> L67
        L67:
            r5 = move-exception
            r5.getLocalizedMessage()
            r5 = 0
            return r5
    }

    private final float balanceVocalSamples(float r2, float r3) {
            r1 = this;
            float r1 = r1.level
            float r2 = r2 * r1
            r0 = 1
            float r0 = (float) r0
            float r1 = I6.P.a(r0, r1, r3, r2)
            return r1
    }

    private final void logMetrics() {
            r6 = this;
            boolean r0 = r6.LOG_METRICS
            if (r0 != 0) goto L5
            goto L14
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r6.lastMetricLogMS
            long r2 = r0 - r2
            int r4 = r6.MIN_TIME_BETWEEN_METRIC_LOG_MS
            long r4 = (long) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L15
        L14:
            return
        L15:
            r6.lastMetricLogMS = r0
            int r0 = r6.numInference
            if (r0 == 0) goto L26
            long r1 = r6.sumInferenceTime
            long r3 = (long) r0
            long r1 = r1 / r3
            r0 = 0
            r6.sumInferenceTime = r0
            r0 = 0
            r6.numInference = r0
        L26:
            android.os.PowerManager r6 = r6.powerManager
            r6.getCurrentThermalStatus()
            return
    }

    private final void mixResampledChannels(java.nio.ByteBuffer r7) {
            r6 = this;
            java.nio.ByteBuffer[] r0 = r6.resampledChannels
            r1 = 0
            if (r0 == 0) goto Le
            r0 = r0[r1]
            if (r0 == 0) goto Le
            int r0 = r0.position()
            goto Lf
        Le:
            r0 = r1
        Lf:
            java.nio.ByteBuffer[] r2 = r6.resampledChannels
            if (r2 == 0) goto L1c
            r2 = r2[r1]
            if (r2 == 0) goto L1c
            int r2 = r2.limit()
            goto L1d
        L1c:
            r2 = r1
        L1d:
            ui.f r0 = p425ui.j.n(r0, r2)
            r2 = 4
            ui.d r0 = p425ui.j.m(r2, r0)
            int r2 = r0.f76976a
            int r3 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L30
            if (r2 <= r3) goto L34
        L30:
            if (r0 >= 0) goto L5b
            if (r3 > r2) goto L5b
        L34:
            java.nio.ByteBuffer[] r4 = r6.resampledChannels
            if (r4 == 0) goto L41
            r4 = r4[r1]
            if (r4 == 0) goto L41
            int r4 = r4.getInt(r2)
            goto L42
        L41:
            r4 = r1
        L42:
            r7.putInt(r4)
            java.nio.ByteBuffer[] r4 = r6.resampledChannels
            if (r4 == 0) goto L53
            r5 = 1
            r4 = r4[r5]
            if (r4 == 0) goto L53
            int r4 = r4.getInt(r2)
            goto L54
        L53:
            r4 = r1
        L54:
            r7.putInt(r4)
            if (r2 == r3) goto L5b
            int r2 = r2 + r0
            goto L34
        L5b:
            return
    }

    private final void passThroughInputAsFloat(java.nio.ByteBuffer r2) {
            r1 = this;
            int r0 = r2.remaining()
            if (r0 != 0) goto L7
            goto L25
        L7:
            int r0 = r1.size(r2)
            if (r0 <= 0) goto L25
            int r0 = r1.resampledOutputBufferSize(r2)
            java.nio.ByteBuffer r0 = r1.replaceOutputBuffer(r0)
            kotlin.jvm.internal.l.d(r0)
            r1.resampleToFloat(r2, r0)
            int r1 = r2.limit()
            r2.position(r1)
            r0.flip()
        L25:
            return
    }

    private final void processInputBuffer(java.nio.ByteBuffer r4) {
            r3 = this;
            int r0 = r4.position()
            int r1 = r4.limit()
            int r1 = r1 - r0
            int r0 = r3.resampledOutputBufferSize(r4)
            java.nio.ByteBuffer r0 = r3.replaceOutputBuffer(r0)
            if (r1 <= 0) goto L33
            r4.position()
            r4.capacity()
            r0.position()
            r0.capacity()
            int r1 = r3.resampledChannelBufferSize(r4)
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = r3.inputAudioFormat
            int r2 = r2.channelCount
            r3.allocateChannelBuffersIfNeeded(r1, r2)
            r3.separateAndResampleChannels(r4)
            r0.position()
            r0.limit()
        L33:
            int r3 = r4.limit()
            r4.position(r3)
            r0.flip()
            return
    }

    private final void resampleToFloat(java.nio.ByteBuffer r6, java.nio.ByteBuffer r7) {
            r5 = this;
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r5.inputAudioFormat
            int r0 = r0.encoding
            r1 = 2
            if (r0 != r1) goto L3e
            int r0 = r6.position()
            int r2 = r6.limit()
            ui.f r0 = p425ui.j.n(r0, r2)
            ui.d r0 = p425ui.j.m(r1, r0)
            int r1 = r0.f76976a
            int r2 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L21
            if (r1 <= r2) goto L25
        L21:
            if (r0 >= 0) goto L3e
            if (r2 > r1) goto L3e
        L25:
            byte r3 = r6.get(r1)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r1 + 1
            byte r4 = r6.get(r4)
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r3 = r3 | r4
            short r3 = (short) r3
            r5.writePcm16BitFloat(r3, r7)
            if (r1 == r2) goto L3e
            int r1 = r1 + r0
            goto L25
        L3e:
            return
    }

    private final int resampledChannelBufferSize(java.nio.ByteBuffer r1) {
            r0 = this;
            int r1 = r0.resampledOutputBufferSize(r1)
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r0.inputAudioFormat
            int r0 = r0.channelCount
            int r1 = r1 / r0
            return r1
    }

    private final int resampledOutputBufferSize(java.nio.ByteBuffer r1) {
            r0 = this;
            int r0 = r1.capacity()
            int r0 = r0 / 2
            int r0 = r0 * 4
            return r0
    }

    private final void separateAndResampleChannels(java.nio.ByteBuffer r9) {
            r8 = this;
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r8.inputAudioFormat
            int r1 = r0.encoding
            r2 = 2
            if (r1 != r2) goto Le2
            int r0 = r0.channelCount
            int r0 = r0 * r2
            int r1 = r9.position()
            int r2 = r9.limit()
            ui.f r1 = p425ui.j.n(r1, r2)
            ui.d r0 = p425ui.j.m(r0, r1)
            r1 = 0
            r2 = 1
            r3 = 0
            int r4 = r0.f76976a
            int r5 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L27
            if (r4 <= r5) goto L2b
        L27:
            if (r0 >= 0) goto L55
            if (r5 > r4) goto L55
        L2b:
            short r6 = r9.getShort(r4)
            java.nio.ByteBuffer[] r7 = r8.resampledChannels
            if (r7 == 0) goto L36
            r7 = r7[r3]
            goto L37
        L36:
            r7 = r1
        L37:
            kotlin.jvm.internal.l.d(r7)
            r8.writePcm16BitFloat(r6, r7)
            int r6 = r4 + 2
            short r6 = r9.getShort(r6)
            java.nio.ByteBuffer[] r7 = r8.resampledChannels
            if (r7 == 0) goto L4a
            r7 = r7[r2]
            goto L4b
        L4a:
            r7 = r1
        L4b:
            kotlin.jvm.internal.l.d(r7)
            r8.writePcm16BitFloat(r6, r7)
            if (r4 == r5) goto L55
            int r4 = r4 + r0
            goto L2b
        L55:
            java.nio.ByteBuffer[] r9 = r8.resampledChannels
            if (r9 == 0) goto L60
            r9 = r9[r3]
            if (r9 == 0) goto L60
            r9.flip()
        L60:
            java.nio.ByteBuffer[] r9 = r8.resampledChannels
            if (r9 == 0) goto L6b
            r9 = r9[r2]
            if (r9 == 0) goto L6b
            r9.flip()
        L6b:
            java.nio.ByteBuffer[] r9 = r8.resampledChannels
            if (r9 == 0) goto L78
            r9 = r9[r3]
            if (r9 == 0) goto L78
            int r9 = r9.limit()
            goto L79
        L78:
            r9 = r3
        L79:
            java.nio.ByteBuffer[] r0 = r8.resampledChannels
            if (r0 == 0) goto L86
            r0 = r0[r2]
            if (r0 == 0) goto L86
            int r0 = r0.limit()
            goto L87
        L86:
            r0 = r3
        L87:
            int r9 = r9 + r0
            if (r9 > 0) goto L94
            java.nio.ByteBuffer r0 = r8.stereoFrameBuffer
            if (r0 == 0) goto La2
            int r0 = r0.limit()
            if (r0 >= r9) goto La2
        L94:
            java.nio.ByteBuffer r9 = java.nio.ByteBuffer.allocateDirect(r9)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r9 = r9.order(r0)
            r8.stereoFrameBuffer = r9
        La2:
            java.nio.ByteBuffer r9 = r8.stereoFrameBuffer
            if (r9 == 0) goto Lb1
            java.nio.ByteBuffer[] r0 = r8.resampledChannels
            if (r0 == 0) goto Lad
            r0 = r0[r3]
            goto Lae
        Lad:
            r0 = r1
        Lae:
            r9.put(r0)
        Lb1:
            java.nio.ByteBuffer r9 = r8.stereoFrameBuffer
            if (r9 == 0) goto Lbe
            java.nio.ByteBuffer[] r0 = r8.resampledChannels
            if (r0 == 0) goto Lbb
            r1 = r0[r2]
        Lbb:
            r9.put(r1)
        Lbe:
            java.nio.ByteBuffer[] r9 = r8.resampledChannels
            if (r9 == 0) goto Lc9
            r9 = r9[r3]
            if (r9 == 0) goto Lc9
            r9.flip()
        Lc9:
            java.nio.ByteBuffer[] r9 = r8.resampledChannels
            if (r9 == 0) goto Ld4
            r9 = r9[r2]
            if (r9 == 0) goto Ld4
            r9.flip()
        Ld4:
            java.nio.ByteBuffer r9 = r8.stereoFrameBuffer
            if (r9 == 0) goto Ldb
            r9.flip()
        Ldb:
            java.nio.ByteBuffer r8 = r8.stereoFrameBuffer
            if (r8 == 0) goto Le2
            r8.limit()
        Le2:
            return
    }

    private final void writePcm16BitFloat(short r5, java.nio.ByteBuffer r6) {
            r4 = this;
            r4 = 939524096(0x38000000, float:3.0517578E-5)
            float r5 = (float) r5
            float r5 = r5 * r4
            double r0 = (double) r5
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Ld
            r5 = 1065353216(0x3f800000, float:1.0)
        Ld:
            double r0 = (double) r5
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L16
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
        L16:
            int r4 = java.lang.Float.floatToIntBits(r5)
            int r5 = com.apple.android.music.playback.processors.VocalsAudioProcessor.FLOAT_NAN_AS_INT
            if (r4 != r5) goto L23
            r4 = 0
            int r4 = java.lang.Float.floatToIntBits(r4)
        L23:
            r6.putInt(r4)
            return
    }

    public final float getLevel() {
            r0 = this;
            float r0 = r0.level
            return r0
    }

    public final int getMode() {
            r0 = this;
            int r0 = r0.mode
            return r0
    }

    public final java.lang.String getModelName() {
            r0 = this;
            java.lang.String r0 = r0.modelName
            return r0
    }

    public final int getPlayerVocalAttenuationState() {
            r0 = this;
            int r0 = r0.playerVocalAttenuationState
            return r0
    }

    public final com.apple.android.music.playback.player.VocalAttenuationStateProvider getVocalAttenuationStateProvider() {
            r0 = this;
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r0 = r0.vocalAttenuationStateProvider
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "vocalAttenuationStateProvider"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
            r0 = this;
            boolean r0 = super.isActive()
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
            r0 = this;
            boolean r0 = super.isEnded()
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat onConfigure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r3) {
            r2 = this;
            java.lang.String r0 = "inputAudioFormat"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r0 = r2.getVocalAttenuationStateProvider()
            int r0 = r0.getState()
            r2.playerVocalAttenuationState = r0
            if (r0 != 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            r2.mode = r0
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
            int r0 = r3.sampleRate
            int r3 = r3.channelCount
            r1 = 4
            r2.<init>(r0, r3, r1)
            return r2
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onFlush() {
            r0 = this;
            super.onFlush()
            return
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onQueueEndOfStream() {
            r0 = this;
            super.onQueueEndOfStream()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(java.nio.ByteBuffer r5) {
            r4 = this;
            java.lang.String r0 = "inputBuffer"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.logMetrics()
            int r0 = r4.mode
            float r1 = r4.level
            boolean r2 = r4.FORCE_DISABLE
            r3 = 1
            if (r0 != r3) goto L1e
            r0 = 1065185444(0x3f7d70a4, float:0.99)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L1e
            if (r2 != 0) goto L1e
            r4.processInputBuffer(r5)
            return
        L1e:
            r4.passThroughInputAsFloat(r5)
            return
    }

    public final void setLevel(float r1) {
            r0 = this;
            r0.level = r1
            return
    }

    public final void setMode(int r1) {
            r0 = this;
            r0.mode = r1
            return
    }

    public final void setModelName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.modelName = r2
            return
    }

    public final void setPlayerVocalAttenuationState(int r1) {
            r0 = this;
            r0.playerVocalAttenuationState = r1
            return
    }

    public final void setVocalAttenuationStateProvider(com.apple.android.music.playback.player.VocalAttenuationStateProvider r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.vocalAttenuationStateProvider = r2
            return
    }

    public final int size(java.nio.ByteBuffer r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.position()
            int r1 = r1.limit()
            int r1 = r1 - r0
            return r1
    }
}
