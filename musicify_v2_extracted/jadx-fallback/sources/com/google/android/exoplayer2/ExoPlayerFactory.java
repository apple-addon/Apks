package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class ExoPlayerFactory {
    private ExoPlayerFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.ExoPlayer newInstance(android.content.Context r1, com.google.android.exoplayer2.Renderer[] r2, com.google.android.exoplayer2.trackselection.TrackSelector r3) {
            com.google.android.exoplayer2.DefaultLoadControl r0 = new com.google.android.exoplayer2.DefaultLoadControl
            r0.<init>()
            com.google.android.exoplayer2.ExoPlayer r1 = newInstance(r1, r2, r3, r0)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.ExoPlayer newInstance(android.content.Context r1, com.google.android.exoplayer2.Renderer[] r2, com.google.android.exoplayer2.trackselection.TrackSelector r3, com.google.android.exoplayer2.LoadControl r4) {
            android.os.Looper r0 = com.google.android.exoplayer2.util.Util.getLooper()
            com.google.android.exoplayer2.ExoPlayer r1 = newInstance(r1, r2, r3, r4, r0)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.ExoPlayer newInstance(android.content.Context r6, com.google.android.exoplayer2.Renderer[] r7, com.google.android.exoplayer2.trackselection.TrackSelector r8, com.google.android.exoplayer2.LoadControl r9, android.os.Looper r10) {
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r4 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.getSingletonInstance(r6)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            com.google.android.exoplayer2.ExoPlayer r6 = newInstance(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.ExoPlayer newInstance(android.content.Context r8, com.google.android.exoplayer2.Renderer[] r9, com.google.android.exoplayer2.trackselection.TrackSelector r10, com.google.android.exoplayer2.LoadControl r11, com.google.android.exoplayer2.upstream.BandwidthMeter r12, android.os.Looper r13) {
            com.google.android.exoplayer2.ExoPlayerImpl r0 = new com.google.android.exoplayer2.ExoPlayerImpl
            com.google.android.exoplayer2.DefaultAudioFadeControl r4 = new com.google.android.exoplayer2.DefaultAudioFadeControl
            r4.<init>()
            com.google.android.exoplayer2.util.Clock r6 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r12
            r7 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1) {
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector r0 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector
            r0.<init>(r1)
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r0)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.RenderersFactory r2, com.google.android.exoplayer2.trackselection.TrackSelector r3) {
            com.google.android.exoplayer2.DefaultLoadControl r0 = new com.google.android.exoplayer2.DefaultLoadControl
            r0.<init>()
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r2, r3, r0)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r6, com.google.android.exoplayer2.RenderersFactory r7, com.google.android.exoplayer2.trackselection.TrackSelector r8, com.google.android.exoplayer2.LoadControl r9) {
            r4 = 0
            android.os.Looper r5 = com.google.android.exoplayer2.util.Util.getLooper()
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            com.google.android.exoplayer2.SimpleExoPlayer r6 = newSimpleInstance(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r6, com.google.android.exoplayer2.RenderersFactory r7, com.google.android.exoplayer2.trackselection.TrackSelector r8, com.google.android.exoplayer2.LoadControl r9, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r10) {
            android.os.Looper r5 = com.google.android.exoplayer2.util.Util.getLooper()
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            com.google.android.exoplayer2.SimpleExoPlayer r6 = newSimpleInstance(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r7, com.google.android.exoplayer2.RenderersFactory r8, com.google.android.exoplayer2.trackselection.TrackSelector r9, com.google.android.exoplayer2.LoadControl r10, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r11, android.os.Looper r12) {
            com.google.android.exoplayer2.analytics.AnalyticsCollector r5 = new com.google.android.exoplayer2.analytics.AnalyticsCollector
            com.google.android.exoplayer2.util.Clock r0 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r5.<init>(r0)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r12
            com.google.android.exoplayer2.SimpleExoPlayer r7 = newSimpleInstance(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r7, com.google.android.exoplayer2.RenderersFactory r8, com.google.android.exoplayer2.trackselection.TrackSelector r9, com.google.android.exoplayer2.LoadControl r10, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r11, com.google.android.exoplayer2.analytics.AnalyticsCollector r12) {
            android.os.Looper r6 = com.google.android.exoplayer2.util.Util.getLooper()
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            com.google.android.exoplayer2.SimpleExoPlayer r7 = newSimpleInstance(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r8, com.google.android.exoplayer2.RenderersFactory r9, com.google.android.exoplayer2.trackselection.TrackSelector r10, com.google.android.exoplayer2.LoadControl r11, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r12, com.google.android.exoplayer2.analytics.AnalyticsCollector r13, android.os.Looper r14) {
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r5 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.getSingletonInstance(r8)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r6 = r13
            r7 = r14
            com.google.android.exoplayer2.SimpleExoPlayer r8 = newSimpleInstance(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r8, com.google.android.exoplayer2.RenderersFactory r9, com.google.android.exoplayer2.trackselection.TrackSelector r10, com.google.android.exoplayer2.LoadControl r11, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r12, com.google.android.exoplayer2.upstream.BandwidthMeter r13) {
            com.google.android.exoplayer2.analytics.AnalyticsCollector r6 = new com.google.android.exoplayer2.analytics.AnalyticsCollector
            com.google.android.exoplayer2.util.Clock r0 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r6.<init>(r0)
            android.os.Looper r7 = com.google.android.exoplayer2.util.Util.getLooper()
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            com.google.android.exoplayer2.SimpleExoPlayer r8 = newSimpleInstance(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r10, com.google.android.exoplayer2.RenderersFactory r11, com.google.android.exoplayer2.trackselection.TrackSelector r12, com.google.android.exoplayer2.LoadControl r13, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r14, com.google.android.exoplayer2.upstream.BandwidthMeter r15, com.google.android.exoplayer2.analytics.AnalyticsCollector r16, android.os.Looper r17) {
            com.google.android.exoplayer2.SimpleExoPlayer r0 = new com.google.android.exoplayer2.SimpleExoPlayer
            com.google.android.exoplayer2.util.Clock r8 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r9 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.RenderersFactory r2, com.google.android.exoplayer2.trackselection.TrackSelector r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4) {
            com.google.android.exoplayer2.DefaultLoadControl r0 = new com.google.android.exoplayer2.DefaultLoadControl
            r0.<init>()
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r2, r3, r0, r4)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.trackselection.TrackSelector r2) {
            com.google.android.exoplayer2.DefaultRenderersFactory r0 = new com.google.android.exoplayer2.DefaultRenderersFactory
            r0.<init>(r1)
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r0, r2)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.trackselection.TrackSelector r2, com.google.android.exoplayer2.LoadControl r3) {
            com.google.android.exoplayer2.DefaultRenderersFactory r0 = new com.google.android.exoplayer2.DefaultRenderersFactory
            r0.<init>(r1)
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r0, r2, r3)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.trackselection.TrackSelector r2, com.google.android.exoplayer2.LoadControl r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4) {
            com.google.android.exoplayer2.DefaultRenderersFactory r0 = new com.google.android.exoplayer2.DefaultRenderersFactory
            r0.<init>(r1)
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r0, r2, r3, r4)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.trackselection.TrackSelector r2, com.google.android.exoplayer2.LoadControl r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4, int r5) {
            com.google.android.exoplayer2.DefaultRenderersFactory r0 = new com.google.android.exoplayer2.DefaultRenderersFactory
            r0.<init>(r1)
            com.google.android.exoplayer2.DefaultRenderersFactory r5 = r0.setExtensionRendererMode(r5)
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r5, r2, r3, r4)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.SimpleExoPlayer newSimpleInstance(android.content.Context r1, com.google.android.exoplayer2.trackselection.TrackSelector r2, com.google.android.exoplayer2.LoadControl r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4, int r5, long r6) {
            com.google.android.exoplayer2.DefaultRenderersFactory r0 = new com.google.android.exoplayer2.DefaultRenderersFactory
            r0.<init>(r1)
            com.google.android.exoplayer2.DefaultRenderersFactory r5 = r0.setExtensionRendererMode(r5)
            com.google.android.exoplayer2.DefaultRenderersFactory r5 = r5.setAllowedVideoJoiningTimeMs(r6)
            com.google.android.exoplayer2.SimpleExoPlayer r1 = newSimpleInstance(r1, r5, r2, r3, r4)
            return r1
    }
}
