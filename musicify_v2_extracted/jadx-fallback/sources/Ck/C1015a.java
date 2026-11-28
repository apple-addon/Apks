package Ck;

/* JADX INFO: renamed from: Ck.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1015a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2296d;

    public C1015a(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f2293a = r1
            r0.f2294b = r2
            r0.f2295c = r3
            r0.f2296d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ck.C1015a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ck.a r5 = (Ck.C1015a) r5
            float r1 = r5.f2293a
            float r3 = r4.f2293a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f2294b
            float r3 = r5.f2294b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.f2295c
            float r3 = r5.f2295c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r4 = r4.f2296d
            float r5 = r5.f2296d
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f2293a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f2294b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f2295c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f2296d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AbsolutePixelPadding(start="
            r0.<init>(r1)
            float r1 = r2.f2293a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            float r1 = r2.f2294b
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            float r1 = r2.f2295c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            float r2 = r2.f2296d
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
