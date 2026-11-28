package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25137C extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f85775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f85776b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25137C(C1852h c1852h, int i10) {
        super(2);
        this.f85775a = c1852h;
        this.f85776b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 11) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f85775a.invoke(Integer.valueOf(this.f85776b), interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
