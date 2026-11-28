package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/K0;", "Lo1/Y;", "LS/Q0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class K0 extends p291o1.Y<S.Q0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<p312p1.I0, kotlin.Unit> f18609f;

    public K0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public K0(float r3, float r4, float r5, float r6, p308oi.l r7) {
            r2 = this;
            r2.<init>()
            r2.f18604a = r3
            r2.f18605b = r4
            r2.f18606c = r5
            r2.f18607d = r6
            r0 = 1
            r2.f18608e = r0
            r2.f18609f = r7
            r2 = 0
            int r7 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r1 = 0
            if (r7 >= 0) goto L1f
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L1d
            goto L1f
        L1d:
            r3 = r1
            goto L20
        L1f:
            r3 = r0
        L20:
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 >= 0) goto L2d
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L2b
            goto L2d
        L2b:
            r4 = r1
            goto L2e
        L2d:
            r4 = r0
        L2e:
            r3 = r3 & r4
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 >= 0) goto L3c
            boolean r4 = java.lang.Float.isNaN(r5)
            if (r4 == 0) goto L3a
            goto L3c
        L3a:
            r4 = r1
            goto L3d
        L3c:
            r4 = r0
        L3d:
            r3 = r3 & r4
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 >= 0) goto L4a
            boolean r2 = java.lang.Float.isNaN(r6)
            if (r2 == 0) goto L49
            goto L4a
        L49:
            r0 = r1
        L4a:
            r2 = r3 & r0
            if (r2 != 0) goto L53
            java.lang.String r2 = "Padding must be non-negative"
            T.a.a(r2)
        L53:
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.Q0 r0 = new S.Q0
            r0.<init>()
            float r1 = r2.f18604a
            r0.f18654L = r1
            float r1 = r2.f18605b
            r0.f18655M = r1
            float r1 = r2.f18606c
            r0.f18656Q = r1
            float r1 = r2.f18607d
            r0.f18657T = r1
            boolean r2 = r2.f18608e
            r0.f18658U = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.Q0 r2 = (S.Q0) r2
            float r0 = r1.f18604a
            r2.f18654L = r0
            float r0 = r1.f18605b
            r2.f18655M = r0
            float r0 = r1.f18606c
            r2.f18656Q = r0
            float r0 = r1.f18607d
            r2.f18657T = r0
            boolean r1 = r1.f18608e
            r2.f18658U = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof S.K0
            if (r0 == 0) goto L7
            S.K0 r3 = (S.K0) r3
            goto L8
        L7:
            r3 = 0
        L8:
            if (r3 != 0) goto Lb
            goto L3b
        Lb:
            float r0 = r2.f18604a
            float r1 = r3.f18604a
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L3b
            float r0 = r2.f18605b
            float r1 = r3.f18605b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L3b
            float r0 = r2.f18606c
            float r1 = r3.f18606c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L3b
            float r0 = r2.f18607d
            float r1 = r3.f18607d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L3b
            boolean r2 = r2.f18608e
            boolean r3 = r3.f18608e
            if (r2 != r3) goto L3b
            r2 = 1
            return r2
        L3b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f18604a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f18605b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f18606c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f18607d
            int r0 = F9.g.b(r2, r0, r1)
            boolean r3 = r3.f18608e
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
