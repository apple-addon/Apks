package com.apple.android.music.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/util/AudioDeviceCapabilities;", "", "<init>", "()V", "Lcom/google/android/exoplayer2/audio/AudioCapabilities;", "audioCapabilities", "", "isDolbyAtmosAvailable", "(Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioDeviceCapabilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.util.AudioDeviceCapabilities f51055a = null;

    static {
            com.apple.android.music.util.AudioDeviceCapabilities r0 = new com.apple.android.music.util.AudioDeviceCapabilities
            r0.<init>()
            com.apple.android.music.util.AudioDeviceCapabilities.f51055a = r0
            return
    }

    public AudioDeviceCapabilities() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final boolean a(java.lang.Integer r4, com.apple.android.music.model.AudioCapability r5) {
            java.lang.String r0 = "audioCapability"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getValue()
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.DolbyAtmos
            int r1 = r1.getValue()
            r2 = 0
            r3 = 0
            if (r0 != r1) goto L1a
            boolean r0 = isDolbyAtmosAvailable(r2)
            if (r0 != 0) goto L1a
            goto L4d
        L1a:
            int r0 = r5.getValue()
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Surround
            int r1 = r1.getValue()
            if (r0 != r1) goto L38
            java.lang.String r0 = "audio/eac3"
            boolean r0 = b(r0, r2)
            java.lang.String r1 = "audio/ac3"
            boolean r1 = b(r1, r2)
            if (r1 == 0) goto L37
            if (r0 == 0) goto L37
            goto L38
        L37:
            return r3
        L38:
            if (r4 == 0) goto L4d
            int r0 = r4.intValue()
            if (r0 == 0) goto L4d
            int r4 = r4.intValue()
            int r5 = r5.getValue()
            r4 = r4 & r5
            if (r4 == 0) goto L4d
            r4 = 1
            return r4
        L4d:
            return r3
    }

    public static final boolean b(java.lang.String r6, com.google.android.exoplayer2.audio.AudioCapabilities r7) {
            int r0 = com.google.android.exoplayer2.util.MimeTypes.getEncoding(r6)
            com.apple.android.music.util.AudioDeviceCapabilities r1 = com.apple.android.music.util.AudioDeviceCapabilities.f51055a
            r1.getClass()
            android.media.MediaCodecList r1 = new android.media.MediaCodecList
            r2 = 1
            r1.<init>(r2)
            r3 = 48000(0xbb80, float:6.7262E-41)
            r4 = 2
            android.media.MediaFormat r6 = android.media.MediaFormat.createAudioFormat(r6, r3, r4)
            java.lang.String r5 = "createAudioFormat(...)"
            kotlin.jvm.internal.l.f(r6, r5)
            java.lang.String r6 = r1.findDecoderForFormat(r6)
            if (r6 != 0) goto L63
            if (r7 == 0) goto L2a
            boolean r6 = r7.supportsEncoding(r0)
            if (r6 == 0) goto L61
        L2a:
            android.media.AudioFormat$Builder r6 = new android.media.AudioFormat$Builder
            r6.<init>()
            android.media.AudioFormat$Builder r6 = r6.setEncoding(r0)
            r7 = 12
            android.media.AudioFormat$Builder r6 = r6.setChannelMask(r7)
            android.media.AudioFormat$Builder r6 = r6.setSampleRate(r3)
            android.media.AudioFormat r6 = r6.build()
            java.lang.String r7 = "build(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            android.media.AudioAttributes$Builder r0 = new android.media.AudioAttributes$Builder
            r0.<init>()
            android.media.AudioAttributes$Builder r0 = r0.setUsage(r2)
            android.media.AudioAttributes$Builder r0 = r0.setContentType(r4)
            android.media.AudioAttributes r0 = r0.build()
            kotlin.jvm.internal.l.f(r0, r7)
            boolean r6 = android.media.AudioTrack.isDirectPlaybackSupported(r6, r0)
            if (r6 == 0) goto L61
            goto L63
        L61:
            r6 = 0
            return r6
        L63:
            return r2
    }

    @androidx.annotation.Keep
    public static final boolean isDolbyAtmosAvailable() {
            r0 = 0
            boolean r0 = isDolbyAtmosAvailable(r0)
            return r0
    }

    @androidx.annotation.Keep
    public static final boolean isDolbyAtmosAvailable(com.google.android.exoplayer2.audio.AudioCapabilities r1) {
            java.lang.String r0 = "audio/eac3-joc"
            boolean r1 = b(r0, r1)
            return r1
    }
}
