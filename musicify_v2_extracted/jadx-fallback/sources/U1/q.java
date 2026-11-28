package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements U1.p, p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U1.n f21817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.os.Handler f21818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M0.t f21819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U1.q.c f21821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f21822f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<p252m1.Z> f21823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U1.q f21824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U1.G f21825c;

        public a(java.util.List<? extends p252m1.Z> r1, U1.q r2, U1.G r3) {
                r0 = this;
                r0.f21823a = r1
                r0.f21824b = r2
                r0.f21825c = r3
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r8 = this;
                java.util.List<m1.Z> r0 = r8.f21823a
                int r1 = r0.size()
                r2 = 0
            L7:
                U1.q r3 = r8.f21824b
                if (r2 >= r1) goto L3b
                java.lang.Object r4 = r0.get(r2)
                m1.Z r4 = (p252m1.Z) r4
                java.lang.Object r4 = r4.d()
                boolean r5 = r4 instanceof U1.m
                if (r5 == 0) goto L1c
                U1.m r4 = (U1.m) r4
                goto L1d
            L1c:
                r4 = 0
            L1d:
                if (r4 == 0) goto L33
                U1.n r5 = r3.f21817a
                U1.g r6 = r4.f21808a
                Y1.f r5 = r5.b(r6)
                U1.f r7 = new U1.f
                java.lang.Object r6 = r6.f21792c
                r7.<init>(r6, r5)
                oi.l<U1.f, kotlin.Unit> r5 = r4.f21809b
                r5.invoke(r7)
            L33:
                java.util.ArrayList r3 = r3.f21822f
                r3.add(r4)
                int r2 = r2 + 1
                goto L7
            L3b:
                U1.n r0 = r3.f21817a
                U1.G r8 = r8.f21825c
                r0.a(r8)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<p308oi.a<? extends kotlin.Unit>, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.q f21826a;

        public b(U1.q r1) {
                r0 = this;
                r0.f21826a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p308oi.a<? extends kotlin.Unit> r3) {
                r2 = this;
                oi.a r3 = (p308oi.a) r3
                android.os.Looper r0 = android.os.Looper.myLooper()
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L14
                r3.invoke()
                goto L2e
            L14:
                U1.q r2 = r2.f21826a
                android.os.Handler r0 = r2.f21818b
                if (r0 != 0) goto L25
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                r2.f21818b = r0
            L25:
                U1.r r2 = new U1.r
                r1 = 0
                r2.<init>(r3, r1)
                r0.post(r2)
            L2e:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<kotlin.Unit, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.q f21827a;

        public c(U1.q r1) {
                r0 = this;
                r0.f21827a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(kotlin.Unit r1) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                U1.q r0 = r0.f21827a
                r1 = 1
                r0.f21820d = r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public q(U1.n r2) {
            r1 = this;
            r1.<init>()
            r1.f21817a = r2
            M0.t r2 = new M0.t
            U1.q$b r0 = new U1.q$b
            r0.<init>(r1)
            r2.<init>(r0)
            r1.f21819c = r2
            r2 = 1
            r1.f21820d = r2
            U1.q$c r2 = new U1.q$c
            r2.<init>(r1)
            r1.f21821e = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21822f = r2
            return
    }

    @Override // U1.p
    public final boolean a(java.util.List<? extends p252m1.Z> r6) {
            r5 = this;
            boolean r0 = r5.f21820d
            if (r0 != 0) goto L3a
            int r0 = r6.size()
            java.util.ArrayList r5 = r5.f21822f
            int r1 = r5.size()
            if (r0 == r1) goto L11
            goto L3a
        L11:
            int r0 = r6.size()
            r1 = 0
            r2 = r1
        L17:
            if (r2 >= r0) goto L39
            java.lang.Object r3 = r6.get(r2)
            m1.Z r3 = (p252m1.Z) r3
            java.lang.Object r3 = r3.d()
            boolean r4 = r3 instanceof U1.m
            if (r4 == 0) goto L2a
            U1.m r3 = (U1.m) r3
            goto L2b
        L2a:
            r3 = 0
        L2b:
            java.lang.Object r4 = r5.get(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L36
            goto L3a
        L36:
            int r2 = r2 + 1
            goto L17
        L39:
            return r1
        L3a:
            r5 = 1
            return r5
    }

    @Override // U1.p
    public final void b(U1.G r3, java.util.List<? extends p252m1.Z> r4) {
            r2 = this;
            java.util.ArrayList r0 = r2.f21822f
            r0.clear()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            U1.q$a r1 = new U1.q$a
            r1.<init>(r4, r2, r3)
            M0.t r3 = r2.f21819c
            U1.q$c r4 = r2.f21821e
            r3.c(r0, r4, r1)
            r3 = 0
            r2.f21820d = r3
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r0 = this;
            M0.t r0 = r0.f21819c
            r0.d()
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r0 = this;
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r1 = this;
            M0.t r1 = r1.f21819c
            J4.o3 r0 = r1.f11931h
            if (r0 == 0) goto L9
            r0.dispose()
        L9:
            r1.a()
            return
    }
}
