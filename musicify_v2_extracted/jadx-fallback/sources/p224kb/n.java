package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62747a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.NotificationsRxBridge$restoreInAppNotificationsSingle$$inlined$singleFromCoroutine$1$1", f = "NotificationsRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62750c;

        public a(Mh.a.C0120a r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r1 = this;
                com.google.gson.Gson r0 = p224kb.q.f62764a
                r1.f62749b = r2
                r1.f62750c = r3
                r2 = 2
                r1.<init>(r2, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                kb.n$a r3 = new kb.n$a
                java.lang.String r0 = r2.f62750c
                Mh.a$a r2 = r2.f62749b
                com.google.gson.Gson r1 = p224kb.q.f62764a
                r3.<init>(r2, r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.n$a r0 = (kb.n.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f62748a
                Mh.a$a r2 = r4.f62749b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                goto L2a
            Lf:
                r4 = move-exception
                goto L3e
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                D1.v.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                java.lang.String r5 = r4.f62750c     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                r4.f62748a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                java.lang.Object r5 = Gb.e.b(r5, r4)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                if (r5 != r0) goto L2a
                return r0
            L2a:
                java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                com.google.gson.Gson r4 = p224kb.q.f62764a     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                java.lang.Class<com.apple.android.music.model.notifications.InAppSyncResponse> r0 = com.apple.android.music.model.notifications.InAppSyncResponse.class
                java.lang.Object r4 = r4.fromJson(r5, r0)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                boolean r5 = r2.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                if (r5 != 0) goto L47
                r2.a(r4)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L47
                goto L47
            L3e:
                boolean r5 = r2.e()
                if (r5 != 0) goto L47
                r2.c(r4)
            L47:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62751a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62751a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62751a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public n(java.lang.String r2) {
            r1 = this;
            com.google.gson.Gson r0 = p224kb.q.f62764a
            r1.<init>()
            r1.f62747a = r2
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.n$a r1 = new kb.n$a
            com.google.gson.Gson r2 = p224kb.q.f62764a
            java.lang.String r3 = r3.f62747a
            Mh.a$a r4 = (Mh.a.C0120a) r4
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            kb.n$b r0 = new kb.n$b
            r0.<init>(r3)
            r4.b(r0)
            return
    }
}
