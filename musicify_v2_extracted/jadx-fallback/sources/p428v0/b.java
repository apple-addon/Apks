package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77102d;

    public b(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f77099a = r1
            r0.f77100b = r2
            r0.f77101c = r3
            r0.f77102d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p428v0.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            v0.b r5 = (p428v0.b) r5
            float r1 = r5.f77099a
            float r3 = r4.f77099a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.f77100b
            float r3 = r5.f77100b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.f77101c
            float r3 = r5.f77101c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r4 = r4.f77102d
            float r5 = r5.f77102d
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L2d
            return r0
        L2d:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f77099a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f77100b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f77101c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f77102d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RippleAlpha(draggedAlpha="
            r0.<init>(r1)
            float r1 = r2.f77099a
            r0.append(r1)
            java.lang.String r1 = ", focusedAlpha="
            r0.append(r1)
            float r1 = r2.f77100b
            r0.append(r1)
            java.lang.String r1 = ", hoveredAlpha="
            r0.append(r1)
            float r1 = r2.f77101c
            r0.append(r1)
            java.lang.String r1 = ", pressedAlpha="
            r0.append(r1)
            float r2 = r2.f77102d
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
