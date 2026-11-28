package p458W0;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p138G8.C1586g;
import p138G8.C1588i;
import p138G8.C1590k;
import p138G8.C1591l;
import p195J3.C2509l;
import p196J4.C2590K0;
import p196J4.C2595L0;
import p196J4.C2605N0;
import p196J4.C2628S;
import p196J4.C2638U;
import p196J4.C2658Y;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;

/* JADX INFO: renamed from: W0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7380o extends AbstractC7368c {

    /* JADX INFO: renamed from: r */
    public static final C2509l f25028r = new C2509l();

    /* JADX INFO: renamed from: d */
    public final C7382q f25029d;

    /* JADX INFO: renamed from: e */
    public final float f25030e;

    /* JADX INFO: renamed from: f */
    public final float f25031f;

    /* JADX INFO: renamed from: g */
    public final C7381p f25032g;

    /* JADX INFO: renamed from: h */
    public final float[] f25033h;

    /* JADX INFO: renamed from: i */
    public final float[] f25034i;

    /* JADX INFO: renamed from: j */
    public final float[] f25035j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC7374i f25036k;

    /* JADX INFO: renamed from: l */
    public final c f25037l;

    /* JADX INFO: renamed from: m */
    public final C2590K0 f25038m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC7374i f25039n;

    /* JADX INFO: renamed from: o */
    public final b f25040o;

    /* JADX INFO: renamed from: p */
    public final C2595L0 f25041p;

    /* JADX INFO: renamed from: q */
    public final boolean f25042q;

    /* JADX INFO: renamed from: W0.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static float m9830a(float[] fArr) {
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

    /* JADX INFO: renamed from: W0.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<Double, Double> {
        public b() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Double invoke(Double d10) {
            double dDoubleValue = d10.doubleValue();
            C7380o c7380o = C7380o.this;
            return Double.valueOf(c7380o.f25039n.mo8h(C23539j.m29858f(dDoubleValue, c7380o.f25030e, c7380o.f25031f)));
        }
    }

    /* JADX INFO: renamed from: W0.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<Double, Double> {
        public c() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Double invoke(Double d10) {
            double dDoubleValue = d10.doubleValue();
            C7380o c7380o = C7380o.this;
            return Double.valueOf(C23539j.m29858f(c7380o.f25036k.mo8h(dDoubleValue), c7380o.f25030e, c7380o.f25031f));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7380o(String str, float[] fArr, C7382q c7382q, C7381p c7381p, int i10) {
        double d10 = c7381p.f25045a;
        boolean z10 = d10 == -3.0d;
        double d11 = c7381p.f25051g;
        double d12 = c7381p.f25050f;
        this(str, fArr, c7382q, null, z10 ? new C1590k(c7381p) : d10 == -2.0d ? new C1591l(c7381p, 2) : (d12 == 0.0d && d11 == 0.0d) ? new C2605N0(c7381p, 4) : new C2658Y(c7381p, 3), d10 == -3.0d ? new C1586g(c7381p, 4) : d10 == -2.0d ? new C2628S(c7381p, 4) : (d12 == 0.0d && d11 == 0.0d) ? new C1588i(c7381p, 2) : new C2638U(c7381p), 0.0f, 1.0f, c7381p, i10);
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: a */
    public final float[] mo9810a(float[] fArr) {
        C7369d.m9824g(this.f25035j, fArr);
        if (fArr.length < 3) {
            return fArr;
        }
        double d10 = fArr[0];
        C2590K0 c2590k0 = this.f25038m;
        fArr[0] = (float) c2590k0.mo8h(d10);
        fArr[1] = (float) c2590k0.mo8h(fArr[1]);
        fArr[2] = (float) c2590k0.mo8h(fArr[2]);
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: b */
    public final float mo9811b(int i10) {
        return this.f25031f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: c */
    public final float mo9812c(int i10) {
        return this.f25030e;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: d */
    public final boolean mo9813d() {
        return this.f25042q;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: e */
    public final long mo9814e(float f10, float f11, float f12) {
        double d10 = f10;
        C2595L0 c2595l0 = this.f25041p;
        float fMo8h = (float) c2595l0.mo8h(d10);
        float fMo8h2 = (float) c2595l0.mo8h(f11);
        float fMo8h3 = (float) c2595l0.mo8h(f12);
        float[] fArr = this.f25034i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fMo8h3) + ((fArr[3] * fMo8h2) + (fArr[0] * fMo8h)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fMo8h3) + (fArr[4] * fMo8h2) + (fArr[1] * fMo8h))));
    }

    @Override // p458W0.AbstractC7368c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7380o.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C7380o c7380o = (C7380o) obj;
        if (Float.compare(c7380o.f25030e, this.f25030e) != 0 || Float.compare(c7380o.f25031f, this.f25031f) != 0 || !C19981l.m26521c(this.f25029d, c7380o.f25029d) || !Arrays.equals(this.f25033h, c7380o.f25033h)) {
            return false;
        }
        C7381p c7381p = c7380o.f25032g;
        C7381p c7381p2 = this.f25032g;
        if (c7381p2 != null) {
            return C19981l.m26521c(c7381p2, c7381p);
        }
        if (c7381p == null) {
            return true;
        }
        if (C19981l.m26521c(this.f25036k, c7380o.f25036k)) {
            return C19981l.m26521c(this.f25039n, c7380o.f25039n);
        }
        return false;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: f */
    public final float[] mo9815f(float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        double d10 = fArr[0];
        C2595L0 c2595l0 = this.f25041p;
        fArr[0] = (float) c2595l0.mo8h(d10);
        fArr[1] = (float) c2595l0.mo8h(fArr[1]);
        fArr[2] = (float) c2595l0.mo8h(fArr[2]);
        C7369d.m9824g(this.f25034i, fArr);
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: g */
    public final float mo9816g(float f10, float f11, float f12) {
        double d10 = f10;
        C2595L0 c2595l0 = this.f25041p;
        float fMo8h = (float) c2595l0.mo8h(d10);
        float fMo8h2 = (float) c2595l0.mo8h(f11);
        float fMo8h3 = (float) c2595l0.mo8h(f12);
        float[] fArr = this.f25034i;
        return (fArr[8] * fMo8h3) + (fArr[5] * fMo8h2) + (fArr[2] * fMo8h);
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: h */
    public final long mo9817h(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        float[] fArr = this.f25035j;
        float f14 = (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
        float f15 = (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
        float f16 = (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
        C2590K0 c2590k0 = this.f25038m;
        return C1255m.m2188b((float) c2590k0.mo8h(f14), (float) c2590k0.mo8h(f15), (float) c2590k0.mo8h(f16), f13, abstractC7368c);
    }

    @Override // p458W0.AbstractC7368c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f25033h) + ((this.f25029d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f10 = this.f25030e;
        int iFloatToIntBits = (iHashCode + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f25031f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        C7381p c7381p = this.f25032g;
        int iHashCode2 = iFloatToIntBits2 + (c7381p != null ? c7381p.hashCode() : 0);
        if (c7381p != null) {
            return iHashCode2;
        }
        return this.f25039n.hashCode() + ((this.f25036k.hashCode() + (iHashCode2 * 31)) * 31);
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
    public C7380o(String str, float[] fArr, C7382q c7382q, float[] fArr2, InterfaceC7374i interfaceC7374i, InterfaceC7374i interfaceC7374i2, float f10, float f11, C7381p c7381p, int i10) {
        int i11;
        char c10;
        float f12;
        float f13;
        boolean z10;
        float[] fArr3;
        C7380o c7380o;
        double d10;
        int i12;
        super(i10, C7367b.f24976a, str);
        this.f25029d = c7382q;
        this.f25030e = f10;
        this.f25031f = f11;
        this.f25032g = c7381p;
        this.f25036k = interfaceC7374i;
        this.f25037l = new c();
        this.f25038m = new C2590K0(this);
        this.f25039n = interfaceC7374i2;
        this.f25040o = new b();
        this.f25041p = new C2595L0(this);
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
            this.f25033h = fArr4;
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
                float f33 = c7382q.f25052a;
                c10 = 1;
                float f34 = c7382q.f25053b;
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
                this.f25034i = new float[]{f44 * f23, f43, ((1.0f - f23) - f24) * f44, f45 * f25, f42, ((1.0f - f25) - f26) * f45, f46 * f27, f41, ((1.0f - f27) - f28) * f46};
            } else {
                i11 = 0;
                c10 = 1;
                f12 = 1.0f;
                if (fArr2.length == 9) {
                    this.f25034i = fArr2;
                } else {
                    throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
                }
            }
            this.f25035j = C7369d.m9822e(this.f25034i);
            float fM9830a = a.m9830a(fArr4);
            float[] fArr5 = C7370e.f24984a;
            if (fM9830a / a.m9830a(C7370e.f24985b) > 0.9f) {
                float[] fArr6 = C7370e.f24984a;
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
                    fArr3 = C7370e.f24984a;
                    if (fArr4 == fArr3) {
                        i12 = i11;
                        while (true) {
                            if (i12 < 6) {
                                if (Float.compare(fArr4[i12], fArr3[i12]) != 0 || Math.abs(fArr4[i12] - fArr3[i12]) <= 0.001f) {
                                    i12++;
                                }
                            } else if (C7369d.m9820c(c7382q, C7375j.f25020d)) {
                                float[] fArr8 = C7370e.f24984a;
                                c7380o = C7370e.f24988e;
                                d10 = 0.0d;
                                while (true) {
                                    if (d10 <= 1.0d) {
                                        z10 = c10;
                                    } else if (Math.abs(interfaceC7374i.mo8h(d10) - c7380o.f25036k.mo8h(d10)) > 0.001d) {
                                    }
                                    d10 += 0.00392156862745098d;
                                }
                            }
                        }
                    } else if (C7369d.m9820c(c7382q, C7375j.f25020d) && f10 == f13 && f11 == f12) {
                        float[] fArr9 = C7370e.f24984a;
                        c7380o = C7370e.f24988e;
                        d10 = 0.0d;
                        while (true) {
                            if (d10 <= 1.0d) {
                                z10 = c10;
                            } else if (Math.abs(interfaceC7374i.mo8h(d10) - c7380o.f25036k.mo8h(d10)) > 0.001d && Math.abs(interfaceC7374i2.mo8h(d10) - c7380o.f25039n.mo8h(d10)) <= 0.001d) {
                                d10 += 0.00392156862745098d;
                            }
                        }
                    }
                    z10 = i11;
                } else {
                    z10 = c10;
                }
                this.f25042q = z10;
                return;
            }
            f13 = 0.0f;
            int i13 = (f10 > f13 ? 1 : (f10 == f13 ? 0 : -1));
            if (i10 != 0) {
                fArr3 = C7370e.f24984a;
                if (fArr4 == fArr3) {
                    i12 = i11;
                    while (true) {
                        if (i12 < 6) {
                            if (Float.compare(fArr4[i12], fArr3[i12]) != 0) {
                            }
                            i12++;
                        } else if (C7369d.m9820c(c7382q, C7375j.f25020d)) {
                            float[] fArr10 = C7370e.f24984a;
                            c7380o = C7370e.f24988e;
                            d10 = 0.0d;
                            while (true) {
                                if (d10 <= 1.0d) {
                                    z10 = c10;
                                } else if (Math.abs(interfaceC7374i.mo8h(d10) - c7380o.f25036k.mo8h(d10)) > 0.001d) {
                                }
                                d10 += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (C7369d.m9820c(c7382q, C7375j.f25020d)) {
                    float[] fArr11 = C7370e.f24984a;
                    c7380o = C7370e.f24988e;
                    d10 = 0.0d;
                    while (true) {
                        if (d10 <= 1.0d) {
                            z10 = c10;
                        } else if (Math.abs(interfaceC7374i.mo8h(d10) - c7380o.f25036k.mo8h(d10)) > 0.001d) {
                        }
                        d10 += 0.00392156862745098d;
                    }
                }
                z10 = i11;
            } else {
                z10 = c10;
            }
            this.f25042q = z10;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7380o(String str, float[] fArr, C7382q c7382q, final double d10, float f10, float f11, int i10) {
        InterfaceC7374i interfaceC7374i = f25028r;
        this(str, fArr, c7382q, null, d10 == 1.0d ? interfaceC7374i : new InterfaceC7374i() { // from class: W0.m
            @Override // p458W0.InterfaceC7374i
            /* JADX INFO: renamed from: h */
            public final double mo8h(double d11) {
                if (d11 < 0.0d) {
                    d11 = 0.0d;
                }
                return Math.pow(d11, 1.0d / d10);
            }
        }, d10 != 1.0d ? new InterfaceC7374i() { // from class: W0.n
            @Override // p458W0.InterfaceC7374i
            /* JADX INFO: renamed from: h */
            public final double mo8h(double d11) {
                if (d11 < 0.0d) {
                    d11 = 0.0d;
                }
                return Math.pow(d11, d10);
            }
        } : interfaceC7374i, f10, f11, new C7381p(d10, 1.0d, 0.0d, 0.0d, 0.0d), i10);
    }
}
