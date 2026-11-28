package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.M1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5908M1 implements InterfaceC21238q<C25665X, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f19889a;

    public C5908M1(String str) {
        this.f19889a = str;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C25665X c25665x, InterfaceC25604n interfaceC25604n, Integer num) {
        C25665X style = c25665x;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(style, "style");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(style) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23995S5.m30325b(this.f19889a, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, style, interfaceC25604n2, 0, (iIntValue << 21) & 29360128, 131066);
        }
        return Unit.f64582a;
    }
}
