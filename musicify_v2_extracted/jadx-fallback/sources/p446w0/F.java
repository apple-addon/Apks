package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78133e;

    public F(float r1, float r2, float r3, float r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.f78129a = r1
            r0.f78130b = r2
            r0.f78131c = r3
            r0.f78132d = r4
            r0.f78133e = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L43
        L3:
            if (r3 == 0) goto L45
            boolean r0 = r3 instanceof p446w0.F
            if (r0 != 0) goto La
            goto L45
        La:
            w0.F r3 = (p446w0.F) r3
            float r0 = r3.f78129a
            float r1 = r2.f78129a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L17
            goto L45
        L17:
            float r0 = r2.f78130b
            float r1 = r3.f78130b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L22
            goto L45
        L22:
            float r0 = r2.f78131c
            float r1 = r3.f78131c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2d
            goto L45
        L2d:
            float r0 = r2.f78132d
            float r1 = r3.f78132d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L38
            goto L45
        L38:
            float r2 = r2.f78133e
            float r3 = r3.f78133e
            boolean r2 = O1.f.e(r2, r3)
            if (r2 != 0) goto L43
            goto L45
        L43:
            r2 = 1
            return r2
        L45:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f78129a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f78130b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f78131c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f78132d
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f78133e
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
