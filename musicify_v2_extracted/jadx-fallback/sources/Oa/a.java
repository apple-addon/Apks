package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1", f = "AmsDebugUtils.kt", l = {21, 23, 34}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f14882b;

    /* JADX INFO: renamed from: Oa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1$1", f = "AmsDebugUtils.kt", l = {}, m = "invokeSuspend")
    public static final class C0150a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f14883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.mediaservices.amsfacade.ErrorCode f14884b;

        public C0150a(android.content.Context r1, com.apple.mediaservices.amsfacade.ErrorCode r2, kotlin.coroutines.Continuation<? super Oa.a.C0150a> r3) {
                r0 = this;
                r0.f14883a = r1
                r0.f14884b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Oa.a$a r2 = new Oa.a$a
                android.content.Context r0 = r1.f14883a
                com.apple.mediaservices.amsfacade.ErrorCode r1 = r1.f14884b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Oa.a$a r0 = (Oa.a.C0150a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.mediaservices.amsfacade.ErrorCode r4 = r3.f14884b
                com.apple.mediaservices.amsfacade.Error r0 = r4.getValue()
                java.lang.Integer r4 = r4.getServerCode()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "AMS HeartBeat: "
                r1.<init>(r2)
                r1.append(r0)
                java.lang.String r0 = " (server="
                r1.append(r0)
                r1.append(r4)
                java.lang.String r4 = ")"
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0 = 1
                android.content.Context r3 = r3.f14883a
                android.widget.Toast r3 = android.widget.Toast.makeText(r3, r4, r0)
                r3.show()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1$2", f = "AmsDebugUtils.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f14885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Exception f14886b;

        public b(android.content.Context r1, java.lang.Exception r2, kotlin.coroutines.Continuation<? super Oa.a.b> r3) {
                r0 = this;
                r0.f14885a = r1
                r0.f14886b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Oa.a$b r2 = new Oa.a$b
                android.content.Context r0 = r1.f14885a
                java.lang.Exception r1 = r1.f14886b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Oa.a$b r0 = (Oa.a.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Exception r3 = r2.f14886b
                java.lang.String r3 = r3.getMessage()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AMS HeartBeat failed: "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r0 = 1
                android.content.Context r2 = r2.f14885a
                android.widget.Toast r2 = android.widget.Toast.makeText(r2, r3, r0)
                r2.show()
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public a(android.content.Context r1, kotlin.coroutines.Continuation<? super Oa.a> r2) {
            r0 = this;
            r0.f14882b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Oa.a r1 = new Oa.a
            android.content.Context r0 = r0.f14882b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Oa.a r0 = (Oa.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f14881a
            r2 = 0
            android.content.Context r3 = r7.f14882b
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L24
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L16
            p020ai.r.b(r8)
            goto L61
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            goto L61
        L22:
            r8 = move-exception
            goto L4f
        L24:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            goto L38
        L28:
            p020ai.r.b(r8)
            com.apple.mediaservices.amsfacade.AmsApi r8 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            r7.f14881a = r6     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            java.lang.Object r8 = r8.performHeartBeat(r7)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            if (r8 != r0) goto L38
            goto L60
        L38:
            com.apple.mediaservices.amsfacade.ErrorCode r8 = (com.apple.mediaservices.amsfacade.ErrorCode) r8     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            java.util.Objects.toString(r8)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            Oj.e r1 = Uj.q.f22955a     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            Oa.a$a r6 = new Oa.a$a     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            r6.<init>(r3, r8, r2)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            r7.f14881a = r5     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            java.lang.Object r7 = Nj.C1699g.f(r1, r6, r7)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L64
            if (r7 != r0) goto L61
            goto L60
        L4f:
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oa.a$b r5 = new Oa.a$b
            r5.<init>(r3, r8, r2)
            r7.f14881a = r4
            java.lang.Object r7 = Nj.C1699g.f(r1, r5, r7)
            if (r7 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L64:
            r7 = move-exception
            throw r7
    }
}
