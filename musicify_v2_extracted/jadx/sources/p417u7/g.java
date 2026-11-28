package p417u7;

import K.C1565w;
import K.U;
import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.C2332z5;
import Sb.J5;
import V0.a0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.C1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static final void a(final i iVar, final C2332z5 c2332z5, final a onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1520363358);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(c2332z5) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onClick) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            i iVarB = C1565w.b(C2062f1.e(iVar, 1.0f), c2332z5.a(J5.Regular), a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar2 = i.a.f14365a;
            i iVarE = C2062f1.e(aVar2, 1.0f);
            E1 e10 = n.f17008c;
            C1.a(O0.h(iVarE, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 2), 1, c2332z5.f20619i, c6994qI, 48, 0);
            S5.b(q.s(c6994qI, R.string.show_complete_album), O0.g(U.c(C2062f1.e(aVar2, 1.0f), false, null, null, onClick, 15), ((p036bc.l) c6994qI.y(e10)).f35817b, 12), c2332z5.f20611a.f35858a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).l.d(c6994qI), c6994qI, 0, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: u7.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C2332z5 c2332z6 = c2332z5;
                    a aVar3 = onClick;
                    g.a(iVar, c2332z6, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
