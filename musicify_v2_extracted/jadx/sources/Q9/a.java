package Q9;

import I.N;
import K.A0;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final void a(O0.i modifier, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(modifier, "modifier");
        C6994q c6994qI = interfaceC6988n.i(-1273781797);
        if ((i10 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarF = Kf.f.f(modifier, p003a0.h.f28635a);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarF, c6994qI);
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
            A0.a(p411u1.c.a(R.drawable.appicon_non_launcher, c6994qI, 6), null, C2062f1.d(O0.i.a.f14365a, 1.0f), null, null, 0.0f, null, c6994qI, BR.timeCaption, 120);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N(i10, 2, modifier);
        }
    }
}
