package I;

/* JADX INFO: renamed from: I.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1257p extends I.AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6816c;

    public C1257p(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f6814a = r1
            r0.f6815b = r2
            r1 = 2
            r0.f6816c = r1
            return
    }

    @Override // I.AbstractC1262s
    public final float a(int r2) {
            r1 = this;
            if (r2 == 0) goto La
            r0 = 1
            if (r2 == r0) goto L7
            r1 = 0
            return r1
        L7:
            float r1 = r1.f6815b
            return r1
        La:
            float r1 = r1.f6814a
            return r1
    }

    @Override // I.AbstractC1262s
    public final int b() {
            r0 = this;
            int r0 = r0.f6816c
            return r0
    }

    @Override // I.AbstractC1262s
    public final I.AbstractC1262s c() {
            r1 = this;
            I.p r1 = new I.p
            r0 = 0
            r1.<init>(r0, r0)
            return r1
    }

    @Override // I.AbstractC1262s
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f6814a = r0
            r1.f6815b = r0
            return
    }

    @Override // I.AbstractC1262s
    public final void e(float r2, int r3) {
            r1 = this;
            if (r3 == 0) goto L9
            r0 = 1
            if (r3 == r0) goto L6
            return
        L6:
            r1.f6815b = r2
            return
        L9:
            r1.f6814a = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof I.C1257p
            if (r0 == 0) goto L18
            I.p r3 = (I.C1257p) r3
            float r0 = r3.f6814a
            float r1 = r2.f6814a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L18
            float r3 = r3.f6815b
            float r2 = r2.f6815b
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f6814a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f6815b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector2D: v1 = "
            r0.<init>(r1)
            float r1 = r2.f6814a
            r0.append(r1)
            java.lang.String r1 = ", v2 = "
            r0.append(r1)
            float r2 = r2.f6815b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
