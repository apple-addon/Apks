package p758m2;

import android.graphics.Color;
import p771n2.C20727a;

/* JADX INFO: renamed from: m2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20559a {

    /* JADX INFO: renamed from: a */
    public final float f66681a;

    /* JADX INFO: renamed from: b */
    public final float f66682b;

    /* JADX INFO: renamed from: c */
    public final float f66683c;

    /* JADX INFO: renamed from: d */
    public final float f66684d;

    /* JADX INFO: renamed from: e */
    public final float f66685e;

    /* JADX INFO: renamed from: f */
    public final float f66686f;

    public C20559a(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f66681a = f10;
        this.f66682b = f11;
        this.f66683c = f12;
        this.f66684d = f13;
        this.f66685e = f14;
        this.f66686f = f15;
    }

    /* JADX INFO: renamed from: a */
    public static C20559a m27096a(int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m27097b(i10, C20568j.f66718k, fArr, fArr2);
        return new C20559a(fArr2[0], fArr2[1], fArr[0], fArr[4], fArr[5], fArr[6]);
    }

    /* JADX INFO: renamed from: b */
    public static void m27097b(int i10, C20568j c20568j, float[] fArr, float[] fArr2) {
        float fM27103c = C20560b.m27103c(Color.red(i10));
        float fM27103c2 = C20560b.m27103c(Color.green(i10));
        float fM27103c3 = C20560b.m27103c(Color.blue(i10));
        float[][] fArr3 = C20560b.f66690d;
        float[] fArr4 = fArr3[0];
        float f10 = (fArr4[2] * fM27103c3) + (fArr4[1] * fM27103c2) + (fArr4[0] * fM27103c);
        fArr2[0] = f10;
        float[] fArr5 = fArr3[1];
        float f11 = (fArr5[2] * fM27103c3) + (fArr5[1] * fM27103c2) + (fArr5[0] * fM27103c);
        fArr2[1] = f11;
        float[] fArr6 = fArr3[2];
        float f12 = (fM27103c3 * fArr6[2]) + (fM27103c2 * fArr6[1]) + (fM27103c * fArr6[0]);
        fArr2[2] = f12;
        float[][] fArr7 = C20560b.f66687a;
        float[] fArr8 = fArr7[0];
        float f13 = (fArr8[2] * f12) + (fArr8[1] * f11) + (fArr8[0] * f10);
        float[] fArr9 = fArr7[1];
        float f14 = (fArr9[2] * f12) + (fArr9[1] * f11) + (fArr9[0] * f10);
        float[] fArr10 = fArr7[2];
        float f15 = (f12 * fArr10[2]) + (f11 * fArr10[1]) + (f10 * fArr10[0]);
        float[] fArr11 = c20568j.f66725g;
        float f16 = fArr11[0] * f13;
        float f17 = fArr11[1] * f14;
        float f18 = fArr11[2] * f15;
        float fAbs = Math.abs(f16);
        float f19 = c20568j.f66726h;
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
        float f26 = f24 * c20568j.f66720b;
        float f27 = c20568j.f66719a;
        double d11 = f26 / f27;
        float f28 = c20568j.f66728j;
        float f29 = c20568j.f66722d;
        float fPow4 = ((float) Math.pow(d11, f28 * f29)) * 100.0f;
        float f30 = f27 + 4.0f;
        float fSqrt = (4.0f / f29) * ((float) Math.sqrt(fPow4 / 100.0f)) * f30;
        float f31 = c20568j.f66727i;
        float f32 = fSqrt * f31;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c20568j.f66724f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c20568j.f66723e) * c20568j.f66721c) * ((float) Math.sqrt((f21 * f21) + (f20 * f20)))) / (0.305f + f23), 0.9d));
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

    /* JADX INFO: renamed from: c */
    public static C20559a m27098c(float f10, float f11, float f12) {
        C20568j c20568j = C20568j.f66718k;
        float f13 = c20568j.f66722d;
        double d10 = ((double) f10) / 100.0d;
        Math.sqrt(d10);
        float f14 = c20568j.f66719a + 4.0f;
        float f15 = c20568j.f66727i * f11;
        Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * c20568j.f66722d) / f14);
        float f16 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) f15) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new C20559a(f12, f11, f10, f16, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    /* JADX INFO: renamed from: d */
    public static int m27099d(float f10, float f11, float f12) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        C20568j c20568j = C20568j.f66718k;
        float f18 = f11;
        if (f18 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return C20560b.m27101a(f12);
        }
        float f19 = 0.0f;
        float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        float f20 = 0.0f;
        boolean z10 = true;
        C20559a c20559a = null;
        float f21 = f18;
        while (Math.abs(f20 - f18) >= 0.4f) {
            float f22 = 100.0f;
            float f23 = 1000.0f;
            float f24 = f19;
            float f25 = 1000.0f;
            C20559a c20559a2 = null;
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
                int iM27100e = m27098c(f26, f21, fMin).m27100e(C20568j.f66718k);
                float fM27102b = C20560b.m27102b(iM27100e);
                float fAbs = Math.abs(f12 - fM27102b);
                if (fAbs < 0.2f) {
                    C20559a c20559aM27096a = m27096a(iM27100e);
                    f16 = 2.0f;
                    f14 = f18;
                    C20559a c20559aM27098c = m27098c(c20559aM27096a.f66683c, c20559aM27096a.f66682b, fMin);
                    f13 = fMin;
                    float f27 = c20559aM27096a.f66684d - c20559aM27098c.f66684d;
                    float f28 = c20559aM27096a.f66685e - c20559aM27098c.f66685e;
                    float f29 = c20559aM27096a.f66686f - c20559aM27098c.f66686f;
                    double dSqrt = Math.sqrt((f29 * f29) + (f28 * f28) + (f27 * f27));
                    f17 = fM27102b;
                    f15 = f21;
                    float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                    if (fPow <= 1.0f) {
                        f25 = fPow;
                        c20559a2 = c20559aM27096a;
                        f23 = fAbs;
                    }
                } else {
                    f13 = fMin;
                    f14 = f18;
                    f17 = fM27102b;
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
                if (c20559a2 == null) {
                    f18 = f15;
                } else {
                    f20 = f15;
                    c20559a = c20559a2;
                    f18 = f14;
                }
                f21 = ((f18 - f20) / f16) + f20;
            } else {
                if (c20559a2 != null) {
                    return c20559a2.m27100e(c20568j);
                }
                f21 = ((f14 - f20) / f16) + f20;
                z10 = false;
                f18 = f14;
            }
            fMin = f13;
        }
        return c20559a == null ? C20560b.m27101a(f12) : c20559a.m27100e(c20568j);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX INFO: renamed from: e */
    public final int m27100e(C20568j c20568j) {
        float fSqrt;
        float f10 = this.f66682b;
        double d10 = f10;
        float f11 = this.f66683c;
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
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, c20568j.f66724f), 0.73d), 1.1111111111111112d);
        double d12 = (this.f66681a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d12) + 3.8d)) * 0.25f;
        float fPow2 = c20568j.f66719a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) c20568j.f66722d)) / ((double) c20568j.f66728j)));
        float f12 = fCos * 3846.1538f * c20568j.f66723e * c20568j.f66721c;
        float f13 = fPow2 / c20568j.f66720b;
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
        float f21 = 100.0f / c20568j.f66726h;
        float fPow3 = fSignum * f21 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f19) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f20) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f20)) * 27.13d) / (400.0d - ((double) Math.abs(f20)))), 2.380952380952381d));
        float[] fArr = c20568j.f66725g;
        float f22 = fPow3 / fArr[0];
        float f23 = fSignum2 / fArr[1];
        float f24 = fSignum3 / fArr[2];
        float[][] fArr2 = C20560b.f66688b;
        float[] fArr3 = fArr2[0];
        float f25 = (fArr3[2] * f24) + (fArr3[1] * f23) + (fArr3[0] * f22);
        float[] fArr4 = fArr2[1];
        float f26 = (fArr4[2] * f24) + (fArr4[1] * f23) + (fArr4[0] * f22);
        float[] fArr5 = fArr2[2];
        return C20727a.m27286b(f25, f26, (f24 * fArr5[2]) + (f23 * fArr5[1]) + (f22 * fArr5[0]));
    }
}
