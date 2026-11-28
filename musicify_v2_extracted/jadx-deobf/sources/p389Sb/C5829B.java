package p389Sb;

import kotlin.Unit;
import p151H0.C1853i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5829B implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<Unit> f19593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f19594b;

    public C5829B(InterfaceC21222a<Unit> interfaceC21222a, boolean z10) {
        this.f19593a = interfaceC21222a;
        this.f19594b = z10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C6066i.m8408a(C1853i.m3073c(1557644008, true, new C5822A(this.f19593a, this.f19594b), interfaceC25604n2), this.f19593a, false, 0L, interfaceC25604n2, 6, 12);
        }
        return Unit.f64582a;
    }
}
