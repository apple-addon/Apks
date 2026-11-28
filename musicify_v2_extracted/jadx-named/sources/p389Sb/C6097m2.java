package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p418U.InterfaceC6518d;
import p710j8.C19329C;
import p731k8.C19694A1;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6097m2 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20576b;

    public /* synthetic */ C6097m2(Object obj, int i10) {
        this.f20575a = i10;
        this.f20576b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f20575a) {
            case 0:
                InterfaceC6518d item = (InterfaceC6518d) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                C19981l.m26525g(item, "$this$item");
                if ((iIntValue & 17) == 16 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    ((C1852h) this.f20576b).invoke(interfaceC25604n, 0);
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
                    C19694A1.m26275a((C19329C) this.f20576b, interfaceC25604n2, 0);
                }
                break;
        }
        return Unit.f64582a;
    }
}
