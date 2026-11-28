package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.i0 f9485b;

    public M(float r1, V0.i0 r2) {
            r0 = this;
            r0.<init>()
            r0.f9484a = r1
            r0.f9485b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof K.M
            if (r0 != 0) goto L8
            goto L1f
        L8:
            K.M r3 = (K.M) r3
            float r0 = r3.f9484a
            float r1 = r2.f9484a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            V0.i0 r2 = r2.f9485b
            V0.i0 r3 = r3.f9485b
            boolean r2 = r2.equals(r3)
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
            float r0 = r1.f9484a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            V0.i0 r1 = r1.f9485b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BorderStroke(width="
            r0.<init>(r1)
            float r1 = r3.f9484a
            java.lang.String r2 = ", brush="
            J3.C1358q.e(r1, r2, r0)
            V0.i0 r3 = r3.f9485b
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
