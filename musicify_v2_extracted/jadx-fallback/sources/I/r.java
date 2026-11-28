package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends I.AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6844e;

    public r(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f6840a = r1
            r0.f6841b = r2
            r0.f6842c = r3
            r0.f6843d = r4
            r1 = 4
            r0.f6844e = r1
            return
    }

    @Override // I.AbstractC1262s
    public final float a(int r2) {
            r1 = this;
            if (r2 == 0) goto L16
            r0 = 1
            if (r2 == r0) goto L13
            r0 = 2
            if (r2 == r0) goto L10
            r0 = 3
            if (r2 == r0) goto Ld
            r1 = 0
            return r1
        Ld:
            float r1 = r1.f6843d
            return r1
        L10:
            float r1 = r1.f6842c
            return r1
        L13:
            float r1 = r1.f6841b
            return r1
        L16:
            float r1 = r1.f6840a
            return r1
    }

    @Override // I.AbstractC1262s
    public final int b() {
            r0 = this;
            int r0 = r0.f6844e
            return r0
    }

    @Override // I.AbstractC1262s
    public final I.AbstractC1262s c() {
            r1 = this;
            I.r r1 = new I.r
            r0 = 0
            r1.<init>(r0, r0, r0, r0)
            return r1
    }

    @Override // I.AbstractC1262s
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f6840a = r0
            r1.f6841b = r0
            r1.f6842c = r0
            r1.f6843d = r0
            return
    }

    @Override // I.AbstractC1262s
    public final void e(float r2, int r3) {
            r1 = this;
            if (r3 == 0) goto L15
            r0 = 1
            if (r3 == r0) goto L12
            r0 = 2
            if (r3 == r0) goto Lf
            r0 = 3
            if (r3 == r0) goto Lc
            return
        Lc:
            r1.f6843d = r2
            return
        Lf:
            r1.f6842c = r2
            return
        L12:
            r1.f6841b = r2
            return
        L15:
            r1.f6840a = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof I.r
            if (r0 == 0) goto L28
            I.r r3 = (I.r) r3
            float r0 = r3.f6840a
            float r1 = r2.f6840a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r3.f6841b
            float r1 = r2.f6841b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r3.f6842c
            float r1 = r2.f6842c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r3 = r3.f6843d
            float r2 = r2.f6843d
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L28
            r2 = 1
            return r2
        L28:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f6840a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f6841b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f6842c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f6843d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector4D: v1 = "
            r0.<init>(r1)
            float r1 = r2.f6840a
            r0.append(r1)
            java.lang.String r1 = ", v2 = "
            r0.append(r1)
            float r1 = r2.f6841b
            r0.append(r1)
            java.lang.String r1 = ", v3 = "
            r0.append(r1)
            float r1 = r2.f6842c
            r0.append(r1)
            java.lang.String r1 = ", v4 = "
            r0.append(r1)
            float r2 = r2.f6843d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
