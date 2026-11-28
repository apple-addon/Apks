package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J0 implements p466x0.InterfaceC6737h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.b f82540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82541b;

    public J0(O0.e.b r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f82540a = r1
            r0.f82541b = r2
            return
    }

    @Override // p466x0.InterfaceC6737h0
    public final int a(O1.k r3, long r4, int r6) {
            r2 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r4 & r0
            int r3 = (int) r3
            int r4 = r2.f82541b
            int r5 = r4 * 2
            int r5 = r3 - r5
            if (r6 < r5) goto L1f
            int r3 = r3 - r6
            float r2 = (float) r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            r3 = 1
            float r3 = (float) r3
            r4 = 0
            float r3 = r3 + r4
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            return r2
        L1f:
            O0.e$b r2 = r2.f82540a
            int r2 = r2.a(r6, r3)
            int r3 = r3 - r4
            int r3 = r3 - r6
            int r2 = p425ui.j.h(r2, r4, r3)
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof p466x0.J0
            if (r0 != 0) goto L8
            goto L1b
        L8:
            x0.J0 r3 = (p466x0.J0) r3
            O0.e$b r0 = r3.f82540a
            O0.e$b r1 = r2.f82540a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L1b
        L15:
            int r2 = r2.f82541b
            int r3 = r3.f82541b
            if (r2 == r3) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            O0.e$b r0 = r1.f82540a
            float r0 = r0.f14358a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r1.f82541b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Vertical(alignment="
            r0.<init>(r1)
            O0.e$b r1 = r2.f82540a
            r0.append(r1)
            java.lang.String r1 = ", margin="
            r0.append(r1)
            int r2 = r2.f82541b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
