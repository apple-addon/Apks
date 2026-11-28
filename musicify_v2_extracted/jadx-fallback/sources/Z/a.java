package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LZ/a;", "Lo1/Y;", "LZ/d;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a extends p291o1.Y<Z.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.k f27461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.I0 f27462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p447w1.C6557l f27465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f27466g;

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public a(boolean r1, Q.k r2, K.I0 r3, boolean r4, boolean r5, p447w1.C6557l r6, p308oi.a r7) {
            r0 = this;
            r0.<init>()
            r0.f27460a = r1
            r0.f27461b = r2
            r0.f27462c = r3
            r0.f27463d = r4
            r0.f27464e = r5
            r0.f27465f = r6
            r0.f27466g = r7
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r8 = this;
            Z.d r0 = new Z.d
            Q.k r1 = r8.f27461b
            K.I0 r2 = r8.f27462c
            boolean r3 = r8.f27463d
            boolean r4 = r8.f27464e
            r5 = 0
            w1.l r6 = r8.f27465f
            oi.a<kotlin.Unit> r7 = r8.f27466g
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            boolean r8 = r8.f27460a
            r0.f27472p0 = r8
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r9) {
            r8 = this;
            r0 = r9
            Z.d r0 = (Z.d) r0
            boolean r9 = r0.f27472p0
            boolean r1 = r8.f27460a
            if (r9 == r1) goto L12
            r0.f27472p0 = r1
            o1.E r9 = p291o1.C5571k.g(r0)
            r9.Q()
        L12:
            boolean r4 = r8.f27464e
            r5 = 0
            Q.k r1 = r8.f27461b
            K.I0 r2 = r8.f27462c
            boolean r3 = r8.f27463d
            w1.l r6 = r8.f27465f
            oi.a<kotlin.Unit> r7 = r8.f27466g
            r0.F2(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4f
        L3:
            if (r3 != 0) goto L6
            goto L4d
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<Z.a> r1 = Z.a.class
            if (r1 == r0) goto Lf
            goto L4d
        Lf:
            Z.a r3 = (Z.a) r3
            boolean r0 = r2.f27460a
            boolean r1 = r3.f27460a
            if (r0 == r1) goto L18
            goto L4d
        L18:
            Q.k r0 = r2.f27461b
            Q.k r1 = r3.f27461b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L23
            goto L4d
        L23:
            K.I0 r0 = r2.f27462c
            K.I0 r1 = r3.f27462c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2e
            goto L4d
        L2e:
            boolean r0 = r2.f27463d
            boolean r1 = r3.f27463d
            if (r0 == r1) goto L35
            goto L4d
        L35:
            boolean r0 = r2.f27464e
            boolean r1 = r3.f27464e
            if (r0 == r1) goto L3c
            goto L4d
        L3c:
            w1.l r0 = r2.f27465f
            w1.l r1 = r3.f27465f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L47
            goto L4d
        L47:
            oi.a<kotlin.Unit> r2 = r2.f27466g
            oi.a<kotlin.Unit> r3 = r3.f27466g
            if (r2 == r3) goto L4f
        L4d:
            r2 = 0
            return r2
        L4f:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            boolean r0 = r4.f27460a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            Q.k r3 = r4.f27461b
            if (r3 == 0) goto L13
            int r3 = r3.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            K.I0 r3 = r4.f27462c
            if (r3 == 0) goto L1f
            int r3 = r3.hashCode()
            goto L20
        L1f:
            r3 = r2
        L20:
            int r0 = r0 + r3
            int r0 = r0 * r1
            boolean r3 = r4.f27463d
            int r0 = F9.j.b(r0, r1, r3)
            boolean r3 = r4.f27464e
            int r0 = F9.j.b(r0, r1, r3)
            w1.l r3 = r4.f27465f
            if (r3 == 0) goto L38
            int r2 = r3.f80145a
            int r2 = java.lang.Integer.hashCode(r2)
        L38:
            int r0 = r0 + r2
            int r0 = r0 * r1
            oi.a<kotlin.Unit> r4 = r4.f27466g
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }
}
