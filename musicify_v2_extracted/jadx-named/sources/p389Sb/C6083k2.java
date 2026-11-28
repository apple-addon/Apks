package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.k2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6083k2 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f20541a;

    public C6083k2(float f10) {
        this.f20541a = f10;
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
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, this.f20541a), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
