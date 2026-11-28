package p458W0;

import p112F3.C1255m;

/* JADX INFO: renamed from: W0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7383r extends AbstractC7368c {
    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: a */
    public final float[] mo9810a(float[] fArr) {
        float f10 = fArr[0];
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        fArr[0] = f10;
        float f11 = fArr[1];
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        if (f11 > 2.0f) {
            f11 = 2.0f;
        }
        fArr[1] = f11;
        float f12 = fArr[2];
        float f13 = f12 >= -2.0f ? f12 : -2.0f;
        fArr[2] = f13 <= 2.0f ? f13 : 2.0f;
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: b */
    public final float mo9811b(int i10) {
        return 2.0f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: c */
    public final float mo9812c(int i10) {
        return -2.0f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: e */
    public final long mo9814e(float f10, float f11, float f12) {
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11 <= 2.0f ? f11 : 2.0f)) & 4294967295L);
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: f */
    public final float[] mo9815f(float[] fArr) {
        float f10 = fArr[0];
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        fArr[0] = f10;
        float f11 = fArr[1];
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        if (f11 > 2.0f) {
            f11 = 2.0f;
        }
        fArr[1] = f11;
        float f12 = fArr[2];
        float f13 = f12 >= -2.0f ? f12 : -2.0f;
        fArr[2] = f13 <= 2.0f ? f13 : 2.0f;
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: g */
    public final float mo9816g(float f10, float f11, float f12) {
        if (f12 < -2.0f) {
            f12 = -2.0f;
        }
        if (f12 > 2.0f) {
            return 2.0f;
        }
        return f12;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: h */
    public final long mo9817h(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        if (f11 > 2.0f) {
            f11 = 2.0f;
        }
        if (f12 < -2.0f) {
            f12 = -2.0f;
        }
        return C1255m.m2188b(f10, f11, f12 <= 2.0f ? f12 : 2.0f, f13, abstractC7368c);
    }
}
