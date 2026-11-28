package p757m1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20501W extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20488P.b f66584a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f66585b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20501W(C20488P.b bVar, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        super(2);
        this.f66584a = bVar;
        this.f66585b = interfaceC21237p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            Boolean bool = (Boolean) this.f66584a.f66537g.getValue();
            boolean zBooleanValue = bool.booleanValue();
            interfaceC25604n2.mo31799E(bool);
            boolean zMo31813c = interfaceC25604n2.mo31813c(zBooleanValue);
            if (zBooleanValue) {
                this.f66585b.invoke(interfaceC25604n2, 0);
            } else {
                interfaceC25604n2.mo31818h(zMo31813c);
            }
            interfaceC25604n2.mo31834x();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
