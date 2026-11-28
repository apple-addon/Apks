package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77538b;

    public u(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f77537a = r1
            r0.f77538b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p435v7.u
            if (r0 != 0) goto L8
            goto L1f
        L8:
            v7.u r3 = (p435v7.u) r3
            float r0 = r3.f77537a
            float r1 = r2.f77537a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            float r2 = r2.f77538b
            float r3 = r3.f77538b
            boolean r2 = O1.f.e(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f77537a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f77538b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            float r0 = r4.f77537a
            java.lang.String r0 = O1.f.g(r0)
            float r4 = r4.f77538b
            java.lang.String r4 = O1.f.g(r4)
            java.lang.String r1 = "CollectionHeaderDividerConfig(height="
            java.lang.String r2 = ", topSpacing="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
