package p458W0;

import p112F3.C1255m;

/* JADX INFO: renamed from: W0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7376k extends AbstractC7368c {
    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: a */
    public final float[] mo9810a(float[] fArr) {
        float f10 = fArr[0];
        float[] fArr2 = C7375j.f25021e;
        float f11 = f10 / fArr2[0];
        float f12 = fArr[1] / fArr2[1];
        float f13 = fArr[2] / fArr2[2];
        float fCbrt = f11 > 0.008856452f ? (float) Math.cbrt(f11) : (f11 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f12 > 0.008856452f ? (float) Math.cbrt(f12) : (f12 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f13 > 0.008856452f ? (float) Math.cbrt(f13) : (f13 * 7.787037f) + 0.13793103f;
        float f14 = (116.0f * fCbrt2) - 16.0f;
        float f15 = (fCbrt - fCbrt2) * 500.0f;
        float f16 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        if (f14 > 100.0f) {
            f14 = 100.0f;
        }
        fArr[0] = f14;
        if (f15 < -128.0f) {
            f15 = -128.0f;
        }
        if (f15 > 128.0f) {
            f15 = 128.0f;
        }
        fArr[1] = f15;
        if (f16 < -128.0f) {
            f16 = -128.0f;
        }
        fArr[2] = f16 <= 128.0f ? f16 : 128.0f;
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: b */
    public final float mo9811b(int i10) {
        return i10 == 0 ? 100.0f : 128.0f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: c */
    public final float mo9812c(int i10) {
        return i10 == 0 ? 0.0f : -128.0f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: e */
    public final long mo9814e(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 100.0f) {
            f10 = 100.0f;
        }
        if (f11 < -128.0f) {
            f11 = -128.0f;
        }
        if (f11 > 128.0f) {
            f11 = 128.0f;
        }
        float f13 = (f10 + 16.0f) / 116.0f;
        float f14 = (f11 * 0.002f) + f13;
        float f15 = f14 > 0.20689656f ? f14 * f14 * f14 : (f14 - 0.13793103f) * 0.12841855f;
        float f16 = f13 > 0.20689656f ? f13 * f13 * f13 : (f13 - 0.13793103f) * 0.12841855f;
        float[] fArr = C7375j.f25021e;
        return (((long) Float.floatToRawIntBits(f15 * fArr[0])) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f16 * fArr[1])));
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: f */
    public final float[] mo9815f(float[] fArr) {
        float f10 = fArr[0];
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 100.0f) {
            f10 = 100.0f;
        }
        fArr[0] = f10;
        float f11 = fArr[1];
        if (f11 < -128.0f) {
            f11 = -128.0f;
        }
        if (f11 > 128.0f) {
            f11 = 128.0f;
        }
        fArr[1] = f11;
        float f12 = fArr[2];
        float f13 = f12 >= -128.0f ? f12 : -128.0f;
        float f14 = f13 <= 128.0f ? f13 : 128.0f;
        fArr[2] = f14;
        float f15 = (f10 + 16.0f) / 116.0f;
        float f16 = (f11 * 0.002f) + f15;
        float f17 = f15 - (f14 * 0.005f);
        float f18 = f16 > 0.20689656f ? f16 * f16 * f16 : (f16 - 0.13793103f) * 0.12841855f;
        float f19 = f15 > 0.20689656f ? f15 * f15 * f15 : (f15 - 0.13793103f) * 0.12841855f;
        float f20 = f17 > 0.20689656f ? f17 * f17 * f17 : (f17 - 0.13793103f) * 0.12841855f;
        float[] fArr2 = C7375j.f25021e;
        fArr[0] = f18 * fArr2[0];
        fArr[1] = f19 * fArr2[1];
        fArr[2] = f20 * fArr2[2];
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: g */
    public final float mo9816g(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 100.0f) {
            f10 = 100.0f;
        }
        if (f12 < -128.0f) {
            f12 = -128.0f;
        }
        if (f12 > 128.0f) {
            f12 = 128.0f;
        }
        float f13 = ((f10 + 16.0f) / 116.0f) - (f12 * 0.005f);
        return (f13 > 0.20689656f ? f13 * f13 * f13 : 0.12841855f * (f13 - 0.13793103f)) * C7375j.f25021e[2];
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: h */
    public final long mo9817h(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        float[] fArr = C7375j.f25021e;
        float f14 = f10 / fArr[0];
        float f15 = f11 / fArr[1];
        float f16 = f12 / fArr[2];
        float fCbrt = f14 > 0.008856452f ? (float) Math.cbrt(f14) : (f14 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f15 > 0.008856452f ? (float) Math.cbrt(f15) : (f15 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f16 > 0.008856452f ? (float) Math.cbrt(f16) : (f16 * 7.787037f) + 0.13793103f;
        float f17 = (116.0f * fCbrt2) - 16.0f;
        float f18 = (fCbrt - fCbrt2) * 500.0f;
        float f19 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 100.0f) {
            f17 = 100.0f;
        }
        if (f18 < -128.0f) {
            f18 = -128.0f;
        }
        if (f18 > 128.0f) {
            f18 = 128.0f;
        }
        if (f19 < -128.0f) {
            f19 = -128.0f;
        }
        return C1255m.m2188b(f17, f18, f19 <= 128.0f ? f19 : 128.0f, f13, abstractC7368c);
    }
}
