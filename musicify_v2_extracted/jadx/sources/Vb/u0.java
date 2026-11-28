package Vb;

import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2093u;
import S.C2099x;
import S.C2103z;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u0 {
    public static final void a(final O0.i iVar, final String str, final String str2, I i10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        I iA;
        final I i13;
        C6994q c6994qI = interfaceC6988n.i(-1971960123);
        int i14 = i11 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | 1024;
        if ((i14 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            i13 = i10;
        } else {
            c6994qI.z0();
            if ((i11 & 1) == 0 || c6994qI.g0()) {
                i12 = i14 & (-7169);
                iA = J.a(c6994qI);
            } else {
                c6994qI.I();
                i12 = i14 & (-7169);
                iA = i10;
            }
            c6994qI.Z();
            String strB = p055c9.c.b(str);
            O0.e.a aVar = O0.c.a.f14351n;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            O0.i.a aVar3 = O0.i.a.f14365a;
            C2093u.a(C2062f1.e(aVar3, 1.0f), null, H0.i.c(-1017990791, true, new t0(strB, 0, str2), c6994qI), c6994qI, 3078, 6);
            E1.M.c(C2062f1.f(aVar3, v0.f24063a), c6994qI);
            S5.b(str, new C2058e0(aVar), iA.f23784a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994qI, (i12 >> 3) & 14, 24576, 114680);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            i13 = iA;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, str2, i13, i11) { // from class: Vb.s0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f24054b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f24055c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ I f24056d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str3 = this.f24054b;
                    String str4 = this.f24055c;
                    I i15 = this.f24056d;
                    u0.a(this.f24053a, str3, str4, i15, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
