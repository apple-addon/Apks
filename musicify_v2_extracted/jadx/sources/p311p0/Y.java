package p311p0;

import Gj.C1149a;
import L0.a;
import U0.d;
import p252m1.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static final boolean a(long j10, d dVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        if (dVar.f21745a > fIntBitsToFloat || fIntBitsToFloat > dVar.f21747c) {
            return false;
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return dVar.f21746b <= fIntBitsToFloat2 && fIntBitsToFloat2 <= dVar.f21748d;
    }

    public static final d b(A a10) {
        d dVarG = C1149a.g(a10, true);
        return a.d(a10.i(dVarG.f()), a10.i((((long) Float.floatToRawIntBits(dVarG.f21747c)) << 32) | (((long) Float.floatToRawIntBits(dVarG.f21748d)) & 4294967295L)));
    }
}
