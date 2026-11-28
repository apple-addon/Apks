package p135g3;

import Nj.K;
import Q7.c;
import X2.C2700b;
import X2.s;
import X2.t;
import com.apple.android.music.library3.N;
import p308oi.a;
import p445vi.g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final void a(s sVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1380468206);
        if ((((c6994qI.O(sVar) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z(1849434622);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C.f58544a;
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            a aVar = (a) ((g) objA);
            c6994qI.z(-1115894518);
            c6994qI.z(1886828752);
            if (!(c6994qI.f86142a instanceof C2700b)) {
                K.g();
                throw null;
            }
            c6994qI.l();
            if (c6994qI.f86139S) {
                c6994qI.H(new t(aVar));
            } else {
                c6994qI.r();
            }
            H1.c(sVar, new c(2), c6994qI);
            c6994qI.Y(true);
            c6994qI.Y(false);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N(i10, 1, sVar);
        }
    }
}
