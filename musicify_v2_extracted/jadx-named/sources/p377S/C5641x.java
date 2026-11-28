package p377S;

import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5641x {

    /* JADX INFO: renamed from: a */
    public static final C5647z f19131a = new C5647z(C5584e.f18974c, InterfaceC4274c.a.f14532m);

    /* JADX INFO: renamed from: a */
    public static final C5647z m8244a(C5584e.m mVar, C4276e.a aVar, InterfaceC25604n interfaceC25604n, int i10) {
        if (C19981l.m26521c(mVar, C5584e.f18974c) && C19981l.m26521c(aVar, InterfaceC4274c.a.f14532m)) {
            interfaceC25604n.mo31810P(-1446604504);
            interfaceC25604n.mo31804J();
            return f19131a;
        }
        interfaceC25604n.mo31810P(-1446550657);
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(mVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC25604n.mo31809O(aVar)) || (i10 & 48) == 32);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C5647z(mVar, aVar);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C5647z c5647z = (C5647z) objMo31795A;
        interfaceC25604n.mo31804J();
        return c5647z;
    }
}
