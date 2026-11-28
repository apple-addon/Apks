package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1775U;
import p151H0.C1853i;
import p212K.C3058w;
import p292Nj.InterfaceC4052G;
import p293O.C4239p;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p438V0.C6981a0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C23957N1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.u4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6155u4 implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6099m4 f20763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4052G f20764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4239p<EnumC5841C4> f20765c;

    public C6155u4(C6099m4 c6099m4, InterfaceC4052G interfaceC4052G, C4239p<EnumC5841C4> c4239p) {
        this.f20763a = c6099m4;
        this.f20764b = interfaceC4052G;
        this.f20765c = c4239p;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1775U AnimatedVisibility = interfaceC1775U;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C6099m4 c6099m4 = this.f20763a;
        InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(C3058w.m4886b(aVar, c6099m4.f20579c, C6981a0.f23513a), c6099m4.f20580d);
        interfaceC25604n2.mo31810P(1707623945);
        InterfaceC4052G interfaceC4052G = this.f20764b;
        boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC4052G);
        C4239p<EnumC5841C4> c4239p = this.f20765c;
        boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(c4239p) | interfaceC25604n2.mo31809O(c6099m4);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C6134r4(interfaceC4052G, c6099m4, c4239p, 0);
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        interfaceC25604n2.mo31804J();
        C23957N1.m30300b((InterfaceC21222a) objMo31795A, interfaceC4280iM8208s, false, null, null, C1853i.m3073c(887515317, true, new C6148t4(c6099m4, 0), interfaceC25604n2), interfaceC25604n2, 1572864, 60);
        return Unit.f64582a;
    }
}
