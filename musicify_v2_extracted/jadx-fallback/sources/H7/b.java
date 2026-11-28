package H7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6146b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.carrier.CarrierRxBridge$carrierSoapRequestSingle$$inlined$singleFromCoroutine$1$1", f = "CarrierRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f6148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f6149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f6150d;

        public a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.f6148b = r1
                r0.f6149c = r3
                r0.f6150d = r4
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                H7.b$a r3 = new H7.b$a
                java.lang.String r0 = r2.f6149c
                java.lang.String r1 = r2.f6150d
                Mh.a$a r2 = r2.f6148b
                r3.<init>(r2, r4, r0, r1)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                H7.b$a r0 = (H7.b.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f6147a
                Mh.a$a r2 = r4.f6148b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                goto L2c
            Lf:
                r4 = move-exception
                goto L36
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                D1.v.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                java.lang.String r5 = r4.f6149c     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                java.lang.String r1 = r4.f6150d     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                r4.f6147a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                java.lang.Object r5 = Cb.e.b(r5, r1, r4)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                if (r5 != r0) goto L2c
                return r0
            L2c:
                boolean r4 = r2.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                if (r4 != 0) goto L3f
                r2.a(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3f
                goto L3f
            L36:
                boolean r5 = r2.e()
                if (r5 != 0) goto L3f
                r2.c(r4)
            L3f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: H7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0065b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f6151a;

        public C0065b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f6151a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f6151a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public b(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f6145a = r1
            r0.f6146b = r2
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r5) {
            r4 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            H7.b$a r1 = new H7.b$a
            java.lang.String r2 = r4.f6145a
            java.lang.String r4 = r4.f6146b
            Mh.a$a r5 = (Mh.a.C0120a) r5
            r3 = 0
            r1.<init>(r5, r3, r2, r4)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r3, r3, r1, r4)
            H7.b$b r0 = new H7.b$b
            r0.<init>(r4)
            r5.b(r0)
            return
    }
}
