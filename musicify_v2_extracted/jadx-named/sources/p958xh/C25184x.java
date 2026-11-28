package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25184x extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f85970a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25150P<Object> f85971b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25184x(C1852h c1852h, C25150P c25150p) {
        super(2);
        this.f85970a = c1852h;
        this.f85971b = c25150p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 11) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f85970a.invoke(this.f85971b.f85824b, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
