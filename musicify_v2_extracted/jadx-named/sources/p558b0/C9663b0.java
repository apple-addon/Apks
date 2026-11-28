package p558b0;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9663b0 implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) obj;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n.mo31797C(interfaceC21237p) ? 4 : 2;
        }
        if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            interfaceC21237p.invoke(interfaceC25604n, Integer.valueOf(iIntValue & 14));
        } else {
            interfaceC25604n.mo31803I();
        }
        return Unit.f64582a;
    }
}
