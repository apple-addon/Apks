package p822q0;

import kotlin.Unit;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C21823r implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C21756N0 c21756n0 = (C21756N0) obj;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n.mo31809O(c21756n0) ? 4 : 2;
        }
        if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C21750K0.m28470b(c21756n0, null, null, interfaceC25604n, iIntValue & 14);
        } else {
            interfaceC25604n.mo31803I();
        }
        return Unit.f64582a;
    }
}
