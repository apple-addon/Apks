package p479X1;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: X1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7576c {

    /* JADX INFO: renamed from: b */
    public static final C7576c f25753b = new C7576c();

    /* JADX INFO: renamed from: c */
    public static final String[] f25754c = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a */
    public String f25755a = "identity";

    /* JADX INFO: renamed from: X1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C7576c {

        /* JADX INFO: renamed from: d */
        public final double f25756d;

        /* JADX INFO: renamed from: e */
        public final double f25757e;

        /* JADX INFO: renamed from: f */
        public final double f25758f;

        /* JADX INFO: renamed from: g */
        public final double f25759g;

        public a(String str) {
            this.f25755a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f25756d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.f25757e = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.f25758f = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.f25759g = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        @Override // p479X1.C7576c
        /* JADX INFO: renamed from: a */
        public final double mo10068a(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > 0.01d) {
                d11 *= 0.5d;
                d12 = m10070d(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double dM10070d = m10070d(d13);
            double d14 = d12 + d11;
            double dM10070d2 = m10070d(d14);
            double dM10071e = m10071e(d13);
            return (((d10 - dM10070d) * (m10071e(d14) - dM10071e)) / (dM10070d2 - dM10070d)) + dM10071e;
        }

        @Override // p479X1.C7576c
        /* JADX INFO: renamed from: b */
        public final double mo10069b(double d10) {
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > 1.0E-4d) {
                d11 *= 0.5d;
                d12 = m10070d(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double d14 = d12 + d11;
            return (m10071e(d14) - m10071e(d13)) / (m10070d(d14) - m10070d(d13));
        }

        /* JADX INFO: renamed from: d */
        public final double m10070d(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            double d13 = d11 * d12 * d10;
            double d14 = d12 * d10 * d10;
            return (this.f25758f * d14) + (this.f25756d * d13) + (d10 * d10 * d10);
        }

        /* JADX INFO: renamed from: e */
        public final double m10071e(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            double d13 = d11 * d12 * d10;
            double d14 = d12 * d10 * d10;
            return (this.f25759g * d14) + (this.f25757e * d13) + (d10 * d10 * d10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7576c m10067c(String str) {
        byte b10 = 3;
        char c10 = 0;
        char c11 = 2;
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            C7585l c7585l = new C7585l();
            c7585l.f25755a = str;
            double[] dArr = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i10 = 0;
            while (iIndexOf2 != -1) {
                dArr[i10] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i10++;
            }
            dArr[i10] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr, i10 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d10 = 1.0d / ((double) length2);
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr3 = new double[length];
            int i11 = 0;
            while (i11 < dArrCopyOf.length) {
                double d11 = dArrCopyOf[i11];
                int i12 = i11 + length2;
                dArr2[i12][c10] = d11;
                char c12 = c10;
                char c13 = c11;
                double d12 = ((double) i11) * d10;
                dArr3[i12] = d12;
                if (i11 > 0) {
                    int i13 = (length2 * 2) + i11;
                    dArr2[i13][c12] = d11 + 1.0d;
                    dArr3[i13] = d12 + 1.0d;
                    int i14 = i11 - 1;
                    dArr2[i14][c12] = (d11 - 1.0d) - d10;
                    dArr3[i14] = (d12 - 1.0d) - d10;
                }
                i11++;
                c10 = c12;
                c11 = c13;
            }
            C7580g c7580g = new C7580g(dArr3, dArr2);
            System.out.println(" 0 " + c7580g.mo10054b(0.0d));
            System.out.println(" 1 " + c7580g.mo10054b(1.0d));
            c7585l.f25807d = c7580g;
            return c7585l;
        }
        if (str.startsWith("Schlick")) {
            C7582i c7582i = new C7582i();
            c7582i.f25755a = str;
            int iIndexOf3 = str.indexOf(40);
            int iIndexOf4 = str.indexOf(44, iIndexOf3);
            c7582i.f25791d = Double.parseDouble(str.substring(iIndexOf3 + 1, iIndexOf4).trim());
            int i15 = iIndexOf4 + 1;
            c7582i.f25792e = Double.parseDouble(str.substring(i15, str.indexOf(44, i15)).trim());
            return c7582i;
        }
        switch (str.hashCode()) {
            case -1354466595:
                b10 = !str.equals("accelerate") ? (byte) -1 : (byte) 0;
                break;
            case -1263948740:
                b10 = !str.equals("decelerate") ? (byte) -1 : (byte) 1;
                break;
            case -1197605014:
                b10 = !str.equals("anticipate") ? (byte) -1 : (byte) 2;
                break;
            case -1102672091:
                if (!str.equals("linear")) {
                    b10 = -1;
                }
                break;
            case -749065269:
                b10 = !str.equals("overshoot") ? (byte) -1 : (byte) 4;
                break;
            case 1312628413:
                b10 = !str.equals("standard") ? (byte) -1 : (byte) 5;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case 3:
                return new a("cubic(1, 1, 0, 0)");
            case 4:
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case 5:
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f25754c));
                return f25753b;
        }
    }

    /* JADX INFO: renamed from: b */
    public double mo10069b(double d10) {
        return 1.0d;
    }

    public final String toString() {
        return this.f25755a;
    }

    /* JADX INFO: renamed from: a */
    public double mo10068a(double d10) {
        return d10;
    }
}
