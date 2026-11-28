package p273N;

import kotlin.Unit;
import p212K.C3058w;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.C6981a0;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: N.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3772b implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C3774d c3774d = (C3774d) obj;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n.mo31809O(c3774d) ? 4 : 2;
        }
        if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C5605l.m8222a(C3058w.m4886b(C5589f1.m8195f(C5589f1.m8194e(C5550O0.m8150h(InterfaceC4280i.a.f14547a, 0.0f, C3778h.f12772l, 1), 1.0f), C3778h.f12771k), c3774d.f12750c, C6981a0.f23513a), interfaceC25604n, 0);
        } else {
            interfaceC25604n.mo31803I();
        }
        return Unit.f64582a;
    }
}
