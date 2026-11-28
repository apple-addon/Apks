package p429Ua;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ua.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6700Z implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f22697a;

    public C6700Z(C1852h c1852h) {
        this.f22697a = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f22697a.invoke(interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
