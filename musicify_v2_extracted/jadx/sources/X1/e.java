package X1;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f25416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<b> f25421f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f25422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f25423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double[] f25424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f25425d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f25426e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float[] f25427f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public X1.b f25428g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double[] f25429h;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f25431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f25432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f25433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f25434e;

        public b(float f10, float f11, float f12, float f13, int i10) {
            this.f25430a = i10;
            this.f25431b = f13;
            this.f25432c = f11;
            this.f25433d = f10;
            this.f25434e = f12;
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
    public final float a(float f10) {
        double d10;
        double d11;
        double dSignum;
        double dAbs;
        a aVar = this.f25416a;
        X1.b bVar = aVar.f25428g;
        char c10 = 2;
        if (bVar != null) {
            bVar.c(f10, aVar.f25429h);
        } else {
            double[] dArr = aVar.f25429h;
            dArr[0] = aVar.f25426e[0];
            dArr[1] = aVar.f25427f[0];
            dArr[2] = aVar.f25423b[0];
        }
        double[] dArr2 = aVar.f25429h;
        double d12 = dArr2[0];
        double d13 = dArr2[1];
        double d14 = f10;
        h hVar = aVar.f25422a;
        hVar.getClass();
        double d15 = 0.0d;
        if (d14 > 0.0d) {
            if (d14 >= 1.0d) {
                d15 = 1.0d;
            } else {
                int iBinarySearch = Arrays.binarySearch(hVar.f25443b, d14);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                float[] fArr = hVar.f25442a;
                float f11 = fArr[iBinarySearch];
                int i10 = iBinarySearch - 1;
                float f12 = fArr[i10];
                c10 = 2;
                d12 = d12;
                double[] dArr3 = hVar.f25443b;
                double d16 = dArr3[iBinarySearch];
                double d17 = dArr3[i10];
                double d18 = ((double) (f11 - f12)) / (d16 - d17);
                d10 = 2.0d;
                d15 = ((((d14 * d14) - (d17 * d17)) * d18) / 2.0d) + ((d14 - d17) * (((double) f12) - (d18 * d17))) + hVar.f25444c[i10];
            }
            d11 = d15 + d13;
            switch (hVar.f25446e) {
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
                    dSignum = hVar.f25445d.b(d11 % 1.0d);
                    break;
                default:
                    dSignum = Math.sin(6.283185307179586d * d11);
                    break;
            }
            return (float) ((dSignum * aVar.f25429h[c10]) + d12);
        }
        d10 = 2.0d;
        d11 = d15 + d13;
        switch (hVar.f25446e) {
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
                dSignum = hVar.f25445d.b(d11 % 1.0d);
                break;
            default:
                dSignum = Math.sin(6.283185307179586d * d11);
                break;
        }
        return (float) ((dSignum * aVar.f25429h[c10]) + d12);
    }

    public final void c() {
        int i10;
        int i11;
        double d10;
        int i12;
        ArrayList<b> arrayList = this.f25421f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new d());
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        int i13 = this.f25418c;
        String str = this.f25419d;
        a aVar = new a();
        h hVar = new h();
        hVar.f25442a = new float[0];
        hVar.f25443b = new double[0];
        aVar.f25422a = hVar;
        hVar.f25446e = i13;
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
            hVar.f25445d = new g(dArr5, dArr4);
        } else {
            i10 = 1;
            i11 = 0;
            d10 = 1.0d;
        }
        aVar.f25423b = new float[size];
        aVar.f25424c = new double[size];
        aVar.f25425d = new float[size];
        aVar.f25426e = new float[size];
        aVar.f25427f = new float[size];
        float[] fArr = new float[size];
        this.f25416a = aVar;
        int i19 = i11;
        for (b bVar : arrayList) {
            float f10 = bVar.f25433d;
            dArr[i19] = ((double) f10) * 0.01d;
            double[] dArr6 = dArr2[i19];
            float f11 = bVar.f25431b;
            dArr6[i11] = f11;
            float f12 = bVar.f25432c;
            dArr6[i10] = f12;
            float f13 = bVar.f25434e;
            dArr6[r4] = f13;
            a aVar2 = this.f25416a;
            aVar2.f25424c[i19] = ((double) bVar.f25430a) / 100.0d;
            aVar2.f25425d[i19] = f10;
            aVar2.f25426e[i19] = f12;
            aVar2.f25427f[i19] = f13;
            aVar2.f25423b[i19] = f11;
            i19++;
        }
        a aVar3 = this.f25416a;
        double[] dArr7 = aVar3.f25424c;
        int length3 = dArr7.length;
        int[] iArr = new int[2];
        iArr[i10] = 3;
        iArr[i11] = length3;
        double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        float[] fArr2 = aVar3.f25423b;
        aVar3.f25429h = new double[fArr2.length + 2];
        double[] dArr9 = new double[fArr2.length + 2];
        double d15 = dArr7[i11];
        double d16 = 0.0d;
        float[] fArr3 = aVar3.f25425d;
        h hVar2 = aVar3.f25422a;
        if (d15 > 0.0d) {
            hVar2.a(0.0d, fArr3[i11]);
        }
        int length4 = dArr7.length - 1;
        if (dArr7[length4] < d10) {
            hVar2.a(d10, fArr3[length4]);
        }
        for (int i20 = i11; i20 < dArr8.length; i20++) {
            double[] dArr10 = dArr8[i20];
            dArr10[i11] = aVar3.f25426e[i20];
            dArr10[i10] = aVar3.f25427f[i20];
            dArr10[2] = fArr2[i20];
            hVar2.a(dArr7[i20], fArr3[i20]);
        }
        double d17 = 0.0d;
        int i21 = i11;
        while (true) {
            float[] fArr4 = hVar2.f25442a;
            if (i21 >= fArr4.length) {
                break;
            }
            d17 += (double) fArr4[i21];
            i21++;
        }
        double d18 = 0.0d;
        int i22 = i10;
        while (true) {
            float[] fArr5 = hVar2.f25442a;
            if (i22 >= fArr5.length) {
                break;
            }
            int i23 = i22 - 1;
            float f14 = (fArr5[i23] + fArr5[i22]) / 2.0f;
            double[] dArr11 = hVar2.f25443b;
            d18 = ((dArr11[i22] - dArr11[i23]) * ((double) f14)) + d18;
            i22++;
        }
        int i24 = i11;
        while (true) {
            float[] fArr6 = hVar2.f25442a;
            if (i24 >= fArr6.length) {
                break;
            }
            fArr6[i24] = fArr6[i24] * ((float) (d17 / d18));
            i24++;
            d16 = d16;
        }
        hVar2.f25444c[i11] = d16;
        int i25 = i10;
        while (true) {
            float[] fArr7 = hVar2.f25442a;
            if (i25 >= fArr7.length) {
                break;
            }
            int i26 = i25 - 1;
            float f15 = (fArr7[i26] + fArr7[i25]) / 2.0f;
            double[] dArr12 = hVar2.f25443b;
            double d19 = dArr12[i25] - dArr12[i26];
            double[] dArr13 = hVar2.f25444c;
            dArr13[i25] = (d19 * ((double) f15)) + dArr13[i26];
            i25++;
        }
        if (dArr7.length > i10) {
            i12 = i11;
            aVar3.f25428g = X1.b.a(i12, dArr7, dArr8);
        } else {
            i12 = i11;
            aVar3.f25428g = null;
        }
        X1.b.a(i12, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f25417b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (b bVar : this.f25421f) {
            StringBuilder sbE = A.e.e(string, "[");
            sbE.append(bVar.f25430a);
            sbE.append(" , ");
            sbE.append(decimalFormat.format(bVar.f25431b));
            sbE.append("] ");
            string = sbE.toString();
        }
        return string;
    }

    public void b(androidx.constraintlayout.widget.a aVar) {
    }
}
