package p252m1;

import H0.h;
import I.B0;
import O0.i;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p300oa.u;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {
    @InterfaceC2824d
    public static final void a(i iVar, h hVar, InterfaceC5434a0 interfaceC5434a0, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1663319424);
        int i11 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.O(interfaceC5434a0) ? 256 : 128);
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            int iHashCode = Integer.hashCode(c6994qI.K());
            i iVarC = O0.h.c(iVar, c6994qI);
            J0 j0T = c6994qI.T();
            E.a aVar = E.f66464v0;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.f66765I.getClass();
            H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            if (c6994qI.f86139S) {
                c6994qI.a(Unit.f62964a, new u(H.f64832a, 1));
            }
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            B0.g(6, hVar, c6994qI, true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new I(iVar, hVar, interfaceC5434a0, i10);
        }
    }
}
