package R0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends O0.i.c implements p291o1.L0, R0.k, p291o1.A, R0.l {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p308oi.l<R0.d, R0.k> f16296L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final R0.f f16297M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public R0.h f16298Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public R0.k f16299T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f16300U;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<R0.h, p291o1.K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R0.d f16301a;

        public a(R0.d r1) {
                r0 = this;
                r0.f16301a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final p291o1.K0 invoke(R0.h r2) {
                r1 = this;
                R0.h r2 = (R0.h) r2
                O0.i$c r0 = r2.f14367a
                boolean r0 = r0.f14366H
                if (r0 != 0) goto Lb
                o1.K0 r1 = p291o1.K0.SkipSubtreeAndContinueTraversal
                return r1
            Lb:
                R0.k r0 = r2.f16299T
                if (r0 == 0) goto L14
                R0.d r1 = r1.f16301a
                r0.B0(r1)
            L14:
                r1 = 0
                r2.f16299T = r1
                r2.f16298Q = r1
                o1.K0 r1 = p291o1.K0.ContinueTraversal
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<R0.h, p291o1.K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f16302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ R0.h f16303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ R0.d f16304c;

        public b(kotlin.jvm.internal.F r1, R0.h r2, R0.d r3) {
                r0 = this;
                r0.f16302a = r1
                r0.f16303b = r2
                r0.f16304c = r3
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final p291o1.K0 invoke(R0.h r4) {
                r3 = this;
                o1.L0 r4 = (p291o1.L0) r4
                r0 = r4
                R0.h r0 = (R0.h) r0
                R0.h r1 = r3.f16303b
                o1.q0 r1 = p291o1.C5571k.h(r1)
                R0.e r1 = r1.getDragAndDropManager()
                boolean r1 = r1.b(r0)
                if (r1 == 0) goto L28
                R0.d r1 = r3.f16304c
                long r1 = H1.a.k(r1)
                boolean r0 = R0.j.a(r0, r1)
                if (r0 == 0) goto L28
                kotlin.jvm.internal.F r3 = r3.f16302a
                r3.f62969a = r4
                o1.K0 r3 = p291o1.K0.CancelTraversal
                return r3
            L28:
                o1.K0 r3 = p291o1.K0.ContinueTraversal
                return r3
        }
    }

    public h() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r1)
            return
    }

    public h(R0.i r1, int r2) {
            r0 = this;
            r2 = r2 & 2
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>()
            r0.f16296L = r1
            R0.f r1 = R0.f.f16292a
            r0.f16297M = r1
            r1 = 0
            r0.f16300U = r1
            return
    }

    @Override // R0.k
    public final void A0(R0.d r4) {
            r3 = this;
            R0.h r0 = r3.f16298Q
            if (r0 == 0) goto L11
            long r1 = H1.a.k(r4)
            boolean r1 = R0.j.a(r0, r1)
            r2 = 1
            if (r1 != r2) goto L11
            r1 = r0
            goto L2c
        L11:
            O0.i$c r1 = r3.f14367a
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L19
            r1 = 0
            goto L2a
        L19:
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            R0.h$b r2 = new R0.h$b
            r2.<init>(r1, r3, r4)
            R6.b.l(r3, r2)
            T r1 = r1.f62969a
            o1.L0 r1 = (p291o1.L0) r1
        L2a:
            R0.h r1 = (R0.h) r1
        L2c:
            if (r1 == 0) goto L3e
            if (r0 != 0) goto L3e
            r1.z1(r4)
            r1.A0(r4)
            R0.k r0 = r3.f16299T
            if (r0 == 0) goto L71
            r0.t1(r4)
            goto L71
        L3e:
            if (r1 != 0) goto L50
            if (r0 == 0) goto L50
            R0.k r2 = r3.f16299T
            if (r2 == 0) goto L4c
            r2.z1(r4)
            r2.A0(r4)
        L4c:
            r0.t1(r4)
            goto L71
        L50:
            boolean r2 = kotlin.jvm.internal.l.c(r1, r0)
            if (r2 != 0) goto L64
            if (r1 == 0) goto L5e
            r1.z1(r4)
            r1.A0(r4)
        L5e:
            if (r0 == 0) goto L71
            r0.t1(r4)
            goto L71
        L64:
            if (r1 == 0) goto L6a
            r1.A0(r4)
            goto L71
        L6a:
            R0.k r0 = r3.f16299T
            if (r0 == 0) goto L71
            r0.A0(r4)
        L71:
            r3.f16298Q = r1
            return
    }

    @Override // R0.k
    public final void B0(R0.d r3) {
            r2 = this;
            R0.h$a r0 = new R0.h$a
            r0.<init>(r3)
            java.lang.Object r3 = r0.invoke(r2)
            o1.K0 r1 = p291o1.K0.ContinueTraversal
            if (r3 == r1) goto Le
            return
        Le:
            R6.b.l(r2, r0)
            return
    }

    @Override // R0.k
    public final boolean Q(R0.d r2) {
            r1 = this;
            R0.h r0 = r1.f16298Q
            if (r0 != 0) goto Lf
            R0.k r1 = r1.f16299T
            if (r1 == 0) goto Ld
            boolean r1 = r1.Q(r2)
            return r1
        Ld:
            r1 = 0
            return r1
        Lf:
            boolean r1 = r0.Q(r2)
            return r1
    }

    @Override // p291o1.A
    public final void f(long r1) {
            r0 = this;
            r0.f16300U = r1
            return
    }

    @Override // R0.k
    public final void i1(R0.d r2) {
            r1 = this;
            R0.k r0 = r1.f16299T
            if (r0 != 0) goto Lc
            R0.h r1 = r1.f16298Q
            if (r1 == 0) goto Lb
            r1.i1(r2)
        Lb:
            return
        Lc:
            r0.i1(r2)
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            r0 = 0
            r1.f16299T = r0
            r1.f16298Q = r0
            return
    }

    @Override // R0.k
    public final void t1(R0.d r2) {
            r1 = this;
            R0.k r0 = r1.f16299T
            if (r0 == 0) goto L7
            r0.t1(r2)
        L7:
            R0.h r0 = r1.f16298Q
            if (r0 == 0) goto Le
            r0.t1(r2)
        Le:
            r2 = 0
            r1.f16298Q = r2
            return
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            R0.f r0 = r0.f16297M
            return r0
    }

    @Override // R0.k
    public final void z1(R0.d r2) {
            r1 = this;
            R0.k r0 = r1.f16299T
            if (r0 != 0) goto Lc
            R0.h r1 = r1.f16298Q
            if (r1 == 0) goto Lb
            r1.z1(r2)
        Lb:
            return
        Lc:
            r0.z1(r2)
            return
    }
}
