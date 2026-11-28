package I;

import F.AbstractC1101i;
import I.AbstractC1262s;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u1<V extends AbstractC1262s> implements n1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.A f6897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.B f6898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V f6901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f6902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f6903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1228a0 f6904h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[][] f6905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V f6906k;
    public V l;

    public u1(F.A a10, F.B b10, int i10, int i11) {
        this.f6897a = a10;
        this.f6898b = b10;
        this.f6899c = i10;
        this.f6900d = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float c(int i10, int i11) {
        B b10;
        float fA;
        F.A a10 = this.f6897a;
        if (i10 >= a10.f3637b - 1) {
            fA = i11;
        } else {
            int iB = a10.b(i10);
            int iB2 = a10.b(i10 + 1);
            if (i11 == iB) {
                fA = iB;
            } else {
                int i12 = iB2 - iB;
                Pair pair = (Pair) this.f6898b.b(a10.b(i10));
                if (pair == null || (b10 = (B) pair.getSecond()) == null) {
                    b10 = D.f6597d;
                }
                float f10 = i11 - iB;
                float f11 = i12;
                fA = (b10.a(f10 / f11) * f11) + iB;
            }
        }
        return fA / 1000;
    }

    @Override // I.n1
    public final int e() {
        return this.f6900d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(V v9, V v10, V v11) {
        float[] fArr;
        V v12 = this.f6901e;
        F.A a10 = this.f6897a;
        if (v12 == null) {
            this.f6901e = (V) v9.c();
            this.f6902f = (V) v11.c();
            int i10 = a10.f3637b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = a10.b(i11) / 1000;
            }
            this.f6903g = fArr2;
        }
        if (this.f6904h != null && kotlin.jvm.internal.l.c(this.f6906k, v9) && kotlin.jvm.internal.l.c(this.l, v10)) {
            return;
        }
        boolean zC = kotlin.jvm.internal.l.c(this.f6906k, v9);
        boolean zC2 = kotlin.jvm.internal.l.c(this.l, v10);
        this.f6906k = v9;
        this.l = v10;
        int iB = v9.b();
        float[][] fArr3 = this.f6905j;
        F.B b10 = this.f6898b;
        int i12 = this.f6899c;
        if (fArr3 == null) {
            int i13 = a10.f3637b;
            fArr3 = new float[i13][];
            for (int i14 = 0; i14 < i13; i14++) {
                int iB2 = a10.b(i14);
                Pair pair = (Pair) b10.b(iB2);
                if (iB2 == 0 && pair == null) {
                    fArr = new float[iB];
                    for (int i15 = 0; i15 < iB; i15++) {
                        fArr[i15] = v9.a(i15);
                    }
                } else if (iB2 == i12 && pair == null) {
                    fArr = new float[iB];
                    for (int i16 = 0; i16 < iB; i16++) {
                        fArr[i16] = v10.a(i16);
                    }
                } else {
                    kotlin.jvm.internal.l.d(pair);
                    AbstractC1262s abstractC1262s = (AbstractC1262s) pair.getFirst();
                    float[] fArr4 = new float[iB];
                    for (int i17 = 0; i17 < iB; i17++) {
                        fArr4[i17] = abstractC1262s.a(i17);
                    }
                    fArr = fArr4;
                }
                fArr3[i14] = fArr;
            }
            this.f6905j = fArr3;
        } else {
            if (!zC && !b10.a(0)) {
                int iA = AbstractC1101i.a(a10, 0);
                float[] fArr5 = new float[iB];
                for (int i18 = 0; i18 < iB; i18++) {
                    fArr5[i18] = v9.a(i18);
                }
                fArr3[iA] = fArr5;
            }
            if (!zC2 && !b10.a(i12)) {
                int iA2 = AbstractC1101i.a(a10, i12);
                float[] fArr6 = new float[iB];
                for (int i19 = 0; i19 < iB; i19++) {
                    fArr6[i19] = v10.a(i19);
                }
                fArr3[iA2] = fArr6;
            }
        }
        float[] fArr7 = this.f6903g;
        if (fArr7 == null) {
            kotlin.jvm.internal.l.m("times");
            throw null;
        }
        this.f6904h = new C1228a0(fArr7, fArr3);
    }

    @Override // I.n1
    public final int g() {
        return this.f6899c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I.j1
    public final V h(long j10, V v9, V v10, V v11) {
        int i10;
        int iA = (int) m1.a(this, j10 / 1000000);
        Pair pair = (Pair) this.f6898b.b(iA);
        if (pair != null) {
            return (V) pair.getFirst();
        }
        if (iA >= this.f6899c) {
            return v10;
        }
        if (iA <= 0) {
            return v9;
        }
        f(v9, v10, v11);
        int iA2 = AbstractC1101i.a(this.f6897a, iA);
        if (iA2 < -1) {
            iA2 = -(iA2 + 2);
        }
        V v12 = this.f6901e;
        kotlin.jvm.internal.l.d(v12);
        C1228a0 c1228a0 = this.f6904h;
        kotlin.jvm.internal.l.d(c1228a0);
        float fC = c(iA2, iA);
        float[] fArr = c1228a0.f6699a;
        int length = fArr.length;
        float[][] fArr2 = c1228a0.f6700b;
        int i11 = 0;
        float[] fArr3 = fArr2[0];
        int length2 = fArr3.length;
        float f10 = fArr[0];
        if (fC <= f10) {
            i10 = 0;
        } else {
            i10 = length - 1;
            if (fC < fArr[i10]) {
                i10 = -1;
            }
        }
        float[][] fArr4 = c1228a0.f6701c;
        if (i10 != -1) {
            float f11 = fArr[i10];
            int length3 = fArr3.length;
            int length4 = fArr.length - 1;
            float f12 = fArr[length4];
            if (f11 >= f10) {
                f10 = f11;
            }
            if (f10 <= f12) {
                f12 = f10;
            }
            float[] fArr5 = c1228a0.f6702d;
            if (fArr5.length >= length3) {
                int i12 = 0;
                while (i12 < length4) {
                    int i13 = i12 + 1;
                    float f13 = fArr[i13];
                    if (f12 <= f13) {
                        float f14 = fArr[i12];
                        float f15 = f13 - f14;
                        float f16 = (f12 - f14) / f15;
                        int i14 = 0;
                        while (i14 < length3) {
                            float f17 = f16;
                            fArr5[i14] = p378s7.x.e(f15, f17, fArr2[i12][i14], fArr2[i13][i14], fArr4[i12][i14], fArr4[i13][i14]) / f15;
                            i14++;
                            f16 = f17;
                        }
                        break;
                    }
                    i12 = i13;
                }
            }
            while (i11 < length2) {
                v12.e(((fC - fArr[i10]) * fArr5[i11]) + fArr2[i10][i11], i11);
                i11++;
            }
        } else {
            int i15 = length - 1;
            while (iA2 < i15) {
                float f18 = fArr[iA2];
                if (fC == f18) {
                    while (i11 < length2) {
                        v12.e(fArr2[iA2][i11], i11);
                        i11++;
                    }
                    break;
                }
                int i16 = iA2 + 1;
                float f19 = fArr[i16];
                if (fC < f19) {
                    float f20 = f19 - f18;
                    float f21 = (fC - f18) / f20;
                    while (i11 < length2) {
                        float f22 = fArr2[iA2][i11];
                        float f23 = f21 * f21;
                        float f24 = f23 * f21;
                        float f25 = 2;
                        float f26 = (f21 - (f25 * f23)) + f24;
                        v12.e(((((f24 - f23) * (fArr4[i16][i11] * f20)) + (f26 * (fArr4[iA2][i11] * f20))) + f22) - ((f22 - fArr2[i16][i11]) * ((3 * f23) - (f25 * f24))), i11);
                        i11++;
                    }
                    break;
                }
                iA2 = i16;
            }
        }
        return v12;
    }

    @Override // I.j1
    public final V i(long j10, V v9, V v10, V v11) {
        int i10;
        int iA = (int) m1.a(this, j10 / 1000000);
        f(v9, v10, v11);
        int iA2 = AbstractC1101i.a(this.f6897a, iA);
        if (iA2 < -1) {
            iA2 = -(iA2 + 2);
        }
        V v12 = this.f6902f;
        kotlin.jvm.internal.l.d(v12);
        C1228a0 c1228a0 = this.f6904h;
        kotlin.jvm.internal.l.d(c1228a0);
        float fC = c(iA2, iA);
        float[] fArr = c1228a0.f6699a;
        int length = fArr.length;
        float[][] fArr2 = c1228a0.f6700b;
        int i11 = 0;
        int length2 = fArr2[0].length;
        if (fC <= fArr[0]) {
            i10 = 0;
        } else {
            i10 = length - 1;
            if (fC < fArr[i10]) {
                i10 = -1;
            }
        }
        float[][] fArr3 = c1228a0.f6701c;
        if (i10 != -1) {
            float[] fArr4 = fArr3[i10];
            if (fArr4.length >= length2) {
                while (i11 < length2) {
                    v12.e(fArr4[i11], i11);
                    i11++;
                }
            }
        } else {
            int i12 = length - 1;
            while (iA2 < i12) {
                int i13 = iA2 + 1;
                float f10 = fArr[i13];
                if (fC <= f10) {
                    float f11 = fArr[iA2];
                    float f12 = f10 - f11;
                    float f13 = (fC - f11) / f12;
                    while (i11 < length2) {
                        float f14 = f13;
                        v12.e(p378s7.x.e(f12, f14, fArr2[iA2][i11], fArr2[i13][i11], fArr3[iA2][i11], fArr3[i13][i11]) / f12, i11);
                        i11++;
                        f13 = f14;
                    }
                    break;
                }
                iA2 = i13;
            }
        }
        return v12;
    }
}
