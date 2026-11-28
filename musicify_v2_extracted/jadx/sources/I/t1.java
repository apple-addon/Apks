package I;

import F.AbstractC1101i;
import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t1<V extends AbstractC1262s> implements n1<V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public C1266u f6860H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.A f6861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.B f6862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C f6865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f6866f = m1.f6799a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f6867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V f6868h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public V f6869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V f6870k;
    public V l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float[] f6871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float[] f6872y;

    public t1(F.A a10, F.B b10, int i10, int i11, C c10) {
        this.f6861a = a10;
        this.f6862b = b10;
        this.f6863c = i10;
        this.f6864d = i11;
        this.f6865e = c10;
        float[] fArr = m1.f6800b;
        this.f6867g = fArr;
        this.f6871x = fArr;
        this.f6872y = fArr;
        this.f6860H = m1.f6801c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float c(int i10, int i11, boolean z10) {
        B b10;
        float f10;
        F.A a10 = this.f6861a;
        if (i10 >= a10.f3637b - 1) {
            f10 = i11;
        } else {
            int iB = a10.b(i10);
            int iB2 = a10.b(i10 + 1);
            if (i11 != iB) {
                int i12 = iB2 - iB;
                s1 s1Var = (s1) this.f6862b.b(iB);
                if (s1Var == null || (b10 = s1Var.f6857b) == null) {
                    b10 = this.f6865e;
                }
                float f11 = i12;
                float fA = b10.a((i11 - iB) / f11);
                return z10 ? fA : ((f11 * fA) + iB) / 1000;
            }
            f10 = iB;
        }
        return f10 / 1000;
    }

    @Override // I.n1
    public final int e() {
        return this.f6864d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(V v9, V v10, V v11) {
        float[] fArr;
        boolean z10 = this.f6860H != m1.f6801c;
        V v12 = this.f6868h;
        F.B b10 = this.f6862b;
        F.A a10 = this.f6861a;
        if (v12 == null) {
            this.f6868h = (V) v9.c();
            this.f6869j = (V) v11.c();
            int i10 = a10.f3637b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = a10.b(i11) / 1000;
            }
            this.f6867g = fArr2;
            int i12 = a10.f3637b;
            int[] iArr = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                iArr[i13] = 0;
            }
            this.f6866f = iArr;
        }
        if (z10) {
            if (this.f6860H != m1.f6801c && kotlin.jvm.internal.l.c(this.f6870k, v9) && kotlin.jvm.internal.l.c(this.l, v10)) {
                return;
            }
            this.f6870k = v9;
            this.l = v10;
            int iB = v9.b() + (v9.b() % 2);
            this.f6871x = new float[iB];
            this.f6872y = new float[iB];
            int i14 = a10.f3637b;
            float[][] fArr3 = new float[i14][];
            for (int i15 = 0; i15 < i14; i15++) {
                int iB2 = a10.b(i15);
                s1 s1Var = (s1) b10.b(iB2);
                if (iB2 == 0 && s1Var == null) {
                    fArr = new float[iB];
                    for (int i16 = 0; i16 < iB; i16++) {
                        fArr[i16] = v9.a(i16);
                    }
                } else if (iB2 == this.f6863c && s1Var == null) {
                    fArr = new float[iB];
                    for (int i17 = 0; i17 < iB; i17++) {
                        fArr[i17] = v10.a(i17);
                    }
                } else {
                    kotlin.jvm.internal.l.d(s1Var);
                    fArr = new float[iB];
                    for (int i18 = 0; i18 < iB; i18++) {
                        fArr[i18] = s1Var.f6856a.a(i18);
                    }
                }
                fArr3[i15] = fArr;
            }
            this.f6860H = new C1266u(this.f6866f, this.f6867g, fArr3);
        }
    }

    @Override // I.n1
    public final int g() {
        return this.f6863c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I.j1
    public final V h(long j10, V v9, V v10, V v11) {
        V v12;
        V v13;
        V v14 = v9;
        V v15 = v10;
        int iA = (int) m1.a(this, j10 / 1000000);
        F.B b10 = this.f6862b;
        s1 s1Var = (s1) b10.b(iA);
        if (s1Var != null) {
            return s1Var.f6856a;
        }
        if (iA >= this.f6863c) {
            return v15;
        }
        if (iA <= 0) {
            return v14;
        }
        f(v14, v15, v11);
        V v16 = this.f6868h;
        kotlin.jvm.internal.l.d(v16);
        C1266u c1266u = this.f6860H;
        C1266u c1266u2 = m1.f6801c;
        int i10 = 0;
        F.A a10 = this.f6861a;
        if (c1266u != c1266u2) {
            int iA2 = AbstractC1101i.a(a10, iA);
            if (iA2 < -1) {
                iA2 = -(iA2 + 2);
            }
            float fC = c(iA2, iA, false);
            float[] fArr = this.f6871x;
            C1266u.a[][] aVarArr = this.f6860H.f6873a;
            int length = aVarArr.length - 1;
            float f10 = aVarArr[0][0].f6874a;
            float f11 = aVarArr[length][0].f6875b;
            int length2 = fArr.length;
            if (fC < f10 || fC > f11) {
                if (fC > f11) {
                    f10 = f11;
                } else {
                    length = 0;
                }
                float f12 = fC - f10;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length2 - 1) {
                    C1266u.a aVar = aVarArr[length][i12];
                    boolean z10 = aVar.f6888p;
                    float f13 = aVar.f6890r;
                    float f14 = aVar.f6889q;
                    if (z10) {
                        float f15 = aVar.f6874a;
                        float f16 = aVar.f6884k;
                        float f17 = aVar.f6878e;
                        float f18 = aVar.f6876c;
                        fArr[i11] = (f14 * f12) + I6.P.a(f17, f18, (f10 - f15) * f16, f18);
                        float f19 = aVar.f6879f;
                        float f20 = aVar.f6877d;
                        fArr[i11 + 1] = (f13 * f12) + I6.P.a(f19, f20, (f10 - f15) * f16, f20);
                    } else {
                        aVar.c(f10);
                        fArr[i11] = (aVar.a() * f12) + (aVar.f6886n * aVar.f6881h) + f14;
                        fArr[i11 + 1] = (aVar.b() * f12) + (aVar.f6887o * aVar.f6882i) + f13;
                    }
                    i11 += 2;
                    i12++;
                    aVarArr = aVarArr;
                }
            } else {
                int length3 = aVarArr.length;
                int i13 = 0;
                boolean z11 = false;
                while (i13 < length3) {
                    int i14 = i10;
                    int i15 = i14;
                    while (i14 < length2 - 1) {
                        C1266u.a aVar2 = aVarArr[i13][i15];
                        if (fC <= aVar2.f6875b) {
                            if (aVar2.f6888p) {
                                float f21 = aVar2.f6874a;
                                float f22 = aVar2.f6884k;
                                float f23 = aVar2.f6878e;
                                float f24 = aVar2.f6876c;
                                fArr[i14] = I6.P.a(f23, f24, (fC - f21) * f22, f24);
                                float f25 = aVar2.f6879f;
                                float f26 = aVar2.f6877d;
                                fArr[i14 + 1] = I6.P.a(f25, f26, (fC - f21) * f22, f26);
                            } else {
                                aVar2.c(fC);
                                fArr[i14] = (aVar2.f6886n * aVar2.f6881h) + aVar2.f6889q;
                                fArr[i14 + 1] = (aVar2.f6887o * aVar2.f6882i) + aVar2.f6890r;
                            }
                            z11 = true;
                        }
                        i14 += 2;
                        i15++;
                    }
                    if (z11) {
                        break;
                    }
                    i13++;
                    i10 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i16 = 0; i16 < length4; i16++) {
                v16.e(fArr[i16], i16);
            }
        } else {
            int iA3 = AbstractC1101i.a(a10, iA);
            if (iA3 < -1) {
                iA3 = -(iA3 + 2);
            }
            float fC2 = c(iA3, iA, true);
            s1 s1Var2 = (s1) b10.b(a10.b(iA3));
            if (s1Var2 != null && (v13 = s1Var2.f6856a) != null) {
                v14 = v13;
            }
            s1 s1Var3 = (s1) b10.b(a10.b(iA3 + 1));
            if (s1Var3 != null && (v12 = s1Var3.f6856a) != null) {
                v15 = v12;
            }
            int iB = v16.b();
            for (int i17 = 0; i17 < iB; i17++) {
                v16.e((v15.a(i17) * fC2) + ((1 - fC2) * v14.a(i17)), i17);
            }
        }
        return v16;
    }

    @Override // I.j1
    public final V i(long j10, V v9, V v10, V v11) {
        long jA = m1.a(this, j10 / 1000000);
        if (jA < 0) {
            return v11;
        }
        f(v9, v10, v11);
        V v12 = this.f6869j;
        kotlin.jvm.internal.l.d(v12);
        int i10 = 0;
        if (this.f6860H != m1.f6801c) {
            int i11 = (int) jA;
            int iA = AbstractC1101i.a(this.f6861a, i11);
            if (iA < -1) {
                iA = -(iA + 2);
            }
            float fC = c(iA, i11, false);
            float[] fArr = this.f6872y;
            C1266u.a[][] aVarArr = this.f6860H.f6873a;
            float f10 = aVarArr[0][0].f6874a;
            float f11 = aVarArr[aVarArr.length - 1][0].f6875b;
            if (fC < f10) {
                fC = f10;
            }
            if (fC <= f11) {
                f11 = fC;
            }
            int length = fArr.length;
            boolean z10 = false;
            for (C1266u.a[] aVarArr2 : aVarArr) {
                int i12 = 0;
                int i13 = 0;
                while (i12 < length - 1) {
                    C1266u.a aVar = aVarArr2[i13];
                    if (f11 <= aVar.f6875b) {
                        if (aVar.f6888p) {
                            fArr[i12] = aVar.f6889q;
                            fArr[i12 + 1] = aVar.f6890r;
                        } else {
                            aVar.c(f11);
                            fArr[i12] = aVar.a();
                            fArr[i12 + 1] = aVar.b();
                        }
                        z10 = true;
                    }
                    i12 += 2;
                    i13++;
                }
                if (z10) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i10 < length2) {
                v12.e(fArr[i10], i10);
                i10++;
            }
        } else {
            AbstractC1262s abstractC1262sH = h((jA - 1) * 1000000, v9, v10, v11);
            AbstractC1262s abstractC1262sH2 = h(jA * 1000000, v9, v10, v11);
            int iB = abstractC1262sH.b();
            while (i10 < iB) {
                v12.e((abstractC1262sH.a(i10) - abstractC1262sH2.a(i10)) * 1000.0f, i10);
                i10++;
            }
        }
        return v12;
    }
}
