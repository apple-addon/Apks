package p162hb;

import E1.M;
import F7.C1128g;
import K.C1565w;
import K.U;
import Kf.f;
import O0.c;
import O0.h;
import O0.i;
import O1.q;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import S.O0;
import S.Y0;
import V0.C2558y;
import V0.a0;
import com.apple.android.music.R;
import com.apple.android.music.social.fragments.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final void a(a<Unit> onLyricsClicked, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(onLyricsClicked, "onLyricsClicked");
        C6994q c6994qI = interfaceC6988n.i(1428883116);
        int i11 = (c6994qI.C(onLyricsClicked) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarF = f.f(C2062f1.h(C2062f1.e(aVar, 1.0f), m.f59159a, 0.0f, 2), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k);
            E1 e10 = Rb.n.f17009d;
            i iVarB = C1565w.b(iVarF, ((p036bc.a) c6994qI.y(e10)).f35660r, a0.f23213a);
            c6994qI.P(105605344);
            boolean z10 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C1128g(onLyricsClicked, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarH = O0.h(U.c(iVarB, false, null, null, (a) objA, 15), m.f59160b, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            R1.b(p411u1.c.a(R.drawable.songcredits_lyrics_stroke, c6994qI, 6), null, null, C2558y.f23311i, c6994qI, 3128, 4);
            M.c(C2062f1.s(aVar, m.f59161c), c6994qI);
            S5.b(q.s(c6994qI, R.string.view_lyrics), null, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), c6994qI, 0, 0, 131066);
            c6994qI = c6994qI;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f, true), c6994qI);
            R1.c(p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994qI, 54), null, null, ((p036bc.a) c6994qI.y(e10)).f35616C, c6994qI, 48, 4);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new o(i10, onLyricsClicked);
        }
    }
}
