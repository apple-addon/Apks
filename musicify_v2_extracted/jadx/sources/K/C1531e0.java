package K;

import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: K.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1531e0 {
    public static float a(EdgeEffect edgeEffect, float f10, float f11, O1.c cVar) {
        float f12 = C1533f0.f9670a;
        double density = cVar.getDensity() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f10) * 0.35f;
        double d10 = ((double) C1533f0.f9670a) * density;
        float fExp = (float) (Math.exp((C1533f0.f9671b / C1533f0.f9672c) * Math.log(dAbs / d10)) * d10);
        int i10 = Build.VERSION.SDK_INT;
        if (fExp > (i10 >= 31 ? C1561u.b(edgeEffect) : 0.0f) * f11) {
            return 0.0f;
        }
        int iB = p347qi.a.b(f10);
        if (i10 >= 31) {
            edgeEffect.onAbsorb(iB);
            return f10;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(iB);
        }
        return f10;
    }
}
