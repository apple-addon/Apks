package p170I;

/* JADX INFO: renamed from: I.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2057I implements InterfaceC2051F {

    /* JADX INFO: renamed from: a */
    public final float f6676a;

    /* JADX INFO: renamed from: b */
    public final C2123k0 f6677b;

    public C2057I(float f10, float f11, float f12) {
        this.f6676a = f12;
        C2123k0 c2123k0 = new C2123k0();
        c2123k0.f6854a = 1.0f;
        c2123k0.f6855b = Math.sqrt(50.0d);
        c2123k0.f6856c = 1.0f;
        if (f10 < 0.0f) {
            C2111g0.m3489a("Damping ratio must be non-negative");
        }
        c2123k0.f6856c = f10;
        double d10 = c2123k0.f6855b;
        if (((float) (d10 * d10)) <= 0.0f) {
            C2111g0.m3489a("Spring stiffness constant must be positive.");
        }
        c2123k0.f6855b = Math.sqrt(f11);
        this.f6677b = c2123k0;
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: b */
    public final float mo3412b(float f10, float f11, float f12) {
        return 0.0f;
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: c */
    public final float mo3413c(long j10, float f10, float f11, float f12) {
        C2123k0 c2123k0 = this.f6677b;
        c2123k0.f6854a = f11;
        return Float.intBitsToFloat((int) (c2123k0.m3499a(f10, f12, j10 / 1000000) >> 32));
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: d */
    public final float mo3414d(long j10, float f10, float f11, float f12) {
        C2123k0 c2123k0 = this.f6677b;
        c2123k0.f6854a = f11;
        return Float.intBitsToFloat((int) (c2123k0.m3499a(f10, f12, j10 / 1000000) & 4294967295L));
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: e */
    public final long mo3415e(float f10, float f11, float f12) {
        double dLog;
        long j10;
        C2123k0 c2123k0 = this.f6677b;
        double d10 = c2123k0.f6855b;
        float f13 = (float) (d10 * d10);
        float f14 = c2123k0.f6856c;
        float f15 = this.f6676a;
        float f16 = (f10 - f11) / f15;
        float f17 = f12 / f15;
        if (f14 == 0.0f) {
            j10 = 9223372036854L;
        } else {
            double d11 = f13;
            double d12 = f14;
            double d13 = f17;
            double d14 = f16;
            double d15 = 1.0f;
            double dSqrt = d12 * 2.0d * Math.sqrt(d11);
            double d16 = (dSqrt * dSqrt) - (d11 * 4.0d);
            double dSqrt2 = d16 < 0.0d ? 0.0d : Math.sqrt(d16);
            double d17 = -dSqrt;
            double d18 = (d17 + dSqrt2) * 0.5d;
            double dSqrt3 = (d16 < 0.0d ? Math.sqrt(Math.abs(d16)) : 0.0d) * 0.5d;
            double d19 = (d17 - dSqrt2) * 0.5d;
            if (d14 == 0.0d && d13 == 0.0d) {
                j10 = 0;
            } else {
                if (d14 < 0.0d) {
                    d13 = -d13;
                }
                double dAbs = Math.abs(d14);
                double dAbs2 = Double.MAX_VALUE;
                if (d12 > 1.0d) {
                    double d20 = (d18 * dAbs) - d13;
                    double d21 = d18 - d19;
                    double d22 = d20 / d21;
                    double d23 = dAbs - d22;
                    dLog = Math.log(Math.abs(d15 / d23)) / d18;
                    double dLog2 = Math.log(Math.abs(d15 / d22)) / d19;
                    if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog = dLog2;
                    } else if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d24 = d23 * d18;
                    double dLog3 = Math.log(d24 / ((-d22) * d19)) / (d19 - d18);
                    if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                        d15 = -d15;
                    } else {
                        if (dLog3 > 0.0d) {
                            if ((-((Math.exp(dLog3 * d19) * d22) + (Math.exp(d18 * dLog3) * d23))) < d15) {
                                if (d22 > 0.0d && d23 < 0.0d) {
                                    dLog = 0.0d;
                                }
                                d15 = -d15;
                            }
                        }
                        dLog = Math.log((-((d22 * d19) * d19)) / (d24 * d18)) / d21;
                    }
                    double d25 = d22 * d19;
                    if (Math.abs((Math.exp(d19 * dLog) * d25) + (Math.exp(d18 * dLog) * d24)) >= 1.0E-4d) {
                        int i10 = 0;
                        while (dAbs2 > 0.001d && i10 < 100) {
                            i10++;
                            double d26 = d18 * dLog;
                            double d27 = d19 * dLog;
                            double dExp = dLog - ((((Math.exp(d27) * d22) + (Math.exp(d26) * d23)) + d15) / ((Math.exp(d27) * d25) + (Math.exp(d26) * d24)));
                            dAbs2 = Math.abs(dLog - dExp);
                            dLog = dExp;
                        }
                    }
                } else if (d12 < 1.0d) {
                    double d28 = (d13 - (d18 * dAbs)) / dSqrt3;
                    dLog = Math.log(d15 / Math.sqrt((d28 * d28) + (dAbs * dAbs))) / d18;
                } else {
                    double d29 = d18 * dAbs;
                    double d30 = d13 - d29;
                    double dLog4 = Math.log(Math.abs(d15 / dAbs)) / d18;
                    double dLog5 = Math.log(Math.abs(d15 / d30));
                    double dLog6 = dLog5;
                    for (int i11 = 0; i11 < 6; i11++) {
                        dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d18));
                    }
                    double d31 = dLog6 / d18;
                    if ((Double.doubleToRawLongBits(dLog4) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog4 = d31;
                    } else if ((Double.doubleToRawLongBits(d31) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog4 = Math.max(dLog4, d31);
                    }
                    double d32 = (-(d29 + d30)) / (d18 * d30);
                    double d33 = d18 * d32;
                    double dExp2 = (Math.exp(d33) * d30 * d32) + (Math.exp(d33) * dAbs);
                    if (Double.isNaN(d32) || d32 <= 0.0d) {
                        d15 = -d15;
                    } else if (d32 <= 0.0d || (-dExp2) >= d15) {
                        dLog4 = (-(2.0d / d18)) - (dAbs / d30);
                    } else {
                        d15 = -d15;
                        dLog4 = (d30 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                    }
                    dLog = dLog4;
                    int i12 = 0;
                    while (dAbs2 > 0.001d && i12 < 100) {
                        i12++;
                        double d34 = d18 * dLog;
                        double dExp3 = dLog - (((Math.exp(d34) * ((d30 * dLog) + dAbs)) + d15) / (Math.exp(d34) * (((((double) 1) + d34) * d30) + d29)));
                        dAbs2 = Math.abs(dLog - dExp3);
                        dLog = dExp3;
                    }
                }
                j10 = (long) (dLog * 1000.0d);
            }
        }
        return j10 * 1000000;
    }
}
