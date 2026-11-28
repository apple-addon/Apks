package la;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20249i1 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20198U0 f65650a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f65651b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f65652c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f65653d;

    public C20249i1(C20198U0 c20198u0, boolean z10, boolean z11, float f10) {
        this.f65650a = c20198u0;
        this.f65651b = z10;
        this.f65652c = z11;
        this.f65653d = f10;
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
            String str = this.f65650a.f65385b;
            boolean z10 = this.f65652c;
            float f10 = this.f65653d;
            C20269n1.m26755e(str, this.f65651b, z10 ? f10 - C20269n1.f65731g : f10 + C20269n1.f65730f, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
