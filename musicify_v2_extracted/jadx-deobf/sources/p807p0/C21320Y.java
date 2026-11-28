package p807p0;

import p149Gj.C1710a;
import p234L0.C3408a;
import p419U0.C6544d;
import p757m1.InterfaceC20458A;

/* JADX INFO: renamed from: p0.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21320Y {
    /* JADX INFO: renamed from: a */
    public static final boolean m28071a(long j10, C6544d c6544d) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        if (c6544d.f22021a > fIntBitsToFloat || fIntBitsToFloat > c6544d.f22023c) {
            return false;
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return c6544d.f22022b <= fIntBitsToFloat2 && fIntBitsToFloat2 <= c6544d.f22024d;
    }

    /* JADX INFO: renamed from: b */
    public static final C6544d m28072b(InterfaceC20458A interfaceC20458A) {
        C6544d c6544dM2893g = C1710a.m2893g(interfaceC20458A, true);
        return C3408a.m5299d(interfaceC20458A.mo26999i(c6544dM2893g.m8824f()), interfaceC20458A.mo26999i((((long) Float.floatToRawIntBits(c6544dM2893g.f22023c)) << 32) | (((long) Float.floatToRawIntBits(c6544dM2893g.f22024d)) & 4294967295L)));
    }
}
