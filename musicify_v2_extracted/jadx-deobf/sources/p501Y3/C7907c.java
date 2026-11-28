package p501Y3;

import android.opengl.Matrix;
import p047C3.C0505T;

/* JADX INFO: renamed from: Y3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7907c {

    /* JADX INFO: renamed from: a */
    public final float[] f26969a = new float[16];

    /* JADX INFO: renamed from: b */
    public final float[] f26970b = new float[16];

    /* JADX INFO: renamed from: c */
    public final C0505T<float[]> f26971c = new C0505T<>();

    /* JADX INFO: renamed from: d */
    public boolean f26972d;

    /* JADX INFO: renamed from: a */
    public static void m10370a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
        float f12 = fArr2[10] / fSqrt;
        fArr[0] = f12;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12;
    }
}
