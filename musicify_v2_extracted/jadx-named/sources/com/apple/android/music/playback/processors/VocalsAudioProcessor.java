package com.apple.android.music.playback.processors;

import android.content.Context;
import android.os.PowerManager;
import com.apple.android.music.playback.player.VocalAttenuationStateProvider;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.BaseAudioProcessor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p177I6.C2282P;
import p306Oc.C4446c;
import p902ui.C23533d;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\n\n\u0002\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0014J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0016J\b\u00106\u001a\u00020\u0007H\u0016J\b\u00107\u001a\u000204H\u0014J\b\u00108\u001a\u000204H\u0014J\b\u00109\u001a\u00020\u0007H\u0016J\u0010\u0010:\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010;\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010<\u001a\u00020\r2\u0006\u00105\u001a\u00020-H\u0002J\u0010\u0010=\u001a\u00020\r2\u0006\u00105\u001a\u00020-H\u0002J\u0018\u0010>\u001a\u0002042\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\u0002042\u0006\u00105\u001a\u00020-2\u0006\u0010B\u001a\u00020-H\u0002J\u0010\u0010C\u001a\u0002042\u0006\u00105\u001a\u00020-H\u0002J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u0013H\u0002J\u0010\u0010G\u001a\u0002042\u0006\u0010B\u001a\u00020-H\u0002J\u0018\u0010H\u001a\u0002042\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020-H\u0002J\b\u0010L\u001a\u000204H\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010\u00052\u0006\u0010N\u001a\u00020\u0005H\u0002J\n\u0010O\u001a\u00020\r*\u00020-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u0010\u0010/\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, m26487d2 = {"Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;", "Lcom/google/android/exoplayer2/audio/BaseAudioProcessor;", "<init>", "()V", "TAG", "", "FORCE_DISABLE", "", "LOG_METRICS", "USE_VA_LEVEL", "powerManager", "Landroid/os/PowerManager;", "MIN_TIME_BETWEEN_METRIC_LOG_MS", "", "lastMetricLogMS", "", "sumInferenceTime", "numInference", "level", "", "getLevel", "()F", "setLevel", "(F)V", "playerVocalAttenuationState", "getPlayerVocalAttenuationState", "()I", "setPlayerVocalAttenuationState", "(I)V", "mode", "getMode", "setMode", "modelName", "getModelName", "()Ljava/lang/String;", "setModelName", "(Ljava/lang/String;)V", "vocalAttenuationStateProvider", "Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "getVocalAttenuationStateProvider", "()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "setVocalAttenuationStateProvider", "(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V", "resampledChannels", "", "Ljava/nio/ByteBuffer;", "[Ljava/nio/ByteBuffer;", "stereoFrameBuffer", "onConfigure", "Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "queueInput", "", "inputBuffer", "isActive", "onQueueEndOfStream", "onFlush", "isEnded", "processInputBuffer", "passThroughInputAsFloat", "resampledOutputBufferSize", "resampledChannelBufferSize", "allocateChannelBuffersIfNeeded", "bufferSizePerChannel", "numOfChannels", "resampleToFloat", "outputBuffer", "separateAndResampleChannels", "balanceVocalSamples", "originalSample", "attenuatedSample", "mixResampledChannels", "writePcm16BitFloat", "pcm16BitInt", "", "buffer", "logMetrics", "assetFilePath", "assetName", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class VocalsAudioProcessor extends BaseAudioProcessor {
    private static final int FLOAT_NAN_AS_INT = Float.floatToIntBits(Float.NaN);
    private static final float PCM_16_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR = 3.0517578E-5f;
    private final int MIN_TIME_BETWEEN_METRIC_LOG_MS;
    private long lastMetricLogMS;
    private float level;
    private int mode;
    private String modelName;
    private int numInference;
    private int playerVocalAttenuationState;
    private final PowerManager powerManager;
    private ByteBuffer[] resampledChannels;
    private ByteBuffer stereoFrameBuffer;
    private long sumInferenceTime;
    public VocalAttenuationStateProvider vocalAttenuationStateProvider;
    private final String TAG = "VocalsAudioProcessor";
    private final boolean FORCE_DISABLE = true;
    private final boolean LOG_METRICS = true;
    private final boolean USE_VA_LEVEL = true;

    public VocalsAudioProcessor() {
        Object systemService = ((Context) C4446c.m6770h().m26776a().f2300a).getSystemService("power");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.powerManager = (PowerManager) systemService;
        this.MIN_TIME_BETWEEN_METRIC_LOG_MS = 5000;
        this.level = 1.0f;
        this.playerVocalAttenuationState = 2;
        this.modelName = "";
    }

    private final void allocateChannelBuffersIfNeeded(int bufferSizePerChannel, int numOfChannels) {
        ByteBuffer byteBuffer;
        ByteBuffer[] byteBufferArr = this.resampledChannels;
        int i10 = 0;
        int iLimit = (byteBufferArr == null || (byteBuffer = byteBufferArr[0]) == null) ? 0 : byteBuffer.limit();
        ByteBuffer[] byteBufferArr2 = this.resampledChannels;
        int length = byteBufferArr2 != null ? byteBufferArr2.length : 0;
        if (iLimit >= bufferSizePerChannel && length == numOfChannels) {
            if (byteBufferArr2 != null) {
                int length2 = byteBufferArr2.length;
                while (i10 < length2) {
                    byteBufferArr2[i10].clear();
                    i10++;
                }
                return;
            }
            return;
        }
        ByteBuffer[] byteBufferArr3 = new ByteBuffer[numOfChannels];
        while (i10 < numOfChannels) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bufferSizePerChannel).order(ByteOrder.nativeOrder());
            C19981l.m26524f(byteBufferOrder, "order(...)");
            byteBufferArr3[i10] = byteBufferOrder;
            i10++;
        }
        this.resampledChannels = byteBufferArr3;
    }

    private final String assetFilePath(String assetName) {
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        File file = new File(context.getFilesDir(), assetName);
        if (file.exists() && file.length() > 0) {
            return file.getAbsolutePath();
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(assetName);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i10 = inputStreamOpen.read(bArr);
                        if (i10 == -1) {
                            fileOutputStream.flush();
                            Unit unit = Unit.f64582a;
                            fileOutputStream.close();
                            String absolutePath = file.getAbsolutePath();
                            inputStreamOpen.close();
                            return absolutePath;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0354c.m563g(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        C0354c.m563g(fileOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (IOException e10) {
            e10.getLocalizedMessage();
            return null;
        }
    }

    private final float balanceVocalSamples(float originalSample, float attenuatedSample) {
        float f10 = this.level;
        return C2282P.m3637a(1, f10, attenuatedSample, originalSample * f10);
    }

    private final void logMetrics() {
        if (this.LOG_METRICS) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastMetricLogMS < this.MIN_TIME_BETWEEN_METRIC_LOG_MS) {
                return;
            }
            this.lastMetricLogMS = jCurrentTimeMillis;
            int i10 = this.numInference;
            if (i10 != 0) {
                long j10 = this.sumInferenceTime / ((long) i10);
                this.sumInferenceTime = 0L;
                this.numInference = 0;
            }
            this.powerManager.getCurrentThermalStatus();
        }
    }

    private final void mixResampledChannels(ByteBuffer outputBuffer) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer[] byteBufferArr = this.resampledChannels;
        int iPosition = (byteBufferArr == null || (byteBuffer4 = byteBufferArr[0]) == null) ? 0 : byteBuffer4.position();
        ByteBuffer[] byteBufferArr2 = this.resampledChannels;
        C23533d c23533dM29865m = C23539j.m29865m(4, C23539j.m29866n(iPosition, (byteBufferArr2 == null || (byteBuffer3 = byteBufferArr2[0]) == null) ? 0 : byteBuffer3.limit()));
        int i10 = c23533dM29865m.f78732a;
        int i11 = c23533dM29865m.f78733b;
        int i12 = c23533dM29865m.f78734c;
        if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
            return;
        }
        while (true) {
            ByteBuffer[] byteBufferArr3 = this.resampledChannels;
            outputBuffer.putInt((byteBufferArr3 == null || (byteBuffer2 = byteBufferArr3[0]) == null) ? 0 : byteBuffer2.getInt(i10));
            ByteBuffer[] byteBufferArr4 = this.resampledChannels;
            outputBuffer.putInt((byteBufferArr4 == null || (byteBuffer = byteBufferArr4[1]) == null) ? 0 : byteBuffer.getInt(i10));
            if (i10 == i11) {
                return;
            } else {
                i10 += i12;
            }
        }
    }

    private final void passThroughInputAsFloat(ByteBuffer inputBuffer) {
        if (inputBuffer.remaining() != 0 && size(inputBuffer) > 0) {
            ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(resampledOutputBufferSize(inputBuffer));
            C19981l.m26522d(byteBufferReplaceOutputBuffer);
            resampleToFloat(inputBuffer, byteBufferReplaceOutputBuffer);
            inputBuffer.position(inputBuffer.limit());
            byteBufferReplaceOutputBuffer.flip();
        }
    }

    private final void processInputBuffer(ByteBuffer inputBuffer) {
        int iLimit = inputBuffer.limit() - inputBuffer.position();
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(resampledOutputBufferSize(inputBuffer));
        if (iLimit > 0) {
            inputBuffer.position();
            inputBuffer.capacity();
            byteBufferReplaceOutputBuffer.position();
            byteBufferReplaceOutputBuffer.capacity();
            allocateChannelBuffersIfNeeded(resampledChannelBufferSize(inputBuffer), this.inputAudioFormat.channelCount);
            separateAndResampleChannels(inputBuffer);
            byteBufferReplaceOutputBuffer.position();
            byteBufferReplaceOutputBuffer.limit();
        }
        inputBuffer.position(inputBuffer.limit());
        byteBufferReplaceOutputBuffer.flip();
    }

    private final void resampleToFloat(ByteBuffer inputBuffer, ByteBuffer outputBuffer) {
        if (this.inputAudioFormat.encoding != 2) {
            return;
        }
        C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(inputBuffer.position(), inputBuffer.limit()));
        int i10 = c23533dM29865m.f78732a;
        int i11 = c23533dM29865m.f78733b;
        int i12 = c23533dM29865m.f78734c;
        if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
            return;
        }
        while (true) {
            writePcm16BitFloat((short) ((inputBuffer.get(i10) & 255) | ((inputBuffer.get(i10 + 1) & 255) << 8)), outputBuffer);
            if (i10 == i11) {
                return;
            } else {
                i10 += i12;
            }
        }
    }

    private final int resampledChannelBufferSize(ByteBuffer inputBuffer) {
        return resampledOutputBufferSize(inputBuffer) / this.inputAudioFormat.channelCount;
    }

    private final int resampledOutputBufferSize(ByteBuffer inputBuffer) {
        return (inputBuffer.capacity() / 2) * 4;
    }

    private final void separateAndResampleChannels(ByteBuffer inputBuffer) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        ByteBuffer byteBuffer7;
        AudioProcessor.AudioFormat audioFormat = this.inputAudioFormat;
        if (audioFormat.encoding == 2) {
            C23533d c23533dM29865m = C23539j.m29865m(audioFormat.channelCount * 2, C23539j.m29866n(inputBuffer.position(), inputBuffer.limit()));
            int i10 = c23533dM29865m.f78732a;
            int i11 = c23533dM29865m.f78733b;
            int i12 = c23533dM29865m.f78734c;
            if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                while (true) {
                    short s10 = inputBuffer.getShort(i10);
                    ByteBuffer[] byteBufferArr = this.resampledChannels;
                    ByteBuffer byteBuffer8 = byteBufferArr != null ? byteBufferArr[0] : null;
                    C19981l.m26522d(byteBuffer8);
                    writePcm16BitFloat(s10, byteBuffer8);
                    short s11 = inputBuffer.getShort(i10 + 2);
                    ByteBuffer[] byteBufferArr2 = this.resampledChannels;
                    ByteBuffer byteBuffer9 = byteBufferArr2 != null ? byteBufferArr2[1] : null;
                    C19981l.m26522d(byteBuffer9);
                    writePcm16BitFloat(s11, byteBuffer9);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10 += i12;
                    }
                }
            }
            ByteBuffer[] byteBufferArr3 = this.resampledChannels;
            if (byteBufferArr3 != null && (byteBuffer7 = byteBufferArr3[0]) != null) {
                byteBuffer7.flip();
            }
            ByteBuffer[] byteBufferArr4 = this.resampledChannels;
            if (byteBufferArr4 != null && (byteBuffer6 = byteBufferArr4[1]) != null) {
                byteBuffer6.flip();
            }
            ByteBuffer[] byteBufferArr5 = this.resampledChannels;
            int iLimit = (byteBufferArr5 == null || (byteBuffer5 = byteBufferArr5[0]) == null) ? 0 : byteBuffer5.limit();
            ByteBuffer[] byteBufferArr6 = this.resampledChannels;
            int iLimit2 = iLimit + ((byteBufferArr6 == null || (byteBuffer4 = byteBufferArr6[1]) == null) ? 0 : byteBuffer4.limit());
            if (iLimit2 > 0 || ((byteBuffer3 = this.stereoFrameBuffer) != null && byteBuffer3.limit() < iLimit2)) {
                this.stereoFrameBuffer = ByteBuffer.allocateDirect(iLimit2).order(ByteOrder.nativeOrder());
            }
            ByteBuffer byteBuffer10 = this.stereoFrameBuffer;
            if (byteBuffer10 != null) {
                ByteBuffer[] byteBufferArr7 = this.resampledChannels;
                byteBuffer10.put(byteBufferArr7 != null ? byteBufferArr7[0] : null);
            }
            ByteBuffer byteBuffer11 = this.stereoFrameBuffer;
            if (byteBuffer11 != null) {
                ByteBuffer[] byteBufferArr8 = this.resampledChannels;
                byteBuffer11.put(byteBufferArr8 != null ? byteBufferArr8[1] : null);
            }
            ByteBuffer[] byteBufferArr9 = this.resampledChannels;
            if (byteBufferArr9 != null && (byteBuffer2 = byteBufferArr9[0]) != null) {
                byteBuffer2.flip();
            }
            ByteBuffer[] byteBufferArr10 = this.resampledChannels;
            if (byteBufferArr10 != null && (byteBuffer = byteBufferArr10[1]) != null) {
                byteBuffer.flip();
            }
            ByteBuffer byteBuffer12 = this.stereoFrameBuffer;
            if (byteBuffer12 != null) {
                byteBuffer12.flip();
            }
            ByteBuffer byteBuffer13 = this.stereoFrameBuffer;
            if (byteBuffer13 != null) {
                byteBuffer13.limit();
            }
        }
    }

    private final void writePcm16BitFloat(short pcm16BitInt, ByteBuffer buffer) {
        float f10 = pcm16BitInt * PCM_16_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR;
        if (f10 > 1.0d) {
            f10 = 1.0f;
        }
        if (f10 < -1.0d) {
            f10 = -1.0f;
        }
        int iFloatToIntBits = Float.floatToIntBits(f10);
        if (iFloatToIntBits == FLOAT_NAN_AS_INT) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        buffer.putInt(iFloatToIntBits);
    }

    public final float getLevel() {
        return this.level;
    }

    public final int getMode() {
        return this.mode;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final int getPlayerVocalAttenuationState() {
        return this.playerVocalAttenuationState;
    }

    public final VocalAttenuationStateProvider getVocalAttenuationStateProvider() {
        VocalAttenuationStateProvider vocalAttenuationStateProvider = this.vocalAttenuationStateProvider;
        if (vocalAttenuationStateProvider != null) {
            return vocalAttenuationStateProvider;
        }
        C19981l.m26531m("vocalAttenuationStateProvider");
        throw null;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return super.isActive();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat inputAudioFormat) {
        C19981l.m26525g(inputAudioFormat, "inputAudioFormat");
        int state = getVocalAttenuationStateProvider().getState();
        this.playerVocalAttenuationState = state;
        this.mode = state == 0 ? 1 : 0;
        return new AudioProcessor.AudioFormat(inputAudioFormat.sampleRate, inputAudioFormat.channelCount, 4);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onFlush() {
        super.onFlush();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onQueueEndOfStream() {
        super.onQueueEndOfStream();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer inputBuffer) {
        C19981l.m26525g(inputBuffer, "inputBuffer");
        logMetrics();
        int i10 = this.mode;
        float f10 = this.level;
        boolean z10 = this.FORCE_DISABLE;
        if (i10 != 1 || f10 > 0.99f || z10) {
            passThroughInputAsFloat(inputBuffer);
        } else {
            processInputBuffer(inputBuffer);
        }
    }

    public final void setLevel(float f10) {
        this.level = f10;
    }

    public final void setMode(int i10) {
        this.mode = i10;
    }

    public final void setModelName(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.modelName = str;
    }

    public final void setPlayerVocalAttenuationState(int i10) {
        this.playerVocalAttenuationState = i10;
    }

    public final void setVocalAttenuationStateProvider(VocalAttenuationStateProvider vocalAttenuationStateProvider) {
        C19981l.m26525g(vocalAttenuationStateProvider, "<set-?>");
        this.vocalAttenuationStateProvider = vocalAttenuationStateProvider;
    }

    public final int size(ByteBuffer byteBuffer) {
        C19981l.m26525g(byteBuffer, "<this>");
        return byteBuffer.limit() - byteBuffer.position();
    }
}
