package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements O1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14393b;

    public d(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f14392a = r1
            r0.f14393b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O1.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O1.d r5 = (O1.d) r5
            float r1 = r5.f14392a
            float r3 = r4.f14392a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r4 = r4.f14393b
            float r5 = r5.f14393b
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            float r0 = r0.f14392a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f14392a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f14393b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DensityImpl(density="
            r0.<init>(r1)
            float r1 = r2.f14392a
            r0.append(r1)
            java.lang.String r1 = ", fontScale="
            r0.append(r1)
            float r2 = r2.f14393b
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            float r0 = r0.f14393b
            return r0
    }
}
