package H7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6137d;

    /* JADX INFO: renamed from: H7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.carrier.CarrierRxBridge$carrierCheckSingle$$inlined$singleFromCoroutine$1$1", f = "CarrierRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class C0064a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f6139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f6140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f6141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f6142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f6143f;

        public C0064a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                r0 = this;
                r0.f6139b = r1
                r0.f6140c = r3
                r0.f6141d = r4
                r0.f6142e = r5
                r0.f6143f = r6
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                H7.a$a r0 = new H7.a$a
                java.lang.String r5 = r7.f6142e
                Mh.a$a r1 = r7.f6139b
                java.lang.String r3 = r7.f6140c
                java.lang.String r4 = r7.f6141d
                java.lang.String r6 = r7.f6143f
                r2 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                H7.a$a r0 = (H7.a.C0064a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f6138a
                Mh.a$a r2 = r6.f6139b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                goto L30
            Lf:
                r6 = move-exception
                goto L3a
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                p020ai.r.b(r7)
                D1.v.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                java.lang.String r7 = r6.f6140c     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                java.lang.String r1 = r6.f6141d     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                java.lang.String r4 = r6.f6142e     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                java.lang.String r5 = r6.f6143f     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                r6.f6138a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                java.lang.Object r7 = Cb.e.a(r7, r1, r4, r5, r6)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                if (r7 != r0) goto L30
                return r0
            L30:
                boolean r6 = r2.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                if (r6 != 0) goto L43
                r2.a(r7)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L43
                goto L43
            L3a:
                boolean r7 = r2.e()
                if (r7 != 0) goto L43
                r2.c(r6)
            L43:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f6144a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f6144a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f6144a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f6134a = r1
            r0.f6135b = r2
            r0.f6136c = r3
            r0.f6137d = r4
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r9) {
            r8 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            H7.a$a r1 = new H7.a$a
            java.lang.String r6 = r8.f6136c
            r2 = r9
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r3 = 0
            java.lang.String r4 = r8.f6134a
            java.lang.String r5 = r8.f6135b
            java.lang.String r7 = r8.f6137d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8 = 3
            r9 = 0
            Nj.J0 r8 = Nj.C1699g.c(r0, r9, r9, r1, r8)
            H7.a$b r9 = new H7.a$b
            r9.<init>(r8)
            r2.b(r9)
            return
    }
}
