package p291o1;

/* JADX INFO: renamed from: o1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5582q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f66792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f66793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f66794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f66795d;

    public C5582q(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f66792a = r1
            r0.f66793b = r2
            r0.f66794c = r3
            r0.f66795d = r4
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 < 0) goto L11
            goto L16
        L11:
            java.lang.String r1 = "Left must be non-negative"
            p234l1.a.a(r1)
        L16:
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 < 0) goto L1b
            goto L20
        L1b:
            java.lang.String r1 = "Top must be non-negative"
            p234l1.a.a(r1)
        L20:
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L25
            goto L2a
        L25:
            java.lang.String r1 = "Right must be non-negative"
            p234l1.a.a(r1)
        L2a:
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L2f
            return
        L2f:
            java.lang.String r0 = "Bottom must be non-negative"
            p234l1.a.a(r0)
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p291o1.C5582q
            if (r1 != 0) goto L9
            goto L36
        L9:
            o1.q r4 = (p291o1.C5582q) r4
            float r1 = r4.f66792a
            float r2 = r3.f66792a
            boolean r1 = O1.f.e(r2, r1)
            if (r1 != 0) goto L16
            goto L36
        L16:
            float r1 = r3.f66793b
            float r2 = r4.f66793b
            boolean r1 = O1.f.e(r1, r2)
            if (r1 != 0) goto L21
            goto L36
        L21:
            float r1 = r3.f66794c
            float r2 = r4.f66794c
            boolean r1 = O1.f.e(r1, r2)
            if (r1 != 0) goto L2c
            goto L36
        L2c:
            float r3 = r3.f66795d
            float r4 = r4.f66795d
            boolean r3 = O1.f.e(r3, r4)
            if (r3 != 0) goto L38
        L36:
            r3 = 0
            return r3
        L38:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f66792a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f66793b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f66794c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f66795d
            int r3 = F9.g.b(r3, r0, r1)
            r0 = 1
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DpTouchBoundsExpansion(start="
            r0.<init>(r1)
            float r1 = r3.f66792a
            java.lang.String r2 = ", top="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f66793b
            java.lang.String r2 = ", end="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f66794c
            java.lang.String r2 = ", bottom="
            J3.C1358q.e(r1, r2, r0)
            float r3 = r3.f66795d
            java.lang.String r3 = O1.f.g(r3)
            r0.append(r3)
            java.lang.String r3 = ", isLayoutDirectionAware=true)"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
