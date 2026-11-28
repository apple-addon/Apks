package p508Yb;

import kotlin.Unit;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Yb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7974h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7972f f27305a;

    public C7974h(AbstractC7972f abstractC7972f) {
        this.f27305a = abstractC7972f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AbstractC7972f abstractC7972f = this.f27305a;
            C9920e.m14195b(abstractC7972f.isDarkTheme(interfaceC25604n2, 0), C1853i.m3073c(1653012775, true, new C7973g(abstractC7972f), interfaceC25604n2), interfaceC25604n2, 48, 0);
        }
        return Unit.f64582a;
    }
}
