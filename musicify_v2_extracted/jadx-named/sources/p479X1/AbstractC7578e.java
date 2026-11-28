package p479X1;

import androidx.constraintlayout.widget.C8837a;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p000A.C0004e;

/* JADX INFO: renamed from: X1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7578e {

    /* JADX INFO: renamed from: a */
    public a f25760a;

    /* JADX INFO: renamed from: b */
    public String f25761b;

    /* JADX INFO: renamed from: c */
    public int f25762c;

    /* JADX INFO: renamed from: d */
    public String f25763d;

    /* JADX INFO: renamed from: e */
    public int f25764e;

    /* JADX INFO: renamed from: f */
    public ArrayList<b> f25765f;

    /* JADX INFO: renamed from: X1.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C7581h f25766a;

        /* JADX INFO: renamed from: b */
        public float[] f25767b;

        /* JADX INFO: renamed from: c */
        public double[] f25768c;

        /* JADX INFO: renamed from: d */
        public float[] f25769d;

        /* JADX INFO: renamed from: e */
        public float[] f25770e;

        /* JADX INFO: renamed from: f */
        public float[] f25771f;

        /* JADX INFO: renamed from: g */
        public AbstractC7575b f25772g;

        /* JADX INFO: renamed from: h */
        public double[] f25773h;
    }

    /* JADX INFO: renamed from: X1.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f25774a;

        /* JADX INFO: renamed from: b */
        public final float f25775b;

        /* JADX INFO: renamed from: c */
        public final float f25776c;

        /* JADX INFO: renamed from: d */
        public final float f25777d;

        /* JADX INFO: renamed from: e */
        public final float f25778e;

        public b(float f10, float f11, float f12, float f13, int i10) {
            this.f25774a = i10;
            this.f25775b = f13;
            this.f25776c = f11;
            this.f25777d = f10;
            this.f25778e = f12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0099  */
    /* JADX WARN: Code duplicated, block: B:20:0x009f  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d6  */
    /* JADX INFO: renamed from: a */
    public final float m10072a(float f10) {
        double d10;
        double d11;
        double dSignum;
        double dAbs;
        a aVar = this.f25760a;
        AbstractC7575b abstractC7575b = aVar.f25772g;
        char c10 = 2;
        if (abstractC7575b != null) {
            abstractC7575b.mo10055c(f10, aVar.f25773h);
        } else {
            double[] dArr = aVar.f25773h;
            dArr[0] = aVar.f25770e[0];
            dArr[1] = aVar.f25771f[0];
            dArr[2] = aVar.f25767b[0];
        }
        double[] dArr2 = aVar.f25773h;
        double d12 = dArr2[0];
        double d13 = dArr2[1];
        double d14 = f10;
        C7581h c7581h = aVar.f25766a;
        c7581h.getClass();
        double d15 = 0.0d;
        if (d14 > 0.0d) {
            if (d14 >= 1.0d) {
                d15 = 1.0d;
            } else {
                int iBinarySearch = Arrays.binarySearch(c7581h.f25787b, d14);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                float[] fArr = c7581h.f25786a;
                float f11 = fArr[iBinarySearch];
                int i10 = iBinarySearch - 1;
                float f12 = fArr[i10];
                c10 = 2;
                d12 = d12;
                double[] dArr3 = c7581h.f25787b;
                double d16 = dArr3[iBinarySearch];
                double d17 = dArr3[i10];
                double d18 = ((double) (f11 - f12)) / (d16 - d17);
                d10 = 2.0d;
                d15 = ((((d14 * d14) - (d17 * d17)) * d18) / 2.0d) + ((d14 - d17) * (((double) f12) - (d18 * d17))) + c7581h.f25788c[i10];
            }
            d11 = d15 + d13;
            switch (c7581h.f25790e) {
                case 1:
                    dSignum = Math.signum(0.5d - (d11 % 1.0d));
                    break;
                case 2:
                    dAbs = Math.abs((((d11 * 4.0d) + 1.0d) % 4.0d) - d10);
                    dSignum = 1.0d - dAbs;
                    break;
                case 3:
                    dSignum = (((d11 * d10) + 1.0d) % d10) - 1.0d;
                    break;
                case 4:
                    dSignum = 1.0d - (((d11 * d10) + 1.0d) % d10);
                    break;
                case 5:
                    dSignum = Math.cos((d13 + d11) * 6.283185307179586d);
                    break;
                case 6:
                    double dAbs2 = 1.0d - Math.abs(((d11 * 4.0d) % 4.0d) - d10);
                    dAbs = dAbs2 * dAbs2;
                    dSignum = 1.0d - dAbs;
                    break;
                case 7:
                    dSignum = c7581h.f25789d.mo10054b(d11 % 1.0d);
                    break;
                default:
                    dSignum = Math.sin(6.283185307179586d * d11);
                    break;
            }
            return (float) ((dSignum * aVar.f25773h[c10]) + d12);
        }
        d10 = 2.0d;
        d11 = d15 + d13;
        switch (c7581h.f25790e) {
            case 1:
                dSignum = Math.signum(0.5d - (d11 % 1.0d));
                break;
            case 2:
                dAbs = Math.abs((((d11 * 4.0d) + 1.0d) % 4.0d) - d10);
                dSignum = 1.0d - dAbs;
                break;
            case 3:
                dSignum = (((d11 * d10) + 1.0d) % d10) - 1.0d;
                break;
            case 4:
                dSignum = 1.0d - (((d11 * d10) + 1.0d) % d10);
                break;
            case 5:
                dSignum = Math.cos((d13 + d11) * 6.283185307179586d);
                break;
            case 6:
                double dAbs3 = 1.0d - Math.abs(((d11 * 4.0d) % 4.0d) - d10);
                dAbs = dAbs3 * dAbs3;
                dSignum = 1.0d - dAbs;
                break;
            case 7:
                dSignum = c7581h.f25789d.mo10054b(d11 % 1.0d);
                break;
            default:
                dSignum = Math.sin(6.283185307179586d * d11);
                break;
        }
        return (float) ((dSignum * aVar.f25773h[c10]) + d12);
    }

    /* JADX INFO: renamed from: c */
    public final void m10074c() {
        int i10;
        int i11;
        double d10;
        int i12;
        ArrayList<b> arrayList = this.f25765f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new C7577d());
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        int i13 = this.f25762c;
        String str = this.f25763d;
        a aVar = new a();
        C7581h c7581h = new C7581h();
        c7581h.f25786a = new float[0];
        c7581h.f25787b = new double[0];
        aVar.f25766a = c7581h;
        c7581h.f25790e = i13;
        if (str != null) {
            double[] dArr3 = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            i11 = 0;
            i10 = 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i14 = 0;
            d10 = 1.0d;
            while (iIndexOf2 != -1) {
                dArr3[i14] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i14++;
            }
            dArr3[i14] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr3, i14 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d11 = 1.0d / ((double) length2);
            double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, 1);
            double[] dArr5 = new double[length];
            int i15 = 0;
            while (i15 < dArrCopyOf.length) {
                double d12 = dArrCopyOf[i15];
                int i16 = i15 + length2;
                dArr4[i16][0] = d12;
                double d13 = d11;
                double d14 = ((double) i15) * d13;
                dArr5[i16] = d14;
                if (i15 > 0) {
                    int i17 = (length2 * 2) + i15;
                    dArr4[i17][0] = d12 + 1.0d;
                    dArr5[i17] = d14 + 1.0d;
                    int i18 = i15 - 1;
                    dArr4[i18][0] = (d12 - 1.0d) - d13;
                    dArr5[i18] = (d14 - 1.0d) - d13;
                }
                i15++;
                d11 = d13;
            }
            c7581h.f25789d = new C7580g(dArr5, dArr4);
        } else {
            i10 = 1;
            i11 = 0;
            d10 = 1.0d;
        }
        aVar.f25767b = new float[size];
        aVar.f25768c = new double[size];
        aVar.f25769d = new float[size];
        aVar.f25770e = new float[size];
        aVar.f25771f = new float[size];
        float[] fArr = new float[size];
        this.f25760a = aVar;
        int i19 = i11;
        for (b bVar : arrayList) {
            float f10 = bVar.f25777d;
            dArr[i19] = ((double) f10) * 0.01d;
            double[] dArr6 = dArr2[i19];
            float f11 = bVar.f25775b;
            dArr6[i11] = f11;
            float f12 = bVar.f25776c;
            dArr6[i10] = f12;
            float f13 = bVar.f25778e;
            dArr6[r4] = f13;
            a aVar2 = this.f25760a;
            aVar2.f25768c[i19] = ((double) bVar.f25774a) / 100.0d;
            aVar2.f25769d[i19] = f10;
            aVar2.f25770e[i19] = f12;
            aVar2.f25771f[i19] = f13;
            aVar2.f25767b[i19] = f11;
            i19++;
        }
        a aVar3 = this.f25760a;
        double[] dArr7 = aVar3.f25768c;
        int length3 = dArr7.length;
        int[] iArr = new int[2];
        iArr[i10] = 3;
        iArr[i11] = length3;
        double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        float[] fArr2 = aVar3.f25767b;
        aVar3.f25773h = new double[fArr2.length + 2];
        double[] dArr9 = new double[fArr2.length + 2];
        double d15 = dArr7[i11];
        double d16 = 0.0d;
        float[] fArr3 = aVar3.f25769d;
        C7581h c7581h2 = aVar3.f25766a;
        if (d15 > 0.0d) {
            c7581h2.m10079a(0.0d, fArr3[i11]);
        }
        int length4 = dArr7.length - 1;
        if (dArr7[length4] < d10) {
            c7581h2.m10079a(d10, fArr3[length4]);
        }
        for (int i20 = i11; i20 < dArr8.length; i20++) {
            double[] dArr10 = dArr8[i20];
            dArr10[i11] = aVar3.f25770e[i20];
            dArr10[i10] = aVar3.f25771f[i20];
            dArr10[2] = fArr2[i20];
            c7581h2.m10079a(dArr7[i20], fArr3[i20]);
        }
        double d17 = 0.0d;
        int i21 = i11;
        while (true) {
            float[] fArr4 = c7581h2.f25786a;
            if (i21 >= fArr4.length) {
                break;
            }
            d17 += (double) fArr4[i21];
            i21++;
        }
        double d18 = 0.0d;
        int i22 = i10;
        while (true) {
            float[] fArr5 = c7581h2.f25786a;
            if (i22 >= fArr5.length) {
                break;
            }
            int i23 = i22 - 1;
            float f14 = (fArr5[i23] + fArr5[i22]) / 2.0f;
            double[] dArr11 = c7581h2.f25787b;
            d18 = ((dArr11[i22] - dArr11[i23]) * ((double) f14)) + d18;
            i22++;
        }
        int i24 = i11;
        while (true) {
            float[] fArr6 = c7581h2.f25786a;
            if (i24 >= fArr6.length) {
                break;
            }
            fArr6[i24] = fArr6[i24] * ((float) (d17 / d18));
            i24++;
            d16 = d16;
        }
        c7581h2.f25788c[i11] = d16;
        int i25 = i10;
        while (true) {
            float[] fArr7 = c7581h2.f25786a;
            if (i25 >= fArr7.length) {
                break;
            }
            int i26 = i25 - 1;
            float f15 = (fArr7[i26] + fArr7[i25]) / 2.0f;
            double[] dArr12 = c7581h2.f25787b;
            double d19 = dArr12[i25] - dArr12[i26];
            double[] dArr13 = c7581h2.f25788c;
            dArr13[i25] = (d19 * ((double) f15)) + dArr13[i26];
            i25++;
        }
        if (dArr7.length > i10) {
            i12 = i11;
            aVar3.f25772g = AbstractC7575b.m10066a(i12, dArr7, dArr8);
        } else {
            i12 = i11;
            aVar3.f25772g = null;
        }
        AbstractC7575b.m10066a(i12, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f25761b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (b bVar : this.f25765f) {
            StringBuilder sbM32e = C0004e.m32e(string, "[");
            sbM32e.append(bVar.f25774a);
            sbM32e.append(" , ");
            sbM32e.append(decimalFormat.format(bVar.f25775b));
            sbM32e.append("] ");
            string = sbM32e.toString();
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public void mo10073b(C8837a c8837a) {
    }
}
