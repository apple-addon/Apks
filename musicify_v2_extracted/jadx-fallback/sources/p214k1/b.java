package p214k1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f61758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f61759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61761d;

    public b(float r1, float r2, int r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f61758a = r1
            r0.f61759b = r2
            r0.f61760c = r4
            r0.f61761d = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof p214k1.b
            if (r0 == 0) goto L26
            k1.b r5 = (p214k1.b) r5
            float r0 = r5.f61758a
            float r1 = r4.f61758a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            float r0 = r5.f61759b
            float r1 = r4.f61759b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            long r0 = r5.f61760c
            long r2 = r4.f61760c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L26
            int r5 = r5.f61761d
            int r4 = r4.f61761d
            if (r5 != r4) goto L26
            r4 = 1
            return r4
        L26:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f61758a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r4.f61759b
            int r0 = F9.g.b(r2, r0, r1)
            long r2 = r4.f61760c
            int r0 = F9.h.b(r0, r1, r2)
            int r4 = r4.f61761d
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RotaryScrollEvent(verticalScrollPixels="
            r0.<init>(r1)
            float r1 = r3.f61758a
            r0.append(r1)
            java.lang.String r1 = ",horizontalScrollPixels="
            r0.append(r1)
            float r1 = r3.f61759b
            r0.append(r1)
            java.lang.String r1 = ",uptimeMillis="
            r0.append(r1)
            long r1 = r3.f61760c
            r0.append(r1)
            java.lang.String r1 = ",deviceId="
            r0.append(r1)
            int r3 = r3.f61761d
            r1 = 41
            java.lang.String r3 = J3.C1366x.d(r0, r3, r1)
            return r3
    }
}
