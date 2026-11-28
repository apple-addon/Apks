package X1;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f25387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0268a[] f25388b;

    /* JADX INFO: renamed from: X1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0268a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final double[] f25389s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double[] f25390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f25391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f25392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f25393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f25394e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f25395f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f25396g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f25397h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f25398i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public double f25399j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public double f25400k;
        public double l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public double f25401m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public double f25402n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double f25403o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f25404p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f25405q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f25406r;

        public final double a() {
            double d10 = this.f25399j * this.f25404p;
            double dHypot = this.f25402n / Math.hypot(d10, (-this.f25400k) * this.f25403o);
            return this.f25405q ? (-d10) * dHypot : d10 * dHypot;
        }

        public final double b() {
            double d10 = this.f25399j * this.f25404p;
            double d11 = (-this.f25400k) * this.f25403o;
            double dHypot = this.f25402n / Math.hypot(d10, d11);
            return this.f25405q ? (-d11) * dHypot : d11 * dHypot;
        }

        public final double c(double d10) {
            double d11 = (d10 - this.f25392c) * this.f25398i;
            double d12 = this.f25395f;
            double d13 = this.f25394e;
            return ((d12 - d13) * d11) + d13;
        }

        public final double d(double d10) {
            double d11 = (d10 - this.f25392c) * this.f25398i;
            double d12 = this.f25397h;
            double d13 = this.f25396g;
            return ((d12 - d13) * d11) + d13;
        }

        public final double e() {
            return (this.f25399j * this.f25403o) + this.l;
        }

        public final double f() {
            return (this.f25400k * this.f25404p) + this.f25401m;
        }

        public final void g(double d10) {
            double d11 = (this.f25405q ? this.f25393d - d10 : d10 - this.f25392c) * this.f25398i;
            double d12 = 0.0d;
            if (d11 > 0.0d) {
                d12 = 1.0d;
                if (d11 < 1.0d) {
                    double[] dArr = this.f25390a;
                    double length = d11 * ((double) (dArr.length - 1));
                    int i10 = (int) length;
                    double d13 = dArr[i10];
                    d12 = ((dArr[i10 + 1] - d13) * (length - ((double) i10))) + d13;
                }
            }
            double d14 = d12 * 1.5707963267948966d;
            this.f25403o = Math.sin(d14);
            this.f25404p = Math.cos(d14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X1.a, java.lang.Object] */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        boolean z10;
        int i10;
        int i11;
        double[] dArr3;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f25387a = dArr4;
        int i12 = 1;
        obj.f25388b = new C0268a[dArr4.length - 1];
        char c10 = 0;
        int i13 = 0;
        int i14 = 1;
        int i15 = 1;
        a aVar = obj;
        while (true) {
            C0268a[] c0268aArr = aVar.f25388b;
            if (i13 >= c0268aArr.length) {
                return;
            }
            int i16 = iArr[i13];
            if (i16 == 0) {
                i15 = 3;
            } else if (i16 == i12) {
                i14 = i12;
                i15 = i14;
            } else {
                if (i16 != 2) {
                    if (i16 == 3) {
                        if (i14 != i12) {
                            i14 = i12;
                        }
                        i15 = i14;
                    } else if (i16 == 4) {
                        i15 = 4;
                    } else if (i16 == 5) {
                        i15 = 5;
                    }
                }
                i14 = 2;
                i15 = i14;
            }
            double d10 = dArr4[i13];
            int i17 = i13 + 1;
            double d11 = dArr4[i17];
            double[] dArr5 = dArr2[i13];
            double d12 = dArr5[c10];
            int i18 = i12;
            int i19 = i13;
            double d13 = dArr5[i18];
            double[] dArr6 = dArr2[i17];
            boolean z11 = c10;
            double d14 = dArr6[z11 ? 1 : 0];
            double d15 = dArr6[i18];
            C0268a c0268a = new C0268a();
            c0268a.f25406r = z11;
            int i20 = i14;
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            boolean z12 = i18;
            if (i15 != z12) {
                if (i15 == 4) {
                    c0268a.f25405q = d17 > 0.0d;
                } else if (i15 != 5) {
                    c0268a.f25405q = false;
                } else {
                    c0268a.f25405q = d17 < 0.0d;
                }
                z10 = true;
            } else {
                c0268a.f25405q = z12;
                z10 = z12;
            }
            c0268a.f25392c = r16;
            c0268a.f25393d = d11;
            double d18 = d11 - d10;
            double d19 = 1.0d / d18;
            c0268a.f25398i = d19;
            if (3 == i15) {
                c0268a.f25406r = z10;
            }
            if (c0268a.f25406r || Math.abs(d16) < 0.001d || Math.abs(d17) < 0.001d) {
                i10 = i15;
                i11 = 1;
                c0268a.f25406r = true;
                c0268a.f25394e = d12;
                c0268a.f25395f = d14;
                c0268a.f25396g = d13;
                c0268a.f25397h = d15;
                double dHypot = Math.hypot(d17, d16);
                c0268a.f25391b = dHypot;
                c0268a.f25402n = dHypot * d19;
                c0268a.l = d16 / d18;
                c0268a.f25401m = d17 / d18;
            } else {
                c0268a.f25390a = new double[101];
                boolean z13 = c0268a.f25405q;
                c0268a.f25399j = ((double) (z13 ? -1 : 1)) * d16;
                c0268a.f25400k = d17 * ((double) (z13 ? 1 : -1));
                c0268a.l = z13 ? d14 : d12;
                c0268a.f25401m = z13 ? d13 : d15;
                double d20 = d13 - d15;
                double dHypot2 = 0.0d;
                double d21 = 0.0d;
                double d22 = 0.0d;
                int i21 = 0;
                while (true) {
                    dArr3 = C0268a.f25389s;
                    if (i21 >= 91) {
                        break;
                    }
                    int i22 = i15;
                    double radians = Math.toRadians((((double) i21) * 90.0d) / ((double) 90));
                    double dSin = Math.sin(radians) * d16;
                    double dCos = Math.cos(radians) * d20;
                    if (i21 > 0) {
                        dHypot2 += Math.hypot(dSin - d21, dCos - d22);
                        dArr3[i21] = dHypot2;
                    }
                    i21++;
                    d22 = dCos;
                    d21 = dSin;
                    i15 = i22;
                }
                i10 = i15;
                c0268a.f25391b = dHypot2;
                for (int i23 = 0; i23 < 91; i23++) {
                    dArr3[i23] = dArr3[i23] / dHypot2;
                }
                int i24 = 0;
                while (true) {
                    double[] dArr7 = c0268a.f25390a;
                    if (i24 >= dArr7.length) {
                        break;
                    }
                    double length = ((double) i24) / ((double) (dArr7.length - 1));
                    int iBinarySearch = Arrays.binarySearch(dArr3, length);
                    if (iBinarySearch >= 0) {
                        dArr7[i24] = ((double) iBinarySearch) / ((double) 90);
                    } else if (iBinarySearch == -1) {
                        dArr7[i24] = 0.0d;
                    } else {
                        int i25 = -iBinarySearch;
                        int i26 = i25 - 2;
                        double d23 = dArr3[i26];
                        dArr7[i24] = (((length - d23) / (dArr3[i25 - 1] - d23)) + ((double) i26)) / ((double) 90);
                    }
                    i24++;
                }
                c0268a.f25402n = c0268a.f25391b * c0268a.f25398i;
                i11 = 1;
            }
            c0268aArr[i19] = c0268a;
            aVar = this;
            dArr4 = dArr;
            i12 = i11;
            i13 = i17;
            i14 = i20;
            i15 = i10;
            c10 = 0;
        }
    }

    @Override // X1.b
    public final double b(double d10) {
        C0268a[] c0268aArr = this.f25388b;
        C0268a c0268a = c0268aArr[0];
        double d11 = c0268a.f25392c;
        if (d10 < d11) {
            double d12 = d10 - d11;
            if (c0268a.f25406r) {
                return (d12 * c0268aArr[0].l) + c0268a.c(d11);
            }
            c0268a.g(d11);
            return (c0268aArr[0].a() * d12) + c0268aArr[0].e();
        }
        if (d10 > c0268aArr[c0268aArr.length - 1].f25393d) {
            double d13 = c0268aArr[c0268aArr.length - 1].f25393d;
            double d14 = d10 - d13;
            int length = c0268aArr.length - 1;
            return (d14 * c0268aArr[length].l) + c0268aArr[length].c(d13);
        }
        for (int i10 = 0; i10 < c0268aArr.length; i10++) {
            C0268a c0268a2 = c0268aArr[i10];
            if (d10 <= c0268a2.f25393d) {
                if (c0268a2.f25406r) {
                    return c0268a2.c(d10);
                }
                c0268a2.g(d10);
                return c0268aArr[i10].e();
            }
        }
        return Double.NaN;
    }

    @Override // X1.b
    public final void c(double d10, double[] dArr) {
        C0268a[] c0268aArr = this.f25388b;
        C0268a c0268a = c0268aArr[0];
        double d11 = c0268a.f25392c;
        if (d10 < d11) {
            double d12 = d10 - d11;
            if (c0268a.f25406r) {
                double dC = c0268a.c(d11);
                C0268a c0268a2 = c0268aArr[0];
                dArr[0] = (c0268a2.l * d12) + dC;
                dArr[1] = (d12 * c0268aArr[0].f25401m) + c0268a2.d(d11);
                return;
            }
            c0268a.g(d11);
            dArr[0] = (c0268aArr[0].a() * d12) + c0268aArr[0].e();
            dArr[1] = (c0268aArr[0].b() * d12) + c0268aArr[0].f();
            return;
        }
        if (d10 <= c0268aArr[c0268aArr.length - 1].f25393d) {
            for (int i10 = 0; i10 < c0268aArr.length; i10++) {
                C0268a c0268a3 = c0268aArr[i10];
                if (d10 <= c0268a3.f25393d) {
                    if (c0268a3.f25406r) {
                        dArr[0] = c0268a3.c(d10);
                        dArr[1] = c0268aArr[i10].d(d10);
                        return;
                    } else {
                        c0268a3.g(d10);
                        dArr[0] = c0268aArr[i10].e();
                        dArr[1] = c0268aArr[i10].f();
                        return;
                    }
                }
            }
            return;
        }
        double d13 = c0268aArr[c0268aArr.length - 1].f25393d;
        double d14 = d10 - d13;
        int length = c0268aArr.length - 1;
        C0268a c0268a4 = c0268aArr[length];
        if (c0268a4.f25406r) {
            double dC2 = c0268a4.c(d13);
            C0268a c0268a5 = c0268aArr[length];
            dArr[0] = (c0268a5.l * d14) + dC2;
            dArr[1] = (d14 * c0268aArr[length].f25401m) + c0268a5.d(d13);
            return;
        }
        c0268a4.g(d10);
        dArr[0] = (c0268aArr[length].a() * d14) + c0268aArr[length].e();
        dArr[1] = (c0268aArr[length].b() * d14) + c0268aArr[length].f();
    }

    @Override // X1.b
    public final void d(double d10, float[] fArr) {
        C0268a[] c0268aArr = this.f25388b;
        C0268a c0268a = c0268aArr[0];
        double d11 = c0268a.f25392c;
        if (d10 < d11) {
            double d12 = d10 - d11;
            if (c0268a.f25406r) {
                double dC = c0268a.c(d11);
                C0268a c0268a2 = c0268aArr[0];
                fArr[0] = (float) ((c0268a2.l * d12) + dC);
                fArr[1] = (float) ((d12 * c0268aArr[0].f25401m) + c0268a2.d(d11));
                return;
            }
            c0268a.g(d11);
            fArr[0] = (float) ((c0268aArr[0].a() * d12) + c0268aArr[0].e());
            fArr[1] = (float) ((c0268aArr[0].b() * d12) + c0268aArr[0].f());
            return;
        }
        if (d10 <= c0268aArr[c0268aArr.length - 1].f25393d) {
            for (int i10 = 0; i10 < c0268aArr.length; i10++) {
                C0268a c0268a3 = c0268aArr[i10];
                if (d10 <= c0268a3.f25393d) {
                    if (c0268a3.f25406r) {
                        fArr[0] = (float) c0268a3.c(d10);
                        fArr[1] = (float) c0268aArr[i10].d(d10);
                        return;
                    } else {
                        c0268a3.g(d10);
                        fArr[0] = (float) c0268aArr[i10].e();
                        fArr[1] = (float) c0268aArr[i10].f();
                        return;
                    }
                }
            }
            return;
        }
        double d13 = c0268aArr[c0268aArr.length - 1].f25393d;
        double d14 = d10 - d13;
        int length = c0268aArr.length - 1;
        C0268a c0268a4 = c0268aArr[length];
        if (!c0268a4.f25406r) {
            c0268a4.g(d10);
            fArr[0] = (float) c0268aArr[length].e();
            fArr[1] = (float) c0268aArr[length].f();
        } else {
            double dC2 = c0268a4.c(d13);
            C0268a c0268a5 = c0268aArr[length];
            fArr[0] = (float) ((c0268a5.l * d14) + dC2);
            fArr[1] = (float) ((d14 * c0268aArr[length].f25401m) + c0268a5.d(d13));
        }
    }

    @Override // X1.b
    public final void e(double d10, double[] dArr) {
        C0268a[] c0268aArr = this.f25388b;
        double d11 = c0268aArr[0].f25392c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0268aArr[c0268aArr.length - 1].f25393d) {
            d10 = c0268aArr[c0268aArr.length - 1].f25393d;
        }
        for (int i10 = 0; i10 < c0268aArr.length; i10++) {
            C0268a c0268a = c0268aArr[i10];
            if (d10 <= c0268a.f25393d) {
                if (c0268a.f25406r) {
                    dArr[0] = c0268a.l;
                    dArr[1] = c0268a.f25401m;
                    return;
                } else {
                    c0268a.g(d10);
                    dArr[0] = c0268aArr[i10].a();
                    dArr[1] = c0268aArr[i10].b();
                    return;
                }
            }
        }
    }

    @Override // X1.b
    public final double[] f() {
        return this.f25387a;
    }
}
