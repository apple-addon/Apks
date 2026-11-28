package I;

/* JADX INFO: renamed from: I.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1228a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f6699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[][] f6700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[][] f6701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f6702d;

    public C1228a0(float[] fArr, float[][] fArr2) {
        int i10;
        int length = fArr.length;
        int i11 = 0;
        int length2 = fArr2[0].length;
        this.f6702d = new float[length2];
        int i12 = length - 1;
        float[][] fArr3 = new float[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr3[i13] = new float[length2];
        }
        float[][] fArr4 = new float[length][];
        for (int i14 = 0; i14 < length; i14++) {
            fArr4[i14] = new float[length2];
        }
        for (int i15 = 0; i15 < length2; i15++) {
            int i16 = 0;
            while (i16 < i12) {
                int i17 = i16 + 1;
                float f10 = fArr[i17] - fArr[i16];
                float[] fArr5 = fArr3[i16];
                float f11 = (fArr2[i17][i15] - fArr2[i16][i15]) / f10;
                fArr5[i15] = f11;
                if (i16 == 0) {
                    fArr4[i16][i15] = f11;
                } else {
                    fArr4[i16][i15] = (fArr3[i16 - 1][i15] + f11) * 0.5f;
                }
                i16 = i17;
            }
            fArr4[i12][i15] = fArr3[length - 2][i15];
        }
        if (!Float.isNaN(Float.NaN)) {
            for (int i18 = 0; i18 < length2; i18++) {
                float[] fArr6 = fArr3[length - 2];
                float f12 = (1 - Float.NaN) * fArr6[i18];
                float[] fArr7 = fArr3[0];
                float f13 = (fArr7[i18] * Float.NaN) + f12;
                fArr7[i18] = f13;
                fArr6[i18] = f13;
                fArr4[i12][i18] = f13;
                fArr4[0][i18] = f13;
            }
        }
        int i19 = 0;
        while (i19 < i12) {
            int i20 = i11;
            while (i20 < length2) {
                float f14 = fArr3[i19][i20];
                if (f14 == 0.0f) {
                    fArr4[i19][i20] = 0.0f;
                    fArr4[i19 + 1][i20] = 0.0f;
                    i10 = length2;
                } else {
                    float f15 = fArr4[i19][i20] / f14;
                    int i21 = i19 + 1;
                    float f16 = fArr4[i21][i20] / f14;
                    i10 = length2;
                    float fHypot = (float) Math.hypot(f15, f16);
                    if (fHypot > 9.0d) {
                        float f17 = 3.0f / fHypot;
                        float[] fArr8 = fArr4[i19];
                        float[] fArr9 = fArr3[i19];
                        fArr8[i20] = f15 * f17 * fArr9[i20];
                        fArr4[i21][i20] = f17 * f16 * fArr9[i20];
                    }
                }
                i20++;
                length2 = i10;
            }
            i19++;
            i11 = 0;
        }
        this.f6699a = fArr;
        this.f6700b = fArr2;
        this.f6701c = fArr4;
    }
}
