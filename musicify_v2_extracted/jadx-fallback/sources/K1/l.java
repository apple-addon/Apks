package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1.l f9881c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9883b;

    static {
            K1.l r0 = new K1.l
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r0.<init>(r1, r2)
            K1.l.f9881c = r0
            return
    }

    public l() {
            r2 = this;
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r1, r0)
            return
    }

    public l(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f9882a = r1
            r0.f9883b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K1.l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.l r5 = (K1.l) r5
            float r1 = r5.f9882a
            float r3 = r4.f9882a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L1d
            float r4 = r4.f9883b
            float r5 = r5.f9883b
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f9882a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f9883b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextGeometricTransform(scaleX="
            r0.<init>(r1)
            float r1 = r2.f9882a
            r0.append(r1)
            java.lang.String r1 = ", skewX="
            r0.append(r1)
            float r2 = r2.f9883b
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
