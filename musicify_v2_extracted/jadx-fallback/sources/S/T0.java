package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements S.R0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18673e;

    public T0(float r3, float r4, float r5, float r6) {
            r2 = this;
            r2.<init>()
            r2.f18670b = r3
            r2.f18671c = r4
            r2.f18672d = r5
            r2.f18673e = r6
            r2 = 0
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r0 = 0
            r1 = 1
            if (r3 < 0) goto L14
            r3 = r1
            goto L15
        L14:
            r3 = r0
        L15:
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 < 0) goto L1b
            r4 = r1
            goto L1c
        L1b:
            r4 = r0
        L1c:
            r3 = r3 & r4
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 < 0) goto L23
            r4 = r1
            goto L24
        L23:
            r4 = r0
        L24:
            r3 = r3 & r4
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 < 0) goto L2a
            r0 = r1
        L2a:
            r2 = r3 & r0
            if (r2 != 0) goto L33
            java.lang.String r2 = "Padding must be non-negative"
            T.a.a(r2)
        L33:
            return
    }

    @Override // S.R0
    public final float a() {
            r0 = this;
            float r0 = r0.f18673e
            return r0
    }

    @Override // S.R0
    public final float b(O1.n r2) {
            r1 = this;
            O1.n r0 = O1.n.Ltr
            if (r2 != r0) goto L7
            float r1 = r1.f18672d
            return r1
        L7:
            float r1 = r1.f18670b
            return r1
    }

    @Override // S.R0
    public final float c(O1.n r2) {
            r1 = this;
            O1.n r0 = O1.n.Ltr
            if (r2 != r0) goto L7
            float r1 = r1.f18670b
            return r1
        L7:
            float r1 = r1.f18672d
            return r1
    }

    @Override // S.R0
    public final float d() {
            r0 = this;
            float r0 = r0.f18671c
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof S.T0
            if (r0 != 0) goto L5
            goto L31
        L5:
            S.T0 r3 = (S.T0) r3
            float r0 = r3.f18670b
            float r1 = r2.f18670b
            boolean r0 = O1.f.e(r1, r0)
            if (r0 == 0) goto L31
            float r0 = r2.f18671c
            float r1 = r3.f18671c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L31
            float r0 = r2.f18672d
            float r1 = r3.f18672d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L31
            float r2 = r2.f18673e
            float r3 = r3.f18673e
            boolean r2 = O1.f.e(r2, r3)
            if (r2 == 0) goto L31
            r2 = 1
            return r2
        L31:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f18670b
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f18671c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f18672d
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f18673e
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PaddingValues(start="
            r0.<init>(r1)
            float r1 = r3.f18670b
            java.lang.String r2 = ", top="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f18671c
            java.lang.String r2 = ", end="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f18672d
            java.lang.String r2 = ", bottom="
            J3.C1358q.e(r1, r2, r0)
            float r3 = r3.f18673e
            java.lang.String r3 = O1.f.g(r3)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
