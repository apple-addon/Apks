package com.apple.android.music.playback.player.recorder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;", "", "<init>", "()V", "getPostFrequency", "", "getPostFrequencyKT", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldPostAllPlayStartEvents", "", "shouldPostAllPlayStartEventsKT", "getFeedRequestPostUrl", "", "getFeedRequestPostUrlKT", "sendEventData", "eventData", "", "sendEventDataKT", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayActivityEventRecorder {
    public static final com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.Companion Companion = null;
    private static final long DEFAULT_POST_FREQUENCY_MS = 90000;
    private static final java.lang.String FEED_REQUEST_POST_URL_KEY = "play-activity-feed-request-post-url";
    private static final java.lang.String POST_ALL_PLAY_STARTS_KEY = "play-activity-feed-post-all-play-starts";
    private static final java.lang.String POST_FREQUENCY_KEY = "play-activity-feed-post-frequency";
    private static final java.lang.String TAG = "SVPlayActivityEventRecorder";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$Companion;", "", "<init>", "()V", "TAG", "", "DEFAULT_POST_FREQUENCY_MS", "", "POST_FREQUENCY_KEY", "POST_ALL_PLAY_STARTS_KEY", "FEED_REQUEST_POST_URL_KEY", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1", f = "PlayActivityEventRecorder.kt", l = {88}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public AnonymousClass1(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r4 = r3.this$0
                r3.label = r2
                java.lang.Object r3 = r4.getFeedRequestPostUrlKT(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrlKT$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", f = "PlayActivityEventRecorder.kt", l = {98}, m = "getFeedRequestPostUrlKT")
    public static final class C38671 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public C38671(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38671> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r2 = r1.this$0
                java.lang.Object r1 = r2.getFeedRequestPostUrlKT(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)J"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1", f = "PlayActivityEventRecorder.kt", l = {40}, m = "invokeSuspend")
    public static final class C38681 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Long>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public C38681(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38681> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38681) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r4 = r3.this$0
                r3.label = r2
                java.lang.Object r3 = r4.getPostFrequencyKT(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequencyKT$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", f = "PlayActivityEventRecorder.kt", l = {52}, m = "getPostFrequencyKT")
    public static final class C38691 extends p150gi.c {
        long J$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public C38691(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38691> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r2 = r1.this$0
                java.lang.Object r1 = r2.getPostFrequencyKT(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1", f = "PlayActivityEventRecorder.kt", l = {111}, m = "invokeSuspend")
    public static final class C38701 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.Object> $eventData;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public C38701(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38701> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$eventData = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1 r2 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r0 = r1.this$0
                java.util.Map<java.lang.String, java.lang.Object> r1 = r1.$eventData
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38701) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r4 = r3.this$0
                java.util.Map<java.lang.String, java.lang.Object> r1 = r3.$eventData
                r3.label = r2
                java.lang.Object r3 = r4.sendEventDataKT(r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2", f = "PlayActivityEventRecorder.kt", l = {127, 146}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.Object> $eventData;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public AnonymousClass2(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.AnonymousClass2> r3) {
                r0 = this;
                r0.$eventData = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2 r2 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2
                java.util.Map<java.lang.String, java.lang.Object> r0 = r1.$eventData
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1 = r1.this$0
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r6 = r6.L$0
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse$Companion r6 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse.Companion) r6
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                goto L90
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                p020ai.r.b(r7)
                goto L3a
            L21:
                p020ai.r.b(r7)
                java.util.Map<java.lang.String, java.lang.Object> r7 = r6.$eventData
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L2f
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                return r6
            L2f:
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r7 = r6.this$0
                r6.label = r3
                java.lang.Object r7 = r7.getFeedRequestPostUrlKT(r6)
                if (r7 != r0) goto L3a
                goto L8e
            L3a:
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto La1
                int r1 = r7.length()
                if (r1 != 0) goto L45
                goto La1
            L45:
                com.apple.android.music.storeapi.bplist.a r1 = new com.apple.android.music.storeapi.bplist.a
                r1.<init>()
                java.util.Map<java.lang.String, java.lang.Object> r3 = r6.$eventData
                r1.a(r3)
                byte[] r1 = com.apple.android.music.storeapi.bplist.c.h(r1)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse$Companion r3 = com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse.Companion     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                tb.c$a r4 = new tb.c$a     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r4.<init>()     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r4.e(r5)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r4.f(r7)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                java.lang.String r7 = "Content-Type"
                java.lang.String r5 = "application/x-apple-plist"
                r4.c(r7, r5)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                java.lang.String r7 = "X-Guid"
                P8.a r5 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                com.apple.android.music.foothill.impl.d r5 = r5.a()     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                java.lang.String r5 = r5.a()     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r4.c(r7, r5)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r4.b(r1)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                tb.b r7 = r4.a()     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r6.L$0 = r3     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                r6.label = r2     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                java.lang.Object r7 = p400tb.c.a(r7, r6)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                if (r7 != r0) goto L8f
            L8e:
                return r0
            L8f:
                r6 = r3
            L90:
                tb.f r7 = (p400tb.f) r7     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                boolean r6 = r6.toEventRecorderResponse(r7)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L9b java.io.IOException -> L9e
                return r6
            L9b:
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                return r6
            L9e:
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                return r6
            La1:
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1", f = "PlayActivityEventRecorder.kt", l = {66}, m = "invokeSuspend")
    public static final class C38711 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public C38711(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38711> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38711) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r4 = r3.this$0
                r3.label = r2
                java.lang.Object r3 = r4.shouldPostAllPlayStartEventsKT(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", f = "PlayActivityEventRecorder.kt", l = {76}, m = "shouldPostAllPlayStartEventsKT")
    public static final class C38721 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder this$0;

        public C38721(com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38721> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r2 = r1.this$0
                java.lang.Object r1 = r2.shouldPostAllPlayStartEventsKT(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$Companion r0 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.Companion = r0
            return
    }

    public PlayActivityEventRecorder() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getFeedRequestPostUrl() {
            r3 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.d(r0, r1)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L1b
            java.lang.String r3 = ""
        L1b:
            return r3
    }

    public final java.lang.Object getFeedRequestPostUrlKT(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38671
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrlKT$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrlKT$1 r0 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrlKT$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L28
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L4e
            goto L41
        L28:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L30:
            p020ai.r.b(r4)
            lb.b r4 = D1.v.e()     // Catch: java.lang.Exception -> L4e
            r0.label = r3     // Catch: java.lang.Exception -> L4e
            r1 = 3
            java.lang.Object r4 = p243lb.b.b(r4, r2, r0, r1)     // Catch: java.lang.Exception -> L4e
            if (r4 != r5) goto L41
            return r5
        L41:
            com.apple.android.music.storeapi.model.Bag r4 = (com.apple.android.music.storeapi.model.Bag) r4     // Catch: java.lang.Exception -> L4e
            java.lang.String r5 = ""
            java.lang.String r0 = "play-activity-feed-request-post-url"
            java.lang.Object r4 = r4.valueFromPath(r5, r0)     // Catch: java.lang.Exception -> L4e
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L4e
            return r4
        L4e:
            return r2
    }

    public final long getPostFrequency() {
            r3 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.d(r0, r1)
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            return r0
    }

    public final java.lang.Object getPostFrequencyKT(kotlin.coroutines.Continuation<? super java.lang.Long> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38691
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequencyKT$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequencyKT$1 r0 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequencyKT$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            long r0 = r0.J$0
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L29
            goto L4b
        L29:
            r5 = move-exception
            goto L69
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r5)
            r3 = 90000(0x15f90, double:4.4466E-319)
            lb.b r5 = D1.v.e()     // Catch: java.lang.Exception -> L67
            r0.J$0 = r3     // Catch: java.lang.Exception -> L67
            r0.label = r2     // Catch: java.lang.Exception -> L67
            r1 = 0
            r2 = 3
            java.lang.Object r5 = p243lb.b.b(r5, r1, r0, r2)     // Catch: java.lang.Exception -> L67
            if (r5 != r6) goto L4a
            return r6
        L4a:
            r0 = r3
        L4b:
            com.apple.android.music.storeapi.model.Bag r5 = (com.apple.android.music.storeapi.model.Bag) r5     // Catch: java.lang.Exception -> L29
            java.lang.Double r6 = new java.lang.Double     // Catch: java.lang.Exception -> L29
            r2 = 0
            r6.<init>(r2)     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = "play-activity-feed-post-frequency"
            java.lang.Object r5 = r5.valueFromPath(r6, r2)     // Catch: java.lang.Exception -> L29
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Exception -> L29
            double r5 = r5.doubleValue()     // Catch: java.lang.Exception -> L29
            long r5 = (long) r5
            r0 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r0
            goto L6d
        L65:
            r0 = r3
            goto L69
        L67:
            r5 = move-exception
            goto L65
        L69:
            r5.toString()
            r5 = r0
        L6d:
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r5)
            return r0
    }

    public final boolean sendEventData(java.util.Map<java.lang.String, ? extends java.lang.Object> r4) {
            r3 = this;
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1
            r2 = 0
            r1.<init>(r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.d(r0, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    public final java.lang.Object sendEventDataKT(java.util.Map<java.lang.String, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2
            r2 = 0
            r1.<init>(r4, r3, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r5)
            return r3
    }

    public final boolean shouldPostAllPlayStartEvents() {
            r3 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1 r1 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.d(r0, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            if (r3 == 0) goto L1e
            boolean r3 = r3.booleanValue()
            return r3
        L1e:
            r3 = 0
            return r3
    }

    public final java.lang.Object shouldPostAllPlayStartEventsKT(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38721
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1 r0 = (com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder.C38721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1 r0 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L28
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L51
            goto L41
        L28:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L30:
            p020ai.r.b(r4)
            lb.b r4 = D1.v.e()     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            r1 = 3
            java.lang.Object r4 = p243lb.b.b(r4, r2, r0, r1)     // Catch: java.lang.Exception -> L51
            if (r4 != r5) goto L41
            return r5
        L41:
            com.apple.android.music.storeapi.model.Bag r4 = (com.apple.android.music.storeapi.model.Bag) r4     // Catch: java.lang.Exception -> L51
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = "play-activity-feed-post-all-play-starts"
            java.lang.Object r4 = r4.valueFromPath(r5, r0)     // Catch: java.lang.Exception -> L51
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Exception -> L51
            r4.booleanValue()     // Catch: java.lang.Exception -> L51
            return r4
        L51:
            return r2
    }
}
