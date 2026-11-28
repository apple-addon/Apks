package p930wa;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.C3932d;
import p418U.InterfaceC6518d;
import p449Vb.C7118X;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24612i0 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC24556B0 f83928a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Integer f83929b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3932d f83930c;

    public C24612i0(InterfaceC24556B0 interfaceC24556B0, Integer num, C3932d c3932d) {
        this.f83928a = interfaceC24556B0;
        this.f83929b = num;
        this.f83930c = c3932d;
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
            int iIntValue2 = this.f83929b.intValue();
            InterfaceC24556B0 interfaceC24556B0 = this.f83928a;
            C7118X.m9627d(null, interfaceC24556B0, iIntValue2, interfaceC25604n2, 0);
            String id2 = interfaceC24556B0.getId();
            interfaceC25604n2.mo31810P(811273648);
            boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC24556B0);
            C3932d c3932d = this.f83930c;
            boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(c3932d);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C24610h0(interfaceC24556B0, c3932d, null);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31754g(id2, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
