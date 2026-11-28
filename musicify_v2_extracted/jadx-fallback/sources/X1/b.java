package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends X1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f25407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f25408b;

        @Override // X1.b
        public final double b(double r1) {
                r0 = this;
                r1 = 0
                double[] r0 = r0.f25408b
                r0 = r0[r1]
                return r0
        }

        @Override // X1.b
        public final void c(double r1, double[] r3) {
                r0 = this;
                r1 = 0
                double[] r0 = r0.f25408b
                int r2 = r0.length
                java.lang.System.arraycopy(r0, r1, r3, r1, r2)
                return
        }

        @Override // X1.b
        public final void d(double r3, float[] r5) {
                r2 = this;
                r3 = 0
            L1:
                double[] r4 = r2.f25408b
                int r0 = r4.length
                if (r3 >= r0) goto Le
                r0 = r4[r3]
                float r4 = (float) r0
                r5[r3] = r4
                int r3 = r3 + 1
                goto L1
            Le:
                return
        }

        @Override // X1.b
        public final void e(double r3, double[] r5) {
                r2 = this;
                r3 = 0
            L1:
                double[] r4 = r2.f25408b
                int r4 = r4.length
                if (r3 >= r4) goto Ld
                r0 = 0
                r5[r3] = r0
                int r3 = r3 + 1
                goto L1
            Ld:
                return
        }

        @Override // X1.b
        public final double[] f() {
                r3 = this;
                double r0 = r3.f25407a
                r3 = 1
                double[] r3 = new double[r3]
                r2 = 0
                r3[r2] = r0
                return r3
        }
    }

    public static X1.b a(int r8, double[] r9, double[][] r10) {
            int r0 = r9.length
            r1 = 1
            r2 = 2
            if (r0 != r1) goto L6
            r8 = r2
        L6:
            if (r8 == 0) goto L44
            r0 = 0
            if (r8 == r2) goto L36
            X1.f r8 = new X1.f
            r8.<init>()
            r1 = r10[r0]
            int r1 = r1.length
            double[] r3 = new double[r1]
            r8.f25437c = r3
            r8.f25435a = r9
            r8.f25436b = r10
            if (r1 <= r2) goto L35
            r1 = 0
            r5 = r0
        L20:
            r3 = r1
            int r6 = r9.length
            if (r5 >= r6) goto L35
            r6 = r10[r5]
            r6 = r6[r0]
            if (r5 <= 0) goto L31
            double r1 = r6 - r1
            double r3 = r6 - r3
            java.lang.Math.hypot(r1, r3)
        L31:
            int r5 = r5 + 1
            r1 = r6
            goto L20
        L35:
            return r8
        L36:
            X1.b$a r8 = new X1.b$a
            r1 = r9[r0]
            r9 = r10[r0]
            r8.<init>()
            r8.f25407a = r1
            r8.f25408b = r9
            return r8
        L44:
            X1.g r8 = new X1.g
            r8.<init>(r9, r10)
            return r8
    }

    public abstract double b(double r1);

    public abstract void c(double r1, double[] r3);

    public abstract void d(double r1, float[] r3);

    public abstract void e(double r1, double[] r3);

    public abstract double[] f();
}
