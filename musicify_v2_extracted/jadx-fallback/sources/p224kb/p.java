package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f62757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62758b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.NotificationsRxBridge$syncInAppNotificationsSingle$$inlined$singleFromCoroutine$1$1", f = "NotificationsRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f62761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62762d;

        public a(Mh.a.C0120a r2, kotlin.coroutines.Continuation r3, long r4, java.lang.String r6) {
                r1 = this;
                com.google.gson.Gson r0 = p224kb.q.f62764a
                r1.f62760b = r2
                r1.f62761c = r4
                r1.f62762d = r6
                r2 = 2
                r1.<init>(r2, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                kb.p$a r0 = new kb.p$a
                java.lang.String r5 = r6.f62762d
                Mh.a$a r1 = r6.f62760b
                com.google.gson.Gson r7 = p224kb.q.f62764a
                long r3 = r6.f62761c
                r2 = r8
                r0.<init>(r1, r2, r3, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.p$a r0 = (kb.p.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f62759a
                Mh.a$a r2 = r6.f62760b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                goto L2c
            Lf:
                r6 = move-exception
                goto L40
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                p020ai.r.b(r7)
                D1.v.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                long r4 = r6.f62761c     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                java.lang.String r7 = r6.f62762d     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                r6.f62759a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                java.lang.Object r7 = Gb.e.d(r4, r6, r7)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                if (r7 != r0) goto L2c
                return r0
            L2c:
                java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                com.google.gson.Gson r6 = p224kb.q.f62764a     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                java.lang.Class<com.apple.android.music.model.notifications.InAppSyncResponse> r0 = com.apple.android.music.model.notifications.InAppSyncResponse.class
                java.lang.Object r6 = r6.fromJson(r7, r0)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                boolean r7 = r2.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                if (r7 != 0) goto L49
                r2.a(r6)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L49
                goto L49
            L40:
                boolean r7 = r2.e()
                if (r7 != 0) goto L49
                r2.c(r6)
            L49:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62763a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62763a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62763a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public p(long r2, java.lang.String r4) {
            r1 = this;
            com.google.gson.Gson r0 = p224kb.q.f62764a
            r1.<init>()
            r1.f62757a = r2
            r1.f62758b = r4
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r8) {
            r7 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.p$a r1 = new kb.p$a
            com.google.gson.Gson r2 = p224kb.q.f62764a
            java.lang.String r6 = r7.f62758b
            r2 = r8
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r3 = 0
            long r4 = r7.f62757a
            r1.<init>(r2, r3, r4, r6)
            r7 = 3
            r8 = 0
            Nj.J0 r7 = Nj.C1699g.c(r0, r8, r8, r1, r7)
            kb.p$b r8 = new kb.p$b
            r8.<init>(r7)
            r2.b(r8)
            return
    }
}
