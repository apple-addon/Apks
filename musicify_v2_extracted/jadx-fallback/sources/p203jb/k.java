package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends android.net.ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.net.ConnectivityManager f61058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p203jb.j f61059b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.BagOperationCoordinator$retryBagFetchWhenNetworkAvailable$1$onAvailable$1", f = "BagOperationCoordinator.kt", l = {232}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p203jb.j f61061b;

        public a(p203jb.j r1, kotlin.coroutines.Continuation<? super jb.k.a> r2) {
                r0 = this;
                r0.f61061b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                jb.k$a r1 = new jb.k$a
                jb.j r0 = r0.f61061b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                jb.k$a r0 = (jb.k.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f61060a
                jb.j r2 = r4.f61061b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L27
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                lb.b$a r5 = lb.b.a.IgnoresCache     // Catch: java.lang.Exception -> L27
                r4.f61060a = r3     // Catch: java.lang.Exception -> L27
                jb.j$a r1 = jb.j.a.f61057V2     // Catch: java.lang.Exception -> L27
                java.lang.Object r4 = r2.a(r5, r1, r4)     // Catch: java.lang.Exception -> L27
                if (r4 != r0) goto L2b
                return r0
            L27:
                r4 = move-exception
                r4.getMessage()
            L2b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public k(android.net.ConnectivityManager r1, p203jb.j r2) {
            r0 = this;
            r0.f61058a = r1
            r0.f61059b = r2
            r0.<init>()
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(android.net.Network r3) {
            r2 = this;
            java.lang.String r0 = "network"
            kotlin.jvm.internal.l.g(r3, r0)
            android.net.ConnectivityManager r3 = r2.f61058a
            r3.unregisterNetworkCallback(r2)
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r3 = r3.d()
            com.apple.android.music.storeapi.model.BagConfig r3 = r3.lastBagConfig()
            jb.j r2 = r2.f61059b
            if (r3 == 0) goto L1b
            return
        L1b:
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Uj.d r3 = Nj.H.a(r3)
            jb.k$a r0 = new jb.k$a
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }
}
