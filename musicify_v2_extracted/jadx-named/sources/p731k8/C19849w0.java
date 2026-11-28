package p731k8;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p377S.InterfaceC5579c0;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19849w0 implements InterfaceC21238q<InterfaceC5579c0, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f64156a;

    public C19849w0(C1852h c1852h) {
        this.f64156a = c1852h;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5579c0 interfaceC5579c0, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5579c0 FlowRow = interfaceC5579c0;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f64156a.invoke(interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
