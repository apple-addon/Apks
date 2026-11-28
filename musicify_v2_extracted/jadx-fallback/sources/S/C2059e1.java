package S;

/* JADX INFO: renamed from: S.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/e1;", "Lo1/Y;", "LS/g1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2059e1 extends p291o1.Y<S.C2065g1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18753e;

    public C2059e1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C2059e1(float r1, float r2, float r3, float r4, boolean r5, p1.G0.a r6) {
            r0 = this;
            r0.<init>()
            r0.f18749a = r1
            r0.f18750b = r2
            r0.f18751c = r3
            r0.f18752d = r4
            r0.f18753e = r5
            return
    }

    public /* synthetic */ C2059e1(float r3, float r4, float r5, float r6, boolean r7, p1.G0.a r8, int r9) {
            r2 = this;
            r0 = r9 & 1
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L7
            r3 = r1
        L7:
            r0 = r9 & 2
            if (r0 == 0) goto Lc
            r4 = r1
        Lc:
            r0 = r9 & 4
            if (r0 == 0) goto L11
            r5 = r1
        L11:
            r9 = r9 & 8
            if (r9 == 0) goto L16
            r6 = r1
        L16:
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.g1 r0 = new S.g1
            r0.<init>()
            float r1 = r2.f18749a
            r0.f18770L = r1
            float r1 = r2.f18750b
            r0.f18771M = r1
            float r1 = r2.f18751c
            r0.f18772Q = r1
            float r1 = r2.f18752d
            r0.f18773T = r1
            boolean r2 = r2.f18753e
            r0.f18774U = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.g1 r2 = (S.C2065g1) r2
            float r0 = r1.f18749a
            r2.f18770L = r0
            float r0 = r1.f18750b
            r2.f18771M = r0
            float r0 = r1.f18751c
            r2.f18772Q = r0
            float r0 = r1.f18752d
            r2.f18773T = r0
            boolean r1 = r1.f18753e
            r2.f18774U = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3e
        L3:
            boolean r0 = r3 instanceof S.C2059e1
            if (r0 != 0) goto L8
            goto L3c
        L8:
            S.e1 r3 = (S.C2059e1) r3
            float r0 = r3.f18749a
            float r1 = r2.f18749a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L3c
        L15:
            float r0 = r2.f18750b
            float r1 = r3.f18750b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L20
            goto L3c
        L20:
            float r0 = r2.f18751c
            float r1 = r3.f18751c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2b
            goto L3c
        L2b:
            float r0 = r2.f18752d
            float r1 = r3.f18752d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L36
            goto L3c
        L36:
            boolean r2 = r2.f18753e
            boolean r3 = r3.f18753e
            if (r2 == r3) goto L3e
        L3c:
            r2 = 0
            return r2
        L3e:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f18749a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f18750b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f18751c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f18752d
            int r0 = F9.g.b(r2, r0, r1)
            boolean r3 = r3.f18753e
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
