package la;

import ac.C8476c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5055a;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: la.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20253j1 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20198U0 f65661a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25672c f65662b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f65663c;

    public C20253j1(C20198U0 c20198u0, C25672c c25672c, boolean z10) {
        this.f65661a = c20198u0;
        this.f65662b = c25672c;
        this.f65663c = z10;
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
            C20269n1.m26752b(this.f65661a, this.f65662b, C5055a.m7356g(0L, interfaceC25604n2, 1), this.f65663c ? C20269n1.f65732h : C8476c.f29385a, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
