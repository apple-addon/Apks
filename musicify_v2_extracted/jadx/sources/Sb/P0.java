package Sb;

import S.C2047a1;
import S.C2057e;
import com.apple.android.music.R;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P0 {
    public static final void a(O0.i iVar, long j10, InterfaceC6988n interfaceC6988n, int i10) {
        O0.i iVar2;
        C6994q c6994qI = interfaceC6988n.i(1293761336);
        int i11 = i10 | 6 | (c6994qI.f(j10) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.e.b bVar = O0.c.a.f14349k;
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = S.Y0.a(C2057e.g(N0.f19643a), bVar, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.R1.b(p411u1.c.a(R.drawable.ic_product_header_adm, c6994qI, 6), null, null, j10, c6994qI, 56 | ((i11 << 6) & 7168), 4);
            p446w0.S5.b(O1.q.s(c6994qI, R.string.ax_digital_master_badge), null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994qI, (i11 << 3) & 896, 0, 131066);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            iVar2 = aVar;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O0(iVar2, i10, 0, j10);
        }
    }
}
