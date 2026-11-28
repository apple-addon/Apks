package com.google.android.exoplayer2.source.ads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AdsMediaSource extends com.google.android.exoplayer2.source.CompositeMediaSource<com.google.android.exoplayer2.source.MediaSource.MediaPeriodId> {
    private static final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId DUMMY_CONTENT_MEDIA_PERIOD_ID = null;
    private com.google.android.exoplayer2.source.MediaSource[][] adGroupMediaSources;
    private com.google.android.exoplayer2.Timeline[][] adGroupTimelines;
    private final com.google.android.exoplayer2.source.MediaSourceFactory adMediaSourceFactory;
    private com.google.android.exoplayer2.source.ads.AdPlaybackState adPlaybackState;
    private final com.google.android.exoplayer2.source.ads.AdsLoader.AdViewProvider adViewProvider;
    private final com.google.android.exoplayer2.source.ads.AdsLoader adsLoader;
    private com.google.android.exoplayer2.source.ads.AdsMediaSource.ComponentListener componentListener;
    private final com.google.android.exoplayer2.source.MediaSource contentMediaSource;
    private com.google.android.exoplayer2.Timeline contentTimeline;
    private final android.os.Handler mainHandler;
    private final java.util.Map<com.google.android.exoplayer2.source.MediaSource, java.util.List<com.google.android.exoplayer2.source.MaskingMediaPeriod>> maskingMediaPeriodByAdMediaSource;
    private final com.google.android.exoplayer2.Timeline.Period period;

    /* JADX INFO: compiled from: MusicApp */
    public static final class AdLoadException extends java.io.IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        /* JADX INFO: compiled from: MusicApp */
        @java.lang.annotation.Documented
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        public @interface Type {
        }

        private AdLoadException(int r1, java.lang.Exception r2) {
                r0 = this;
                r0.<init>(r2)
                r0.type = r1
                return
        }

        public static com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException createForAd(java.lang.Exception r2) {
                com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException r0 = new com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException
                r1 = 0
                r0.<init>(r1, r2)
                return r0
        }

        public static com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException createForAdGroup(java.lang.Exception r3, int r4) {
                com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException r0 = new com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException
                java.io.IOException r1 = new java.io.IOException
                java.lang.String r2 = "Failed to load ad group "
                java.lang.String r4 = F9.c.a(r4, r2)
                r1.<init>(r4, r3)
                r3 = 1
                r0.<init>(r3, r1)
                return r0
        }

        public static com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException createForAllAds(java.lang.Exception r2) {
                com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException r0 = new com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        public static com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException createForUnexpected(java.lang.RuntimeException r2) {
                com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException r0 = new com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException
                r1 = 3
                r0.<init>(r1, r2)
                return r0
        }

        public java.lang.RuntimeException getRuntimeExceptionForUnexpected() {
                r2 = this;
                int r0 = r2.type
                r1 = 3
                if (r0 != r1) goto L7
                r0 = 1
                goto L8
            L7:
                r0 = 0
            L8:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                java.lang.Throwable r2 = r2.getCause()
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class AdPrepareErrorListener implements com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareErrorListener {
        private final int adGroupIndex;
        private final int adIndexInAdGroup;
        private final android.net.Uri adUri;
        final /* synthetic */ com.google.android.exoplayer2.source.ads.AdsMediaSource this$0;

        public AdPrepareErrorListener(com.google.android.exoplayer2.source.ads.AdsMediaSource r1, android.net.Uri r2, int r3, int r4) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.adUri = r2
                r0.adGroupIndex = r3
                r0.adIndexInAdGroup = r4
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.source.ads.AdsMediaSource.AdPrepareErrorListener r0, java.io.IOException r1) {
                r0.lambda$onPrepareError$0(r1)
                return
        }

        private /* synthetic */ void lambda$onPrepareError$0(java.io.IOException r3) {
                r2 = this;
                com.google.android.exoplayer2.source.ads.AdsMediaSource r0 = r2.this$0
                com.google.android.exoplayer2.source.ads.AdsLoader r0 = com.google.android.exoplayer2.source.ads.AdsMediaSource.access$400(r0)
                int r1 = r2.adGroupIndex
                int r2 = r2.adIndexInAdGroup
                r0.handlePrepareError(r1, r2, r3)
                return
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareErrorListener
        public void onPrepareError(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r15, java.io.IOException r16) {
                r14 = this;
                com.google.android.exoplayer2.source.ads.AdsMediaSource r0 = r14.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = com.google.android.exoplayer2.source.ads.AdsMediaSource.access$200(r0, r15)
                com.google.android.exoplayer2.upstream.DataSpec r2 = new com.google.android.exoplayer2.upstream.DataSpec
                android.net.Uri r15 = r14.adUri
                r2.<init>(r15)
                android.net.Uri r3 = r14.adUri
                java.util.Map r4 = java.util.Collections.EMPTY_MAP
                com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException r12 = com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException.createForAd(r16)
                r8 = 0
                r10 = 0
                r5 = 6
                r6 = -1
                r13 = 1
                r1.loadError(r2, r3, r4, r5, r6, r8, r10, r12, r13)
                com.google.android.exoplayer2.source.ads.AdsMediaSource r15 = r14.this$0
                android.os.Handler r15 = com.google.android.exoplayer2.source.ads.AdsMediaSource.access$300(r15)
                com.google.android.exoplayer2.source.ads.b r0 = new com.google.android.exoplayer2.source.ads.b
                r1 = r16
                r0.<init>(r14, r1)
                r15.post(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class ComponentListener implements com.google.android.exoplayer2.source.ads.AdsLoader.EventListener {
        private final android.os.Handler playerHandler;
        private volatile boolean released;
        final /* synthetic */ com.google.android.exoplayer2.source.ads.AdsMediaSource this$0;

        public ComponentListener(com.google.android.exoplayer2.source.ads.AdsMediaSource r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                android.os.Handler r1 = new android.os.Handler
                r1.<init>()
                r0.playerHandler = r1
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.source.ads.AdsMediaSource.ComponentListener r0, com.google.android.exoplayer2.source.ads.AdPlaybackState r1) {
                r0.lambda$onAdPlaybackState$0(r1)
                return
        }

        private /* synthetic */ void lambda$onAdPlaybackState$0(com.google.android.exoplayer2.source.ads.AdPlaybackState r2) {
                r1 = this;
                boolean r0 = r1.released
                if (r0 == 0) goto L5
                return
            L5:
                com.google.android.exoplayer2.source.ads.AdsMediaSource r1 = r1.this$0
                com.google.android.exoplayer2.source.ads.AdsMediaSource.access$100(r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdLoadError(com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException r15, com.google.android.exoplayer2.upstream.DataSpec r16) {
                r14 = this;
                boolean r0 = r14.released
                if (r0 == 0) goto L5
                return
            L5:
                com.google.android.exoplayer2.source.ads.AdsMediaSource r14 = r14.this$0
                r0 = 0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = com.google.android.exoplayer2.source.ads.AdsMediaSource.access$000(r14, r0)
                r2 = r16
                android.net.Uri r3 = r2.uri
                java.util.Map r4 = java.util.Collections.EMPTY_MAP
                r10 = 0
                r13 = 1
                r5 = 6
                r6 = -1
                r8 = 0
                r12 = r15
                r1.loadError(r2, r3, r4, r5, r6, r8, r10, r12, r13)
                return
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdPlaybackState(com.google.android.exoplayer2.source.ads.AdPlaybackState r3) {
                r2 = this;
                boolean r0 = r2.released
                if (r0 == 0) goto L5
                return
            L5:
                android.os.Handler r0 = r2.playerHandler
                com.google.android.exoplayer2.source.ads.c r1 = new com.google.android.exoplayer2.source.ads.c
                r1.<init>(r2, r3)
                r0.post(r1)
                return
        }

        public void release() {
                r1 = this;
                r0 = 1
                r1.released = r0
                android.os.Handler r1 = r1.playerHandler
                r0 = 0
                r1.removeCallbacksAndMessages(r0)
                return
        }
    }

    static {
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.<init>(r1)
            com.google.android.exoplayer2.source.ads.AdsMediaSource.DUMMY_CONTENT_MEDIA_PERIOD_ID = r0
            return
    }

    public AdsMediaSource(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.source.MediaSourceFactory r2, com.google.android.exoplayer2.source.ads.AdsLoader r3, com.google.android.exoplayer2.source.ads.AdsLoader.AdViewProvider r4) {
            r0 = this;
            r0.<init>()
            r0.contentMediaSource = r1
            r0.adMediaSourceFactory = r2
            r0.adsLoader = r3
            r0.adViewProvider = r4
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r1.<init>(r4)
            r0.mainHandler = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.maskingMediaPeriodByAdMediaSource = r1
            com.google.android.exoplayer2.Timeline$Period r1 = new com.google.android.exoplayer2.Timeline$Period
            r1.<init>()
            r0.period = r1
            r1 = 0
            com.google.android.exoplayer2.source.MediaSource[][] r4 = new com.google.android.exoplayer2.source.MediaSource[r1][]
            r0.adGroupMediaSources = r4
            com.google.android.exoplayer2.Timeline[][] r1 = new com.google.android.exoplayer2.Timeline[r1][]
            r0.adGroupTimelines = r1
            int[] r0 = r2.getSupportedTypes()
            r3.setSupportedContentTypes(r0)
            return
    }

    public AdsMediaSource(com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.source.ads.AdsLoader r4, com.google.android.exoplayer2.source.ads.AdsLoader.AdViewProvider r5) {
            r1 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r0 = new com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory
            r0.<init>(r3)
            r1.<init>(r2, r0, r4, r5)
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher access$000(com.google.android.exoplayer2.source.ads.AdsMediaSource r0, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.createEventDispatcher(r1)
            return r0
    }

    public static /* synthetic */ void access$100(com.google.android.exoplayer2.source.ads.AdsMediaSource r0, com.google.android.exoplayer2.source.ads.AdPlaybackState r1) {
            r0.onAdPlaybackState(r1)
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher access$200(com.google.android.exoplayer2.source.ads.AdsMediaSource r0, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.createEventDispatcher(r1)
            return r0
    }

    public static /* synthetic */ android.os.Handler access$300(com.google.android.exoplayer2.source.ads.AdsMediaSource r0) {
            android.os.Handler r0 = r0.mainHandler
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.ads.AdsLoader access$400(com.google.android.exoplayer2.source.ads.AdsMediaSource r0) {
            com.google.android.exoplayer2.source.ads.AdsLoader r0 = r0.adsLoader
            return r0
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.source.ads.AdsMediaSource r0, com.google.android.exoplayer2.source.ads.AdsMediaSource.ComponentListener r1) {
            r0.lambda$prepareSourceInternal$0(r1)
            return
    }

    private static long[][] getAdDurations(com.google.android.exoplayer2.Timeline[][] r8, com.google.android.exoplayer2.Timeline.Period r9) {
            int r0 = r8.length
            long[][] r0 = new long[r0][]
            r1 = 0
            r2 = r1
        L5:
            int r3 = r8.length
            if (r2 >= r3) goto L31
            r3 = r8[r2]
            int r3 = r3.length
            long[] r3 = new long[r3]
            r0[r2] = r3
            r3 = r1
        L10:
            r4 = r8[r2]
            int r5 = r4.length
            if (r3 >= r5) goto L2e
            r5 = r0[r2]
            r4 = r4[r3]
            if (r4 != 0) goto L21
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L29
        L21:
            com.google.android.exoplayer2.Timeline$Period r4 = r4.getPeriod(r1, r9)
            long r6 = r4.getDurationUs()
        L29:
            r5[r3] = r6
            int r3 = r3 + 1
            goto L10
        L2e:
            int r2 = r2 + 1
            goto L5
        L31:
            return r0
    }

    private /* synthetic */ void lambda$prepareSourceInternal$0(com.google.android.exoplayer2.source.ads.AdsMediaSource.ComponentListener r2) {
            r1 = this;
            com.google.android.exoplayer2.source.ads.AdsLoader r0 = r1.adsLoader
            com.google.android.exoplayer2.source.ads.AdsLoader$AdViewProvider r1 = r1.adViewProvider
            r0.start(r2, r1)
            return
    }

    private void maybeUpdateSourceInfo() {
            r4 = this;
            com.google.android.exoplayer2.Timeline r0 = r4.contentTimeline
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = r4.adPlaybackState
            if (r1 == 0) goto L26
            if (r0 == 0) goto L26
            com.google.android.exoplayer2.Timeline[][] r2 = r4.adGroupTimelines
            com.google.android.exoplayer2.Timeline$Period r3 = r4.period
            long[][] r2 = getAdDurations(r2, r3)
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = r1.withAdDurationsUs(r2)
            r4.adPlaybackState = r1
            int r1 = r1.adGroupCount
            if (r1 != 0) goto L1b
            goto L23
        L1b:
            com.google.android.exoplayer2.source.ads.SinglePeriodAdTimeline r1 = new com.google.android.exoplayer2.source.ads.SinglePeriodAdTimeline
            com.google.android.exoplayer2.source.ads.AdPlaybackState r2 = r4.adPlaybackState
            r1.<init>(r0, r2)
            r0 = r1
        L23:
            r4.refreshSourceInfo(r0)
        L26:
            return
    }

    private void onAdPlaybackState(com.google.android.exoplayer2.source.ads.AdPlaybackState r4) {
            r3 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r3.adPlaybackState
            if (r0 != 0) goto L1b
            int r0 = r4.adGroupCount
            com.google.android.exoplayer2.source.MediaSource[][] r0 = new com.google.android.exoplayer2.source.MediaSource[r0][]
            r3.adGroupMediaSources = r0
            r1 = 0
            com.google.android.exoplayer2.source.MediaSource[] r2 = new com.google.android.exoplayer2.source.MediaSource[r1]
            java.util.Arrays.fill(r0, r2)
            int r0 = r4.adGroupCount
            com.google.android.exoplayer2.Timeline[][] r0 = new com.google.android.exoplayer2.Timeline[r0][]
            r3.adGroupTimelines = r0
            com.google.android.exoplayer2.Timeline[] r1 = new com.google.android.exoplayer2.Timeline[r1]
            java.util.Arrays.fill(r0, r1)
        L1b:
            r3.adPlaybackState = r4
            r3.maybeUpdateSourceInfo()
            return
    }

    private void onAdSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r5, int r6, int r7, com.google.android.exoplayer2.Timeline r8) {
            r4 = this;
            int r0 = r8.getPeriodCount()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L9
            goto La
        L9:
            r2 = r1
        La:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            com.google.android.exoplayer2.Timeline[][] r0 = r4.adGroupTimelines
            r6 = r0[r6]
            r6[r7] = r8
            java.util.Map<com.google.android.exoplayer2.source.MediaSource, java.util.List<com.google.android.exoplayer2.source.MaskingMediaPeriod>> r6 = r4.maskingMediaPeriodByAdMediaSource
            java.lang.Object r5 = r6.remove(r5)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L3c
            java.lang.Object r6 = r8.getUidOfPeriod(r1)
        L21:
            int r7 = r5.size()
            if (r1 >= r7) goto L3c
            java.lang.Object r7 = r5.get(r1)
            com.google.android.exoplayer2.source.MaskingMediaPeriod r7 = (com.google.android.exoplayer2.source.MaskingMediaPeriod) r7
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r8 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r7.f52543id
            long r2 = r0.windowSequenceNumber
            r8.<init>(r6, r2)
            r7.createPeriod(r8)
            int r1 = r1 + 1
            goto L21
        L3c:
            r4.maybeUpdateSourceInfo()
            return
    }

    private void onContentSourceInfoRefreshed(com.google.android.exoplayer2.Timeline r3) {
            r2 = this;
            int r0 = r3.getPeriodCount()
            r1 = 1
            if (r0 != r1) goto L8
            goto L9
        L8:
            r1 = 0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            r2.contentTimeline = r3
            r2.maybeUpdateSourceInfo()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r11, com.google.android.exoplayer2.upstream.Allocator r12, long r13) {
            r10 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = r10.adPlaybackState
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = (com.google.android.exoplayer2.source.ads.AdPlaybackState) r1
            int r3 = r1.adGroupCount
            if (r3 <= 0) goto La1
            boolean r3 = r11.isAd()
            if (r3 == 0) goto La1
            int r7 = r11.adGroupIndex
            int r8 = r11.adIndexInAdGroup
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r1 = r1.adGroups
            r1 = r1[r7]
            android.net.Uri[] r1 = r1.uris
            r1 = r1[r8]
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            r9 = r1
            android.net.Uri r9 = (android.net.Uri) r9
            com.google.android.exoplayer2.source.MediaSource[][] r1 = r10.adGroupMediaSources
            r3 = r1[r7]
            int r4 = r3.length
            if (r4 > r8) goto L42
            int r4 = r8 + 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            com.google.android.exoplayer2.source.MediaSource[] r3 = (com.google.android.exoplayer2.source.MediaSource[]) r3
            r1[r7] = r3
            com.google.android.exoplayer2.Timeline[][] r1 = r10.adGroupTimelines
            r3 = r1[r7]
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            com.google.android.exoplayer2.Timeline[] r3 = (com.google.android.exoplayer2.Timeline[]) r3
            r1[r7] = r3
        L42:
            com.google.android.exoplayer2.source.MediaSource[][] r1 = r10.adGroupMediaSources
            r1 = r1[r7]
            r1 = r1[r8]
            if (r1 != 0) goto L63
            com.google.android.exoplayer2.source.MediaSourceFactory r1 = r10.adMediaSourceFactory
            com.google.android.exoplayer2.source.MediaSource r1 = r1.createMediaSource(r9)
            com.google.android.exoplayer2.source.MediaSource[][] r3 = r10.adGroupMediaSources
            r3 = r3[r7]
            r3[r8] = r1
            java.util.Map<com.google.android.exoplayer2.source.MediaSource, java.util.List<com.google.android.exoplayer2.source.MaskingMediaPeriod>> r3 = r10.maskingMediaPeriodByAdMediaSource
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.put(r1, r4)
            r10.prepareChildSource(r11, r1)
        L63:
            com.google.android.exoplayer2.source.MaskingMediaPeriod r3 = new com.google.android.exoplayer2.source.MaskingMediaPeriod
            r4 = r12
            r5 = r13
            r2 = r1
            r1 = r3
            r3 = r11
            r1.<init>(r2, r3, r4, r5)
            r3 = r1
            r1 = r2
            com.google.android.exoplayer2.source.ads.AdsMediaSource$AdPrepareErrorListener r4 = new com.google.android.exoplayer2.source.ads.AdsMediaSource$AdPrepareErrorListener
            r4.<init>(r10, r9, r7, r8)
            r3.setPrepareErrorListener(r4)
            java.util.Map<com.google.android.exoplayer2.source.MediaSource, java.util.List<com.google.android.exoplayer2.source.MaskingMediaPeriod>> r4 = r10.maskingMediaPeriodByAdMediaSource
            java.lang.Object r1 = r4.get(r1)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L9d
            com.google.android.exoplayer2.Timeline[][] r0 = r10.adGroupTimelines
            r0 = r0[r7]
            r0 = r0[r8]
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.Timeline r0 = (com.google.android.exoplayer2.Timeline) r0
            r1 = 0
            java.lang.Object r0 = r0.getUidOfPeriod(r1)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            long r4 = r11.windowSequenceNumber
            r1.<init>(r0, r4)
            r3.createPeriod(r1)
            return r3
        L9d:
            r1.add(r3)
            return r3
        La1:
            com.google.android.exoplayer2.source.MaskingMediaPeriod r1 = new com.google.android.exoplayer2.source.MaskingMediaPeriod
            com.google.android.exoplayer2.source.MediaSource r0 = r10.contentMediaSource
            r2 = r1
            r1 = r0
            r0 = r2
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4)
            r0.createPeriod(r11)
            return r0
    }

    /* JADX INFO: renamed from: getMediaPeriodIdForChildMediaPeriodId, reason: avoid collision after fix types in other method */
    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId2(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            boolean r0 = r1.isAd()
            if (r0 == 0) goto L7
            return r1
        L7:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r1
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.getMediaPeriodIdForChildMediaPeriodId2(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.contentMediaSource
            java.lang.Object r0 = r0.getTag()
            return r0
    }

    /* JADX INFO: renamed from: onChildSourceInfoRefreshed, reason: avoid collision after fix types in other method */
    public void onChildSourceInfoRefreshed2(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSource r3, com.google.android.exoplayer2.Timeline r4) {
            r1 = this;
            boolean r0 = r2.isAd()
            if (r0 == 0) goto Le
            int r0 = r2.adGroupIndex
            int r2 = r2.adIndexInAdGroup
            r1.onAdSourceInfoRefreshed(r3, r0, r2, r4)
            return
        Le:
            r1.onContentSourceInfoRefreshed(r4)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ void onChildSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r1
            r0.onChildSourceInfoRefreshed2(r1, r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r3) {
            r2 = this;
            super.prepareSourceInternal(r3)
            com.google.android.exoplayer2.source.ads.AdsMediaSource$ComponentListener r3 = new com.google.android.exoplayer2.source.ads.AdsMediaSource$ComponentListener
            r3.<init>(r2)
            r2.componentListener = r3
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = com.google.android.exoplayer2.source.ads.AdsMediaSource.DUMMY_CONTENT_MEDIA_PERIOD_ID
            com.google.android.exoplayer2.source.MediaSource r1 = r2.contentMediaSource
            r2.prepareChildSource(r0, r1)
            android.os.Handler r0 = r2.mainHandler
            com.google.android.exoplayer2.source.ads.a r1 = new com.google.android.exoplayer2.source.ads.a
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            com.google.android.exoplayer2.source.MaskingMediaPeriod r2 = (com.google.android.exoplayer2.source.MaskingMediaPeriod) r2
            java.util.Map<com.google.android.exoplayer2.source.MediaSource, java.util.List<com.google.android.exoplayer2.source.MaskingMediaPeriod>> r1 = r1.maskingMediaPeriodByAdMediaSource
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L11
            r1.remove(r2)
        L11:
            r2.releasePeriod()
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r3 = this;
            super.releaseSourceInternal()
            com.google.android.exoplayer2.source.ads.AdsMediaSource$ComponentListener r0 = r3.componentListener
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.ads.AdsMediaSource$ComponentListener r0 = (com.google.android.exoplayer2.source.ads.AdsMediaSource.ComponentListener) r0
            r0.release()
            r0 = 0
            r3.componentListener = r0
            java.util.Map<com.google.android.exoplayer2.source.MediaSource, java.util.List<com.google.android.exoplayer2.source.MaskingMediaPeriod>> r1 = r3.maskingMediaPeriodByAdMediaSource
            r1.clear()
            r3.contentTimeline = r0
            r3.adPlaybackState = r0
            r0 = 0
            com.google.android.exoplayer2.source.MediaSource[][] r1 = new com.google.android.exoplayer2.source.MediaSource[r0][]
            r3.adGroupMediaSources = r1
            com.google.android.exoplayer2.Timeline[][] r0 = new com.google.android.exoplayer2.Timeline[r0][]
            r3.adGroupTimelines = r0
            android.os.Handler r0 = r3.mainHandler
            com.google.android.exoplayer2.source.ads.AdsLoader r3 = r3.adsLoader
            java.util.Objects.requireNonNull(r3)
            Sb.h5 r1 = new Sb.h5
            r2 = 4
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }
}
