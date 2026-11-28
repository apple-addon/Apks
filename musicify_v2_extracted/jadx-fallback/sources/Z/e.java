package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LZ/e;", "Lo1/Y;", "LZ/i;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e extends p291o1.Y<Z.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.k f27474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p447w1.C6557l f27477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<java.lang.Boolean, kotlin.Unit> f27478f;

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public e(boolean r1, Q.k r2, boolean r3, boolean r4, p447w1.C6557l r5, p308oi.l r6) {
            r0 = this;
            r0.<init>()
            r0.f27473a = r1
            r0.f27474b = r2
            r0.f27475c = r3
            r0.f27476d = r4
            r0.f27477e = r5
            r0.f27478f = r6
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r7 = this;
            Z.i r0 = new Z.i
            boolean r3 = r7.f27475c
            oi.l<java.lang.Boolean, kotlin.Unit> r6 = r7.f27478f
            boolean r1 = r7.f27473a
            Q.k r2 = r7.f27474b
            boolean r4 = r7.f27476d
            w1.l r5 = r7.f27477e
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r9) {
            r8 = this;
            r0 = r9
            Z.i r0 = (Z.i) r0
            boolean r9 = r0.f27486p0
            boolean r1 = r8.f27473a
            if (r9 == r1) goto L12
            r0.f27486p0 = r1
            o1.E r9 = p291o1.C5571k.g(r0)
            r9.Q()
        L12:
            oi.l<java.lang.Boolean, kotlin.Unit> r9 = r8.f27478f
            r0.f27487q0 = r9
            boolean r3 = r8.f27475c
            r5 = 0
            Q.k r1 = r8.f27474b
            r2 = 0
            boolean r4 = r8.f27476d
            w1.l r6 = r8.f27477e
            K.L0 r7 = r0.f27488r0
            r0.F2(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L44
        L3:
            if (r3 != 0) goto L6
            goto L42
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<Z.e> r1 = Z.e.class
            if (r1 == r0) goto Lf
            goto L42
        Lf:
            Z.e r3 = (Z.e) r3
            boolean r0 = r2.f27473a
            boolean r1 = r3.f27473a
            if (r0 == r1) goto L18
            goto L42
        L18:
            Q.k r0 = r2.f27474b
            Q.k r1 = r3.f27474b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L23
            goto L42
        L23:
            boolean r0 = r2.f27475c
            boolean r1 = r3.f27475c
            if (r0 == r1) goto L2a
            goto L42
        L2a:
            boolean r0 = r2.f27476d
            boolean r1 = r3.f27476d
            if (r0 == r1) goto L31
            goto L42
        L31:
            w1.l r0 = r2.f27477e
            w1.l r1 = r3.f27477e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L3c
            goto L42
        L3c:
            oi.l<java.lang.Boolean, kotlin.Unit> r2 = r2.f27478f
            oi.l<java.lang.Boolean, kotlin.Unit> r3 = r3.f27478f
            if (r2 == r3) goto L44
        L42:
            r2 = 0
            return r2
        L44:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            boolean r0 = r4.f27473a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            Q.k r3 = r4.f27474b
            if (r3 == 0) goto L13
            int r3 = r3.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            int r0 = r0 + r3
            int r0 = r0 * 961
            boolean r3 = r4.f27475c
            int r0 = F9.j.b(r0, r1, r3)
            boolean r3 = r4.f27476d
            int r0 = F9.j.b(r0, r1, r3)
            w1.l r3 = r4.f27477e
            if (r3 == 0) goto L2d
            int r2 = r3.f80145a
            int r2 = java.lang.Integer.hashCode(r2)
        L2d:
            int r0 = r0 + r2
            int r0 = r0 * r1
            oi.l<java.lang.Boolean, kotlin.Unit> r4 = r4.f27478f
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }
}
