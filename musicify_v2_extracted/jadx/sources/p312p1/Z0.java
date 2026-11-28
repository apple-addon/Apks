package p312p1;

import U0.d;
import V0.C2545k;
import V0.C2547m;
import V0.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {
    public static final boolean a(X x10, float f10, float f11) {
        d dVar = new d(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        C2545k c2545kA = C2547m.a();
        c2545kA.E(dVar, X.a.CounterClockwise);
        C2545k c2545kA2 = C2547m.a();
        c2545kA2.b(x10, c2545kA, 1);
        boolean zIsEmpty = c2545kA2.f23283a.isEmpty();
        c2545kA2.reset();
        c2545kA.reset();
        return !zIsEmpty;
    }

    public static final boolean b(float f10, float f11, float f12, float f13, long j10) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return ((f15 * f15) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f14 * f14) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}
