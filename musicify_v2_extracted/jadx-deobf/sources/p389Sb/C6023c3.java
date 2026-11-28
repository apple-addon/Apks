package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1151k0;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5522D0;
import p803oi.InterfaceC21238q;
import p920w0.C23953M4;
import p920w0.C24233y4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.c3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6023c3 implements InterfaceC21238q<C23953M4, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4709k f20341a;

    public C6023c3(InterfaceC4709k interfaceC4709k) {
        this.f20341a = interfaceC4709k;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C23953M4 c23953m4, InterfaceC25604n interfaceC25604n, Integer num) {
        C23953M4 it = c23953m4;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float f10 = 14;
            C24233y4.f81821a.m30452a(this.f20341a, C5522D0.m8129c(InterfaceC4280i.a.f14547a, 0.0f, 1, 1), null, false, C1151k0.m1879b(f10, f10), interfaceC25604n2, 221238, 12);
        }
        return Unit.f64582a;
    }
}
