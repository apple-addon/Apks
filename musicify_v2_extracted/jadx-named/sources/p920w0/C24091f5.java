package p920w0;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.f5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24091f5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23960N4 f80945a;

    public C24091f5(InterfaceC23960N4 interfaceC23960N4) {
        this.f80945a = interfaceC23960N4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C23995S5.m30325b(this.f80945a.mo30309a().getMessage(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262142);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
