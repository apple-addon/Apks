package p479X1;

import java.util.Arrays;

/* JADX INFO: renamed from: X1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7574a extends AbstractC7575b {

    /* JADX INFO: renamed from: a */
    public final double[] f25730a;

    /* JADX INFO: renamed from: b */
    public final a[] f25731b;

    /* JADX INFO: renamed from: X1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: s */
        public static final double[] f25732s = new double[91];

        /* JADX INFO: renamed from: a */
        public double[] f25733a;

        /* JADX INFO: renamed from: b */
        public double f25734b;

        /* JADX INFO: renamed from: c */
        public double f25735c;

        /* JADX INFO: renamed from: d */
        public double f25736d;

        /* JADX INFO: renamed from: e */
        public double f25737e;

        /* JADX INFO: renamed from: f */
        public double f25738f;

        /* JADX INFO: renamed from: g */
        public double f25739g;

        /* JADX INFO: renamed from: h */
        public double f25740h;

        /* JADX INFO: renamed from: i */
        public double f25741i;

        /* JADX INFO: renamed from: j */
        public double f25742j;

        /* JADX INFO: renamed from: k */
        public double f25743k;

        /* JADX INFO: renamed from: l */
        public double f25744l;

        /* JADX INFO: renamed from: m */
        public double f25745m;

        /* JADX INFO: renamed from: n */
        public double f25746n;

        /* JADX INFO: renamed from: o */
        public double f25747o;

        /* JADX INFO: renamed from: p */
        public double f25748p;

        /* JADX INFO: renamed from: q */
        public boolean f25749q;

        /* JADX INFO: renamed from: r */
        public boolean f25750r;

        /* JADX INFO: renamed from: a */
        public final double m10059a() {
            double d10 = this.f25742j * this.f25748p;
            double dHypot = this.f25746n / Math.hypot(d10, (-this.f25743k) * this.f25747o);
            return this.f25749q ? (-d10) * dHypot : d10 * dHypot;
        }

        /* JADX INFO: renamed from: b */
        public final double m10060b() {
            double d10 = this.f25742j * this.f25748p;
            double d11 = (-this.f25743k) * this.f25747o;
            double dHypot = this.f25746n / Math.hypot(d10, d11);
            return this.f25749q ? (-d11) * dHypot : d11 * dHypot;
        }

        /* JADX INFO: renamed from: c */
        public final double m10061c(double d10) {
            double d11 = (d10 - this.f25735c) * this.f25741i;
            double d12 = this.f25738f;
            double d13 = this.f25737e;
            return ((d12 - d13) * d11) + d13;
        }

        /* JADX INFO: renamed from: d */
        public final double m10062d(double d10) {
            double d11 = (d10 - this.f25735c) * this.f25741i;
            double d12 = this.f25740h;
            double d13 = this.f25739g;
            return ((d12 - d13) * d11) + d13;
        }

        /* JADX INFO: renamed from: e */
        public final double m10063e() {
            return (this.f25742j * this.f25747o) + this.f25744l;
        }

        /* JADX INFO: renamed from: f */
        public final double m10064f() {
            return (this.f25743k * this.f25748p) + this.f25745m;
        }

        /* JADX INFO: renamed from: g */
        public final void m10065g(double d10) {
            double d11 = (this.f25749q ? this.f25736d - d10 : d10 - this.f25735c) * this.f25741i;
            double d12 = 0.0d;
            if (d11 > 0.0d) {
                d12 = 1.0d;
                if (d11 < 1.0d) {
                    double[] dArr = this.f25733a;
                    double length = d11 * ((double) (dArr.length - 1));
                    int i10 = (int) length;
                    double d13 = dArr[i10];
                    d12 = ((dArr[i10 + 1] - d13) * (length - ((double) i10))) + d13;
                }
            }
            double d14 = d12 * 1.5707963267948966d;
            this.f25747o = Math.sin(d14);
            this.f25748p = Math.cos(d14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X1.a, java.lang.Object] */
    public C7574a(int[] iArr, double[] dArr, double[][] dArr2) {
        boolean z10;
        int i10;
        int i11;
        double[] dArr3;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f25730a = dArr4;
        int i12 = 1;
        obj.f25731b = new a[dArr4.length - 1];
        char c10 = 0;
        int i13 = 0;
        int i14 = 1;
        int i15 = 1;
        C7574a c7574a = obj;
        while (true) {
            a[] aVarArr = c7574a.f25731b;
            if (i13 >= aVarArr.length) {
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
            a aVar = new a();
            aVar.f25750r = z11;
            int i20 = i14;
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            boolean z12 = i18;
            if (i15 != z12) {
                if (i15 == 4) {
                    aVar.f25749q = d17 > 0.0d;
                } else if (i15 != 5) {
                    aVar.f25749q = false;
                } else {
                    aVar.f25749q = d17 < 0.0d;
                }
                z10 = true;
            } else {
                aVar.f25749q = z12;
                z10 = z12;
            }
            aVar.f25735c = r16;
            aVar.f25736d = d11;
            double d18 = d11 - d10;
            double d19 = 1.0d / d18;
            aVar.f25741i = d19;
            if (3 == i15) {
                aVar.f25750r = z10;
            }
            if (aVar.f25750r || Math.abs(d16) < 0.001d || Math.abs(d17) < 0.001d) {
                i10 = i15;
                i11 = 1;
                aVar.f25750r = true;
                aVar.f25737e = d12;
                aVar.f25738f = d14;
                aVar.f25739g = d13;
                aVar.f25740h = d15;
                double dHypot = Math.hypot(d17, d16);
                aVar.f25734b = dHypot;
                aVar.f25746n = dHypot * d19;
                aVar.f25744l = d16 / d18;
                aVar.f25745m = d17 / d18;
            } else {
                aVar.f25733a = new double[101];
                boolean z13 = aVar.f25749q;
                aVar.f25742j = ((double) (z13 ? -1 : 1)) * d16;
                aVar.f25743k = d17 * ((double) (z13 ? 1 : -1));
                aVar.f25744l = z13 ? d14 : d12;
                aVar.f25745m = z13 ? d13 : d15;
                double d20 = d13 - d15;
                double dHypot2 = 0.0d;
                double d21 = 0.0d;
                double d22 = 0.0d;
                int i21 = 0;
                while (true) {
                    dArr3 = a.f25732s;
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
                aVar.f25734b = dHypot2;
                for (int i23 = 0; i23 < 91; i23++) {
                    dArr3[i23] = dArr3[i23] / dHypot2;
                }
                int i24 = 0;
                while (true) {
                    double[] dArr7 = aVar.f25733a;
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
                aVar.f25746n = aVar.f25734b * aVar.f25741i;
                i11 = 1;
            }
            aVarArr[i19] = aVar;
            c7574a = this;
            dArr4 = dArr;
            i12 = i11;
            i13 = i17;
            i14 = i20;
            i15 = i10;
            c10 = 0;
        }
    }

    @Override // p479X1.AbstractC7575b
    /* JADX INFO: renamed from: b */
    public final double mo10054b(double d10) {
        a[] aVarArr = this.f25731b;
        a aVar = aVarArr[0];
        double d11 = aVar.f25735c;
        if (d10 < d11) {
            double d12 = d10 - d11;
            if (aVar.f25750r) {
                return (d12 * aVarArr[0].f25744l) + aVar.m10061c(d11);
            }
            aVar.m10065g(d11);
            return (aVarArr[0].m10059a() * d12) + aVarArr[0].m10063e();
        }
        if (d10 > aVarArr[aVarArr.length - 1].f25736d) {
            double d13 = aVarArr[aVarArr.length - 1].f25736d;
            double d14 = d10 - d13;
            int length = aVarArr.length - 1;
            return (d14 * aVarArr[length].f25744l) + aVarArr[length].m10061c(d13);
        }
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar2 = aVarArr[i10];
            if (d10 <= aVar2.f25736d) {
                if (aVar2.f25750r) {
                    return aVar2.m10061c(d10);
                }
                aVar2.m10065g(d10);
                return aVarArr[i10].m10063e();
            }
        }
        return Double.NaN;
    }

    @Override // p479X1.AbstractC7575b
    /* JADX INFO: renamed from: c */
    public final void mo10055c(double d10, double[] dArr) {
        a[] aVarArr = this.f25731b;
        a aVar = aVarArr[0];
        double d11 = aVar.f25735c;
        if (d10 < d11) {
            double d12 = d10 - d11;
            if (aVar.f25750r) {
                double dM10061c = aVar.m10061c(d11);
                a aVar2 = aVarArr[0];
                dArr[0] = (aVar2.f25744l * d12) + dM10061c;
                dArr[1] = (d12 * aVarArr[0].f25745m) + aVar2.m10062d(d11);
                return;
            }
            aVar.m10065g(d11);
            dArr[0] = (aVarArr[0].m10059a() * d12) + aVarArr[0].m10063e();
            dArr[1] = (aVarArr[0].m10060b() * d12) + aVarArr[0].m10064f();
            return;
        }
        if (d10 <= aVarArr[aVarArr.length - 1].f25736d) {
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                a aVar3 = aVarArr[i10];
                if (d10 <= aVar3.f25736d) {
                    if (aVar3.f25750r) {
                        dArr[0] = aVar3.m10061c(d10);
                        dArr[1] = aVarArr[i10].m10062d(d10);
                        return;
                    } else {
                        aVar3.m10065g(d10);
                        dArr[0] = aVarArr[i10].m10063e();
                        dArr[1] = aVarArr[i10].m10064f();
                        return;
                    }
                }
            }
            return;
        }
        double d13 = aVarArr[aVarArr.length - 1].f25736d;
        double d14 = d10 - d13;
        int length = aVarArr.length - 1;
        a aVar4 = aVarArr[length];
        if (aVar4.f25750r) {
            double dM10061c2 = aVar4.m10061c(d13);
            a aVar5 = aVarArr[length];
            dArr[0] = (aVar5.f25744l * d14) + dM10061c2;
            dArr[1] = (d14 * aVarArr[length].f25745m) + aVar5.m10062d(d13);
            return;
        }
        aVar4.m10065g(d10);
        dArr[0] = (aVarArr[length].m10059a() * d14) + aVarArr[length].m10063e();
        dArr[1] = (aVarArr[length].m10060b() * d14) + aVarArr[length].m10064f();
    }

    @Override // p479X1.AbstractC7575b
    /* JADX INFO: renamed from: d */
    public final void mo10056d(double d10, float[] fArr) {
        a[] aVarArr = this.f25731b;
        a aVar = aVarArr[0];
        double d11 = aVar.f25735c;
        if (d10 < d11) {
            double d12 = d10 - d11;
            if (aVar.f25750r) {
                double dM10061c = aVar.m10061c(d11);
                a aVar2 = aVarArr[0];
                fArr[0] = (float) ((aVar2.f25744l * d12) + dM10061c);
                fArr[1] = (float) ((d12 * aVarArr[0].f25745m) + aVar2.m10062d(d11));
                return;
            }
            aVar.m10065g(d11);
            fArr[0] = (float) ((aVarArr[0].m10059a() * d12) + aVarArr[0].m10063e());
            fArr[1] = (float) ((aVarArr[0].m10060b() * d12) + aVarArr[0].m10064f());
            return;
        }
        if (d10 <= aVarArr[aVarArr.length - 1].f25736d) {
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                a aVar3 = aVarArr[i10];
                if (d10 <= aVar3.f25736d) {
                    if (aVar3.f25750r) {
                        fArr[0] = (float) aVar3.m10061c(d10);
                        fArr[1] = (float) aVarArr[i10].m10062d(d10);
                        return;
                    } else {
                        aVar3.m10065g(d10);
                        fArr[0] = (float) aVarArr[i10].m10063e();
                        fArr[1] = (float) aVarArr[i10].m10064f();
                        return;
                    }
                }
            }
            return;
        }
        double d13 = aVarArr[aVarArr.length - 1].f25736d;
        double d14 = d10 - d13;
        int length = aVarArr.length - 1;
        a aVar4 = aVarArr[length];
        if (!aVar4.f25750r) {
            aVar4.m10065g(d10);
            fArr[0] = (float) aVarArr[length].m10063e();
            fArr[1] = (float) aVarArr[length].m10064f();
        } else {
            double dM10061c2 = aVar4.m10061c(d13);
            a aVar5 = aVarArr[length];
            fArr[0] = (float) ((aVar5.f25744l * d14) + dM10061c2);
            fArr[1] = (float) ((d14 * aVarArr[length].f25745m) + aVar5.m10062d(d13));
        }
    }

    @Override // p479X1.AbstractC7575b
    /* JADX INFO: renamed from: e */
    public final void mo10057e(double d10, double[] dArr) {
        a[] aVarArr = this.f25731b;
        double d11 = aVarArr[0].f25735c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > aVarArr[aVarArr.length - 1].f25736d) {
            d10 = aVarArr[aVarArr.length - 1].f25736d;
        }
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            if (d10 <= aVar.f25736d) {
                if (aVar.f25750r) {
                    dArr[0] = aVar.f25744l;
                    dArr[1] = aVar.f25745m;
                    return;
                } else {
                    aVar.m10065g(d10);
                    dArr[0] = aVarArr[i10].m10059a();
                    dArr[1] = aVarArr[i10].m10060b();
                    return;
                }
            }
        }
    }

    @Override // p479X1.AbstractC7575b
    /* JADX INFO: renamed from: f */
    public final double[] mo10058f() {
        return this.f25730a;
    }
}
