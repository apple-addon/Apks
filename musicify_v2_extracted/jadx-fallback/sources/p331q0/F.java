package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f68949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f68950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68951d;

    public F(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f68948a = r1
            r0.f68949b = r2
            r0.f68950c = r3
            r0.f68951d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof p331q0.F
            if (r0 != 0) goto L9
            goto L2b
        L9:
            q0.F r3 = (p331q0.F) r3
            float r0 = r3.f68948a
            float r1 = r2.f68948a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L16
            goto L2b
        L16:
            float r0 = r2.f68949b
            float r1 = r3.f68949b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L21
            goto L2b
        L21:
            float r0 = r2.f68950c
            float r1 = r3.f68950c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2d
        L2b:
            r2 = 0
            return r2
        L2d:
            float r2 = r2.f68951d
            float r3 = r3.f68951d
            boolean r2 = O1.f.e(r2, r3)
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f68948a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f68949b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f68950c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f68951d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
