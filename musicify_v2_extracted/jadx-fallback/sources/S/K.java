package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements S.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18603d;

    public K(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f18600a = r1
            r0.f18601b = r2
            r0.f18602c = r3
            r0.f18603d = r4
            return
    }

    @Override // S.t1
    public final int a(O1.c r1) {
            r0 = this;
            float r0 = r0.f18603d
            int r0 = r1.x0(r0)
            return r0
    }

    @Override // S.t1
    public final int b(O1.c r1, O1.n r2) {
            r0 = this;
            float r0 = r0.f18602c
            int r0 = r1.x0(r0)
            return r0
    }

    @Override // S.t1
    public final int c(O1.c r1, O1.n r2) {
            r0 = this;
            float r0 = r0.f18600a
            int r0 = r1.x0(r0)
            return r0
    }

    @Override // S.t1
    public final int d(O1.c r1) {
            r0 = this;
            float r0 = r0.f18601b
            int r0 = r1.x0(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L32
        L3:
            boolean r0 = r3 instanceof S.K
            if (r0 != 0) goto L8
            goto L34
        L8:
            S.K r3 = (S.K) r3
            float r0 = r3.f18600a
            float r1 = r2.f18600a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 == 0) goto L34
            float r0 = r2.f18601b
            float r1 = r3.f18601b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L34
            float r0 = r2.f18602c
            float r1 = r3.f18602c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L34
            float r2 = r2.f18603d
            float r3 = r3.f18603d
            boolean r2 = O1.f.e(r2, r3)
            if (r2 == 0) goto L34
        L32:
            r2 = 1
            return r2
        L34:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f18600a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f18601b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f18602c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f18603d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Insets(left="
            r0.<init>(r1)
            float r1 = r3.f18600a
            java.lang.String r2 = ", top="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f18601b
            java.lang.String r2 = ", right="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f18602c
            java.lang.String r2 = ", bottom="
            J3.C1358q.e(r1, r2, r0)
            float r3 = r3.f18603d
            java.lang.String r3 = O1.f.g(r3)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
