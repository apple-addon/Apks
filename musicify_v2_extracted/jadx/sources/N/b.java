package N;

import K.C1565w;
import S.C2062f1;
import S.C2076l;
import S.O0;
import V0.a0;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        d dVar = (d) obj;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n.O(dVar) ? 4 : 2;
        }
        if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C2076l.a(C1565w.b(C2062f1.f(C2062f1.e(O0.h(O0.i.a.f14365a, 0.0f, h.l, 1), 1.0f), h.f12618k), dVar.f12597c, a0.f23213a), interfaceC6988n, 0);
        } else {
            interfaceC6988n.I();
        }
        return Unit.f62964a;
    }
}
