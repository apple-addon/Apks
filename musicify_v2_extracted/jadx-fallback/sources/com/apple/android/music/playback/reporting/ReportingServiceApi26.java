package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;", "", "<init>", "()V", "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;", "event", "", "enqueueWork", "(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V", "sendNow", "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "ensureHelper", "()Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "LNj/C;", "dispatcher", "LNj/C;", "getDispatcher$annotations", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "helper", "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "LNj/r0;", "pendingSendJob", "LNj/r0;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportingServiceApi26 {
    public static final com.apple.android.music.playback.reporting.ReportingServiceApi26 INSTANCE = null;
    private static final java.lang.String TAG = null;
    private static final Nj.C dispatcher = null;
    private static com.apple.android.music.playback.reporting.PlayActivityHelper helper;
    private static Nj.InterfaceC1721r0 pendingSendJob;
    private static com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private static final Nj.G scope = null;

    /* JADX INFO: renamed from: com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1", f = "ReportingServiceApi26.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.playback.reporting.PlayActivityEvent $event;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1", f = "ReportingServiceApi26.kt", l = {51}, m = "invokeSuspend")
        public static final class C05491 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ com.apple.android.music.playback.reporting.PlayActivityHelper $pafHelper;
            int label;

            public C05491(com.apple.android.music.playback.reporting.PlayActivityHelper r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.reporting.ReportingServiceApi26.AnonymousClass1.C05491> r2) {
                    r0 = this;
                    r0.$pafHelper = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1 r1 = new com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1
                    com.apple.android.music.playback.reporting.PlayActivityHelper r0 = r0.$pafHelper
                    r1.<init>(r0, r2)
                    return r1
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1 r0 = (com.apple.android.music.playback.reporting.ReportingServiceApi26.AnonymousClass1.C05491) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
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
                    r2 = 1
                    r3 = 0
                    if (r1 == 0) goto L1a
                    if (r1 != r2) goto L12
                    p020ai.r.b(r7)     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                    goto L2c
                Le:
                    r6 = move-exception
                    goto L3d
                L10:
                    r6 = move-exception
                    goto L3c
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    p020ai.r.b(r7)
                    com.apple.android.music.playback.reporting.PlayActivityHelper r7 = r6.$pafHelper     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                    long r4 = r7.getPostFrequency()     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                    r6.label = r2     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                    java.lang.Object r6 = Nj.S.b(r4, r6)     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                    if (r6 != r0) goto L2c
                    return r0
                L2c:
                    com.apple.android.music.playback.reporting.ReportingServiceApi26 r6 = com.apple.android.music.playback.reporting.ReportingServiceApi26.INSTANCE     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                    com.apple.android.music.playback.reporting.ReportingServiceApi26.access$sendNow(r6)     // Catch: java.lang.Throwable -> Le java.util.concurrent.CancellationException -> L10 java.lang.Exception -> L35
                L31:
                    com.apple.android.music.playback.reporting.ReportingServiceApi26.access$setPendingSendJob$p(r3)
                    goto L39
                L35:
                    com.apple.android.music.playback.reporting.ReportingServiceApi26.access$getTAG$p()     // Catch: java.lang.Throwable -> Le
                    goto L31
                L39:
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
                L3c:
                    throw r6     // Catch: java.lang.Throwable -> Le
                L3d:
                    com.apple.android.music.playback.reporting.ReportingServiceApi26.access$setPendingSendJob$p(r3)
                    throw r6
            }
        }

        public AnonymousClass1(com.apple.android.music.playback.reporting.PlayActivityEvent r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.reporting.ReportingServiceApi26.AnonymousClass1> r2) {
                r0 = this;
                r0.$event = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1 r1 = new com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1
                com.apple.android.music.playback.reporting.PlayActivityEvent r0 = r0.$event
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1 r0 = (com.apple.android.music.playback.reporting.ReportingServiceApi26.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r2.label
                if (r0 != 0) goto L55
                p020ai.r.b(r3)
                com.apple.android.music.playback.reporting.ReportingServiceApi26 r3 = com.apple.android.music.playback.reporting.ReportingServiceApi26.INSTANCE     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                com.apple.android.music.playback.reporting.PlayActivityHelper r0 = com.apple.android.music.playback.reporting.ReportingServiceApi26.access$ensureHelper(r3)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                com.apple.android.music.playback.reporting.PlayActivityEvent r1 = r2.$event     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                r0.recordEvent(r1)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                com.apple.android.music.playback.reporting.PlayActivityEvent r2 = r2.$event     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                boolean r2 = r0.shouldSendEventsNow(r2)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                r1 = 0
                if (r2 == 0) goto L2d
                Nj.r0 r2 = com.apple.android.music.playback.reporting.ReportingServiceApi26.access$getPendingSendJob$p()     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                if (r2 == 0) goto L26
                r2.a(r1)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
            L26:
                com.apple.android.music.playback.reporting.ReportingServiceApi26.access$setPendingSendJob$p(r1)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                com.apple.android.music.playback.reporting.ReportingServiceApi26.access$sendNow(r3)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                goto L50
            L2d:
                Nj.r0 r2 = com.apple.android.music.playback.reporting.ReportingServiceApi26.access$getPendingSendJob$p()     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                if (r2 == 0) goto L3b
                boolean r2 = r2.isActive()     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                r3 = 1
                if (r2 != r3) goto L3b
                goto L50
            L3b:
                Nj.G r2 = com.apple.android.music.playback.reporting.ReportingServiceApi26.access$getScope$p()     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1 r3 = new com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                r3.<init>(r0, r1)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                r0 = 3
                Nj.J0 r2 = Nj.C1699g.c(r2, r1, r1, r3, r0)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                com.apple.android.music.playback.reporting.ReportingServiceApi26.access$setPendingSendJob$p(r2)     // Catch: java.lang.Exception -> L4d java.util.concurrent.CancellationException -> L53
                goto L50
            L4d:
                com.apple.android.music.playback.reporting.ReportingServiceApi26.access$getTAG$p()
            L50:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L53:
                r2 = move-exception
                throw r2
            L55:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
        }
    }

    static {
            com.apple.android.music.playback.reporting.ReportingServiceApi26 r0 = new com.apple.android.music.playback.reporting.ReportingServiceApi26
            r0.<init>()
            com.apple.android.music.playback.reporting.ReportingServiceApi26.INSTANCE = r0
            java.lang.String r0 = "ReportingServiceApi26"
            com.apple.android.music.playback.reporting.ReportingServiceApi26.TAG = r0
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            r1 = 0
            r2 = 1
            Nj.C r0 = r0.v0(r2, r1)
            com.apple.android.music.playback.reporting.ReportingServiceApi26.dispatcher = r0
            Nj.L0 r1 = Gj.p.c()
            ei.e r0 = ei.e.a.C0675a.c(r1, r0)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.playback.reporting.ReportingServiceApi26$special$$inlined$CoroutineExceptionHandler$1 r2 = new com.apple.android.music.playback.reporting.ReportingServiceApi26$special$$inlined$CoroutineExceptionHandler$1
            r2.<init>(r1)
            ei.e r0 = r0.plus(r2)
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.playback.reporting.ReportingServiceApi26.scope = r0
            return
    }

    private ReportingServiceApi26() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.reporting.PlayActivityHelper access$ensureHelper(com.apple.android.music.playback.reporting.ReportingServiceApi26 r0) {
            com.apple.android.music.playback.reporting.PlayActivityHelper r0 = r0.ensureHelper()
            return r0
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$getPendingSendJob$p() {
            Nj.r0 r0 = com.apple.android.music.playback.reporting.ReportingServiceApi26.pendingSendJob
            return r0
    }

    public static final /* synthetic */ Nj.G access$getScope$p() {
            Nj.G r0 = com.apple.android.music.playback.reporting.ReportingServiceApi26.scope
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p() {
            java.lang.String r0 = com.apple.android.music.playback.reporting.ReportingServiceApi26.TAG
            return r0
    }

    public static final /* synthetic */ void access$sendNow(com.apple.android.music.playback.reporting.ReportingServiceApi26 r0) {
            r0.sendNow()
            return
    }

    public static final /* synthetic */ void access$setPendingSendJob$p(Nj.InterfaceC1721r0 r0) {
            com.apple.android.music.playback.reporting.ReportingServiceApi26.pendingSendJob = r0
            return
    }

    public static final void enqueueWork(com.apple.android.music.playback.reporting.PlayActivityEvent r3) {
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r3, r0)
            Nj.G r0 = com.apple.android.music.playback.reporting.ReportingServiceApi26.scope
            com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1 r1 = new com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final com.apple.android.music.playback.reporting.PlayActivityHelper ensureHelper() {
            r1 = this;
            com.apple.android.music.playback.reporting.PlayActivityHelper r1 = com.apple.android.music.playback.reporting.ReportingServiceApi26.helper
            if (r1 == 0) goto L5
            return r1
        L5:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            com.apple.android.music.playback.reporting.PlayActivityHelper r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper
            r0.<init>(r1)
            com.apple.android.music.playback.reporting.ReportingServiceApi26.playerContext = r1
            com.apple.android.music.playback.reporting.ReportingServiceApi26.helper = r0
            return r0
    }

    private static /* synthetic */ void getDispatcher$annotations() {
            return
    }

    private final void sendNow() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.reporting.ReportingServiceApi26.playerContext
            if (r1 != 0) goto L5
            goto L13
        L5:
            com.apple.android.music.playback.reporting.PlayActivityHelper r0 = com.apple.android.music.playback.reporting.ReportingServiceApi26.helper
            if (r0 != 0) goto La
            goto L13
        La:
            boolean r1 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r1 == 0) goto L13
            r0.sendEvents()
        L13:
            return
    }
}
