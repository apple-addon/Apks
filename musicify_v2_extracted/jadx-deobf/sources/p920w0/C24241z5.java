package p920w0;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24241z5 implements InterfaceC21238q<InterfaceC23940K5, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f81865a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24241z5(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.f81865a = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC23940K5 interfaceC23940K5, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 17) != 16)) {
            this.f81865a.invoke(interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
