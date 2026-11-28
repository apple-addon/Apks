package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78458e;

    public P(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.f78454a = r1
            r0.f78455b = r2
            r0.f78456c = r3
            r0.f78457d = r4
            r0.f78458e = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L43
        L3:
            if (r3 == 0) goto L45
            boolean r0 = r3 instanceof p446w0.P
            if (r0 != 0) goto La
            goto L45
        La:
            w0.P r3 = (p446w0.P) r3
            float r0 = r3.f78454a
            float r1 = r2.f78454a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L17
            goto L45
        L17:
            float r0 = r2.f78455b
            float r1 = r3.f78455b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L22
            goto L45
        L22:
            float r0 = r2.f78456c
            float r1 = r3.f78456c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2d
            goto L45
        L2d:
            float r0 = r2.f78457d
            float r1 = r3.f78457d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L38
            goto L45
        L38:
            float r2 = r2.f78458e
            float r3 = r3.f78458e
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
            float r0 = r3.f78454a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f78455b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f78456c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f78457d
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f78458e
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
