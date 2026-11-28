package p377S;

import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5569Y0 {

    /* JADX INFO: renamed from: a */
    public static final C5574a1 f18945a = new C5574a1(C5584e.f18972a, InterfaceC4274c.a.f14529j);

    /* JADX INFO: renamed from: a */
    public static final C5574a1 m8172a(C5584e.e eVar, C4276e.b bVar, InterfaceC25604n interfaceC25604n, int i10) {
        if (C19981l.m26521c(eVar, C5584e.f18972a) && C19981l.m26521c(bVar, InterfaceC4274c.a.f14529j)) {
            interfaceC25604n.mo31810P(-1073830487);
            interfaceC25604n.mo31804J();
            return f18945a;
        }
        interfaceC25604n.mo31810P(-1073779616);
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(eVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC25604n.mo31809O(bVar)) || (i10 & 48) == 32);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C5574a1(eVar, bVar);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C5574a1 c5574a1 = (C5574a1) objMo31795A;
        interfaceC25604n.mo31804J();
        return c5574a1;
    }
}
