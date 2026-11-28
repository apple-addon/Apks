package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.M3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5910M3 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f19890a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f19891b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f19892c;

    public C5910M3(InterfaceC4280i interfaceC4280i, String str, InterfaceC21222a interfaceC21222a) {
        this.f19890a = interfaceC4280i;
        this.f19891b = str;
        this.f19892c = interfaceC21222a;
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
            InterfaceC21222a<Unit> interfaceC21222a = this.f19892c;
            C6000Z3.m8386a(this.f19890a, this.f19891b, null, interfaceC21222a != null, interfaceC21222a, interfaceC25604n2, 0, 8);
        }
        return Unit.f64582a;
    }
}
