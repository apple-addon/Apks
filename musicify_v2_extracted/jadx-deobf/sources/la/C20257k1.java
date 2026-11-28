package la;

import kotlin.Unit;
import p032Ba.C0280C;
import p559b1.C9743d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20257k1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9743d f65673a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f65674b;

    public C20257k1(C9743d c9743d, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f65673a = c9743d;
        this.f65674b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else if (this.f65673a != null) {
            interfaceC25604n2.mo31810P(450273741);
            C0280C.f970a.m527a(null, null, this.f65673a, this.f65674b, interfaceC25604n2, 24576, 3);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(450444613);
            C0280C.f970a.m527a(null, null, null, this.f65674b, interfaceC25604n2, 24576, 7);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
