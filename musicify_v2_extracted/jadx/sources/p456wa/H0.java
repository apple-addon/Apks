package p456wa;

import K.C1565w;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.library3.librarypin.o;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import p036bc.a;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H0 {
    public static final void a(final i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1929468949);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            Float fValueOf = Float.valueOf(0.0f);
            E1 e10 = n.f17009d;
            Pair pair = new Pair(fValueOf, new C2558y(C2558y.b(((a) c6994qI.y(e10)).f35640a, 0.5f)));
            Pair pair2 = new Pair(Float.valueOf(0.2f), new C2558y(C2558y.b(((a) c6994qI.y(e10)).f35640a, 0.1f)));
            Float fValueOf2 = Float.valueOf(0.3f);
            long j10 = C2558y.f23310h;
            Pair[] pairArr = {pair, pair2, new Pair(fValueOf2, new C2558y(j10)), new Pair(Float.valueOf(1.0f), new C2558y(j10))};
            i.a aVar2 = i.a.f14365a;
            C2076l.a(C1565w.a(C2062f1.d(aVar2, 1.0f), AbstractC2555v.a.d((Pair[]) Arrays.copyOf(pairArr, 4), 0L, 0L, 14), null, 6), c6994qI, 0);
            C2076l.a(C1565w.a(C2062f1.d(aVar2, 1.0f), AbstractC2555v.a.h((Pair[]) Arrays.copyOf(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(j10)), new Pair(Float.valueOf(0.6f), new C2558y(j10)), new Pair(Float.valueOf(0.8f), new C2558y(C2558y.b(((a) c6994qI.y(e10)).f35640a, 0.2f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(((a) c6994qI.y(e10)).f35640a, 0.5f)))}, 4), 0.0f, 0.0f, 14), null, 6), c6994qI, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: wa.G0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    H0.a(iVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
