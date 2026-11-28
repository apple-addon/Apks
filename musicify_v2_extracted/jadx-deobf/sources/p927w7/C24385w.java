package p927w7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24385w implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f82402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f82403b;

    public /* synthetic */ C24385w(int i10, InterfaceC21237p interfaceC21237p) {
        this.f82402a = i10;
        this.f82403b = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f82402a) {
            case 0:
                InterfaceC6518d item = (InterfaceC6518d) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                C19981l.m26525g(item, "$this$item");
                if ((iIntValue & 17) == 16 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    ((C1852h) this.f82403b).invoke(interfaceC25604n, 0);
                }
                break;
            default:
                InterfaceC6518d item2 = (InterfaceC6518d) obj;
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                C19981l.m26525g(item2, "$this$item");
                if ((iIntValue2 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    this.f82403b.invoke(interfaceC25604n2, 0);
                }
                break;
        }
        return Unit.f64582a;
    }
}
