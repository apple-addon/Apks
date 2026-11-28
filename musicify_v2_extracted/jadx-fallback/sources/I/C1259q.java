package I;

/* JADX INFO: renamed from: I.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1259q extends I.AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6832d;

    public C1259q(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.f6829a = r1
            r0.f6830b = r2
            r0.f6831c = r3
            r1 = 3
            r0.f6832d = r1
            return
    }

    @Override // I.AbstractC1262s
    public final float a(int r2) {
            r1 = this;
            if (r2 == 0) goto L10
            r0 = 1
            if (r2 == r0) goto Ld
            r0 = 2
            if (r2 == r0) goto La
            r1 = 0
            return r1
        La:
            float r1 = r1.f6831c
            return r1
        Ld:
            float r1 = r1.f6830b
            return r1
        L10:
            float r1 = r1.f6829a
            return r1
    }

    @Override // I.AbstractC1262s
    public final int b() {
            r0 = this;
            int r0 = r0.f6832d
            return r0
    }

    @Override // I.AbstractC1262s
    public final I.AbstractC1262s c() {
            r1 = this;
            I.q r1 = new I.q
            r0 = 0
            r1.<init>(r0, r0, r0)
            return r1
    }

    @Override // I.AbstractC1262s
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f6829a = r0
            r1.f6830b = r0
            r1.f6831c = r0
            return
    }

    @Override // I.AbstractC1262s
    public final void e(float r2, int r3) {
            r1 = this;
            if (r3 == 0) goto Lf
            r0 = 1
            if (r3 == r0) goto Lc
            r0 = 2
            if (r3 == r0) goto L9
            return
        L9:
            r1.f6831c = r2
            return
        Lc:
            r1.f6830b = r2
            return
        Lf:
            r1.f6829a = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof I.C1259q
            if (r0 == 0) goto L20
            I.q r3 = (I.C1259q) r3
            float r0 = r3.f6829a
            float r1 = r2.f6829a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            float r0 = r3.f6830b
            float r1 = r2.f6830b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            float r3 = r3.f6831c
            float r2 = r2.f6831c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f6829a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f6830b
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f6831c
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector3D: v1 = "
            r0.<init>(r1)
            float r1 = r2.f6829a
            r0.append(r1)
            java.lang.String r1 = ", v2 = "
            r0.append(r1)
            float r1 = r2.f6830b
            r0.append(r1)
            java.lang.String r1 = ", v3 = "
            r0.append(r1)
            float r2 = r2.f6831c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
