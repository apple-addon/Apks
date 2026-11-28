package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J.\u0010\"\u001a\u00020#2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;", "Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;", "context", "Landroid/content/Context;", "mediaCodecSelector", "Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;", "eventHandler", "Landroid/os/Handler;", "eventListener", "Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;", "decryptorWrapper", "Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;", "drmManager", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "audioCapabilities", "Lcom/google/android/exoplayer2/audio/AudioCapabilities;", "enableDelayOnAudioTrackReconfiguration", "", "audioProcessors", "", "Lcom/google/android/exoplayer2/audio/AudioProcessor;", "<init>", "(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V", "getEnableDelayOnAudioTrackReconfiguration", "()Z", "onInputFormatChanged", "", "formatHolder", "Lcom/google/android/exoplayer2/FormatHolder;", "invalidatePeriodId", "stream", "Lcom/google/android/exoplayer2/source/SampleStream;", "periodId", "", "supportsFormat", "", "drmSessionManager", "Lcom/google/android/exoplayer2/drm/DrmSessionManager;", "Lcom/google/android/exoplayer2/drm/FrameworkMediaCrypto;", "format", "Lcom/google/android/exoplayer2/Format;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SVMediaCodecAudioRenderer extends com.google.android.exoplayer2.audio.MediaCodecAudioRenderer {
    public static final com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final boolean enableDelayOnAudioTrackReconfiguration;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer$Companion;", "", "<init>", "()V", "TAG", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer$Companion r0 = new com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer.Companion = r0
            java.lang.String r0 = "SVMediaCodecAudioRenderer"
            com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer.TAG = r0
            return
    }

    public SVMediaCodecAudioRenderer(android.content.Context r13, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r14, android.os.Handler r15, com.google.android.exoplayer2.audio.AudioRendererEventListener r16, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r17, com.google.android.exoplayer2.drm.appledrm.DrmManager r18, com.google.android.exoplayer2.audio.AudioCapabilities r19, boolean r20, com.google.android.exoplayer2.audio.AudioProcessor... r21) {
            r12 = this;
            r0 = r21
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "mediaCodecSelector"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "eventHandler"
            kotlin.jvm.internal.l.g(r15, r1)
            java.lang.String r1 = "eventListener"
            r6 = r16
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "decryptorWrapper"
            r8 = r17
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "drmManager"
            r7 = r18
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "audioCapabilities"
            r9 = r19
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "audioProcessors"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            r11 = r0
            com.google.android.exoplayer2.audio.AudioProcessor[] r11 = (com.google.android.exoplayer2.audio.AudioProcessor[]) r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r10 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.enableDelayOnAudioTrackReconfiguration = r10
            return
    }

    public /* synthetic */ SVMediaCodecAudioRenderer(android.content.Context r12, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r13, android.os.Handler r14, com.google.android.exoplayer2.audio.AudioRendererEventListener r15, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r16, com.google.android.exoplayer2.drm.appledrm.DrmManager r17, com.google.android.exoplayer2.audio.AudioCapabilities r18, boolean r19, com.google.android.exoplayer2.audio.AudioProcessor[] r20, int r21, kotlin.jvm.internal.C5263g r22) {
            r11 = this;
            r0 = r21
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L16
            r0 = 0
            r9 = r0
        L8:
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r10 = r20
            goto L19
        L16:
            r9 = r19
            goto L8
        L19:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public final boolean getEnableDelayOnAudioTrackReconfiguration() {
            r0 = this;
            boolean r0 = r0.enableDelayOnAudioTrackReconfiguration
            return r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void invalidatePeriodId(com.google.android.exoplayer2.source.SampleStream r1, long r2) {
            r0 = this;
            java.lang.String r0 = "stream"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof com.apple.android.music.playback.player.mediasource.ProtectedSampleStream
            if (r0 == 0) goto L12
            com.apple.android.music.playback.player.mediasource.ProtectedSampleStream r1 = (com.apple.android.music.playback.player.mediasource.ProtectedSampleStream) r1
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r1.getAssetInfo()
            r0.setPeriodId(r2)
        L12:
            return
    }

    @Override // com.google.android.exoplayer2.audio.MediaCodecAudioRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onInputFormatChanged(com.google.android.exoplayer2.FormatHolder r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            java.lang.String r0 = "formatHolder"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onInputFormatChanged(r3)
            com.google.android.exoplayer2.source.SampleStream r3 = r2.getStream()
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.ProtectedSampleStream
            r1 = 0
            if (r0 == 0) goto L14
            com.apple.android.music.playback.player.mediasource.ProtectedSampleStream r3 = (com.apple.android.music.playback.player.mediasource.ProtectedSampleStream) r3
            goto L15
        L14:
            r3 = r1
        L15:
            if (r3 == 0) goto L1b
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r3.getAssetInfo()
        L1b:
            if (r1 == 0) goto L22
            long r0 = r1.getPeriodId()
            goto L24
        L22:
            r0 = 0
        L24:
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r3 = r2.eventDispatcher
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            com.google.android.exoplayer2.Format r2 = r2.getInputFormat()
            r3.inputFormatChanged(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.audio.MediaCodecAudioRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4, com.google.android.exoplayer2.Format r5) {
            r2 = this;
            boolean r0 = r2.enableDelayOnAudioTrackReconfiguration
            if (r0 != 0) goto L14
            if (r5 == 0) goto L14
            boolean r0 = r5.iTunesEncryptionScheme
            r1 = 1
            if (r0 != r1) goto L14
            com.google.android.exoplayer2.Format.toLogString(r5)
            r2 = 0
            int r2 = com.google.android.exoplayer2.RendererCapabilities.create(r2)
            return r2
        L14:
            int r2 = super.supportsFormat(r3, r4, r5)
            return r2
    }
}
