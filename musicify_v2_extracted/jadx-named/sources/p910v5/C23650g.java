package p910v5;

import android.animation.TypeEvaluator;
import p177I6.C2282P;

/* JADX INFO: renamed from: v5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23650g implements TypeEvaluator<float[]> {

    /* JADX INFO: renamed from: a */
    public float[] f79063a;

    @Override // android.animation.TypeEvaluator
    public final float[] evaluate(float f10, float[] fArr, float[] fArr2) {
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        float[] fArr5 = this.f79063a;
        if (fArr5 == null) {
            fArr5 = new float[fArr3.length];
        }
        for (int i10 = 0; i10 < fArr5.length; i10++) {
            float f11 = fArr3[i10];
            fArr5[i10] = C2282P.m3637a(fArr4[i10], f11, f10, f11);
        }
        return fArr5;
    }
}
