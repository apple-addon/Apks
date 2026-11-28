package p508Yb;

import kotlin.Unit;
import p151H0.C1853i;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Yb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7970d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7971e f27289a;

    public C7970d(AbstractC7971e abstractC7971e) {
        this.f27289a = abstractC7971e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17230i;
            AbstractC7971e abstractC7971e = this.f27289a;
            C25520F.m31681a(c25519e1.mo31680b(abstractC7971e), C1853i.m3073c(1018071229, true, new C7969c(abstractC7971e), interfaceC25604n2), interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
