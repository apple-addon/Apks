package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {
    public static final void a(C2545k c2545k, U u9) {
        if (u9 instanceof U.b) {
            c2545k.E(((U.b) u9).f23206a, X.a.CounterClockwise);
        } else if (u9 instanceof U.c) {
            c2545k.A(((U.c) u9).f23207a, X.a.CounterClockwise);
        } else {
            if (!(u9 instanceof U.a)) {
                throw new p020ai.n();
            }
            X.B(c2545k, ((U.a) u9).f23205a);
        }
    }

    public static void b(X0.e eVar, U u9, long j10) {
        X0.i iVar = X0.i.f25382a;
        if (u9 instanceof U.b) {
            U0.d dVar = ((U.b) u9).f23206a;
            eVar.i0(j10, (((long) Float.floatToRawIntBits(dVar.f21745a)) << 32) | (((long) Float.floatToRawIntBits(dVar.f21746b)) & 4294967295L), c(dVar), 1.0f, iVar, 3);
            return;
        }
        if (!(u9 instanceof U.c)) {
            if (!(u9 instanceof U.a)) {
                throw new p020ai.n();
            }
            eVar.R(((U.a) u9).f23205a, j10, 1.0f, iVar);
            return;
        }
        U.c cVar = (U.c) u9;
        C2545k c2545k = cVar.f23208b;
        if (c2545k != null) {
            eVar.R(c2545k, j10, 1.0f, iVar);
            return;
        }
        U0.e eVar2 = cVar.f23207a;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar2.f21756h >> 32));
        eVar.a0(j10, (((long) Float.floatToRawIntBits(eVar2.f21750b)) & 4294967295L) | (Float.floatToRawIntBits(eVar2.f21749a) << 32), (((long) Float.floatToRawIntBits(eVar2.b())) << 32) | (((long) Float.floatToRawIntBits(eVar2.a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), iVar, null);
    }

    public static final long c(U0.d dVar) {
        float f10 = dVar.f21747c - dVar.f21745a;
        return (((long) Float.floatToRawIntBits(dVar.f21748d - dVar.f21746b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }
}
