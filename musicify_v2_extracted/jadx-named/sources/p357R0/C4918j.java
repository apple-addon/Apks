package p357R0;

import p786o1.C21008k;
import p786o1.C21030v;

/* JADX INFO: renamed from: R0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4918j {
    /* JADX INFO: renamed from: a */
    public static final boolean m7152a(C4916h c4916h, long j10) {
        if (!c4916h.f14549a.f14548H) {
            return false;
        }
        C21030v c21030v = C21008k.m27770g(c4916h).f68163i0.f68351c;
        if (!c21030v.f68485z0.f14548H) {
            return false;
        }
        long jMo26995I = c21030v.mo26995I(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo26995I >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo26995I & 4294967295L));
        long j11 = c4916h.f16500U;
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
