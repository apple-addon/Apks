package p242la;

import Qd.b;
import V0.d0;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: renamed from: la.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5368q0 extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f64135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f64136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f64137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f64138f;

    public C5368q0(float f10, float f11, ArrayList arrayList, ArrayList arrayList2) {
        this.f64135c = f10;
        this.f64136d = f11;
        this.f64137e = arrayList;
        this.f64138f = arrayList2;
    }

    @Override // V0.d0
    public final Shader b(long j10) {
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j10 >> 32)) * 0.5f) / 2.0f;
        int i10 = (int) (j10 & 4294967295L);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i10) * this.f64135c)));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) * this.f64136d;
        if (fIntBitsToFloat2 < 1.0f) {
            fIntBitsToFloat2 = 1.0f;
        }
        RadialGradient radialGradientE = b.e(fIntBitsToFloat2, jFloatToRawIntBits, this.f64138f, this.f64137e);
        Matrix matrix = new Matrix();
        matrix.setScale(2.0f, 1.0f);
        radialGradientE.setLocalMatrix(matrix);
        return radialGradientE;
    }
}
