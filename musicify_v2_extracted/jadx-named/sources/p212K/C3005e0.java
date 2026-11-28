package p212K;

import android.os.Build;
import android.widget.EdgeEffect;
import p295O1.InterfaceC4289c;
import p837qi.C22829a;

/* JADX INFO: renamed from: K.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3005e0 {
    /* JADX INFO: renamed from: a */
    public static float m4838a(EdgeEffect edgeEffect, float f10, float f11, InterfaceC4289c interfaceC4289c) {
        float f12 = C3008f0.f9782a;
        double density = interfaceC4289c.getDensity() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f10) * 0.35f;
        double d10 = ((double) C3008f0.f9782a) * density;
        float fExp = (float) (Math.exp((C3008f0.f9783b / C3008f0.f9784c) * Math.log(dAbs / d10)) * d10);
        int i10 = Build.VERSION.SDK_INT;
        if (fExp > (i10 >= 31 ? C3052u.m4878b(edgeEffect) : 0.0f) * f11) {
            return 0.0f;
        }
        int iM29134b = C22829a.m29134b(f10);
        if (i10 >= 31) {
            edgeEffect.onAbsorb(iM29134b);
            return f10;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(iM29134b);
        }
        return f10;
    }
}
