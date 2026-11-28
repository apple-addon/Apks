package sc;

import java.util.List;
import kotlin.Unit;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5632u;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23165f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C23170k> f77341a;

    public C23165f(List<C23170k> list) {
        this.f77341a = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float f10 = (C21181b.f69019m * 2) + C21181b.f68982C;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f11 = C21181b.f69016j;
            C5632u.m8234a(C5550O0.m8152j(interfaceC4280iM8194e, f11, 0.0f, f11, f11, 2), null, C1853i.m3073c(-860929686, true, new C23164e(f10, this.f77341a), interfaceC25604n2), interfaceC25604n2, 3078, 6);
        }
        return Unit.f64582a;
    }
}
