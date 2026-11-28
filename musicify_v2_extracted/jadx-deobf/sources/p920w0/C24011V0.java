package p920w0;

import kotlin.Unit;
import p064Ck.C0673V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24011V0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f80459a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f80460b;

    public /* synthetic */ C24011V0(Object obj, int i10) {
        this.f80459a = i10;
        this.f80460b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f80459a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C23995S5.m30325b((String) this.f80460b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    InterfaceC23960N4 interfaceC23960N4 = (InterfaceC23960N4) this.f80460b;
                    boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC23960N4);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C0673V(interfaceC23960N4, 10);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    C23957N1.m30300b((InterfaceC21222a) objMo31795A, null, false, null, null, C24208v0.f81681a, interfaceC25604n2, 1572864, 62);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
