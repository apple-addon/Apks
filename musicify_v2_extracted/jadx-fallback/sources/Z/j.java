package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LZ/j;", "Lo1/Y;", "LZ/l;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class j extends p291o1.Y<Z.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p487y1.a f27489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.k f27490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.I0 f27491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p447w1.C6557l f27493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f27494f;

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public j(p487y1.a r1, Q.k r2, K.I0 r3, boolean r4, p447w1.C6557l r5, p308oi.a r6) {
            r0 = this;
            r0.<init>()
            r0.f27489a = r1
            r0.f27490b = r2
            r0.f27491c = r3
            r0.f27492d = r4
            r0.f27493e = r5
            r0.f27494f = r6
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r8 = this;
            Z.l r0 = new Z.l
            Q.k r1 = r8.f27490b
            K.I0 r2 = r8.f27491c
            r3 = 0
            boolean r4 = r8.f27492d
            r5 = 0
            w1.l r6 = r8.f27493e
            oi.a<kotlin.Unit> r7 = r8.f27494f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            y1.a r8 = r8.f27489a
            r0.f27497p0 = r8
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r9) {
            r8 = this;
            r0 = r9
            Z.l r0 = (Z.l) r0
            y1.a r9 = r0.f27497p0
            y1.a r1 = r8.f27489a
            if (r9 == r1) goto L12
            r0.f27497p0 = r1
            o1.E r9 = p291o1.C5571k.g(r0)
            r9.Q()
        L12:
            boolean r4 = r8.f27492d
            r5 = 0
            Q.k r1 = r8.f27490b
            K.I0 r2 = r8.f27491c
            r3 = 0
            w1.l r6 = r8.f27493e
            oi.a<kotlin.Unit> r7 = r8.f27494f
            r0.F2(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L48
        L3:
            if (r3 != 0) goto L6
            goto L46
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<Z.j> r1 = Z.j.class
            if (r1 == r0) goto Lf
            goto L46
        Lf:
            Z.j r3 = (Z.j) r3
            y1.a r0 = r2.f27489a
            y1.a r1 = r3.f27489a
            if (r0 == r1) goto L18
            goto L46
        L18:
            Q.k r0 = r2.f27490b
            Q.k r1 = r3.f27490b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L23
            goto L46
        L23:
            K.I0 r0 = r2.f27491c
            K.I0 r1 = r3.f27491c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2e
            goto L46
        L2e:
            boolean r0 = r2.f27492d
            boolean r1 = r3.f27492d
            if (r0 == r1) goto L35
            goto L46
        L35:
            w1.l r0 = r2.f27493e
            w1.l r1 = r3.f27493e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L40
            goto L46
        L40:
            oi.a<kotlin.Unit> r2 = r2.f27494f
            oi.a<kotlin.Unit> r3 = r3.f27494f
            if (r2 == r3) goto L48
        L46:
            r2 = 0
            return r2
        L48:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            y1.a r0 = r4.f27489a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            Q.k r3 = r4.f27490b
            if (r3 == 0) goto L13
            int r3 = r3.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            K.I0 r3 = r4.f27491c
            if (r3 == 0) goto L1f
            int r3 = r3.hashCode()
            goto L20
        L1f:
            r3 = r2
        L20:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r4.f27492d
            int r0 = F9.j.b(r0, r1, r3)
            w1.l r3 = r4.f27493e
            if (r3 == 0) goto L36
            int r2 = r3.f80145a
            int r2 = java.lang.Integer.hashCode(r2)
        L36:
            int r0 = r0 + r2
            int r0 = r0 * r1
            oi.a<kotlin.Unit> r4 = r4.f27494f
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }
}
