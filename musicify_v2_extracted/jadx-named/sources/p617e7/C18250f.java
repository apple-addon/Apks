package p617e7;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: e7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18250f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f58667a;

    /* JADX WARN: Multi-variable type inference failed */
    public C18250f(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.f58667a = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f58667a.invoke(interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
