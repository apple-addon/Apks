package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface ExoPlayer extends com.google.android.exoplayer2.Player {

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private com.google.android.exoplayer2.analytics.AnalyticsCollector analyticsCollector;
        private com.google.android.exoplayer2.AudioFadeControl audioFadeControl;
        private com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
        private boolean buildCalled;
        private com.google.android.exoplayer2.util.Clock clock;
        private com.google.android.exoplayer2.LoadControl loadControl;
        private android.os.Looper looper;
        private final com.google.android.exoplayer2.Renderer[] renderers;
        private com.google.android.exoplayer2.trackselection.TrackSelector trackSelector;
        private boolean useLazyPreparation;

        public Builder(android.content.Context r11, com.google.android.exoplayer2.Renderer... r12) {
                r10 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector r2 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector
                r2.<init>(r11)
                com.google.android.exoplayer2.DefaultLoadControl r3 = new com.google.android.exoplayer2.DefaultLoadControl
                r3.<init>()
                com.google.android.exoplayer2.DefaultAudioFadeControl r4 = new com.google.android.exoplayer2.DefaultAudioFadeControl
                r4.<init>()
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r5 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.getSingletonInstance(r11)
                android.os.Looper r6 = com.google.android.exoplayer2.util.Util.getLooper()
                com.google.android.exoplayer2.analytics.AnalyticsCollector r7 = new com.google.android.exoplayer2.analytics.AnalyticsCollector
                com.google.android.exoplayer2.util.Clock r9 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r7.<init>(r9)
                r8 = 1
                r0 = r10
                r1 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }

        public Builder(com.google.android.exoplayer2.Renderer[] r2, com.google.android.exoplayer2.trackselection.TrackSelector r3, com.google.android.exoplayer2.LoadControl r4, com.google.android.exoplayer2.AudioFadeControl r5, com.google.android.exoplayer2.upstream.BandwidthMeter r6, android.os.Looper r7, com.google.android.exoplayer2.analytics.AnalyticsCollector r8, boolean r9, com.google.android.exoplayer2.util.Clock r10) {
                r1 = this;
                r1.<init>()
                int r0 = r2.length
                if (r0 <= 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                r1.renderers = r2
                r1.trackSelector = r3
                r1.loadControl = r4
                r1.audioFadeControl = r5
                r1.bandwidthMeter = r6
                r1.looper = r7
                r1.analyticsCollector = r8
                r1.useLazyPreparation = r9
                r1.clock = r10
                return
        }

        public com.google.android.exoplayer2.ExoPlayer build() {
                r10 = this;
                boolean r0 = r10.buildCalled
                r1 = 1
                r0 = r0 ^ r1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r10.buildCalled = r1
                com.google.android.exoplayer2.ExoPlayerImpl r2 = new com.google.android.exoplayer2.ExoPlayerImpl
                com.google.android.exoplayer2.Renderer[] r3 = r10.renderers
                com.google.android.exoplayer2.trackselection.TrackSelector r4 = r10.trackSelector
                com.google.android.exoplayer2.LoadControl r5 = r10.loadControl
                com.google.android.exoplayer2.AudioFadeControl r6 = r10.audioFadeControl
                com.google.android.exoplayer2.upstream.BandwidthMeter r7 = r10.bandwidthMeter
                com.google.android.exoplayer2.util.Clock r8 = r10.clock
                android.os.Looper r9 = r10.looper
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                return r2
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setAnalyticsCollector(com.google.android.exoplayer2.analytics.AnalyticsCollector r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.analyticsCollector = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setBandwidthMeter(com.google.android.exoplayer2.upstream.BandwidthMeter r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.bandwidthMeter = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setClock(com.google.android.exoplayer2.util.Clock r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.clock = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setFadeControl(com.google.android.exoplayer2.AudioFadeControl r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.audioFadeControl = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setLoadControl(com.google.android.exoplayer2.LoadControl r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.loadControl = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setLooper(android.os.Looper r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.looper = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setTrackSelector(com.google.android.exoplayer2.trackselection.TrackSelector r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.trackSelector = r2
                return r1
        }

        public com.google.android.exoplayer2.ExoPlayer.Builder setUseLazyPreparation(boolean r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.useLazyPreparation = r2
                return r1
        }
    }

    com.google.android.exoplayer2.PlayerMessage createMessage(com.google.android.exoplayer2.PlayerMessage.Target r1);

    long getCurrentPositionExact();

    android.os.Looper getPlaybackLooper();

    com.google.android.exoplayer2.SeekParameters getSeekParameters();

    void prepare(com.google.android.exoplayer2.source.MediaSource r1);

    void prepare(com.google.android.exoplayer2.source.MediaSource r1, boolean r2, boolean r3);

    void retry();

    void setForegroundMode(boolean r1);

    void setSeekParameters(com.google.android.exoplayer2.SeekParameters r1);
}
