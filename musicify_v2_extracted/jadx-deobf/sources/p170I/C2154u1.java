package p170I;

import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1214i;
import p108F.C1174A;
import p108F.C1175B;
import p170I.AbstractC2146s;
import p869s7.C23116x;

/* JADX INFO: renamed from: I.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2154u1<V extends AbstractC2146s> implements InterfaceC2133n1<V> {

    /* JADX INFO: renamed from: a */
    public final C1174A f6964a;

    /* JADX INFO: renamed from: b */
    public final C1175B f6965b;

    /* JADX INFO: renamed from: c */
    public final int f6966c;

    /* JADX INFO: renamed from: d */
    public final int f6967d;

    /* JADX INFO: renamed from: e */
    public V f6968e;

    /* JADX INFO: renamed from: f */
    public V f6969f;

    /* JADX INFO: renamed from: g */
    public float[] f6970g;

    /* JADX INFO: renamed from: h */
    public C2093a0 f6971h;

    /* JADX INFO: renamed from: j */
    public float[][] f6972j;

    /* JADX INFO: renamed from: k */
    public V f6973k;

    /* JADX INFO: renamed from: l */
    public V f6974l;

    public C2154u1(C1174A c1174a, C1175B c1175b, int i10, int i11) {
        this.f6964a = c1174a;
        this.f6965b = c1175b;
        this.f6966c = i10;
        this.f6967d = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final float m3529c(int i10, int i11) {
        InterfaceC2043B interfaceC2043B;
        float fMo3390a;
        C1174A c1174a = this.f6964a;
        if (i10 >= c1174a.f3647b - 1) {
            fMo3390a = i11;
        } else {
            int iM2115b = c1174a.m2115b(i10);
            int iM2115b2 = c1174a.m2115b(i10 + 1);
            if (i11 == iM2115b) {
                fMo3390a = iM2115b;
            } else {
                int i12 = iM2115b2 - iM2115b;
                Pair pair = (Pair) this.f6965b.m2118b(c1174a.m2115b(i10));
                if (pair == null || (interfaceC2043B = (InterfaceC2043B) pair.getSecond()) == null) {
                    interfaceC2043B = C2047D.f6662d;
                }
                float f10 = i11 - iM2115b;
                float f11 = i12;
                fMo3390a = (interfaceC2043B.mo3390a(f10 / f11) * f11) + iM2115b;
            }
        }
        return fMo3390a / 1000;
    }

    @Override // p170I.InterfaceC2133n1
    /* JADX INFO: renamed from: e */
    public final int mo3512e() {
        return this.f6967d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m3530f(V v9, V v10, V v11) {
        float[] fArr;
        V v12 = this.f6968e;
        C1174A c1174a = this.f6964a;
        if (v12 == null) {
            this.f6968e = (V) v9.mo3516c();
            this.f6969f = (V) v11.mo3516c();
            int i10 = c1174a.f3647b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = c1174a.m2115b(i11) / 1000;
            }
            this.f6970g = fArr2;
        }
        if (this.f6971h != null && C19981l.m26521c(this.f6973k, v9) && C19981l.m26521c(this.f6974l, v10)) {
            return;
        }
        boolean zM26521c = C19981l.m26521c(this.f6973k, v9);
        boolean zM26521c2 = C19981l.m26521c(this.f6974l, v10);
        this.f6973k = v9;
        this.f6974l = v10;
        int iMo3515b = v9.mo3515b();
        float[][] fArr3 = this.f6972j;
        C1175B c1175b = this.f6965b;
        int i12 = this.f6966c;
        if (fArr3 == null) {
            int i13 = c1174a.f3647b;
            fArr3 = new float[i13][];
            for (int i14 = 0; i14 < i13; i14++) {
                int iM2115b = c1174a.m2115b(i14);
                Pair pair = (Pair) c1175b.m2118b(iM2115b);
                if (iM2115b == 0 && pair == null) {
                    fArr = new float[iMo3515b];
                    for (int i15 = 0; i15 < iMo3515b; i15++) {
                        fArr[i15] = v9.mo3514a(i15);
                    }
                } else if (iM2115b == i12 && pair == null) {
                    fArr = new float[iMo3515b];
                    for (int i16 = 0; i16 < iMo3515b; i16++) {
                        fArr[i16] = v10.mo3514a(i16);
                    }
                } else {
                    C19981l.m26522d(pair);
                    AbstractC2146s abstractC2146s = (AbstractC2146s) pair.getFirst();
                    float[] fArr4 = new float[iMo3515b];
                    for (int i17 = 0; i17 < iMo3515b; i17++) {
                        fArr4[i17] = abstractC2146s.mo3514a(i17);
                    }
                    fArr = fArr4;
                }
                fArr3[i14] = fArr;
            }
            this.f6972j = fArr3;
        } else {
            if (!zM26521c && !c1175b.m2117a(0)) {
                int iM2114a = AbstractC1214i.m2114a(c1174a, 0);
                float[] fArr5 = new float[iMo3515b];
                for (int i18 = 0; i18 < iMo3515b; i18++) {
                    fArr5[i18] = v9.mo3514a(i18);
                }
                fArr3[iM2114a] = fArr5;
            }
            if (!zM26521c2 && !c1175b.m2117a(i12)) {
                int iM2114a2 = AbstractC1214i.m2114a(c1174a, i12);
                float[] fArr6 = new float[iMo3515b];
                for (int i19 = 0; i19 < iMo3515b; i19++) {
                    fArr6[i19] = v10.mo3514a(i19);
                }
                fArr3[iM2114a2] = fArr6;
            }
        }
        float[] fArr7 = this.f6970g;
        if (fArr7 == null) {
            C19981l.m26531m("times");
            throw null;
        }
        this.f6971h = new C2093a0(fArr7, fArr3);
    }

    @Override // p170I.InterfaceC2133n1
    /* JADX INFO: renamed from: g */
    public final int mo3513g() {
        return this.f6966c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public final V mo1511h(long j10, V v9, V v10, V v11) {
        int i10;
        int iM3510a = (int) C2130m1.m3510a(this, j10 / 1000000);
        Pair pair = (Pair) this.f6965b.m2118b(iM3510a);
        if (pair != null) {
            return (V) pair.getFirst();
        }
        if (iM3510a >= this.f6966c) {
            return v10;
        }
        if (iM3510a <= 0) {
            return v9;
        }
        m3530f(v9, v10, v11);
        int iM2114a = AbstractC1214i.m2114a(this.f6964a, iM3510a);
        if (iM2114a < -1) {
            iM2114a = -(iM2114a + 2);
        }
        V v12 = this.f6968e;
        C19981l.m26522d(v12);
        C2093a0 c2093a0 = this.f6971h;
        C19981l.m26522d(c2093a0);
        float fM3529c = m3529c(iM2114a, iM3510a);
        float[] fArr = c2093a0.f6764a;
        int length = fArr.length;
        float[][] fArr2 = c2093a0.f6765b;
        int i11 = 0;
        float[] fArr3 = fArr2[0];
        int length2 = fArr3.length;
        float f10 = fArr[0];
        if (fM3529c <= f10) {
            i10 = 0;
        } else {
            i10 = length - 1;
            if (fM3529c < fArr[i10]) {
                i10 = -1;
            }
        }
        float[][] fArr4 = c2093a0.f6766c;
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
            float[] fArr5 = c2093a0.f6767d;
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
                            fArr5[i14] = C23116x.m29407e(f15, f17, fArr2[i12][i14], fArr2[i13][i14], fArr4[i12][i14], fArr4[i13][i14]) / f15;
                            i14++;
                            f16 = f17;
                        }
                        break;
                    }
                    i12 = i13;
                }
            }
            while (i11 < length2) {
                v12.mo3518e(((fM3529c - fArr[i10]) * fArr5[i11]) + fArr2[i10][i11], i11);
                i11++;
            }
        } else {
            int i15 = length - 1;
            while (iM2114a < i15) {
                float f18 = fArr[iM2114a];
                if (fM3529c == f18) {
                    while (i11 < length2) {
                        v12.mo3518e(fArr2[iM2114a][i11], i11);
                        i11++;
                    }
                    break;
                }
                int i16 = iM2114a + 1;
                float f19 = fArr[i16];
                if (fM3529c < f19) {
                    float f20 = f19 - f18;
                    float f21 = (fM3529c - f18) / f20;
                    while (i11 < length2) {
                        float f22 = fArr2[iM2114a][i11];
                        float f23 = f21 * f21;
                        float f24 = f23 * f21;
                        float f25 = 2;
                        float f26 = (f21 - (f25 * f23)) + f24;
                        v12.mo3518e(((((f24 - f23) * (fArr4[i16][i11] * f20)) + (f26 * (fArr4[iM2114a][i11] * f20))) + f22) - ((f22 - fArr2[i16][i11]) * ((3 * f23) - (f25 * f24))), i11);
                        i11++;
                    }
                    break;
                }
                iM2114a = i16;
            }
        }
        return v12;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public final V mo1512i(long j10, V v9, V v10, V v11) {
        int i10;
        int iM3510a = (int) C2130m1.m3510a(this, j10 / 1000000);
        m3530f(v9, v10, v11);
        int iM2114a = AbstractC1214i.m2114a(this.f6964a, iM3510a);
        if (iM2114a < -1) {
            iM2114a = -(iM2114a + 2);
        }
        V v12 = this.f6969f;
        C19981l.m26522d(v12);
        C2093a0 c2093a0 = this.f6971h;
        C19981l.m26522d(c2093a0);
        float fM3529c = m3529c(iM2114a, iM3510a);
        float[] fArr = c2093a0.f6764a;
        int length = fArr.length;
        float[][] fArr2 = c2093a0.f6765b;
        int i11 = 0;
        int length2 = fArr2[0].length;
        if (fM3529c <= fArr[0]) {
            i10 = 0;
        } else {
            i10 = length - 1;
            if (fM3529c < fArr[i10]) {
                i10 = -1;
            }
        }
        float[][] fArr3 = c2093a0.f6766c;
        if (i10 != -1) {
            float[] fArr4 = fArr3[i10];
            if (fArr4.length >= length2) {
                while (i11 < length2) {
                    v12.mo3518e(fArr4[i11], i11);
                    i11++;
                }
            }
        } else {
            int i12 = length - 1;
            while (iM2114a < i12) {
                int i13 = iM2114a + 1;
                float f10 = fArr[i13];
                if (fM3529c <= f10) {
                    float f11 = fArr[iM2114a];
                    float f12 = f10 - f11;
                    float f13 = (fM3529c - f11) / f12;
                    while (i11 < length2) {
                        float f14 = f13;
                        v12.mo3518e(C23116x.m29407e(f12, f14, fArr2[iM2114a][i11], fArr2[i13][i11], fArr3[iM2114a][i11], fArr3[i13][i11]) / f12, i11);
                        i11++;
                        f13 = f14;
                    }
                    break;
                }
                iM2114a = i13;
            }
        }
        return v12;
    }
}
