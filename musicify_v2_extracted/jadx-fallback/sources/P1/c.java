package P1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements P1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f15281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f15282b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final float a(float r7, float[] r8, float[] r9) {
                float r0 = java.lang.Math.abs(r7)
                float r1 = java.lang.Math.signum(r7)
                int r2 = java.util.Arrays.binarySearch(r8, r0)
                if (r2 < 0) goto L12
                r7 = r9[r2]
                float r1 = r1 * r7
                return r1
            L12:
                int r2 = r2 + 1
                int r2 = -r2
                int r3 = r2 + (-1)
                int r4 = r8.length
                int r4 = r4 + (-1)
                r5 = 0
                if (r3 < r4) goto L2f
                int r0 = r8.length
                int r0 = r0 + (-1)
                r0 = r8[r0]
                int r8 = r8.length
                int r8 = r8 + (-1)
                r8 = r9[r8]
                int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r9 != 0) goto L2c
                return r5
            L2c:
                float r8 = r8 / r0
                float r8 = r8 * r7
                return r8
            L2f:
                r7 = -1
                if (r3 != r7) goto L3b
                r7 = 0
                r8 = r8[r7]
                r7 = r9[r7]
                r9 = r8
                r8 = r5
                r3 = r8
                goto L47
            L3b:
                r7 = r8[r3]
                r8 = r8[r2]
                r3 = r9[r3]
                r9 = r9[r2]
                r6 = r8
                r8 = r7
                r7 = r9
                r9 = r6
            L47:
                int r2 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
                if (r2 != 0) goto L4d
                r0 = r5
                goto L50
            L4d:
                float r0 = r0 - r8
                float r9 = r9 - r8
                float r0 = r0 / r9
            L50:
                r8 = 1065353216(0x3f800000, float:1.0)
                float r8 = java.lang.Math.min(r8, r0)
                float r8 = java.lang.Math.max(r5, r8)
                float r7 = r7 - r3
                float r7 = r7 * r8
                float r7 = r7 + r3
                float r7 = r7 * r1
                return r7
        }
    }

    static {
            return
    }

    public c(float[] r3, float[] r4) {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            int r1 = r4.length
            if (r0 != r1) goto Lf
            int r0 = r3.length
            if (r0 == 0) goto Lf
            r2.f15281a = r3
            r2.f15282b = r4
            return
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Array lengths must match and be nonzero"
            r2.<init>(r3)
            throw r2
    }

    @Override // P1.a
    public final float a(float r2) {
            r1 = this;
            float[] r0 = r1.f15282b
            float[] r1 = r1.f15281a
            float r1 = P1.c.a.a(r2, r0, r1)
            return r1
    }

    @Override // P1.a
    public final float b(float r2) {
            r1 = this;
            float[] r0 = r1.f15281a
            float[] r1 = r1.f15282b
            float r1 = P1.c.a.a(r2, r0, r1)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof P1.c
            if (r2 != 0) goto Ld
            return r1
        Ld:
            P1.c r5 = (P1.c) r5
            float[] r2 = r5.f15281a
            float[] r3 = r4.f15281a
            boolean r2 = java.util.Arrays.equals(r3, r2)
            if (r2 == 0) goto L24
            float[] r4 = r4.f15282b
            float[] r5 = r5.f15282b
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L24
            return r0
        L24:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float[] r0 = r1.f15281a
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            float[] r1 = r1.f15282b
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FontScaleConverter{fromSpValues="
            r0.<init>(r1)
            float[] r1 = r3.f15281a
            java.lang.String r1 = java.util.Arrays.toString(r1)
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.append(r1)
            java.lang.String r1 = ", toDpValues="
            r0.append(r1)
            float[] r3 = r3.f15282b
            java.lang.String r3 = java.util.Arrays.toString(r3)
            kotlin.jvm.internal.l.f(r3, r2)
            r0.append(r3)
            r3 = 125(0x7d, float:1.75E-43)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
