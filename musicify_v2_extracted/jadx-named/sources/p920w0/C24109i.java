package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24109i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f81017a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f81018b;

    public C24109i(InterfaceC21237p interfaceC21237p, C1852h c1852h) {
        this.f81017a = interfaceC21237p;
        this.f81018b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.f81017a;
            if (interfaceC21237p == null) {
                interfaceC25604n2.mo31810P(-1102039173);
            } else {
                interfaceC25604n2.mo31810P(795734342);
                interfaceC21237p.invoke(interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            this.f81018b.invoke(interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
