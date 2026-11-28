package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S0 implements p506z0.Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p506z0.T0 f85918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f85919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p506z0.C6953a f85920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> f85921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.G<java.lang.Object> f85923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F.K<p506z0.N<?>, java.lang.Object> f85924g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(p506z0.o1 r5, java.util.List r6, p506z0.T0 r7) {
                r0 = r6
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L4c
                int r0 = r0.size()
                r1 = 0
            Le:
                if (r1 >= r0) goto L4c
                java.lang.Object r2 = r6.get(r1)
                z0.a r2 = (p506z0.C6953a) r2
                int r2 = r5.c(r2)
                int r3 = r5.r(r2)
                int[] r4 = r5.f86088b
                int r3 = r5.P(r3, r4)
                int[] r4 = r5.f86088b
                int r2 = r2 + 1
                int r2 = r5.r(r2)
                int r2 = r5.g(r2, r4)
                if (r3 >= r2) goto L3b
                int r2 = r5.h(r3)
                java.lang.Object[] r3 = r5.f86089c
                r2 = r3[r2]
                goto L3d
            L3b:
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            L3d:
                boolean r3 = r2 instanceof p506z0.S0
                if (r3 == 0) goto L44
                z0.S0 r2 = (p506z0.S0) r2
                goto L45
            L44:
                r2 = 0
            L45:
                if (r2 == 0) goto L49
                r2.f85918a = r7
            L49:
                int r1 = r1 + 1
                goto Le
            L4c:
                return
        }
    }

    public S0(p506z0.T0 r1) {
            r0 = this;
            r0.<init>()
            r0.f85918a = r1
            return
    }

    public static boolean a(p506z0.N r2, F.K r3) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r0)
            z0.t1 r0 = r2.b()
            if (r0 != 0) goto Ld
            z0.G1 r0 = p506z0.G1.f85886a
        Ld:
            z0.M$a r1 = r2.t()
            java.lang.Object r1 = r1.f85903f
            java.lang.Object r2 = r3.d(r2)
            boolean r2 = r0.a(r1, r2)
            r2 = r2 ^ 1
            return r2
    }

    public final boolean b() {
            r2 = this;
            z0.T0 r0 = r2.f85918a
            r1 = 0
            if (r0 == 0) goto L13
            z0.a r2 = r2.f85920c
            if (r2 == 0) goto Le
            boolean r2 = r2.a()
            goto Lf
        Le:
            r2 = r1
        Lf:
            if (r2 == 0) goto L13
            r2 = 1
            return r2
        L13:
            return r1
    }

    public final p506z0.EnumC6960c0 c(java.lang.Object r2) {
            r1 = this;
            z0.T0 r0 = r1.f85918a
            if (r0 == 0) goto Lc
            z0.c0 r1 = r0.i(r1, r2)
            if (r1 != 0) goto Lb
            goto Lc
        Lb:
            return r1
        Lc:
            z0.c0 r1 = p506z0.EnumC6960c0.IGNORED
            return r1
    }

    public final void d() {
            r1 = this;
            z0.T0 r0 = r1.f85918a
            if (r0 == 0) goto L7
            r0.d()
        L7:
            r0 = 0
            r1.f85918a = r0
            r1.f85923f = r0
            r1.f85924g = r0
            r1.f85921d = r0
            return
    }

    public final void e(boolean r2) {
            r1 = this;
            int r0 = r1.f85919b
            if (r2 == 0) goto L7
            r2 = r0 | 32
            goto L9
        L7:
            r2 = r0 & (-33)
        L9:
            r1.f85919b = r2
            return
    }

    @Override // p506z0.Q0
    public final void invalidate() {
            r2 = this;
            z0.T0 r0 = r2.f85918a
            if (r0 == 0) goto L8
            r1 = 0
            r0.i(r2, r1)
        L8:
            return
    }
}
