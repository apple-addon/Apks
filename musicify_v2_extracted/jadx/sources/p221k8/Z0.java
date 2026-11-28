package p221k8;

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
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.l;
import p025b1.d;
import p036bc.a;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p411u1.f;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z0 {
    public static final void a(int i10, i.a aVar, String query, InterfaceC6988n interfaceC6988n) {
        l.g(query, "query");
        C6994q c6994qI = interfaceC6988n.i(2064878254);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(query) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            i iVarB = ExtensionsKt.b(O0.h(C2062f1.d(aVar2, 1.0f), C5172a1.f62300b, 0.0f, 2), "concert_hub_location_empty_results", c6994qI);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            d dVarB = f.b(R.drawable.search_emptystate_magnifyingglass, c6994qI, 54);
            E1 e10 = n.f17009d;
            R1.c(dVarB, null, null, ((a) c6994qI.y(e10)).f35614A, c6994qI, 48, 4);
            i iVarJ = O0.j(aVar2, 0.0f, C5172a1.f62299a, 0.0f, 0.0f, 13);
            String strS = q.s(c6994qI, R.string.search_no_result_title);
            long j10 = ((a) c6994qI.y(e10)).f35667z;
            E1 e11 = n.f17010e;
            aVar = aVar2;
            S5.b(strS, iVarJ, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e11)).f35706i.d(c6994qI), c6994qI, 48, 0, 131064);
            S5.b(q.r(R.string.no_searchresult, new Object[]{query}, c6994qI), null, ((a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e11)).f35716t.d(c6994qI), c6994qI, 0, 0, 130042);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        i.a aVar4 = aVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.collection2.fragment.g(i10, 1, aVar4, query);
        }
    }
}
