package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SimpleExoPlayer extends com.google.android.exoplayer2.BasePlayer implements com.google.android.exoplayer2.ExoPlayer, com.google.android.exoplayer2.Player.AudioComponent, com.google.android.exoplayer2.Player.VideoComponent, com.google.android.exoplayer2.Player.TextComponent, com.google.android.exoplayer2.Player.MetadataComponent {
    private static final java.lang.String TAG = "SimpleExoPlayer";
    final long DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
    private final com.google.android.exoplayer2.analytics.AnalyticsCollector analyticsCollector;
    private com.google.android.exoplayer2.audio.AudioAttributes audioAttributes;
    private final com.google.android.exoplayer2.AudioBecomingNoisyManager audioBecomingNoisyManager;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioRendererEventListener> audioDebugListeners;
    private com.google.android.exoplayer2.decoder.DecoderCounters audioDecoderCounters;
    private final com.google.android.exoplayer2.AudioFocusManager audioFocusManager;
    private com.google.android.exoplayer2.Format audioFormat;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioListener> audioListeners;
    private int audioSessionId;
    private float audioVolume;
    private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
    private com.google.android.exoplayer2.video.spherical.CameraMotionListener cameraMotionListener;
    private final com.google.android.exoplayer2.SimpleExoPlayer.ComponentListener componentListener;
    private java.util.List<com.google.android.exoplayer2.text.Cue> currentCues;
    private final android.os.Handler eventHandler;
    private boolean hasNotifiedFullWrongThreadWarning;
    private boolean isPriorityTaskManagerRegistered;
    private com.google.android.exoplayer2.source.MediaSource mediaSource;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.metadata.MetadataOutput> metadataOutputs;
    private boolean ownsSurface;
    private final com.google.android.exoplayer2.ExoPlayerImpl player;
    private boolean playerReleased;
    private com.google.android.exoplayer2.util.PriorityTaskManager priorityTaskManager;
    protected final com.google.android.exoplayer2.Renderer[] renderers;
    private android.view.Surface surface;
    private int surfaceHeight;
    private android.view.SurfaceHolder surfaceHolder;
    private int surfaceWidth;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.text.TextOutput> textOutputs;
    private android.view.TextureView textureView;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoRendererEventListener> videoDebugListeners;
    private com.google.android.exoplayer2.decoder.DecoderCounters videoDecoderCounters;
    private com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer videoDecoderOutputBufferRenderer;
    private com.google.android.exoplayer2.Format videoFormat;
    private com.google.android.exoplayer2.video.VideoFrameMetadataListener videoFrameMetadataListener;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoListener> videoListeners;
    private int videoScalingMode;
    private final com.google.android.exoplayer2.WakeLockManager wakeLockManager;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.SimpleExoPlayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private com.google.android.exoplayer2.analytics.AnalyticsCollector analyticsCollector;
        private com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
        private boolean buildCalled;
        private com.google.android.exoplayer2.util.Clock clock;
        private final android.content.Context context;
        private com.google.android.exoplayer2.LoadControl loadControl;
        private android.os.Looper looper;
        private final com.google.android.exoplayer2.RenderersFactory renderersFactory;
        private com.google.android.exoplayer2.trackselection.TrackSelector trackSelector;
        private boolean useLazyPreparation;

        public Builder(android.content.Context r2) {
                r1 = this;
                com.google.android.exoplayer2.DefaultRenderersFactory r0 = new com.google.android.exoplayer2.DefaultRenderersFactory
                r0.<init>(r2)
                r1.<init>(r2, r0)
                return
        }

        public Builder(android.content.Context r11, com.google.android.exoplayer2.RenderersFactory r12) {
                r10 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector r3 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector
                r3.<init>(r11)
                com.google.android.exoplayer2.DefaultLoadControl r4 = new com.google.android.exoplayer2.DefaultLoadControl
                r4.<init>()
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r5 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.getSingletonInstance(r11)
                android.os.Looper r6 = com.google.android.exoplayer2.util.Util.getLooper()
                com.google.android.exoplayer2.analytics.AnalyticsCollector r7 = new com.google.android.exoplayer2.analytics.AnalyticsCollector
                com.google.android.exoplayer2.util.Clock r9 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r7.<init>(r9)
                r8 = 1
                r0 = r10
                r1 = r11
                r2 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }

        public Builder(android.content.Context r1, com.google.android.exoplayer2.RenderersFactory r2, com.google.android.exoplayer2.trackselection.TrackSelector r3, com.google.android.exoplayer2.LoadControl r4, com.google.android.exoplayer2.upstream.BandwidthMeter r5, android.os.Looper r6, com.google.android.exoplayer2.analytics.AnalyticsCollector r7, boolean r8, com.google.android.exoplayer2.util.Clock r9) {
                r0 = this;
                r0.<init>()
                r0.context = r1
                r0.renderersFactory = r2
                r0.trackSelector = r3
                r0.loadControl = r4
                r0.bandwidthMeter = r5
                r0.looper = r6
                r0.analyticsCollector = r7
                r0.useLazyPreparation = r8
                r0.clock = r9
                return
        }

        public com.google.android.exoplayer2.SimpleExoPlayer build() {
                r11 = this;
                boolean r0 = r11.buildCalled
                r1 = 1
                r0 = r0 ^ r1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r11.buildCalled = r1
                com.google.android.exoplayer2.SimpleExoPlayer r2 = new com.google.android.exoplayer2.SimpleExoPlayer
                android.content.Context r3 = r11.context
                com.google.android.exoplayer2.RenderersFactory r4 = r11.renderersFactory
                com.google.android.exoplayer2.trackselection.TrackSelector r5 = r11.trackSelector
                com.google.android.exoplayer2.LoadControl r6 = r11.loadControl
                com.google.android.exoplayer2.upstream.BandwidthMeter r7 = r11.bandwidthMeter
                com.google.android.exoplayer2.analytics.AnalyticsCollector r8 = r11.analyticsCollector
                com.google.android.exoplayer2.util.Clock r9 = r11.clock
                android.os.Looper r10 = r11.looper
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                return r2
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setAnalyticsCollector(com.google.android.exoplayer2.analytics.AnalyticsCollector r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.analyticsCollector = r2
                return r1
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setBandwidthMeter(com.google.android.exoplayer2.upstream.BandwidthMeter r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.bandwidthMeter = r2
                return r1
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setClock(com.google.android.exoplayer2.util.Clock r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.clock = r2
                return r1
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setLoadControl(com.google.android.exoplayer2.LoadControl r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.loadControl = r2
                return r1
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setLooper(android.os.Looper r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.looper = r2
                return r1
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setTrackSelector(com.google.android.exoplayer2.trackselection.TrackSelector r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.trackSelector = r2
                return r1
        }

        public com.google.android.exoplayer2.SimpleExoPlayer.Builder setUseLazyPreparation(boolean r2) {
                r1 = this;
                boolean r0 = r1.buildCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.useLazyPreparation = r2
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class ComponentListener implements com.google.android.exoplayer2.video.VideoRendererEventListener, com.google.android.exoplayer2.audio.AudioRendererEventListener, com.google.android.exoplayer2.text.TextOutput, com.google.android.exoplayer2.metadata.MetadataOutput, android.view.SurfaceHolder.Callback, android.view.TextureView.SurfaceTextureListener, com.google.android.exoplayer2.AudioFocusManager.PlayerControl, com.google.android.exoplayer2.AudioBecomingNoisyManager.EventListener, com.google.android.exoplayer2.Player.EventListener {
        final /* synthetic */ com.google.android.exoplayer2.SimpleExoPlayer this$0;

        private ComponentListener(com.google.android.exoplayer2.SimpleExoPlayer r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ ComponentListener(com.google.android.exoplayer2.SimpleExoPlayer r1, com.google.android.exoplayer2.SimpleExoPlayer.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.PlayerControl
        public void executePlayerCommand(int r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                boolean r0 = r1.getPlayWhenReady()
                com.google.android.exoplayer2.SimpleExoPlayer.access$1700(r1, r0, r2)
                return
        }

        @Override // com.google.android.exoplayer2.AudioBecomingNoisyManager.EventListener
        public void onAudioBecomingNoisy() {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                r0 = 0
                r1.setPlayWhenReady(r0)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioDecoderInitialized(java.lang.String r8, long r9, long r11) {
                r7 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r7 = r7.this$0
                java.util.concurrent.CopyOnWriteArraySet r7 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r7)
                java.util.Iterator r7 = r7.iterator()
            La:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L1e
                java.lang.Object r0 = r7.next()
                r1 = r0
                com.google.android.exoplayer2.audio.AudioRendererEventListener r1 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r1
                r2 = r8
                r3 = r9
                r5 = r11
                r1.onAudioDecoderInitialized(r2, r3, r5)
                goto La
            L1e:
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r3) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r2.this$0
                java.util.concurrent.CopyOnWriteArraySet r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r0)
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1a
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.audio.AudioRendererEventListener r1 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r1
                r1.onAudioDisabled(r3)
                goto La
            L1a:
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                r0 = 0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1002(r3, r0)
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$602(r3, r0)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                r3 = 0
                com.google.android.exoplayer2.SimpleExoPlayer.access$802(r2, r3)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r1.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$602(r0, r2)
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r1)
                java.util.Iterator r1 = r1.iterator()
            Lf:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioEnabled(r2)
                goto Lf
            L1f:
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioInputFormatChanged(java.lang.Object r2, com.google.android.exoplayer2.Format r3) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r1.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1002(r0, r3)
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r1)
                java.util.Iterator r1 = r1.iterator()
            Lf:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioInputFormatChanged(r2, r3)
                goto Lf
            L1f:
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioSessionId(int r4) {
                r3 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r3.this$0
                int r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$800(r0)
                if (r0 != r4) goto L9
                goto L4e
            L9:
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r3.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$802(r0, r4)
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r3.this$0
                java.util.concurrent.CopyOnWriteArraySet r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$900(r0)
                java.util.Iterator r0 = r0.iterator()
            L18:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L34
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.audio.AudioListener r1 = (com.google.android.exoplayer2.audio.AudioListener) r1
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r3.this$0
                java.util.concurrent.CopyOnWriteArraySet r2 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r2)
                boolean r2 = r2.contains(r1)
                if (r2 != 0) goto L18
                r1.onAudioSessionId(r4)
                goto L18
            L34:
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r3.this$0
                java.util.concurrent.CopyOnWriteArraySet r3 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r3)
                java.util.Iterator r3 = r3.iterator()
            L3e:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L4e
                java.lang.Object r0 = r3.next()
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioSessionId(r4)
                goto L3e
            L4e:
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioSinkUnderrun(int r8, long r9, long r11) {
                r7 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r7 = r7.this$0
                java.util.concurrent.CopyOnWriteArraySet r7 = com.google.android.exoplayer2.SimpleExoPlayer.access$700(r7)
                java.util.Iterator r7 = r7.iterator()
            La:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L1e
                java.lang.Object r0 = r7.next()
                r1 = r0
                com.google.android.exoplayer2.audio.AudioRendererEventListener r1 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r1
                r2 = r8
                r3 = r9
                r5 = r11
                r1.onAudioSinkUnderrun(r2, r3, r5)
                goto La
            L1e:
                return
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(java.util.List<com.google.android.exoplayer2.text.Cue> r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r1.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1102(r0, r2)
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$1200(r1)
                java.util.Iterator r1 = r1.iterator()
            Lf:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.text.TextOutput r0 = (com.google.android.exoplayer2.text.TextOutput) r0
                r0.onCues(r2)
                goto Lf
            L1f:
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onDroppedFrames(int r2, long r3) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r1)
                java.util.Iterator r1 = r1.iterator()
            La:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1a
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onDroppedFrames(r2, r3)
                goto La
            L1a:
                return
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onLoadingChanged(boolean r3) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r2.this$0
                com.google.android.exoplayer2.util.PriorityTaskManager r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$1800(r0)
                if (r0 == 0) goto L3b
                r0 = 0
                if (r3 == 0) goto L23
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r2.this$0
                boolean r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$1900(r1)
                if (r1 != 0) goto L23
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                com.google.android.exoplayer2.util.PriorityTaskManager r3 = com.google.android.exoplayer2.SimpleExoPlayer.access$1800(r3)
                r3.add(r0)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                r3 = 1
                com.google.android.exoplayer2.SimpleExoPlayer.access$1902(r2, r3)
                return
            L23:
                if (r3 != 0) goto L3b
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                boolean r3 = com.google.android.exoplayer2.SimpleExoPlayer.access$1900(r3)
                if (r3 == 0) goto L3b
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                com.google.android.exoplayer2.util.PriorityTaskManager r3 = com.google.android.exoplayer2.SimpleExoPlayer.access$1800(r3)
                r3.remove(r0)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1902(r2, r0)
            L3b:
                return
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        public void onMetadata(com.google.android.exoplayer2.metadata.Metadata r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$1300(r1)
                java.util.Iterator r1 = r1.iterator()
            La:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1a
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.metadata.MetadataOutput r0 = (com.google.android.exoplayer2.metadata.MetadataOutput) r0
                r0.onMetadata(r2)
                goto La
            L1a:
                return
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlayerStateChanged(boolean r2, int r3) {
                r1 = this;
                r0 = 1
                if (r3 == r0) goto L17
                r0 = 2
                if (r3 == r0) goto Ld
                r0 = 3
                if (r3 == r0) goto Ld
                r2 = 4
                if (r3 == r2) goto L17
                return
            Ld:
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                com.google.android.exoplayer2.WakeLockManager r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$2000(r1)
                r1.setStayAwake(r2)
                return
            L17:
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                com.google.android.exoplayer2.WakeLockManager r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$2000(r1)
                r2 = 0
                r1.setStayAwake(r2)
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onRenderedFirstFrame(android.view.Surface r3) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r2.this$0
                android.view.Surface r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$500(r0)
                if (r0 != r3) goto L22
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r2.this$0
                java.util.concurrent.CopyOnWriteArraySet r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$400(r0)
                java.util.Iterator r0 = r0.iterator()
            L12:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L22
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.video.VideoListener r1 = (com.google.android.exoplayer2.video.VideoListener) r1
                r1.onRenderedFirstFrame()
                goto L12
            L22:
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                java.util.concurrent.CopyOnWriteArraySet r2 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r2)
                java.util.Iterator r2 = r2.iterator()
            L2c:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L3c
                java.lang.Object r0 = r2.next()
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onRenderedFirstFrame(r3)
                goto L2c
            L3c:
                return
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r3, int r4, int r5) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r2.this$0
                android.view.Surface r1 = new android.view.Surface
                r1.<init>(r3)
                r3 = 1
                com.google.android.exoplayer2.SimpleExoPlayer.access$1400(r0, r1, r3)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1500(r2, r4, r5)
                return
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r3) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                r0 = 0
                r1 = 1
                com.google.android.exoplayer2.SimpleExoPlayer.access$1400(r3, r0, r1)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                r3 = 0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1500(r2, r3, r3)
                return r1
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r1, int r2, int r3) {
                r0 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r0.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1500(r0, r2, r3)
                return
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoDecoderInitialized(java.lang.String r8, long r9, long r11) {
                r7 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r7 = r7.this$0
                java.util.concurrent.CopyOnWriteArraySet r7 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r7)
                java.util.Iterator r7 = r7.iterator()
            La:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L1e
                java.lang.Object r0 = r7.next()
                r1 = r0
                com.google.android.exoplayer2.video.VideoRendererEventListener r1 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r1
                r2 = r8
                r3 = r9
                r5 = r11
                r1.onVideoDecoderInitialized(r2, r3, r5)
                goto La
            L1e:
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r3) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r2.this$0
                java.util.concurrent.CopyOnWriteArraySet r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r0)
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1a
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.video.VideoRendererEventListener r1 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r1
                r1.onVideoDisabled(r3)
                goto La
            L1a:
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                r0 = 0
                com.google.android.exoplayer2.SimpleExoPlayer.access$302(r3, r0)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$102(r2, r0)
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r1.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$102(r0, r2)
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r1)
                java.util.Iterator r1 = r1.iterator()
            Lf:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoEnabled(r2)
                goto Lf
            L1f:
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoInputFormatChanged(com.google.android.exoplayer2.Format r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r1.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$302(r0, r2)
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                java.util.concurrent.CopyOnWriteArraySet r1 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r1)
                java.util.Iterator r1 = r1.iterator()
            Lf:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r1.next()
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoInputFormatChanged(r2)
                goto Lf
            L1f:
                return
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoSizeChanged(int r4, int r5, int r6, float r7) {
                r3 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r3.this$0
                java.util.concurrent.CopyOnWriteArraySet r0 = com.google.android.exoplayer2.SimpleExoPlayer.access$400(r0)
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L26
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.video.VideoListener r1 = (com.google.android.exoplayer2.video.VideoListener) r1
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r3.this$0
                java.util.concurrent.CopyOnWriteArraySet r2 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r2)
                boolean r2 = r2.contains(r1)
                if (r2 != 0) goto La
                r1.onVideoSizeChanged(r4, r5, r6, r7)
                goto La
            L26:
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r3.this$0
                java.util.concurrent.CopyOnWriteArraySet r3 = com.google.android.exoplayer2.SimpleExoPlayer.access$200(r3)
                java.util.Iterator r3 = r3.iterator()
            L30:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L40
                java.lang.Object r0 = r3.next()
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoSizeChanged(r4, r5, r6, r7)
                goto L30
            L40:
                return
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.PlayerControl
        public void setVolumeMultiplier(float r1) {
                r0 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r0.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1600(r0)
                return
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(android.view.SurfaceHolder r1, int r2, int r3, int r4) {
                r0 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r0 = r0.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1500(r0, r3, r4)
                return
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(android.view.SurfaceHolder r2) {
                r1 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r1 = r1.this$0
                android.view.Surface r2 = r2.getSurface()
                r0 = 0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1400(r1, r2, r0)
                return
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(android.view.SurfaceHolder r3) {
                r2 = this;
                com.google.android.exoplayer2.SimpleExoPlayer r3 = r2.this$0
                r0 = 0
                r1 = 0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1400(r3, r0, r1)
                com.google.android.exoplayer2.SimpleExoPlayer r2 = r2.this$0
                com.google.android.exoplayer2.SimpleExoPlayer.access$1500(r2, r1, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface VideoListener extends com.google.android.exoplayer2.video.VideoListener {
    }

    @java.lang.Deprecated
    public SimpleExoPlayer(android.content.Context r17, com.google.android.exoplayer2.RenderersFactory r18, com.google.android.exoplayer2.trackselection.TrackSelector r19, com.google.android.exoplayer2.LoadControl r20, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r21, com.google.android.exoplayer2.upstream.BandwidthMeter r22, com.google.android.exoplayer2.analytics.AnalyticsCollector r23, com.google.android.exoplayer2.util.Clock r24, android.os.Looper r25) {
            r16 = this;
            r0 = r16
            r9 = r22
            r10 = r23
            r0.<init>()
            r2 = 2000(0x7d0, double:9.88E-321)
            r0.DEFAULT_DETACH_SURFACE_TIMEOUT_MS = r2
            r0.bandwidthMeter = r9
            r0.analyticsCollector = r10
            com.google.android.exoplayer2.SimpleExoPlayer$ComponentListener r4 = new com.google.android.exoplayer2.SimpleExoPlayer$ComponentListener
            r2 = 0
            r4.<init>(r0, r2)
            r0.componentListener = r4
            java.util.concurrent.CopyOnWriteArraySet r11 = new java.util.concurrent.CopyOnWriteArraySet
            r11.<init>()
            r0.videoListeners = r11
            java.util.concurrent.CopyOnWriteArraySet r12 = new java.util.concurrent.CopyOnWriteArraySet
            r12.<init>()
            r0.audioListeners = r12
            java.util.concurrent.CopyOnWriteArraySet r2 = new java.util.concurrent.CopyOnWriteArraySet
            r2.<init>()
            r0.textOutputs = r2
            java.util.concurrent.CopyOnWriteArraySet r2 = new java.util.concurrent.CopyOnWriteArraySet
            r2.<init>()
            r0.metadataOutputs = r2
            java.util.concurrent.CopyOnWriteArraySet r13 = new java.util.concurrent.CopyOnWriteArraySet
            r13.<init>()
            r0.videoDebugListeners = r13
            java.util.concurrent.CopyOnWriteArraySet r14 = new java.util.concurrent.CopyOnWriteArraySet
            r14.<init>()
            r0.audioDebugListeners = r14
            android.os.Handler r3 = new android.os.Handler
            r15 = r25
            r3.<init>(r15)
            r0.eventHandler = r3
            r5 = r4
            r6 = r4
            r7 = r4
            r2 = r18
            r8 = r21
            com.google.android.exoplayer2.Renderer[] r2 = r2.createRenderers(r3, r4, r5, r6, r7, r8)
            r0.renderers = r2
            r5 = 1065353216(0x3f800000, float:1.0)
            r0.audioVolume = r5
            r5 = 0
            r0.audioSessionId = r5
            com.google.android.exoplayer2.audio.AudioAttributes r5 = com.google.android.exoplayer2.audio.AudioAttributes.DEFAULT
            r0.audioAttributes = r5
            r5 = 1
            r0.videoScalingMode = r5
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            r0.currentCues = r5
            r5 = r3
            r3 = r2
            com.google.android.exoplayer2.ExoPlayerImpl r2 = new com.google.android.exoplayer2.ExoPlayerImpl
            com.google.android.exoplayer2.DefaultAudioFadeControl r6 = new com.google.android.exoplayer2.DefaultAudioFadeControl
            r6.<init>()
            r8 = r24
            r1 = r4
            r7 = r9
            r9 = r15
            r4 = r19
            r15 = r5
            r5 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r0.player = r2
            r10.setPlayer(r2)
            r0.addListener(r10)
            r0.addListener(r1)
            r13.add(r10)
            r11.add(r10)
            r14.add(r10)
            r12.add(r10)
            r0.addMetadataOutput(r10)
            r7.addEventListener(r15, r10)
            r8 = r21
            boolean r2 = r8 instanceof com.google.android.exoplayer2.drm.DefaultDrmSessionManager
            if (r2 == 0) goto Laa
            r2 = r8
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager r2 = (com.google.android.exoplayer2.drm.DefaultDrmSessionManager) r2
            r2.addListener(r15, r10)
        Laa:
            com.google.android.exoplayer2.AudioBecomingNoisyManager r2 = new com.google.android.exoplayer2.AudioBecomingNoisyManager
            r3 = r17
            r2.<init>(r3, r15, r1)
            r0.audioBecomingNoisyManager = r2
            com.google.android.exoplayer2.AudioFocusManager r2 = new com.google.android.exoplayer2.AudioFocusManager
            r2.<init>(r3, r15, r1)
            r0.audioFocusManager = r2
            com.google.android.exoplayer2.WakeLockManager r1 = new com.google.android.exoplayer2.WakeLockManager
            r1.<init>(r3)
            r0.wakeLockManager = r1
            return
    }

    public SimpleExoPlayer(android.content.Context r11, com.google.android.exoplayer2.RenderersFactory r12, com.google.android.exoplayer2.trackselection.TrackSelector r13, com.google.android.exoplayer2.LoadControl r14, com.google.android.exoplayer2.upstream.BandwidthMeter r15, com.google.android.exoplayer2.analytics.AnalyticsCollector r16, com.google.android.exoplayer2.util.Clock r17, android.os.Looper r18) {
            r10 = this;
            com.google.android.exoplayer2.drm.DrmSessionManager r5 = com.google.android.exoplayer2.drm.DrmSessionManager.getDummyDrmSessionManager()
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.Format access$1002(com.google.android.exoplayer2.SimpleExoPlayer r0, com.google.android.exoplayer2.Format r1) {
            r0.audioFormat = r1
            return r1
    }

    public static /* synthetic */ com.google.android.exoplayer2.decoder.DecoderCounters access$102(com.google.android.exoplayer2.SimpleExoPlayer r0, com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0.videoDecoderCounters = r1
            return r1
    }

    public static /* synthetic */ java.util.List access$1102(com.google.android.exoplayer2.SimpleExoPlayer r0, java.util.List r1) {
            r0.currentCues = r1
            return r1
    }

    public static /* synthetic */ java.util.concurrent.CopyOnWriteArraySet access$1200(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.text.TextOutput> r0 = r0.textOutputs
            return r0
    }

    public static /* synthetic */ java.util.concurrent.CopyOnWriteArraySet access$1300(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.metadata.MetadataOutput> r0 = r0.metadataOutputs
            return r0
    }

    public static /* synthetic */ void access$1400(com.google.android.exoplayer2.SimpleExoPlayer r0, android.view.Surface r1, boolean r2) {
            r0.setVideoSurfaceInternal(r1, r2)
            return
    }

    public static /* synthetic */ void access$1500(com.google.android.exoplayer2.SimpleExoPlayer r0, int r1, int r2) {
            r0.maybeNotifySurfaceSizeChanged(r1, r2)
            return
    }

    public static /* synthetic */ void access$1600(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            r0.sendVolumeToRenderers()
            return
    }

    public static /* synthetic */ void access$1700(com.google.android.exoplayer2.SimpleExoPlayer r0, boolean r1, int r2) {
            r0.updatePlayWhenReady(r1, r2)
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.util.PriorityTaskManager access$1800(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r0.priorityTaskManager
            return r0
    }

    public static /* synthetic */ boolean access$1900(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            boolean r0 = r0.isPriorityTaskManagerRegistered
            return r0
    }

    public static /* synthetic */ boolean access$1902(com.google.android.exoplayer2.SimpleExoPlayer r0, boolean r1) {
            r0.isPriorityTaskManagerRegistered = r1
            return r1
    }

    public static /* synthetic */ java.util.concurrent.CopyOnWriteArraySet access$200(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoRendererEventListener> r0 = r0.videoDebugListeners
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.WakeLockManager access$2000(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            com.google.android.exoplayer2.WakeLockManager r0 = r0.wakeLockManager
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.Format access$302(com.google.android.exoplayer2.SimpleExoPlayer r0, com.google.android.exoplayer2.Format r1) {
            r0.videoFormat = r1
            return r1
    }

    public static /* synthetic */ java.util.concurrent.CopyOnWriteArraySet access$400(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoListener> r0 = r0.videoListeners
            return r0
    }

    public static /* synthetic */ android.view.Surface access$500(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            android.view.Surface r0 = r0.surface
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.decoder.DecoderCounters access$602(com.google.android.exoplayer2.SimpleExoPlayer r0, com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0.audioDecoderCounters = r1
            return r1
    }

    public static /* synthetic */ java.util.concurrent.CopyOnWriteArraySet access$700(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioRendererEventListener> r0 = r0.audioDebugListeners
            return r0
    }

    public static /* synthetic */ int access$800(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            int r0 = r0.audioSessionId
            return r0
    }

    public static /* synthetic */ int access$802(com.google.android.exoplayer2.SimpleExoPlayer r0, int r1) {
            r0.audioSessionId = r1
            return r1
    }

    public static /* synthetic */ java.util.concurrent.CopyOnWriteArraySet access$900(com.google.android.exoplayer2.SimpleExoPlayer r0) {
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioListener> r0 = r0.audioListeners
            return r0
    }

    private void maybeNotifySurfaceSizeChanged(int r2, int r3) {
            r1 = this;
            int r0 = r1.surfaceWidth
            if (r2 != r0) goto L8
            int r0 = r1.surfaceHeight
            if (r3 == r0) goto L22
        L8:
            r1.surfaceWidth = r2
            r1.surfaceHeight = r3
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoListener> r1 = r1.videoListeners
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.video.VideoListener r0 = (com.google.android.exoplayer2.video.VideoListener) r0
            r0.onSurfaceSizeChanged(r2, r3)
            goto L12
        L22:
            return
    }

    private void removeSurfaceCallbacks() {
            r3 = this;
            android.view.TextureView r0 = r3.textureView
            r1 = 0
            if (r0 == 0) goto L1c
            android.view.TextureView$SurfaceTextureListener r0 = r0.getSurfaceTextureListener()
            com.google.android.exoplayer2.SimpleExoPlayer$ComponentListener r2 = r3.componentListener
            if (r0 == r2) goto L15
            java.lang.String r0 = "SimpleExoPlayer"
            java.lang.String r2 = "SurfaceTextureListener already unset or replaced."
            com.google.android.exoplayer2.util.Log.w(r0, r2)
            goto L1a
        L15:
            android.view.TextureView r0 = r3.textureView
            r0.setSurfaceTextureListener(r1)
        L1a:
            r3.textureView = r1
        L1c:
            android.view.SurfaceHolder r0 = r3.surfaceHolder
            if (r0 == 0) goto L27
            com.google.android.exoplayer2.SimpleExoPlayer$ComponentListener r2 = r3.componentListener
            r0.removeCallback(r2)
            r3.surfaceHolder = r1
        L27:
            return
    }

    private void sendVolumeToRenderers() {
            r7 = this;
            float r0 = r7.audioVolume
            com.google.android.exoplayer2.AudioFocusManager r1 = r7.audioFocusManager
            float r1 = r1.getVolumeMultiplier()
            float r0 = r0 * r1
            com.google.android.exoplayer2.Renderer[] r1 = r7.renderers
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L31
            r4 = r1[r3]
            int r5 = r4.getTrackType()
            r6 = 1
            if (r5 != r6) goto L2e
            com.google.android.exoplayer2.ExoPlayerImpl r5 = r7.player
            com.google.android.exoplayer2.PlayerMessage r4 = r5.createMessage(r4)
            r5 = 2
            com.google.android.exoplayer2.PlayerMessage r4 = r4.setType(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r0)
            com.google.android.exoplayer2.PlayerMessage r4 = r4.setPayload(r5)
            r4.send()
        L2e:
            int r3 = r3 + 1
            goto Ld
        L31:
            return
    }

    private void setVideoDecoderOutputBufferRendererInternal(com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r7) {
            r6 = this;
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto L25
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 2
            if (r4 != r5) goto L22
            com.google.android.exoplayer2.ExoPlayerImpl r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 8
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r7)
            r3.send()
        L22:
            int r2 = r2 + 1
            goto L4
        L25:
            r6.videoDecoderOutputBufferRenderer = r7
            return
    }

    private void setVideoSurfaceInternal(android.view.Surface r9, boolean r10) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.Renderer[] r1 = r8.renderers
            int r2 = r1.length
            r3 = 0
            r4 = r3
        La:
            if (r4 >= r2) goto L2e
            r5 = r1[r4]
            int r6 = r5.getTrackType()
            r7 = 2
            if (r6 != r7) goto L2b
            com.google.android.exoplayer2.ExoPlayerImpl r6 = r8.player
            com.google.android.exoplayer2.PlayerMessage r5 = r6.createMessage(r5)
            r6 = 1
            com.google.android.exoplayer2.PlayerMessage r5 = r5.setType(r6)
            com.google.android.exoplayer2.PlayerMessage r5 = r5.setPayload(r9)
            com.google.android.exoplayer2.PlayerMessage r5 = r5.send()
            r0.add(r5)
        L2b:
            int r4 = r4 + 1
            goto La
        L2e:
            android.view.Surface r1 = r8.surface
            if (r1 == 0) goto L84
            if (r1 == r9) goto L84
            java.util.Iterator r0 = r0.iterator()     // Catch: java.util.concurrent.TimeoutException -> L4a java.lang.InterruptedException -> L74
        L38:
            boolean r1 = r0.hasNext()     // Catch: java.util.concurrent.TimeoutException -> L4a java.lang.InterruptedException -> L74
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r0.next()     // Catch: java.util.concurrent.TimeoutException -> L4a java.lang.InterruptedException -> L74
            com.google.android.exoplayer2.PlayerMessage r1 = (com.google.android.exoplayer2.PlayerMessage) r1     // Catch: java.util.concurrent.TimeoutException -> L4a java.lang.InterruptedException -> L74
            r4 = 2000(0x7d0, double:9.88E-321)
            r1.blockUntilDelivered(r4)     // Catch: java.util.concurrent.TimeoutException -> L4a java.lang.InterruptedException -> L74
            goto L38
        L4a:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "TimeoutException: "
            r1.<init>(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "SimpleExoPlayer"
            com.google.android.exoplayer2.util.Log.e(r1, r0)
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r8.player
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.String r2 = "Detaching surface timed out."
            r1.<init>(r2)
            r2 = 3
            com.google.android.exoplayer2.ExoPlaybackException r1 = com.google.android.exoplayer2.ExoPlaybackException.createForTimeout(r1, r2)
            r0.stop(r3, r1)
            goto L7b
        L74:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L7b:
            boolean r0 = r8.ownsSurface
            if (r0 == 0) goto L84
            android.view.Surface r0 = r8.surface
            r0.release()
        L84:
            r8.surface = r9
            r8.ownsSurface = r10
            return
    }

    private void updatePlayWhenReady(boolean r3, int r4) {
            r2 = this;
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L9
            r3 = -1
            if (r4 == r3) goto L9
            r3 = r1
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto Lf
            if (r4 == r1) goto Lf
            r0 = r1
        Lf:
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            r2.setPlayWhenReady(r3, r0)
            return
    }

    private void verifyApplicationThread() {
            r3 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = r3.getApplicationLooper()
            if (r0 == r1) goto L1f
            boolean r0 = r3.hasNotifiedFullWrongThreadWarning
            if (r0 == 0) goto L10
            r0 = 0
            goto L15
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
        L15:
            java.lang.String r1 = "SimpleExoPlayer"
            java.lang.String r2 = "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread"
            com.google.android.exoplayer2.util.Log.w(r1, r2, r0)
            r0 = 1
            r3.hasNotifiedFullWrongThreadWarning = r0
        L1f:
            return
    }

    public void addAnalyticsListener(com.google.android.exoplayer2.analytics.AnalyticsListener r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.analytics.AnalyticsCollector r0 = r0.analyticsCollector
            r0.addListener(r1)
            return
    }

    @java.lang.Deprecated
    public void addAudioDebugListener(com.google.android.exoplayer2.audio.AudioRendererEventListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioRendererEventListener> r0 = r0.audioDebugListeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void addAudioListener(com.google.android.exoplayer2.audio.AudioListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioListener> r0 = r0.audioListeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void addListener(com.google.android.exoplayer2.Player.EventListener r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.addListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.MetadataComponent
    public void addMetadataOutput(com.google.android.exoplayer2.metadata.MetadataOutput r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.metadata.MetadataOutput> r0 = r0.metadataOutputs
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.TextComponent
    public void addTextOutput(com.google.android.exoplayer2.text.TextOutput r2) {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.text.Cue> r0 = r1.currentCues
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.util.List<com.google.android.exoplayer2.text.Cue> r0 = r1.currentCues
            r2.onCues(r0)
        Ld:
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.text.TextOutput> r1 = r1.textOutputs
            r1.add(r2)
            return
    }

    @java.lang.Deprecated
    public void addVideoDebugListener(com.google.android.exoplayer2.video.VideoRendererEventListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoRendererEventListener> r0 = r0.videoDebugListeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void addVideoListener(com.google.android.exoplayer2.video.VideoListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoListener> r0 = r0.videoListeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void clearAuxEffectInfo() {
            r3 = this;
            com.google.android.exoplayer2.audio.AuxEffectInfo r0 = new com.google.android.exoplayer2.audio.AuxEffectInfo
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            r3.setAuxEffectInfo(r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearCameraMotionListener(com.google.android.exoplayer2.video.spherical.CameraMotionListener r6) {
            r5 = this;
            r5.verifyApplicationThread()
            com.google.android.exoplayer2.video.spherical.CameraMotionListener r0 = r5.cameraMotionListener
            if (r0 == r6) goto L8
            goto L2d
        L8:
            com.google.android.exoplayer2.Renderer[] r6 = r5.renderers
            int r0 = r6.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L2d
            r2 = r6[r1]
            int r3 = r2.getTrackType()
            r4 = 5
            if (r3 != r4) goto L2a
            com.google.android.exoplayer2.ExoPlayerImpl r3 = r5.player
            com.google.android.exoplayer2.PlayerMessage r2 = r3.createMessage(r2)
            r3 = 7
            com.google.android.exoplayer2.PlayerMessage r2 = r2.setType(r3)
            r3 = 0
            com.google.android.exoplayer2.PlayerMessage r2 = r2.setPayload(r3)
            r2.send()
        L2a:
            int r1 = r1 + 1
            goto Lc
        L2d:
            return
    }

    @java.lang.Deprecated
    public void clearMetadataOutput(com.google.android.exoplayer2.metadata.MetadataOutput r1) {
            r0 = this;
            r0.removeMetadataOutput(r1)
            return
    }

    @java.lang.Deprecated
    public void clearTextOutput(com.google.android.exoplayer2.text.TextOutput r1) {
            r0 = this;
            r0.removeTextOutput(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoDecoderOutputBufferRenderer() {
            r1 = this;
            r1.verifyApplicationThread()
            r0 = 0
            r1.setVideoDecoderOutputBufferRendererInternal(r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoDecoderOutputBufferRenderer(com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r2) {
            r1 = this;
            r1.verifyApplicationThread()
            if (r2 == 0) goto Lc
            com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r0 = r1.videoDecoderOutputBufferRenderer
            if (r2 != r0) goto Lc
            r1.clearVideoDecoderOutputBufferRenderer()
        Lc:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoFrameMetadataListener(com.google.android.exoplayer2.video.VideoFrameMetadataListener r6) {
            r5 = this;
            r5.verifyApplicationThread()
            com.google.android.exoplayer2.video.VideoFrameMetadataListener r0 = r5.videoFrameMetadataListener
            if (r0 == r6) goto L8
            goto L2d
        L8:
            com.google.android.exoplayer2.Renderer[] r6 = r5.renderers
            int r0 = r6.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L2d
            r2 = r6[r1]
            int r3 = r2.getTrackType()
            r4 = 2
            if (r3 != r4) goto L2a
            com.google.android.exoplayer2.ExoPlayerImpl r3 = r5.player
            com.google.android.exoplayer2.PlayerMessage r2 = r3.createMessage(r2)
            r3 = 6
            com.google.android.exoplayer2.PlayerMessage r2 = r2.setType(r3)
            r3 = 0
            com.google.android.exoplayer2.PlayerMessage r2 = r2.setPayload(r3)
            r2.send()
        L2a:
            int r1 = r1 + 1
            goto Lc
        L2d:
            return
    }

    @java.lang.Deprecated
    public void clearVideoListener(com.google.android.exoplayer2.SimpleExoPlayer.VideoListener r1) {
            r0 = this;
            r0.removeVideoListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoSurface() {
            r2 = this;
            r2.verifyApplicationThread()
            r2.removeSurfaceCallbacks()
            r0 = 0
            r1 = 0
            r2.setVideoSurfaceInternal(r0, r1)
            r2.maybeNotifySurfaceSizeChanged(r1, r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoSurface(android.view.Surface r2) {
            r1 = this;
            r1.verifyApplicationThread()
            if (r2 == 0) goto Lc
            android.view.Surface r0 = r1.surface
            if (r2 != r0) goto Lc
            r1.clearVideoSurface()
        Lc:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoSurfaceHolder(android.view.SurfaceHolder r2) {
            r1 = this;
            r1.verifyApplicationThread()
            if (r2 == 0) goto Ld
            android.view.SurfaceHolder r0 = r1.surfaceHolder
            if (r2 != r0) goto Ld
            r2 = 0
            r1.setVideoSurfaceHolder(r2)
        Ld:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoSurfaceView(android.view.SurfaceView r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r1 = 0
            goto L8
        L4:
            android.view.SurfaceHolder r1 = r1.getHolder()
        L8:
            r0.clearVideoSurfaceHolder(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void clearVideoTextureView(android.view.TextureView r2) {
            r1 = this;
            r1.verifyApplicationThread()
            if (r2 == 0) goto Ld
            android.view.TextureView r0 = r1.textureView
            if (r2 != r0) goto Ld
            r2 = 0
            r1.setVideoTextureView(r2)
        Ld:
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public com.google.android.exoplayer2.PlayerMessage createMessage(com.google.android.exoplayer2.PlayerMessage.Target r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.PlayerMessage r0 = r0.createMessage(r1)
            return r0
    }

    public com.google.android.exoplayer2.analytics.AnalyticsCollector getAnalyticsCollector() {
            r0 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector r0 = r0.analyticsCollector
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public android.os.Looper getApplicationLooper() {
            r0 = this;
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            android.os.Looper r0 = r0.getApplicationLooper()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public com.google.android.exoplayer2.audio.AudioAttributes getAudioAttributes() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioAttributes r0 = r0.audioAttributes
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.AudioComponent getAudioComponent() {
            r0 = this;
            return r0
    }

    public com.google.android.exoplayer2.decoder.DecoderCounters getAudioDecoderCounters() {
            r0 = this;
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r0.audioDecoderCounters
            return r0
    }

    public com.google.android.exoplayer2.Format getAudioFormat() {
            r0 = this;
            com.google.android.exoplayer2.Format r0 = r0.audioFormat
            return r0
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public int getAudioSessionId() {
            r0 = this;
            int r0 = r0.audioSessionId
            return r0
    }

    @java.lang.Deprecated
    public int getAudioStreamType() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioAttributes r0 = r0.audioAttributes
            int r0 = r0.usage
            int r0 = com.google.android.exoplayer2.util.Util.getStreamTypeForAudioUsage(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getBufferedPosition()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentBufferedPosition() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getContentBufferedPosition()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getContentPosition()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getCurrentAdGroupIndex()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getCurrentAdIndexInAdGroup()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getCurrentPeriodIndex()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getCurrentPosition()
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public long getCurrentPositionExact() {
            r2 = this;
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getCurrentPositionExact()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Timeline getCurrentTimeline() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.Timeline r0 = r0.getCurrentTimeline()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.source.TrackGroupArray getCurrentTrackGroups() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getCurrentTrackGroups()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.trackselection.TrackSelectionArray getCurrentTrackSelections() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r0 = r0.getCurrentTrackSelections()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getCurrentWindowIndex()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getDuration()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.MetadataComponent getMetadataComponent() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            boolean r0 = r0.getPlayWhenReady()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.ExoPlaybackException getPlaybackError() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.ExoPlaybackException r0 = r0.getPlaybackError()
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public android.os.Looper getPlaybackLooper() {
            r0 = this;
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            android.os.Looper r0 = r0.getPlaybackLooper()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.getPlaybackParameters()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getPlaybackState()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackSuppressionReason() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getPlaybackSuppressionReason()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getRendererCount()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getRendererType(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            int r0 = r0.getRepeatMode()
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public com.google.android.exoplayer2.SeekParameters getSeekParameters() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            com.google.android.exoplayer2.SeekParameters r0 = r0.getSeekParameters()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            boolean r0 = r0.getShuffleModeEnabled()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.TextComponent getTextComponent() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getTotalBufferedDuration() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            long r0 = r2.getTotalBufferedDuration()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.VideoComponent getVideoComponent() {
            r0 = this;
            return r0
    }

    public com.google.android.exoplayer2.decoder.DecoderCounters getVideoDecoderCounters() {
            r0 = this;
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r0.videoDecoderCounters
            return r0
    }

    public com.google.android.exoplayer2.Format getVideoFormat() {
            r0 = this;
            com.google.android.exoplayer2.Format r0 = r0.videoFormat
            return r0
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public int getVideoScalingMode() {
            r0 = this;
            int r0 = r0.videoScalingMode
            return r0
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public float getVolume() {
            r0 = this;
            float r0 = r0.audioVolume
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public void invalidateMediaPeriodQueue() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void invalidateNonPlayingMediaPeriodQueue() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isLoading() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            boolean r0 = r0.isPlayingAd()
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void prepare(com.google.android.exoplayer2.source.MediaSource r2) {
            r1 = this;
            r0 = 1
            r1.prepare(r2, r0, r0)
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void prepare(com.google.android.exoplayer2.source.MediaSource r3, boolean r4, boolean r5) {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            if (r0 == 0) goto L11
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r2.analyticsCollector
            r0.removeEventListener(r1)
            com.google.android.exoplayer2.analytics.AnalyticsCollector r0 = r2.analyticsCollector
            r0.resetForNewMediaSource()
        L11:
            r2.mediaSource = r3
            android.os.Handler r0 = r2.eventHandler
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r2.analyticsCollector
            r3.addEventListener(r0, r1)
            com.google.android.exoplayer2.AudioFocusManager r0 = r2.audioFocusManager
            boolean r1 = r2.getPlayWhenReady()
            int r0 = r0.handlePrepare(r1)
            boolean r1 = r2.getPlayWhenReady()
            r2.updatePlayWhenReady(r1, r0)
            com.google.android.exoplayer2.ExoPlayerImpl r2 = r2.player
            r2.prepare(r3, r4, r5)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
            r4 = this;
            r4.verifyApplicationThread()
            com.google.android.exoplayer2.AudioBecomingNoisyManager r0 = r4.audioBecomingNoisyManager
            r1 = 0
            r0.setEnabled(r1)
            com.google.android.exoplayer2.AudioFocusManager r0 = r4.audioFocusManager
            r0.handleStop()
            com.google.android.exoplayer2.WakeLockManager r0 = r4.wakeLockManager
            r0.setStayAwake(r1)
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r4.player
            r0.release()
            r4.removeSurfaceCallbacks()
            android.view.Surface r0 = r4.surface
            r2 = 0
            if (r0 == 0) goto L29
            boolean r3 = r4.ownsSurface
            if (r3 == 0) goto L27
            r0.release()
        L27:
            r4.surface = r2
        L29:
            com.google.android.exoplayer2.source.MediaSource r0 = r4.mediaSource
            if (r0 == 0) goto L34
            com.google.android.exoplayer2.analytics.AnalyticsCollector r3 = r4.analyticsCollector
            r0.removeEventListener(r3)
            r4.mediaSource = r2
        L34:
            boolean r0 = r4.isPriorityTaskManagerRegistered
            if (r0 == 0) goto L45
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r4.priorityTaskManager
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = (com.google.android.exoplayer2.util.PriorityTaskManager) r0
            r0.remove(r1)
            r4.isPriorityTaskManagerRegistered = r1
        L45:
            com.google.android.exoplayer2.upstream.BandwidthMeter r0 = r4.bandwidthMeter
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r4.analyticsCollector
            r0.removeEventListener(r1)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r4.currentCues = r0
            r0 = 1
            r4.playerReleased = r0
            return
    }

    public void removeAnalyticsListener(com.google.android.exoplayer2.analytics.AnalyticsListener r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.analytics.AnalyticsCollector r0 = r0.analyticsCollector
            r0.removeListener(r1)
            return
    }

    @java.lang.Deprecated
    public void removeAudioDebugListener(com.google.android.exoplayer2.audio.AudioRendererEventListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioRendererEventListener> r0 = r0.audioDebugListeners
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void removeAudioListener(com.google.android.exoplayer2.audio.AudioListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioListener> r0 = r0.audioListeners
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void removeListener(com.google.android.exoplayer2.Player.EventListener r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.removeListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.MetadataComponent
    public void removeMetadataOutput(com.google.android.exoplayer2.metadata.MetadataOutput r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.metadata.MetadataOutput> r0 = r0.metadataOutputs
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.TextComponent
    public void removeTextOutput(com.google.android.exoplayer2.text.TextOutput r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.text.TextOutput> r0 = r0.textOutputs
            r0.remove(r1)
            return
    }

    @java.lang.Deprecated
    public void removeVideoDebugListener(com.google.android.exoplayer2.video.VideoRendererEventListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoRendererEventListener> r0 = r0.videoDebugListeners
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void removeVideoListener(com.google.android.exoplayer2.video.VideoListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoListener> r0 = r0.videoListeners
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void retry() {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            if (r0 == 0) goto L1a
            com.google.android.exoplayer2.ExoPlaybackException r0 = r2.getPlaybackError()
            if (r0 != 0) goto L14
            int r0 = r2.getPlaybackState()
            r1 = 1
            if (r0 != r1) goto L1a
        L14:
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            r1 = 0
            r2.prepare(r0, r1, r1)
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int r2, long r3) {
            r1 = this;
            r1.verifyApplicationThread()
            com.google.android.exoplayer2.analytics.AnalyticsCollector r0 = r1.analyticsCollector
            r0.notifySeekStarted()
            com.google.android.exoplayer2.ExoPlayerImpl r1 = r1.player
            r1.seekTo(r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r2) {
            r1 = this;
            r0 = 0
            r1.setAudioAttributes(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r7, boolean r8) {
            r6 = this;
            r6.verifyApplicationThread()
            boolean r0 = r6.playerReleased
            if (r0 == 0) goto L8
            return
        L8:
            com.google.android.exoplayer2.audio.AudioAttributes r0 = r6.audioAttributes
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r7)
            if (r0 != 0) goto L4c
            r6.audioAttributes = r7
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L16:
            if (r2 >= r1) goto L36
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 1
            if (r4 != r5) goto L33
            com.google.android.exoplayer2.ExoPlayerImpl r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 3
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r7)
            r3.send()
        L33:
            int r2 = r2 + 1
            goto L16
        L36:
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioListener> r0 = r6.audioListeners
            java.util.Iterator r0 = r0.iterator()
        L3c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.audio.AudioListener r1 = (com.google.android.exoplayer2.audio.AudioListener) r1
            r1.onAudioAttributesChanged(r7)
            goto L3c
        L4c:
            com.google.android.exoplayer2.AudioFocusManager r0 = r6.audioFocusManager
            if (r8 == 0) goto L51
            goto L52
        L51:
            r7 = 0
        L52:
            boolean r8 = r6.getPlayWhenReady()
            int r1 = r6.getPlaybackState()
            int r7 = r0.setAudioAttributes(r7, r8, r1)
            boolean r8 = r6.getPlayWhenReady()
            r6.updatePlayWhenReady(r8, r7)
            return
    }

    @java.lang.Deprecated
    public void setAudioDebugListener(com.google.android.exoplayer2.audio.AudioRendererEventListener r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioRendererEventListener> r0 = r2.audioDebugListeners
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r2.analyticsCollector
            java.util.Set r1 = java.util.Collections.singleton(r1)
            r0.retainAll(r1)
            if (r3 == 0) goto L10
            r2.addAudioDebugListener(r3)
        L10:
            return
    }

    @java.lang.Deprecated
    public void setAudioStreamType(int r3) {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.getAudioUsageForStreamType(r3)
            int r3 = com.google.android.exoplayer2.util.Util.getAudioContentTypeForStreamType(r3)
            com.google.android.exoplayer2.audio.AudioAttributes$Builder r1 = new com.google.android.exoplayer2.audio.AudioAttributes$Builder
            r1.<init>()
            com.google.android.exoplayer2.audio.AudioAttributes$Builder r0 = r1.setUsage(r0)
            com.google.android.exoplayer2.audio.AudioAttributes$Builder r3 = r0.setContentType(r3)
            com.google.android.exoplayer2.audio.AudioAttributes r3 = r3.build()
            r2.setAudioAttributes(r3)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void setAuxEffectInfo(com.google.android.exoplayer2.audio.AuxEffectInfo r7) {
            r6 = this;
            r6.verifyApplicationThread()
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L27
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 1
            if (r4 != r5) goto L24
            com.google.android.exoplayer2.ExoPlayerImpl r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 5
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r7)
            r3.send()
        L24:
            int r2 = r2 + 1
            goto L7
        L27:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setCameraMotionListener(com.google.android.exoplayer2.video.spherical.CameraMotionListener r7) {
            r6 = this;
            r6.verifyApplicationThread()
            r6.cameraMotionListener = r7
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L29
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 5
            if (r4 != r5) goto L26
            com.google.android.exoplayer2.ExoPlayerImpl r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 7
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r7)
            r3.send()
        L26:
            int r2 = r2 + 1
            goto L9
        L29:
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void setForegroundMode(boolean r1) {
            r0 = this;
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.setForegroundMode(r1)
            return
    }

    public void setHandleAudioBecomingNoisy(boolean r2) {
            r1 = this;
            r1.verifyApplicationThread()
            boolean r0 = r1.playerReleased
            if (r0 == 0) goto L8
            return
        L8:
            com.google.android.exoplayer2.AudioBecomingNoisyManager r1 = r1.audioBecomingNoisyManager
            r1.setEnabled(r2)
            return
    }

    public void setHandleWakeLock(boolean r1) {
            r0 = this;
            com.google.android.exoplayer2.WakeLockManager r0 = r0.wakeLockManager
            r0.setEnabled(r1)
            return
    }

    @java.lang.Deprecated
    public void setMetadataOutput(com.google.android.exoplayer2.metadata.MetadataOutput r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.metadata.MetadataOutput> r0 = r2.metadataOutputs
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r2.analyticsCollector
            java.util.Set r1 = java.util.Collections.singleton(r1)
            r0.retainAll(r1)
            if (r3 == 0) goto L10
            r2.addMetadataOutput(r3)
        L10:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean r3) {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.AudioFocusManager r0 = r2.audioFocusManager
            int r1 = r2.getPlaybackState()
            int r0 = r0.handleSetPlayWhenReady(r3, r1)
            r2.updatePlayWhenReady(r3, r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.setPlaybackParameters(r1)
            return
    }

    @android.annotation.TargetApi(23)
    @java.lang.Deprecated
    public void setPlaybackParams(android.media.PlaybackParams r3) {
            r2 = this;
            if (r3 == 0) goto L13
            r3.allowDefaults()
            com.google.android.exoplayer2.PlaybackParameters r0 = new com.google.android.exoplayer2.PlaybackParameters
            float r1 = r3.getSpeed()
            float r3 = r3.getPitch()
            r0.<init>(r1, r3)
            goto L14
        L13:
            r0 = 0
        L14:
            r2.setPlaybackParameters(r0)
            return
    }

    public void setPriorityTaskManager(com.google.android.exoplayer2.util.PriorityTaskManager r3) {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r2.priorityTaskManager
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r3)
            if (r0 == 0) goto Lc
            return
        Lc:
            boolean r0 = r2.isPriorityTaskManagerRegistered
            r1 = 0
            if (r0 == 0) goto L1c
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r2.priorityTaskManager
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = (com.google.android.exoplayer2.util.PriorityTaskManager) r0
            r0.remove(r1)
        L1c:
            if (r3 == 0) goto L2b
            boolean r0 = r2.isLoading()
            if (r0 == 0) goto L2b
            r3.add(r1)
            r0 = 1
            r2.isPriorityTaskManagerRegistered = r0
            goto L2d
        L2b:
            r2.isPriorityTaskManagerRegistered = r1
        L2d:
            r2.priorityTaskManager = r3
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.setRepeatMode(r1)
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void setSeekParameters(com.google.android.exoplayer2.SeekParameters r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.setSeekParameters(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(boolean r1) {
            r0 = this;
            r0.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r0.player
            r0.setShuffleModeEnabled(r1)
            return
    }

    @java.lang.Deprecated
    public void setTextOutput(com.google.android.exoplayer2.text.TextOutput r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.text.TextOutput> r0 = r1.textOutputs
            r0.clear()
            if (r2 == 0) goto La
            r1.addTextOutput(r2)
        La:
            return
    }

    @java.lang.Deprecated
    public void setVideoDebugListener(com.google.android.exoplayer2.video.VideoRendererEventListener r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoRendererEventListener> r0 = r2.videoDebugListeners
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r2.analyticsCollector
            java.util.Set r1 = java.util.Collections.singleton(r1)
            r0.retainAll(r1)
            if (r3 == 0) goto L10
            r2.addVideoDebugListener(r3)
        L10:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoDecoderOutputBufferRenderer(com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r1) {
            r0 = this;
            r0.verifyApplicationThread()
            if (r1 == 0) goto L8
            r0.clearVideoSurface()
        L8:
            r0.setVideoDecoderOutputBufferRendererInternal(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoFrameMetadataListener(com.google.android.exoplayer2.video.VideoFrameMetadataListener r7) {
            r6 = this;
            r6.verifyApplicationThread()
            r6.videoFrameMetadataListener = r7
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L29
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 2
            if (r4 != r5) goto L26
            com.google.android.exoplayer2.ExoPlayerImpl r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 6
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r7)
            r3.send()
        L26:
            int r2 = r2 + 1
            goto L9
        L29:
            return
    }

    @java.lang.Deprecated
    public void setVideoListener(com.google.android.exoplayer2.SimpleExoPlayer.VideoListener r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.video.VideoListener> r0 = r1.videoListeners
            r0.clear()
            if (r2 == 0) goto La
            r1.addVideoListener(r2)
        La:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoScalingMode(int r7) {
            r6 = this;
            r6.verifyApplicationThread()
            r6.videoScalingMode = r7
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L2d
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 2
            if (r4 != r5) goto L2a
            com.google.android.exoplayer2.ExoPlayerImpl r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 4
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r4)
            r3.send()
        L2a:
            int r2 = r2 + 1
            goto L9
        L2d:
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoSurface(android.view.Surface r2) {
            r1 = this;
            r1.verifyApplicationThread()
            r1.removeSurfaceCallbacks()
            if (r2 == 0) goto Lb
            r1.clearVideoDecoderOutputBufferRenderer()
        Lb:
            r0 = 0
            r1.setVideoSurfaceInternal(r2, r0)
            if (r2 != 0) goto L12
            goto L13
        L12:
            r0 = -1
        L13:
            r1.maybeNotifySurfaceSizeChanged(r0, r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoSurfaceHolder(android.view.SurfaceHolder r5) {
            r4 = this;
            r4.verifyApplicationThread()
            r4.removeSurfaceCallbacks()
            if (r5 == 0) goto Lb
            r4.clearVideoDecoderOutputBufferRenderer()
        Lb:
            r4.surfaceHolder = r5
            r0 = 0
            r1 = 0
            if (r5 != 0) goto L18
            r4.setVideoSurfaceInternal(r0, r1)
            r4.maybeNotifySurfaceSizeChanged(r1, r1)
            return
        L18:
            com.google.android.exoplayer2.SimpleExoPlayer$ComponentListener r2 = r4.componentListener
            r5.addCallback(r2)
            android.view.Surface r2 = r5.getSurface()
            if (r2 == 0) goto L3c
            boolean r3 = r2.isValid()
            if (r3 == 0) goto L3c
            r4.setVideoSurfaceInternal(r2, r1)
            android.graphics.Rect r5 = r5.getSurfaceFrame()
            int r0 = r5.width()
            int r5 = r5.height()
            r4.maybeNotifySurfaceSizeChanged(r0, r5)
            return
        L3c:
            r4.setVideoSurfaceInternal(r0, r1)
            r4.maybeNotifySurfaceSizeChanged(r1, r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoSurfaceView(android.view.SurfaceView r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r1 = 0
            goto L8
        L4:
            android.view.SurfaceHolder r1 = r1.getHolder()
        L8:
            r0.setVideoSurfaceHolder(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player.VideoComponent
    public void setVideoTextureView(android.view.TextureView r6) {
            r5 = this;
            r5.verifyApplicationThread()
            r5.removeSurfaceCallbacks()
            if (r6 == 0) goto Lb
            r5.clearVideoDecoderOutputBufferRenderer()
        Lb:
            r5.textureView = r6
            r0 = 1
            r1 = 0
            r2 = 0
            if (r6 != 0) goto L19
            r5.setVideoSurfaceInternal(r1, r0)
            r5.maybeNotifySurfaceSizeChanged(r2, r2)
            return
        L19:
            android.view.TextureView$SurfaceTextureListener r3 = r6.getSurfaceTextureListener()
            if (r3 == 0) goto L26
            java.lang.String r3 = "SimpleExoPlayer"
            java.lang.String r4 = "Replacing existing SurfaceTextureListener."
            com.google.android.exoplayer2.util.Log.w(r3, r4)
        L26:
            com.google.android.exoplayer2.SimpleExoPlayer$ComponentListener r3 = r5.componentListener
            r6.setSurfaceTextureListener(r3)
            boolean r3 = r6.isAvailable()
            if (r3 == 0) goto L36
            android.graphics.SurfaceTexture r3 = r6.getSurfaceTexture()
            goto L37
        L36:
            r3 = r1
        L37:
            if (r3 != 0) goto L40
            r5.setVideoSurfaceInternal(r1, r0)
            r5.maybeNotifySurfaceSizeChanged(r2, r2)
            return
        L40:
            android.view.Surface r1 = new android.view.Surface
            r1.<init>(r3)
            r5.setVideoSurfaceInternal(r1, r0)
            int r0 = r6.getWidth()
            int r6 = r6.getHeight()
            r5.maybeNotifySurfaceSizeChanged(r0, r6)
            return
    }

    @Override // com.google.android.exoplayer2.Player.AudioComponent
    public void setVolume(float r3) {
            r2 = this;
            r2.verifyApplicationThread()
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r3 = com.google.android.exoplayer2.util.Util.constrainValue(r3, r0, r1)
            float r0 = r2.audioVolume
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L11
            goto L2c
        L11:
            r2.audioVolume = r3
            r2.sendVolumeToRenderers()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.audio.AudioListener> r2 = r2.audioListeners
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r2.next()
            com.google.android.exoplayer2.audio.AudioListener r0 = (com.google.android.exoplayer2.audio.AudioListener) r0
            r0.onVolumeChanged(r3)
            goto L1c
        L2c:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop(boolean r3) {
            r2 = this;
            r2.verifyApplicationThread()
            com.google.android.exoplayer2.ExoPlayerImpl r0 = r2.player
            r0.stop(r3)
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            if (r0 == 0) goto L1b
            com.google.android.exoplayer2.analytics.AnalyticsCollector r1 = r2.analyticsCollector
            r0.removeEventListener(r1)
            com.google.android.exoplayer2.analytics.AnalyticsCollector r0 = r2.analyticsCollector
            r0.resetForNewMediaSource()
            if (r3 == 0) goto L1b
            r3 = 0
            r2.mediaSource = r3
        L1b:
            com.google.android.exoplayer2.AudioFocusManager r3 = r2.audioFocusManager
            r3.handleStop()
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r2.currentCues = r3
            return
    }
}
