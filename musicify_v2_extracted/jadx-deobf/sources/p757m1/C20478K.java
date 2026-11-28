package p757m1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.C25594j1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20478K extends AbstractC19983n implements InterfaceC21238q<C25594j1<InterfaceC21000g>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f66492a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20478K(InterfaceC4280i interfaceC4280i) {
        super(3);
        this.f66492a = interfaceC4280i;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C25594j1<InterfaceC21000g> c25594j1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = c25594j1.f87950a;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        num.intValue();
        int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(this.f66492a, interfaceC25604n3);
        interfaceC25604n2.mo31836z(509942095);
        InterfaceC21000g.f68439I.getClass();
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        interfaceC25604n2.mo31808N();
        return Unit.f64582a;
    }
}
