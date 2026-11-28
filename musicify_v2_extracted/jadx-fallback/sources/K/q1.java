package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/q1;", "Lo1/Y;", "LK/s1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q1 extends p291o1.Y<K.s1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.e1 f9773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.D0 f9774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O.InterfaceC1749f0 f9776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q.l f9777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X.C2689p f9778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K.X0 f9780h;

    public q1(K.X0 r1, O.InterfaceC1749f0 r2, O.D0 r3, O.e1 r4, Q.l r5, X.C2689p r6, boolean r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.f9773a = r4
            r0.f9774b = r3
            r0.f9775c = r7
            r0.f9776d = r2
            r0.f9777e = r5
            r0.f9778f = r6
            r0.f9779g = r8
            r0.f9780h = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            K.s1 r0 = new K.s1
            r0.<init>()
            O.e1 r1 = r2.f9773a
            r0.f9786Q = r1
            O.D0 r1 = r2.f9774b
            r0.f9787T = r1
            boolean r1 = r2.f9775c
            r0.f9788U = r1
            O.f0 r1 = r2.f9776d
            r0.f9789V = r1
            Q.l r1 = r2.f9777e
            r0.f9790W = r1
            X.p r1 = r2.f9778f
            r0.f9791X = r1
            boolean r1 = r2.f9779g
            r0.f9792Y = r1
            K.X0 r2 = r2.f9780h
            r0.f9793Z = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r10) {
            r9 = this;
            r0 = r10
            K.s1 r0 = (K.s1) r0
            Q.l r5 = r9.f9777e
            X.p r6 = r9.f9778f
            O.e1 r4 = r9.f9773a
            O.D0 r3 = r9.f9774b
            boolean r7 = r9.f9779g
            K.X0 r1 = r9.f9780h
            boolean r8 = r9.f9775c
            O.f0 r2 = r9.f9776d
            r0.w2(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L5c
        L3:
            if (r3 == 0) goto L5e
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<K.q1> r1 = K.q1.class
            if (r1 == r0) goto Le
            goto L5e
        Le:
            K.q1 r3 = (K.q1) r3
            O.e1 r0 = r2.f9773a
            O.e1 r1 = r3.f9773a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1b
            goto L5e
        L1b:
            O.D0 r0 = r2.f9774b
            O.D0 r1 = r3.f9774b
            if (r0 == r1) goto L22
            goto L5e
        L22:
            boolean r0 = r2.f9775c
            boolean r1 = r3.f9775c
            if (r0 == r1) goto L29
            goto L5e
        L29:
            O.f0 r0 = r2.f9776d
            O.f0 r1 = r3.f9776d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L34
            goto L5e
        L34:
            Q.l r0 = r2.f9777e
            Q.l r1 = r3.f9777e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L3f
            goto L5e
        L3f:
            X.p r0 = r2.f9778f
            X.p r1 = r3.f9778f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L4a
            goto L5e
        L4a:
            boolean r0 = r2.f9779g
            boolean r1 = r3.f9779g
            if (r0 == r1) goto L51
            goto L5e
        L51:
            K.X0 r2 = r2.f9780h
            K.X0 r3 = r3.f9780h
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L5c
            goto L5e
        L5c:
            r2 = 1
            return r2
        L5e:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            O.e1 r0 = r4.f9773a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            O.D0 r2 = r4.f9774b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f9775c
            int r0 = F9.j.b(r2, r1, r0)
            r2 = 0
            int r0 = F9.j.b(r0, r1, r2)
            O.f0 r3 = r4.f9776d
            if (r3 == 0) goto L25
            int r3 = r3.hashCode()
            goto L26
        L25:
            r3 = r2
        L26:
            int r0 = r0 + r3
            int r0 = r0 * r1
            Q.l r3 = r4.f9777e
            if (r3 == 0) goto L31
            int r3 = r3.hashCode()
            goto L32
        L31:
            r3 = r2
        L32:
            int r0 = r0 + r3
            int r0 = r0 * r1
            X.p r3 = r4.f9778f
            if (r3 == 0) goto L3d
            int r3 = r3.hashCode()
            goto L3e
        L3d:
            r3 = r2
        L3e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            boolean r3 = r4.f9779g
            int r0 = F9.j.b(r0, r1, r3)
            K.X0 r4 = r4.f9780h
            if (r4 == 0) goto L4e
            int r2 = r4.hashCode()
        L4e:
            int r0 = r0 + r2
            return r0
    }
}
