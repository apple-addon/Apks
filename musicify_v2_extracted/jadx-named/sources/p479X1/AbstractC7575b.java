package p479X1;

/* JADX INFO: renamed from: X1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7575b {

    /* JADX INFO: renamed from: X1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC7575b {

        /* JADX INFO: renamed from: a */
        public double f25751a;

        /* JADX INFO: renamed from: b */
        public double[] f25752b;

        @Override // p479X1.AbstractC7575b
        /* JADX INFO: renamed from: b */
        public final double mo10054b(double d10) {
            return this.f25752b[0];
        }

        @Override // p479X1.AbstractC7575b
        /* JADX INFO: renamed from: c */
        public final void mo10055c(double d10, double[] dArr) {
            double[] dArr2 = this.f25752b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p479X1.AbstractC7575b
        /* JADX INFO: renamed from: d */
        public final void mo10056d(double d10, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.f25752b;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // p479X1.AbstractC7575b
        /* JADX INFO: renamed from: e */
        public final void mo10057e(double d10, double[] dArr) {
            for (int i10 = 0; i10 < this.f25752b.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // p479X1.AbstractC7575b
        /* JADX INFO: renamed from: f */
        public final double[] mo10058f() {
            return new double[]{this.f25751a};
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC7575b m10066a(int i10, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i10 = 2;
        }
        if (i10 == 0) {
            return new C7580g(dArr, dArr2);
        }
        if (i10 == 2) {
            double d10 = dArr[0];
            double[] dArr3 = dArr2[0];
            a aVar = new a();
            aVar.f25751a = d10;
            aVar.f25752b = dArr3;
            return aVar;
        }
        C7579f c7579f = new C7579f();
        int length = dArr2[0].length;
        c7579f.f25781c = new double[length];
        c7579f.f25779a = dArr;
        c7579f.f25780b = dArr2;
        if (length > 2) {
            double d11 = 0.0d;
            int i11 = 0;
            while (true) {
                double d12 = d11;
                if (i11 >= dArr.length) {
                    break;
                }
                double d13 = dArr2[i11][0];
                if (i11 > 0) {
                    Math.hypot(d13 - d11, d13 - d12);
                }
                i11++;
                d11 = d13;
            }
        }
        return c7579f;
    }

    /* JADX INFO: renamed from: b */
    public abstract double mo10054b(double d10);

    /* JADX INFO: renamed from: c */
    public abstract void mo10055c(double d10, double[] dArr);

    /* JADX INFO: renamed from: d */
    public abstract void mo10056d(double d10, float[] fArr);

    /* JADX INFO: renamed from: e */
    public abstract void mo10057e(double d10, double[] dArr);

    /* JADX INFO: renamed from: f */
    public abstract double[] mo10058f();
}
