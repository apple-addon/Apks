package com.apple.android.music.playback.processors;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.android.music.playback.player.VocalAttenuationStateProvider;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.SonicAudioProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;", "Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;", "<init>", "()V", "TAG", "", "VOCAL_ATTENUATION_SAMPLE_RATE", "", "mode", "vocalAttenuationStateProvider", "Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "getVocalAttenuationStateProvider", "()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "setVocalAttenuationStateProvider", "(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V", "configure", "Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PremResampleAudioProcessor extends SonicAudioProcessor {
    private final String TAG = "ResampleAudioProcessor";
    private final int VOCAL_ATTENUATION_SAMPLE_RATE = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS;
    private int mode;
    public VocalAttenuationStateProvider vocalAttenuationStateProvider;

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // com.google.android.exoplayer2.audio.SonicAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i10;
        C19981l.m26525g(inputAudioFormat, "inputAudioFormat");
        int state = getVocalAttenuationStateProvider().getState();
        int i11 = 1;
        if (state != 0 && state != 1 && state != 3) {
            i11 = 0;
        }
        this.mode = i11;
        if (i11 != 0) {
            int i12 = inputAudioFormat.sampleRate;
            i10 = this.VOCAL_ATTENUATION_SAMPLE_RATE;
            if (i12 == i10) {
                i10 = -1;
            }
        } else {
            i10 = -1;
        }
        setOutputSampleRateHz(i10);
        AudioProcessor.AudioFormat audioFormatConfigure = super.configure(inputAudioFormat);
        C19981l.m26524f(audioFormatConfigure, "configure(...)");
        return audioFormatConfigure;
    }

    public final VocalAttenuationStateProvider getVocalAttenuationStateProvider() {
        VocalAttenuationStateProvider vocalAttenuationStateProvider = this.vocalAttenuationStateProvider;
        if (vocalAttenuationStateProvider != null) {
            return vocalAttenuationStateProvider;
        }
        C19981l.m26531m("vocalAttenuationStateProvider");
        throw null;
    }

    public final void setVocalAttenuationStateProvider(VocalAttenuationStateProvider vocalAttenuationStateProvider) {
        C19981l.m26525g(vocalAttenuationStateProvider, "<set-?>");
        this.vocalAttenuationStateProvider = vocalAttenuationStateProvider;
    }
}
