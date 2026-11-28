package p253m2;

import android.graphics.Color;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f65030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f65031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f65032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f65033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f65034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f65035f;

    public a(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f65030a = f10;
        this.f65031b = f11;
        this.f65032c = f12;
        this.f65033d = f13;
        this.f65034e = f14;
        this.f65035f = f15;
    }

    public static a a(int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        b(i10, j.f65067k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[4], fArr[5], fArr[6]);
    }

    public static void b(int i10, j jVar, float[] fArr, float[] fArr2) {
        float fC = b.c(Color.red(i10));
        float fC2 = b.c(Color.green(i10));
        float fC3 = b.c(Color.blue(i10));
        float[][] fArr3 = b.f65039d;
        float[] fArr4 = fArr3[0];
        float f10 = (fArr4[2] * fC3) + (fArr4[1] * fC2) + (fArr4[0] * fC);
        fArr2[0] = f10;
        float[] fArr5 = fArr3[1];
        float f11 = (fArr5[2] * fC3) + (fArr5[1] * fC2) + (fArr5[0] * fC);
        fArr2[1] = f11;
        float[] fArr6 = fArr3[2];
        float f12 = (fC3 * fArr6[2]) + (fC2 * fArr6[1]) + (fC * fArr6[0]);
        fArr2[2] = f12;
        float[][] fArr7 = b.f65036a;
        float[] fArr8 = fArr7[0];
        float f13 = (fArr8[2] * f12) + (fArr8[1] * f11) + (fArr8[0] * f10);
        float[] fArr9 = fArr7[1];
        float f14 = (fArr9[2] * f12) + (fArr9[1] * f11) + (fArr9[0] * f10);
        float[] fArr10 = fArr7[2];
        float f15 = (f12 * fArr10[2]) + (f11 * fArr10[1]) + (f10 * fArr10[0]);
        float[] fArr11 = jVar.f65074g;
        float f16 = fArr11[0] * f13;
        float f17 = fArr11[1] * f14;
        float f18 = fArr11[2] * f15;
        float fAbs = Math.abs(f16);
        float f19 = jVar.f65075h;
        float fPow = (float) Math.pow(((double) (fAbs * f19)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f17) * f19)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f18) * f19)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f16) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f17) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f18) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f20 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d10)) / 11.0f;
        float f21 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f22 = fSignum2 * 20.0f;
        float f23 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f22)) / 20.0f;
        float f24 = (((fSignum * 40.0f) + f22) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f21, f20)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f25 = (3.1415927f * fAtan2) / 180.0f;
        float f26 = f24 * jVar.f65069b;
        float f27 = jVar.f65068a;
        double d11 = f26 / f27;
        float f28 = jVar.f65077j;
        float f29 = jVar.f65071d;
        float fPow4 = ((float) Math.pow(d11, f28 * f29)) * 100.0f;
        float f30 = f27 + 4.0f;
        float fSqrt = (4.0f / f29) * ((float) Math.sqrt(fPow4 / 100.0f)) * f30;
        float f31 = jVar.f65076i;
        float f32 = fSqrt * f31;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, jVar.f65073f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * jVar.f65072e) * jVar.f65070c) * ((float) Math.sqrt((f21 * f21) + (f20 * f20)))) / (0.305f + f23), 0.9d));
        float fSqrt2 = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float f33 = f31 * fSqrt2;
        float fSqrt3 = ((float) Math.sqrt((fPow5 * f29) / f30)) * 50.0f;
        float f34 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * f33) + 1.0f)) * 43.85965f;
        double d12 = f25;
        float fCos = ((float) Math.cos(d12)) * fLog;
        float fSin = fLog * ((float) Math.sin(d12));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt2;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = f32;
            fArr[2] = f33;
            fArr[3] = fSqrt3;
            fArr[4] = f34;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    public static a c(float f10, float f11, float f12) {
        j jVar = j.f65067k;
        float f13 = jVar.f65071d;
        double d10 = ((double) f10) / 100.0d;
        Math.sqrt(d10);
        float f14 = jVar.f65068a + 4.0f;
        float f15 = jVar.f65076i * f11;
        Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * jVar.f65071d) / f14);
        float f16 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) f15) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, f16, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    public static int d(float f10, float f11, float f12) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        j jVar = j.f65067k;
        float f18 = f11;
        if (f18 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return b.a(f12);
        }
        float f19 = 0.0f;
        float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        float f20 = 0.0f;
        boolean z10 = true;
        a aVar = null;
        float f21 = f18;
        while (Math.abs(f20 - f18) >= 0.4f) {
            float f22 = 100.0f;
            float f23 = 1000.0f;
            float f24 = f19;
            float f25 = 1000.0f;
            a aVar2 = null;
            while (true) {
                if (Math.abs(f24 - f22) <= 0.01f) {
                    f13 = fMin;
                    f14 = f18;
                    f19 = f19;
                    f15 = f21;
                    f16 = 2.0f;
                    break;
                }
                float f26 = ((f22 - f24) / 2.0f) + f24;
                f19 = f19;
                int iE = c(f26, f21, fMin).e(j.f65067k);
                float fB = b.b(iE);
                float fAbs = Math.abs(f12 - fB);
                if (fAbs < 0.2f) {
                    a aVarA = a(iE);
                    f16 = 2.0f;
                    f14 = f18;
                    a aVarC = c(aVarA.f65032c, aVarA.f65031b, fMin);
                    f13 = fMin;
                    float f27 = aVarA.f65033d - aVarC.f65033d;
                    float f28 = aVarA.f65034e - aVarC.f65034e;
                    float f29 = aVarA.f65035f - aVarC.f65035f;
                    double dSqrt = Math.sqrt((f29 * f29) + (f28 * f28) + (f27 * f27));
                    f17 = fB;
                    f15 = f21;
                    float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                    if (fPow <= 1.0f) {
                        f25 = fPow;
                        aVar2 = aVarA;
                        f23 = fAbs;
                    }
                } else {
                    f13 = fMin;
                    f14 = f18;
                    f17 = fB;
                    f15 = f21;
                    f16 = 2.0f;
                }
                if (f23 == f19 && f25 == f19) {
                    break;
                }
                if (f17 < f12) {
                    f24 = f26;
                } else {
                    f22 = f26;
                }
                f21 = f15;
                f19 = f19;
                f18 = f14;
                fMin = f13;
            }
            if (!z10) {
                if (aVar2 == null) {
                    f18 = f15;
                } else {
                    f20 = f15;
                    aVar = aVar2;
                    f18 = f14;
                }
                f21 = ((f18 - f20) / f16) + f20;
            } else {
                if (aVar2 != null) {
                    return aVar2.e(jVar);
                }
                f21 = ((f14 - f20) / f16) + f20;
                z10 = false;
                f18 = f14;
            }
            fMin = f13;
        }
        return aVar == null ? b.a(f12) : aVar.e(jVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int e(j jVar) {
        float fSqrt;
        float f10 = this.f65031b;
        double d10 = f10;
        float f11 = this.f65032c;
        if (d10 != 0.0d) {
            double d11 = f11;
            if (d11 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f10 / ((float) Math.sqrt(d11 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, jVar.f65073f), 0.73d), 1.1111111111111112d);
        double d12 = (this.f65030a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d12) + 3.8d)) * 0.25f;
        float fPow2 = jVar.f65068a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) jVar.f65071d)) / ((double) jVar.f65077j)));
        float f12 = fCos * 3846.1538f * jVar.f65072e * jVar.f65070c;
        float f13 = fPow2 / jVar.f65069b;
        float fSin = (float) Math.sin(d12);
        float fCos2 = (float) Math.cos(d12);
        float f14 = (((0.305f + f13) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f12 * 23.0f)));
        float f15 = fCos2 * f14;
        float f16 = f14 * fSin;
        float f17 = f13 * 460.0f;
        float f18 = ((288.0f * f16) + ((451.0f * f15) + f17)) / 1403.0f;
        float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
        float f20 = ((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18))));
        float fSignum = Math.signum(f18);
        float f21 = 100.0f / jVar.f65075h;
        float fPow3 = fSignum * f21 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f19) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f20) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f20)) * 27.13d) / (400.0d - ((double) Math.abs(f20)))), 2.380952380952381d));
        float[] fArr = jVar.f65074g;
        float f22 = fPow3 / fArr[0];
        float f23 = fSignum2 / fArr[1];
        float f24 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f65037b;
        float[] fArr3 = fArr2[0];
        float f25 = (fArr3[2] * f24) + (fArr3[1] * f23) + (fArr3[0] * f22);
        float[] fArr4 = fArr2[1];
        float f26 = (fArr4[2] * f24) + (fArr4[1] * f23) + (fArr4[0] * f22);
        float[] fArr5 = fArr2[2];
        return p272n2.a.b(f25, f26, (f24 * fArr5[2]) + (f23 * fArr5[1]) + (f22 * fArr5[0]));
    }
}
