package com.apple.android.music.player2;

import S.C2047a1;
import S.C2057e;
import S.Y0;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 {
    public static final void a(final String eyebrowText, final O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(eyebrowText, "eyebrowText");
        C6994q c6994qI = interfaceC6988n.i(121794172);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(eyebrowText) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            S5.b(eyebrowText, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35719x.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 130042);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, iVar, eyebrowText) { // from class: com.apple.android.music.player2.j0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ O0.i f47433a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f47434b;

                {
                    this.f47433a = iVar;
                    this.f47434b = eyebrowText;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    O0.i iVar2 = this.f47433a;
                    k0.a(this.f47434b, iVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
