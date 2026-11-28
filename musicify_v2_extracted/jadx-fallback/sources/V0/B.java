package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends V0.C2559z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f23178b;

    public B(float[] r2) {
            r1 = this;
            android.graphics.ColorMatrixColorFilter r0 = new android.graphics.ColorMatrixColorFilter
            r0.<init>(r2)
            r1.<init>(r0)
            r1.f23178b = r2
            return
    }

    public final float[] a() {
            r2 = this;
            float[] r0 = r2.f23178b
            if (r0 != 0) goto L23
            android.graphics.ColorFilter r0 = r2.f23314a
            boolean r1 = r0 instanceof android.graphics.ColorMatrixColorFilter
            if (r1 == 0) goto L1b
            android.graphics.ColorMatrixColorFilter r0 = (android.graphics.ColorMatrixColorFilter) r0
            android.graphics.ColorMatrix r1 = new android.graphics.ColorMatrix
            r1.<init>()
            r0.getColorMatrix(r1)
            float[] r0 = r1.getArray()
            r2.f23178b = r0
            return r0
        L1b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version"
            r2.<init>(r0)
            throw r2
        L23:
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof V0.B
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float[] r3 = r3.a()
            V0.B r4 = (V0.B) r4
            float[] r4 = r4.a()
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 != 0) goto L1b
            return r2
        L1b:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            float[] r0 = r0.f23178b
            if (r0 == 0) goto L9
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorMatrixColorFilter(colorMatrix="
            r0.<init>(r1)
            float[] r4 = r4.f23178b
            r1 = 41
            if (r4 != 0) goto L10
            java.lang.String r4 = "null"
            goto L25
        L10:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ColorMatrix(values="
            r2.<init>(r3)
            java.lang.String r4 = java.util.Arrays.toString(r4)
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = r2.toString()
        L25:
            r0.append(r4)
            r0.append(r1)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
