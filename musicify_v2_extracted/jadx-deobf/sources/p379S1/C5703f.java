package p379S1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: S1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5703f extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f19292a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5703f(InterfaceC25623t0 interfaceC25623t0) {
        super(2);
        this.f19292a = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C5702e.f19291a;
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C5707j.m8287b(C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A), (InterfaceC21237p) this.f19292a.getValue(), interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
