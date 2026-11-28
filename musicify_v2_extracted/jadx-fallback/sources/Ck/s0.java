package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2401b;

    public s0(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f2400a = r1
            r0.f2401b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ck.s0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ck.s0 r5 = (Ck.s0) r5
            float r1 = r5.f2400a
            float r3 = r4.f2400a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r4 = r4.f2401b
            float r5 = r5.f2401b
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f2400a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f2401b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollAreaOffsets(start="
            r0.<init>(r1)
            float r1 = r2.f2400a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            float r2 = r2.f2401b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
