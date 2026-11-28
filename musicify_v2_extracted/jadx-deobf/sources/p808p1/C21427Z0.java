package p808p1;

import p419U0.C6544d;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6977X;

/* JADX INFO: renamed from: p1.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21427Z0 {
    /* JADX INFO: renamed from: a */
    public static final boolean m28169a(InterfaceC6977X interfaceC6977X, float f10, float f11) {
        C6544d c6544d = new C6544d(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        C7000k c7000kM9449a = C7004m.m9449a();
        c7000kM9449a.mo9389E(c6544d, InterfaceC6977X.a.CounterClockwise);
        C7000k c7000kM9449a2 = C7004m.m9449a();
        c7000kM9449a2.m9443b(interfaceC6977X, c7000kM9449a, 1);
        boolean zIsEmpty = c7000kM9449a2.f23584a.isEmpty();
        c7000kM9449a2.reset();
        c7000kM9449a.reset();
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m28170b(float f10, float f11, float f12, float f13, long j10) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return ((f15 * f15) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f14 * f14) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}
