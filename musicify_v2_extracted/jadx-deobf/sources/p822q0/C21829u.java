package p822q0;

import kotlin.Unit;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C21829u implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC21738E0 interfaceC21738E0 = (InterfaceC21738E0) obj;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n.mo31809O(interfaceC21738E0) : interfaceC25604n.mo31797C(interfaceC21738E0) ? 4 : 2;
        }
        if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C21773W0.m28476c(interfaceC21738E0, null, null, 0L, 0L, 0L, 0.0f, interfaceC25604n, iIntValue & 14);
        } else {
            interfaceC25604n.mo31803I();
        }
        return Unit.f64582a;
    }
}
