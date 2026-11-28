package p731k8;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p710j8.C19361x;
import p803oi.InterfaceC21238q;
import p920w0.C24167p1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19766Z implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<C19361x> f63905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24167p1 f63906b;

    public C19766Z(InterfaceC25623t0 interfaceC25623t0, C24167p1 c24167p1) {
        this.f63905a = interfaceC25623t0;
        this.f63906b = c24167p1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C19782d0.m26303b(this.f63905a, this.f63906b, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
