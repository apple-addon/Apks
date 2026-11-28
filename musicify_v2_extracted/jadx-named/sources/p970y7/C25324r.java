package p970y7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25324r implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f86945a;

    /* JADX WARN: Multi-variable type inference failed */
    public C25324r(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.f86945a = interfaceC21237p;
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
            this.f86945a.invoke(interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
