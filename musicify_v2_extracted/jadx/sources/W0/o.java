package W0;

import J3.C1348l;
import J4.K0;
import J4.L0;
import J4.N0;
import J4.S;
import J4.U;
import J4.Y;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends W0.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C1348l f24704r = new C1348l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f24705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f24706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f24707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f24708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f24709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f24710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f24711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f24712k;
    public final c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K0 f24713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f24714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f24715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final L0 f24716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f24717q;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static float a(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float f16 = (((((f12 * f15) + ((f11 * f14) + (f10 * f13))) - (f13 * f14)) - (f11 * f12)) - (f10 * f15)) * 0.5f;
            return f16 < 0.0f ? -f16 : f16;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<Double, Double> {
        public b() {
            super(1);
        }

        @Override // p308oi.l
        public final Double invoke(Double d10) {
            double dDoubleValue = d10.doubleValue();
            o oVar = o.this;
            return Double.valueOf(oVar.f24714n.h(p425ui.j.f(dDoubleValue, oVar.f24706e, oVar.f24707f)));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<Double, Double> {
        public c() {
            super(1);
        }

        @Override // p308oi.l
        public final Double invoke(Double d10) {
            double dDoubleValue = d10.doubleValue();
            o oVar = o.this;
            return Double.valueOf(p425ui.j.f(oVar.f24712k.h(dDoubleValue), oVar.f24706e, oVar.f24707f));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String str, float[] fArr, q qVar, p pVar, int i10) {
        double d10 = pVar.f24720a;
        boolean z10 = d10 == -3.0d;
        double d11 = pVar.f24726g;
        double d12 = pVar.f24725f;
        this(str, fArr, qVar, null, z10 ? new G8.k(pVar) : d10 == -2.0d ? new G8.l(pVar, 2) : (d12 == 0.0d && d11 == 0.0d) ? new N0(pVar, 4) : new Y(pVar, 3), d10 == -3.0d ? new G8.g(pVar, 4) : d10 == -2.0d ? new S(pVar, 4) : (d12 == 0.0d && d11 == 0.0d) ? new G8.i(pVar, 2) : new U(pVar), 0.0f, 1.0f, pVar, i10);
    }

    @Override // W0.c
    public final float[] a(float[] fArr) {
        d.g(this.f24711j, fArr);
        if (fArr.length < 3) {
            return fArr;
        }
        double d10 = fArr[0];
        K0 k10 = this.f24713m;
        fArr[0] = (float) k10.h(d10);
        fArr[1] = (float) k10.h(fArr[1]);
        fArr[2] = (float) k10.h(fArr[2]);
        return fArr;
    }

    @Override // W0.c
    public final float b(int i10) {
        return this.f24707f;
    }

    @Override // W0.c
    public final float c(int i10) {
        return this.f24706e;
    }

    @Override // W0.c
    public final boolean d() {
        return this.f24717q;
    }

    @Override // W0.c
    public final long e(float f10, float f11, float f12) {
        double d10 = f10;
        L0 l10 = this.f24716p;
        float fH = (float) l10.h(d10);
        float fH2 = (float) l10.h(f11);
        float fH3 = (float) l10.h(f12);
        float[] fArr = this.f24710i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fH3) + ((fArr[3] * fH2) + (fArr[0] * fH)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fH3) + (fArr[4] * fH2) + (fArr[1] * fH))));
    }

    @Override // W0.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        o oVar = (o) obj;
        if (Float.compare(oVar.f24706e, this.f24706e) != 0 || Float.compare(oVar.f24707f, this.f24707f) != 0 || !kotlin.jvm.internal.l.c(this.f24705d, oVar.f24705d) || !Arrays.equals(this.f24709h, oVar.f24709h)) {
            return false;
        }
        p pVar = oVar.f24708g;
        p pVar2 = this.f24708g;
        if (pVar2 != null) {
            return kotlin.jvm.internal.l.c(pVar2, pVar);
        }
        if (pVar == null) {
            return true;
        }
        if (kotlin.jvm.internal.l.c(this.f24712k, oVar.f24712k)) {
            return kotlin.jvm.internal.l.c(this.f24714n, oVar.f24714n);
        }
        return false;
    }

    @Override // W0.c
    public final float[] f(float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        double d10 = fArr[0];
        L0 l10 = this.f24716p;
        fArr[0] = (float) l10.h(d10);
        fArr[1] = (float) l10.h(fArr[1]);
        fArr[2] = (float) l10.h(fArr[2]);
        d.g(this.f24710i, fArr);
        return fArr;
    }

    @Override // W0.c
    public final float g(float f10, float f11, float f12) {
        double d10 = f10;
        L0 l10 = this.f24716p;
        float fH = (float) l10.h(d10);
        float fH2 = (float) l10.h(f11);
        float fH3 = (float) l10.h(f12);
        float[] fArr = this.f24710i;
        return (fArr[8] * fH3) + (fArr[5] * fH2) + (fArr[2] * fH);
    }

    @Override // W0.c
    public final long h(float f10, float f11, float f12, float f13, W0.c cVar) {
        float[] fArr = this.f24711j;
        float f14 = (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
        float f15 = (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
        float f16 = (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
        K0 k10 = this.f24713m;
        return F3.m.b((float) k10.h(f14), (float) k10.h(f15), (float) k10.h(f16), f13, cVar);
    }

    @Override // W0.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f24709h) + ((this.f24705d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f10 = this.f24706e;
        int iFloatToIntBits = (iHashCode + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f24707f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        p pVar = this.f24708g;
        int iHashCode2 = iFloatToIntBits2 + (pVar != null ? pVar.hashCode() : 0);
        if (pVar != null) {
            return iHashCode2;
        }
        return this.f24714n.hashCode() + ((this.f24712k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x0210  */
    /* JADX WARN: Code duplicated, block: B:56:0x0219  */
    /* JADX WARN: Code duplicated, block: B:63:0x022d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0245  */
    /* JADX WARN: Code duplicated, block: B:68:0x025f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0262 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x025f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public o(String str, float[] fArr, q qVar, float[] fArr2, i iVar, i iVar2, float f10, float f11, p pVar, int i10) {
        int i11;
        char c10;
        float f12;
        float f13;
        boolean z10;
        float[] fArr3;
        o oVar;
        double d10;
        int i12;
        super(i10, W0.b.f24654a, str);
        this.f24705d = qVar;
        this.f24706e = f10;
        this.f24707f = f11;
        this.f24708g = pVar;
        this.f24712k = iVar;
        this.l = new c();
        this.f24713m = new K0(this);
        this.f24714n = iVar2;
        this.f24715o = new b();
        this.f24716p = new L0(this);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 < f11) {
            float[] fArr4 = new float[6];
            if (fArr.length == 9) {
                float f14 = fArr[0];
                float f15 = fArr[1];
                float f16 = f14 + f15 + fArr[2];
                fArr4[0] = f14 / f16;
                fArr4[1] = f15 / f16;
                float f17 = fArr[3];
                float f18 = fArr[4];
                float f19 = f17 + f18 + fArr[5];
                fArr4[2] = f17 / f19;
                fArr4[3] = f18 / f19;
                float f20 = fArr[6];
                float f21 = fArr[7];
                float f22 = f20 + f21 + fArr[8];
                fArr4[4] = f20 / f22;
                fArr4[5] = f21 / f22;
            } else {
                System.arraycopy(fArr, 0, fArr4, 0, 6);
            }
            this.f24709h = fArr4;
            if (fArr2 == null) {
                float f23 = fArr4[0];
                float f24 = fArr4[1];
                float f25 = fArr4[2];
                float f26 = fArr4[3];
                float f27 = fArr4[4];
                float f28 = fArr4[5];
                f12 = 1.0f;
                float f29 = 1;
                float f30 = (f29 - f23) / f24;
                float f31 = (f29 - f25) / f26;
                float f32 = (f29 - f27) / f28;
                i11 = 0;
                float f33 = qVar.f24727a;
                c10 = 1;
                float f34 = qVar.f24728b;
                float f35 = (f29 - f33) / f34;
                float f36 = f23 / f24;
                float f37 = (f25 / f26) - f36;
                float f38 = (f33 / f34) - f36;
                float f39 = f31 - f30;
                float f40 = (f27 / f28) - f36;
                float f41 = (((f35 - f30) * f37) - (f38 * f39)) / (((f32 - f30) * f37) - (f39 * f40));
                float f42 = (f38 - (f40 * f41)) / f37;
                float f43 = (1.0f - f42) - f41;
                float f44 = f43 / f24;
                float f45 = f42 / f26;
                float f46 = f41 / f28;
                this.f24710i = new float[]{f44 * f23, f43, ((1.0f - f23) - f24) * f44, f45 * f25, f42, ((1.0f - f25) - f26) * f45, f46 * f27, f41, ((1.0f - f27) - f28) * f46};
            } else {
                i11 = 0;
                c10 = 1;
                f12 = 1.0f;
                if (fArr2.length == 9) {
                    this.f24710i = fArr2;
                } else {
                    throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
                }
            }
            this.f24711j = d.e(this.f24710i);
            float fA = a.a(fArr4);
            float[] fArr5 = e.f24662a;
            if (fA / a.a(e.f24663b) > 0.9f) {
                float[] fArr6 = e.f24662a;
                float f47 = fArr4[i11];
                float f48 = fArr6[i11];
                float f49 = fArr4[c10];
                float f50 = fArr6[c10];
                float f51 = fArr4[2];
                float f52 = fArr6[2];
                float f53 = fArr4[3];
                float f54 = fArr6[3];
                float f55 = fArr4[4];
                float f56 = fArr6[4];
                float f57 = fArr4[5];
                float f58 = fArr6[5];
                f13 = 0.0f;
                float[] fArr7 = new float[6];
                fArr7[i11] = f47 - f48;
                fArr7[c10] = f49 - f50;
                fArr7[2] = f51 - f52;
                fArr7[3] = f53 - f54;
                fArr7[4] = f55 - f56;
                fArr7[5] = f57 - f58;
                float f59 = fArr7[i11];
                float f60 = fArr7[c10];
                if (((f50 - f58) * f59) - ((f48 - f56) * f60) >= 0.0f && ((f48 - f52) * f60) - ((f50 - f54) * f59) >= 0.0f) {
                    float f61 = fArr7[2];
                    float f62 = fArr7[3];
                    if (((f54 - f50) * f61) - ((f52 - f48) * f62) >= 0.0f && ((f52 - f56) * f62) - ((f54 - f58) * f61) >= 0.0f) {
                        float f63 = fArr7[4];
                        float f64 = fArr7[5];
                        if (((f58 - f54) * f63) - ((f56 - f52) * f64) < 0.0f || ((f56 - f48) * f64) - ((f58 - f50) * f63) < 0.0f) {
                        }
                    }
                }
                if (i10 != 0) {
                    fArr3 = e.f24662a;
                    if (fArr4 == fArr3) {
                        i12 = i11;
                        while (true) {
                            if (i12 < 6) {
                                if (Float.compare(fArr4[i12], fArr3[i12]) != 0 || Math.abs(fArr4[i12] - fArr3[i12]) <= 0.001f) {
                                    i12++;
                                }
                            } else if (d.c(qVar, j.f24696d)) {
                                float[] fArr8 = e.f24662a;
                                oVar = e.f24666e;
                                d10 = 0.0d;
                                while (true) {
                                    if (d10 <= 1.0d) {
                                        z10 = c10;
                                    } else if (Math.abs(iVar.h(d10) - oVar.f24712k.h(d10)) > 0.001d) {
                                    }
                                    d10 += 0.00392156862745098d;
                                }
                            }
                        }
                    } else if (d.c(qVar, j.f24696d) && f10 == f13 && f11 == f12) {
                        float[] fArr9 = e.f24662a;
                        oVar = e.f24666e;
                        d10 = 0.0d;
                        while (true) {
                            if (d10 <= 1.0d) {
                                z10 = c10;
                            } else if (Math.abs(iVar.h(d10) - oVar.f24712k.h(d10)) > 0.001d && Math.abs(iVar2.h(d10) - oVar.f24714n.h(d10)) <= 0.001d) {
                                d10 += 0.00392156862745098d;
                            }
                        }
                    }
                    z10 = i11;
                } else {
                    z10 = c10;
                }
                this.f24717q = z10;
                return;
            }
            f13 = 0.0f;
            int i13 = (f10 > f13 ? 1 : (f10 == f13 ? 0 : -1));
            if (i10 != 0) {
                fArr3 = e.f24662a;
                if (fArr4 == fArr3) {
                    i12 = i11;
                    while (true) {
                        if (i12 < 6) {
                            if (Float.compare(fArr4[i12], fArr3[i12]) != 0) {
                            }
                            i12++;
                        } else if (d.c(qVar, j.f24696d)) {
                            float[] fArr10 = e.f24662a;
                            oVar = e.f24666e;
                            d10 = 0.0d;
                            while (true) {
                                if (d10 <= 1.0d) {
                                    z10 = c10;
                                } else if (Math.abs(iVar.h(d10) - oVar.f24712k.h(d10)) > 0.001d) {
                                }
                                d10 += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (d.c(qVar, j.f24696d)) {
                    float[] fArr11 = e.f24662a;
                    oVar = e.f24666e;
                    d10 = 0.0d;
                    while (true) {
                        if (d10 <= 1.0d) {
                            z10 = c10;
                        } else if (Math.abs(iVar.h(d10) - oVar.f24712k.h(d10)) > 0.001d) {
                        }
                        d10 += 0.00392156862745098d;
                    }
                }
                z10 = i11;
            } else {
                z10 = c10;
            }
            this.f24717q = z10;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String str, float[] fArr, q qVar, final double d10, float f10, float f11, int i10) {
        i iVar = f24704r;
        this(str, fArr, qVar, null, d10 == 1.0d ? iVar : new i() { // from class: W0.m
            @Override // W0.i
            public final double h(double d11) {
                if (d11 < 0.0d) {
                    d11 = 0.0d;
                }
                return Math.pow(d11, 1.0d / d10);
            }
        }, d10 != 1.0d ? new i() { // from class: W0.n
            @Override // W0.i
            public final double h(double d11) {
                if (d11 < 0.0d) {
                    d11 = 0.0d;
                }
                return Math.pow(d11, d10);
            }
        } : iVar, f10, f11, new p(d10, 1.0d, 0.0d, 0.0d, 0.0d), i10);
    }
}
