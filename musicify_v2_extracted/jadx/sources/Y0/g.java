package Y0;

import V0.C2545k;
import V0.U;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final void a(X0.e eVar, e eVar2) {
        eVar2.c(eVar.E1().a(), eVar.E1().f25375b);
    }

    public static final void b(e eVar, U u9) {
        if (u9 instanceof U.b) {
            U.b bVar = (U.b) u9;
            U0.d dVar = bVar.f23206a;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dVar.f21745a)) << 32) | (((long) Float.floatToRawIntBits(dVar.f21746b)) & 4294967295L);
            U0.d dVar2 = bVar.f23206a;
            eVar.k(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(dVar2.f21747c - dVar2.f21745a)) << 32) | (((long) Float.floatToRawIntBits(dVar2.f21748d - dVar2.f21746b)) & 4294967295L), 0.0f);
            return;
        }
        if (u9 instanceof U.a) {
            C2545k c2545k = ((U.a) u9).f23205a;
            eVar.f26552k = null;
            eVar.f26550i = 9205357640488583168L;
            eVar.f26549h = 0L;
            eVar.f26551j = 0.0f;
            eVar.f26548g = true;
            eVar.f26554n = false;
            eVar.l = c2545k;
            eVar.a();
            return;
        }
        if (!(u9 instanceof U.c)) {
            throw new n();
        }
        U.c cVar = (U.c) u9;
        C2545k c2545k2 = cVar.f23208b;
        if (c2545k2 != null) {
            eVar.f26552k = null;
            eVar.f26550i = 9205357640488583168L;
            eVar.f26549h = 0L;
            eVar.f26551j = 0.0f;
            eVar.f26548g = true;
            eVar.f26554n = false;
            eVar.l = c2545k2;
            eVar.a();
            return;
        }
        U0.e eVar2 = cVar.f23207a;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(eVar2.f21749a)) << 32) | (((long) Float.floatToRawIntBits(eVar2.f21750b)) & 4294967295L);
        float fB = eVar2.b();
        eVar.k(jFloatToRawIntBits2, (4294967295L & ((long) Float.floatToRawIntBits(eVar2.a()))) | (Float.floatToRawIntBits(fB) << 32), Float.intBitsToFloat((int) (eVar2.f21756h >> 32)));
    }
}
