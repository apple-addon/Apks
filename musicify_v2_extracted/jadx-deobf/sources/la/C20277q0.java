package la;

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import p349Qd.C4787b;
import p438V0.AbstractC6987d0;

/* JADX INFO: renamed from: la.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20277q0 extends AbstractC6987d0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f65773c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f65774d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ArrayList f65775e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ArrayList f65776f;

    public C20277q0(float f10, float f11, ArrayList arrayList, ArrayList arrayList2) {
        this.f65773c = f10;
        this.f65774d = f11;
        this.f65775e = arrayList;
        this.f65776f = arrayList2;
    }

    @Override // p438V0.AbstractC6987d0
    /* JADX INFO: renamed from: b */
    public final Shader mo8653b(long j10) {
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j10 >> 32)) * 0.5f) / 2.0f;
        int i10 = (int) (j10 & 4294967295L);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i10) * this.f65773c)));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) * this.f65774d;
        if (fIntBitsToFloat2 < 1.0f) {
            fIntBitsToFloat2 = 1.0f;
        }
        RadialGradient radialGradientM7061e = C4787b.m7061e(fIntBitsToFloat2, jFloatToRawIntBits, this.f65776f, this.f65775e);
        Matrix matrix = new Matrix();
        matrix.setScale(2.0f, 1.0f);
        radialGradientM7061e.setLocalMatrix(matrix);
        return radialGradientM7061e;
    }
}
