package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f21639L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p506z0.D1<java.lang.Integer> f21640M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p506z0.D1<java.lang.Integer> f21641Q;

    public Q() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r5, p252m1.Z r6, long r7) {
            r4 = this;
            z0.D1<java.lang.Integer> r0 = r4.f21640M
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L25
            java.lang.Object r2 = r0.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 == r1) goto L25
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r2 = r4.f21639L
            float r0 = r0 * r2
            int r0 = java.lang.Math.round(r0)
            goto L26
        L25:
            r0 = r1
        L26:
            z0.D1<java.lang.Integer> r2 = r4.f21641Q
            if (r2 == 0) goto L48
            java.lang.Object r3 = r2.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 == r1) goto L48
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r4 = r4.f21639L
            float r2 = r2 * r4
            int r4 = java.lang.Math.round(r2)
            goto L49
        L48:
            r4 = r1
        L49:
            if (r0 == r1) goto L4d
            r2 = r0
            goto L51
        L4d:
            int r2 = O1.a.j(r7)
        L51:
            if (r4 == r1) goto L55
            r3 = r4
            goto L59
        L55:
            int r3 = O1.a.i(r7)
        L59:
            if (r0 == r1) goto L5c
            goto L60
        L5c:
            int r0 = O1.a.h(r7)
        L60:
            if (r4 == r1) goto L63
            goto L67
        L63:
            int r4 = O1.a.g(r7)
        L67:
            long r7 = O1.b.a(r2, r0, r3, r4)
            m1.y0 r4 = r6.z(r7)
            int r6 = r4.f65019a
            int r7 = r4.f65020b
            Aa.a r8 = new Aa.a
            r0 = 2
            r8.<init>(r4, r0)
            bi.y r4 = p042bi.y.f36259a
            m1.b0 r4 = r5.G0(r6, r7, r4, r8)
            return r4
    }
}
