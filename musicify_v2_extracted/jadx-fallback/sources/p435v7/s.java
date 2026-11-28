package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77534c;

    public s(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.f77532a = r1
            r0.f77533b = r2
            r0.f77534c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof p435v7.s
            if (r0 != 0) goto L8
            goto L2a
        L8:
            v7.s r3 = (p435v7.s) r3
            float r0 = r3.f77532a
            float r1 = r2.f77532a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            float r0 = r2.f77533b
            float r1 = r3.f77533b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            float r2 = r2.f77534c
            float r3 = r3.f77534c
            boolean r2 = O1.f.e(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f77532a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f77533b
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f77534c
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            float r0 = r5.f77532a
            java.lang.String r0 = O1.f.g(r0)
            float r1 = r5.f77533b
            java.lang.String r1 = O1.f.g(r1)
            float r5 = r5.f77534c
            java.lang.String r5 = O1.f.g(r5)
            java.lang.String r2 = "CollectionHeaderArtworkConfig(horizontalPadding="
            java.lang.String r3 = ", artworkSize="
            java.lang.String r4 = ", cornerRadius="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
