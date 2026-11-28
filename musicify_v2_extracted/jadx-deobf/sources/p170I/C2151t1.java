package p170I;

import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1214i;
import p108F.C1174A;
import p108F.C1175B;
import p170I.AbstractC2146s;
import p177I6.C2282P;

/* JADX INFO: renamed from: I.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2151t1<V extends AbstractC2146s> implements InterfaceC2133n1<V> {

    /* JADX INFO: renamed from: H */
    public C2152u f6925H;

    /* JADX INFO: renamed from: a */
    public final C1174A f6926a;

    /* JADX INFO: renamed from: b */
    public final C1175B f6927b;

    /* JADX INFO: renamed from: c */
    public final int f6928c;

    /* JADX INFO: renamed from: d */
    public final int f6929d;

    /* JADX INFO: renamed from: e */
    public final C2045C f6930e;

    /* JADX INFO: renamed from: f */
    public int[] f6931f = C2130m1.f6864a;

    /* JADX INFO: renamed from: g */
    public float[] f6932g;

    /* JADX INFO: renamed from: h */
    public V f6933h;

    /* JADX INFO: renamed from: j */
    public V f6934j;

    /* JADX INFO: renamed from: k */
    public V f6935k;

    /* JADX INFO: renamed from: l */
    public V f6936l;

    /* JADX INFO: renamed from: x */
    public float[] f6937x;

    /* JADX INFO: renamed from: y */
    public float[] f6938y;

    public C2151t1(C1174A c1174a, C1175B c1175b, int i10, int i11, C2045C c2045c) {
        this.f6926a = c1174a;
        this.f6927b = c1175b;
        this.f6928c = i10;
        this.f6929d = i11;
        this.f6930e = c2045c;
        float[] fArr = C2130m1.f6865b;
        this.f6932g = fArr;
        this.f6937x = fArr;
        this.f6938y = fArr;
        this.f6925H = C2130m1.f6866c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final float m3524c(int i10, int i11, boolean z10) {
        InterfaceC2043B interfaceC2043B;
        float f10;
        C1174A c1174a = this.f6926a;
        if (i10 >= c1174a.f3647b - 1) {
            f10 = i11;
        } else {
            int iM2115b = c1174a.m2115b(i10);
            int iM2115b2 = c1174a.m2115b(i10 + 1);
            if (i11 != iM2115b) {
                int i12 = iM2115b2 - iM2115b;
                C2148s1 c2148s1 = (C2148s1) this.f6927b.m2118b(iM2115b);
                if (c2148s1 == null || (interfaceC2043B = c2148s1.f6922b) == null) {
                    interfaceC2043B = this.f6930e;
                }
                float f11 = i12;
                float fMo3390a = interfaceC2043B.mo3390a((i11 - iM2115b) / f11);
                return z10 ? fMo3390a : ((f11 * fMo3390a) + iM2115b) / 1000;
            }
            f10 = iM2115b;
        }
        return f10 / 1000;
    }

    @Override // p170I.InterfaceC2133n1
    /* JADX INFO: renamed from: e */
    public final int mo3512e() {
        return this.f6929d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m3525f(V v9, V v10, V v11) {
        float[] fArr;
        boolean z10 = this.f6925H != C2130m1.f6866c;
        V v12 = this.f6933h;
        C1175B c1175b = this.f6927b;
        C1174A c1174a = this.f6926a;
        if (v12 == null) {
            this.f6933h = (V) v9.mo3516c();
            this.f6934j = (V) v11.mo3516c();
            int i10 = c1174a.f3647b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = c1174a.m2115b(i11) / 1000;
            }
            this.f6932g = fArr2;
            int i12 = c1174a.f3647b;
            int[] iArr = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                iArr[i13] = 0;
            }
            this.f6931f = iArr;
        }
        if (z10) {
            if (this.f6925H != C2130m1.f6866c && C19981l.m26521c(this.f6935k, v9) && C19981l.m26521c(this.f6936l, v10)) {
                return;
            }
            this.f6935k = v9;
            this.f6936l = v10;
            int iMo3515b = v9.mo3515b() + (v9.mo3515b() % 2);
            this.f6937x = new float[iMo3515b];
            this.f6938y = new float[iMo3515b];
            int i14 = c1174a.f3647b;
            float[][] fArr3 = new float[i14][];
            for (int i15 = 0; i15 < i14; i15++) {
                int iM2115b = c1174a.m2115b(i15);
                C2148s1 c2148s1 = (C2148s1) c1175b.m2118b(iM2115b);
                if (iM2115b == 0 && c2148s1 == null) {
                    fArr = new float[iMo3515b];
                    for (int i16 = 0; i16 < iMo3515b; i16++) {
                        fArr[i16] = v9.mo3514a(i16);
                    }
                } else if (iM2115b == this.f6928c && c2148s1 == null) {
                    fArr = new float[iMo3515b];
                    for (int i17 = 0; i17 < iMo3515b; i17++) {
                        fArr[i17] = v10.mo3514a(i17);
                    }
                } else {
                    C19981l.m26522d(c2148s1);
                    fArr = new float[iMo3515b];
                    for (int i18 = 0; i18 < iMo3515b; i18++) {
                        fArr[i18] = c2148s1.f6921a.mo3514a(i18);
                    }
                }
                fArr3[i15] = fArr;
            }
            this.f6925H = new C2152u(this.f6931f, this.f6932g, fArr3);
        }
    }

    @Override // p170I.InterfaceC2133n1
    /* JADX INFO: renamed from: g */
    public final int mo3513g() {
        return this.f6928c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public final V mo1511h(long j10, V v9, V v10, V v11) {
        V v12;
        V v13;
        V v14 = v9;
        V v15 = v10;
        int iM3510a = (int) C2130m1.m3510a(this, j10 / 1000000);
        C1175B c1175b = this.f6927b;
        C2148s1 c2148s1 = (C2148s1) c1175b.m2118b(iM3510a);
        if (c2148s1 != null) {
            return c2148s1.f6921a;
        }
        if (iM3510a >= this.f6928c) {
            return v15;
        }
        if (iM3510a <= 0) {
            return v14;
        }
        m3525f(v14, v15, v11);
        V v16 = this.f6933h;
        C19981l.m26522d(v16);
        C2152u c2152u = this.f6925H;
        C2152u c2152u2 = C2130m1.f6866c;
        int i10 = 0;
        C1174A c1174a = this.f6926a;
        if (c2152u != c2152u2) {
            int iM2114a = AbstractC1214i.m2114a(c1174a, iM3510a);
            if (iM2114a < -1) {
                iM2114a = -(iM2114a + 2);
            }
            float fM3524c = m3524c(iM2114a, iM3510a, false);
            float[] fArr = this.f6937x;
            C2152u.a[][] aVarArr = this.f6925H.f6939a;
            int length = aVarArr.length - 1;
            float f10 = aVarArr[0][0].f6940a;
            float f11 = aVarArr[length][0].f6941b;
            int length2 = fArr.length;
            if (fM3524c < f10 || fM3524c > f11) {
                if (fM3524c > f11) {
                    f10 = f11;
                } else {
                    length = 0;
                }
                float f12 = fM3524c - f10;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length2 - 1) {
                    C2152u.a aVar = aVarArr[length][i12];
                    boolean z10 = aVar.f6955p;
                    float f13 = aVar.f6957r;
                    float f14 = aVar.f6956q;
                    if (z10) {
                        float f15 = aVar.f6940a;
                        float f16 = aVar.f6950k;
                        float f17 = aVar.f6944e;
                        float f18 = aVar.f6942c;
                        fArr[i11] = (f14 * f12) + C2282P.m3637a(f17, f18, (f10 - f15) * f16, f18);
                        float f19 = aVar.f6945f;
                        float f20 = aVar.f6943d;
                        fArr[i11 + 1] = (f13 * f12) + C2282P.m3637a(f19, f20, (f10 - f15) * f16, f20);
                    } else {
                        aVar.m3528c(f10);
                        fArr[i11] = (aVar.m3526a() * f12) + (aVar.f6953n * aVar.f6947h) + f14;
                        fArr[i11 + 1] = (aVar.m3527b() * f12) + (aVar.f6954o * aVar.f6948i) + f13;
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
                        C2152u.a aVar2 = aVarArr[i13][i15];
                        if (fM3524c <= aVar2.f6941b) {
                            if (aVar2.f6955p) {
                                float f21 = aVar2.f6940a;
                                float f22 = aVar2.f6950k;
                                float f23 = aVar2.f6944e;
                                float f24 = aVar2.f6942c;
                                fArr[i14] = C2282P.m3637a(f23, f24, (fM3524c - f21) * f22, f24);
                                float f25 = aVar2.f6945f;
                                float f26 = aVar2.f6943d;
                                fArr[i14 + 1] = C2282P.m3637a(f25, f26, (fM3524c - f21) * f22, f26);
                            } else {
                                aVar2.m3528c(fM3524c);
                                fArr[i14] = (aVar2.f6953n * aVar2.f6947h) + aVar2.f6956q;
                                fArr[i14 + 1] = (aVar2.f6954o * aVar2.f6948i) + aVar2.f6957r;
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
                v16.mo3518e(fArr[i16], i16);
            }
        } else {
            int iM2114a2 = AbstractC1214i.m2114a(c1174a, iM3510a);
            if (iM2114a2 < -1) {
                iM2114a2 = -(iM2114a2 + 2);
            }
            float fM3524c2 = m3524c(iM2114a2, iM3510a, true);
            C2148s1 c2148s2 = (C2148s1) c1175b.m2118b(c1174a.m2115b(iM2114a2));
            if (c2148s2 != null && (v13 = c2148s2.f6921a) != null) {
                v14 = v13;
            }
            C2148s1 c2148s3 = (C2148s1) c1175b.m2118b(c1174a.m2115b(iM2114a2 + 1));
            if (c2148s3 != null && (v12 = c2148s3.f6921a) != null) {
                v15 = v12;
            }
            int iMo3515b = v16.mo3515b();
            for (int i17 = 0; i17 < iMo3515b; i17++) {
                v16.mo3518e((v15.mo3514a(i17) * fM3524c2) + ((1 - fM3524c2) * v14.mo3514a(i17)), i17);
            }
        }
        return v16;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public final V mo1512i(long j10, V v9, V v10, V v11) {
        long jM3510a = C2130m1.m3510a(this, j10 / 1000000);
        if (jM3510a < 0) {
            return v11;
        }
        m3525f(v9, v10, v11);
        V v12 = this.f6934j;
        C19981l.m26522d(v12);
        int i10 = 0;
        if (this.f6925H != C2130m1.f6866c) {
            int i11 = (int) jM3510a;
            int iM2114a = AbstractC1214i.m2114a(this.f6926a, i11);
            if (iM2114a < -1) {
                iM2114a = -(iM2114a + 2);
            }
            float fM3524c = m3524c(iM2114a, i11, false);
            float[] fArr = this.f6938y;
            C2152u.a[][] aVarArr = this.f6925H.f6939a;
            float f10 = aVarArr[0][0].f6940a;
            float f11 = aVarArr[aVarArr.length - 1][0].f6941b;
            if (fM3524c < f10) {
                fM3524c = f10;
            }
            if (fM3524c <= f11) {
                f11 = fM3524c;
            }
            int length = fArr.length;
            boolean z10 = false;
            for (C2152u.a[] aVarArr2 : aVarArr) {
                int i12 = 0;
                int i13 = 0;
                while (i12 < length - 1) {
                    C2152u.a aVar = aVarArr2[i13];
                    if (f11 <= aVar.f6941b) {
                        if (aVar.f6955p) {
                            fArr[i12] = aVar.f6956q;
                            fArr[i12 + 1] = aVar.f6957r;
                        } else {
                            aVar.m3528c(f11);
                            fArr[i12] = aVar.m3526a();
                            fArr[i12 + 1] = aVar.m3527b();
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
                v12.mo3518e(fArr[i10], i10);
                i10++;
            }
        } else {
            AbstractC2146s abstractC2146sMo1511h = mo1511h((jM3510a - 1) * 1000000, v9, v10, v11);
            AbstractC2146s abstractC2146sMo1511h2 = mo1511h(jM3510a * 1000000, v9, v10, v11);
            int iMo3515b = abstractC2146sMo1511h.mo3515b();
            while (i10 < iMo3515b) {
                v12.mo3518e((abstractC2146sMo1511h.mo3514a(i10) - abstractC2146sMo1511h2.mo3514a(i10)) * 1000.0f, i10);
                i10++;
            }
        }
        return v12;
    }
}
