package X;

/* JADX INFO: renamed from: X.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2689p implements O.InterfaceC1775t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X.C2677d f25329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.InterfaceC1775t f25330c;

    public C2689p(X.C2677d r1, O.InterfaceC1775t r2) {
            r0 = this;
            r0.<init>()
            r0.f25329b = r1
            r0.f25330c = r2
            return
    }

    @Override // O.InterfaceC1775t
    public final float a(float r6, float r7, float r8) {
            r5 = this;
            O.t r0 = r5.f25330c
            float r0 = r0.a(r6, r7, r8)
            r1 = 0
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 <= 0) goto L14
            float r6 = r6 + r7
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L1a
        L12:
            r3 = r4
            goto L1a
        L14:
            float r6 = r6 + r7
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 > 0) goto L1a
            goto L12
        L1a:
            float r6 = java.lang.Math.abs(r0)
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            X.d r5 = r5.f25329b
            if (r6 != 0) goto L25
            goto L4c
        L25:
            if (r3 == 0) goto L4c
            int r6 = r5.f25237f
            float r6 = (float) r6
            r7 = -1
            float r7 = (float) r7
            float r6 = r6 * r7
        L2d:
            int r7 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r7 <= 0) goto L3c
            int r7 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r7 >= 0) goto L3c
            int r7 = r5.q()
            float r7 = (float) r7
            float r6 = r6 + r7
            goto L2d
        L3c:
            int r7 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r7 >= 0) goto L4b
            int r7 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r7 <= 0) goto L4b
            int r7 = r5.q()
            float r7 = (float) r7
            float r6 = r6 - r7
            goto L3c
        L4b:
            return r6
        L4c:
            int r6 = r5.f25237f
            int r6 = java.lang.Math.abs(r6)
            double r6 = (double) r6
            r2 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 >= 0) goto L5d
            return r1
        L5d:
            int r6 = r5.f25237f
            float r6 = (float) r6
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r6 * r7
            z0.C0 r7 = r5.f25230H
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L77
            int r5 = r5.q()
            float r5 = (float) r5
            float r6 = r6 + r5
        L77:
            float r5 = -r8
            float r5 = p425ui.j.g(r6, r5, r8)
            return r5
    }
}
