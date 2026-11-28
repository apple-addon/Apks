package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f64027a;

    public j2(float r1) {
            r0 = this;
            r0.<init>()
            r0.f64027a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L22
        L3:
            boolean r0 = r2 instanceof p242la.j2
            if (r0 != 0) goto L8
            goto L20
        L8:
            la.j2 r2 = (p242la.j2) r2
            r2.getClass()
            r0 = 1077936128(0x40400000, float:3.0)
            int r0 = java.lang.Float.compare(r0, r0)
            if (r0 == 0) goto L16
            goto L20
        L16:
            float r1 = r1.f64027a
            float r2 = r2.f64027a
            boolean r1 = O1.f.e(r1, r2)
            if (r1 != 0) goto L22
        L20:
            r1 = 0
            return r1
        L22:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r1 = this;
            r0 = 1077936128(0x40400000, float:3.0)
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f64027a
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            float r2 = r2.f64027a
            java.lang.String r2 = O1.f.g(r2)
            java.lang.String r0 = "TabletOrientationSpec(mirrorHeightRatio=3.0, badgeMarginWithTitle="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
