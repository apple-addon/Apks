package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f25442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f25443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f25444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X1.g f25445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25446e;

    public final void a(double r5, float r7) {
            r4 = this;
            float[] r0 = r4.f25442a
            int r0 = r0.length
            int r0 = r0 + 1
            double[] r1 = r4.f25443b
            int r1 = java.util.Arrays.binarySearch(r1, r5)
            if (r1 >= 0) goto L10
            int r1 = -r1
            int r1 = r1 + (-1)
        L10:
            double[] r2 = r4.f25443b
            double[] r2 = java.util.Arrays.copyOf(r2, r0)
            r4.f25443b = r2
            float[] r2 = r4.f25442a
            float[] r2 = java.util.Arrays.copyOf(r2, r0)
            r4.f25442a = r2
            double[] r2 = new double[r0]
            r4.f25444c = r2
            double[] r2 = r4.f25443b
            int r3 = r1 + 1
            int r0 = r0 - r1
            int r0 = r0 + (-1)
            java.lang.System.arraycopy(r2, r1, r2, r3, r0)
            double[] r0 = r4.f25443b
            r0[r1] = r5
            float[] r4 = r4.f25442a
            r4[r1] = r7
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "pos ="
            r0.<init>(r1)
            double[] r1 = r2.f25443b
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = " period="
            r0.append(r1)
            float[] r2 = r2.f25442a
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
