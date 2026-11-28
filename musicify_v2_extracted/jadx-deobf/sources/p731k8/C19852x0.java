package p731k8;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5556S;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19852x0 {
    /* JADX INFO: renamed from: a */
    public static final void m26330a(final InterfaceC4280i interfaceC4280i, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-374873068);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5550O0.m8148f(interfaceC4280iM8194e, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b), "concert_hub_filter_bottom_sheet_options", c25613qMo31819i);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5584e.k kVar = C5584e.f18972a;
            C5556S.m8158b(null, C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36373e), null, null, 0, 0, C1853i.m3073c(200102409, true, new C19849w0(c1852h), c25613qMo31819i), c25613qMo31819i, 1572864, 61);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.v0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C19852x0.m26330a(interfaceC4280i, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
