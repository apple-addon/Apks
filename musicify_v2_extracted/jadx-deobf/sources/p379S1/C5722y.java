package p379S1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: S1.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5722y extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19337a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f19338b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5722y(C5688L c5688l, InterfaceC25623t0 interfaceC25623t0) {
        super(2);
        this.f19337a = c5688l;
        this.f19338b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C25520F.m31681a(C5708k.f19300b.mo31680b(Boolean.TRUE), C1853i.m3073c(1022273628, true, new C5721x(this.f19337a, this.f19338b), interfaceC25604n2), interfaceC25604n2, 56);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
