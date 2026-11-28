package p651g3;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18647g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60118a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f60118a) {
            case 0:
                ((C18655o) obj).f60130e = ((C18641a.b) obj2).f60110a;
                break;
            default:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC25604n.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
