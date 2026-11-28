package com.apple.android.music.playback.processors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;", "Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;", "<init>", "()V", "TAG", "", "VOCAL_ATTENUATION_SAMPLE_RATE", "", "mode", "vocalAttenuationStateProvider", "Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "getVocalAttenuationStateProvider", "()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;", "setVocalAttenuationStateProvider", "(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V", "configure", "Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremResampleAudioProcessor extends com.google.android.exoplayer2.audio.SonicAudioProcessor {
    private final java.lang.String TAG;
    private final int VOCAL_ATTENUATION_SAMPLE_RATE;
    private int mode;
    public com.apple.android.music.playback.player.VocalAttenuationStateProvider vocalAttenuationStateProvider;

    public PremResampleAudioProcessor() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "ResampleAudioProcessor"
            r1.TAG = r0
            r0 = 44100(0xac44, float:6.1797E-41)
            r1.VOCAL_ATTENUATION_SAMPLE_RATE = r0
            return
    }

    @Override // com.google.android.exoplayer2.audio.SonicAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat configure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r4) throws com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException {
            r3 = this;
            java.lang.String r0 = "inputAudioFormat"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r0 = r3.getVocalAttenuationStateProvider()
            int r0 = r0.getState()
            r1 = 1
            if (r0 == 0) goto L16
            if (r0 == r1) goto L16
            r2 = 3
            if (r0 == r2) goto L16
            r1 = 0
        L16:
            r3.mode = r1
            if (r1 == 0) goto L20
            int r0 = r4.sampleRate
            int r1 = r3.VOCAL_ATTENUATION_SAMPLE_RATE
            if (r0 != r1) goto L21
        L20:
            r1 = -1
        L21:
            r3.setOutputSampleRateHz(r1)
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r3 = super.configure(r4)
            java.lang.String r4 = "configure(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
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

    public final void setVocalAttenuationStateProvider(com.apple.android.music.playback.player.VocalAttenuationStateProvider r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.vocalAttenuationStateProvider = r2
            return
    }
}
