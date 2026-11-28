package p458W0;

import p112F3.C1255m;
import p295O1.C4303q;

/* JADX INFO: renamed from: W0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7377l extends AbstractC7368c {

    /* JADX INFO: renamed from: d */
    public static final float[] f25022d;

    /* JADX INFO: renamed from: e */
    public static final float[] f25023e;

    /* JADX INFO: renamed from: f */
    public static final float[] f25024f;

    /* JADX INFO: renamed from: g */
    public static final float[] f25025g;

    static {
        float[] fArrM9823f = C7369d.m9823f(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, C7369d.m9819b(AbstractC7366a.f24974b.f24975a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f25022d = fArrM9823f;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f25023e = fArr;
        f25024f = C7369d.m9822e(fArrM9823f);
        f25025g = C7369d.m9822e(fArr);
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: a */
    public final float[] mo9810a(float[] fArr) {
        C7369d.m9824g(f25022d, fArr);
        fArr[0] = C4303q.m6509h(fArr[0]);
        fArr[1] = C4303q.m6509h(fArr[1]);
        fArr[2] = C4303q.m6509h(fArr[2]);
        C7369d.m9824g(f25023e, fArr);
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: b */
    public final float mo9811b(int i10) {
        return i10 == 0 ? 1.0f : 0.5f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: c */
    public final float mo9812c(int i10) {
        return i10 == 0 ? 0.0f : -0.5f;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: e */
    public final long mo9814e(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        float f13 = f12 <= 0.5f ? f12 : 0.5f;
        float[] fArr = f25025g;
        float f14 = (fArr[6] * f13) + (fArr[3] * f11) + (fArr[0] * f10);
        float f15 = (fArr[7] * f13) + (fArr[4] * f11) + (fArr[1] * f10);
        float f16 = (fArr[8] * f13) + (fArr[5] * f11) + (fArr[2] * f10);
        float f17 = f14 * f14 * f14;
        float f18 = f15 * f15 * f15;
        float f19 = f16 * f16 * f16;
        float[] fArr2 = f25024f;
        return (((long) Float.floatToRawIntBits((fArr2[6] * f19) + ((fArr2[3] * f18) + (fArr2[0] * f17)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr2[7] * f19) + (fArr2[4] * f18) + (fArr2[1] * f17))));
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: f */
    public final float[] mo9815f(float[] fArr) {
        float f10 = fArr[0];
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        fArr[0] = f10;
        float f11 = fArr[1];
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        fArr[1] = f11;
        float f12 = fArr[2];
        float f13 = f12 >= -0.5f ? f12 : -0.5f;
        fArr[2] = f13 <= 0.5f ? f13 : 0.5f;
        C7369d.m9824g(f25025g, fArr);
        float f14 = fArr[0];
        fArr[0] = f14 * f14 * f14;
        float f15 = fArr[1];
        fArr[1] = f15 * f15 * f15;
        float f16 = fArr[2];
        fArr[2] = f16 * f16 * f16;
        C7369d.m9824g(f25024f, fArr);
        return fArr;
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: g */
    public final float mo9816g(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        float f13 = f12 <= 0.5f ? f12 : 0.5f;
        float[] fArr = f25025g;
        float f14 = (fArr[6] * f13) + (fArr[3] * f11) + (fArr[0] * f10);
        float f15 = (fArr[7] * f13) + (fArr[4] * f11) + (fArr[1] * f10);
        float f16 = (fArr[8] * f13) + (fArr[5] * f11) + (fArr[2] * f10);
        float f17 = f14 * f14 * f14;
        float f18 = f15 * f15 * f15;
        float f19 = f16 * f16 * f16;
        float[] fArr2 = f25024f;
        return (fArr2[8] * f19) + (fArr2[5] * f18) + (fArr2[2] * f17);
    }

    @Override // p458W0.AbstractC7368c
    /* JADX INFO: renamed from: h */
    public final long mo9817h(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        float[] fArr = f25022d;
        float f14 = (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
        float f15 = (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
        float f16 = (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
        float fM6509h = C4303q.m6509h(f14);
        float fM6509h2 = C4303q.m6509h(f15);
        float fM6509h3 = C4303q.m6509h(f16);
        float[] fArr2 = f25023e;
        return C1255m.m2188b((fArr2[6] * fM6509h3) + (fArr2[3] * fM6509h2) + (fArr2[0] * fM6509h), (fArr2[7] * fM6509h3) + (fArr2[4] * fM6509h2) + (fArr2[1] * fM6509h), (fArr2[8] * fM6509h3) + (fArr2[5] * fM6509h2) + (fArr2[2] * fM6509h), f13, abstractC7368c);
    }
}
