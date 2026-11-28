package R0;

import p291o1.C5571k;
import p291o1.C5586v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final boolean a(h hVar, long j10) {
        if (!hVar.f14367a.f14366H) {
            return false;
        }
        C5586v c5586v = C5571k.g(hVar).f66494i0.f66677c;
        if (!c5586v.f66811z0.f14366H) {
            return false;
        }
        long jI = c5586v.I(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
        long j11 = hVar.f16300U;
        float f10 = ((int) (j11 >> 32)) + fIntBitsToFloat;
        float f11 = ((int) (j11 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f10) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f11;
    }
}
