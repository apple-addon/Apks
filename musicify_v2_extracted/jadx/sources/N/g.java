package N;

import Gj.A;
import M0.q;
import kotlin.Unit;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<p308oi.q<d, InterfaceC6988n, Integer, Unit>> f12607a = new q<>();

    public static void b(final g gVar, final p pVar, final H0.h hVar, final p308oi.a aVar, int i10) {
        if ((i10 & 8) != 0) {
            hVar = null;
        }
        gVar.getClass();
        gVar.f12607a.add(new H0.h(-1789283891, new p308oi.q() { // from class: N.f
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                d dVar = (d) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(dVar) ? 4 : 2;
                }
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String str = (String) pVar.invoke(interfaceC6988n, 0);
                    if (A.Q(str)) {
                        R.d.c("Label must not be blank");
                    }
                    gVar.getClass();
                    c.f12593a.j(str, Boolean.TRUE, dVar, hVar, aVar, interfaceC6988n, Integer.valueOf((iIntValue << 9) & 7168));
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            }
        }, true));
    }

    public final void a(d dVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-798501095);
        int i11 = (c6994qI.O(dVar) ? 4 : 2) | i10 | (c6994qI.O(this) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            q<p308oi.q<d, InterfaceC6988n, Integer, Unit>> qVar = this.f12607a;
            int size = qVar.size();
            for (int i12 = 0; i12 < size; i12++) {
                qVar.get(i12).invoke(dVar, c6994qI, Integer.valueOf(i11 & 14));
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new e(i10, 0, this, dVar);
        }
    }
}
