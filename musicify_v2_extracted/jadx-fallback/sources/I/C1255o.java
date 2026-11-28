package I;

/* JADX INFO: renamed from: I.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1255o extends I.AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6811b;

    public C1255o(float r1) {
            r0 = this;
            r0.<init>()
            r0.f6810a = r1
            r1 = 1
            r0.f6811b = r1
            return
    }

    @Override // I.AbstractC1262s
    public final float a(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            float r0 = r0.f6810a
            return r0
        L5:
            r0 = 0
            return r0
    }

    @Override // I.AbstractC1262s
    public final int b() {
            r0 = this;
            int r0 = r0.f6811b
            return r0
    }

    @Override // I.AbstractC1262s
    public final I.AbstractC1262s c() {
            r1 = this;
            I.o r1 = new I.o
            r0 = 0
            r1.<init>(r0)
            return r1
    }

    @Override // I.AbstractC1262s
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f6810a = r0
            return
    }

    @Override // I.AbstractC1262s
    public final void e(float r1, int r2) {
            r0 = this;
            if (r2 != 0) goto L4
            r0.f6810a = r1
        L4:
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof I.C1255o
            if (r0 == 0) goto L10
            I.o r2 = (I.C1255o) r2
            float r2 = r2.f6810a
            float r1 = r1.f6810a
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f6810a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector1D: value = "
            r0.<init>(r1)
            float r2 = r2.f6810a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
