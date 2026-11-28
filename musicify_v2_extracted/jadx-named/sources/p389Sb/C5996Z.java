package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p048C4.C0558f;
import p089E1.C0953M;
import p112F3.C1255m;
import p118F9.C1365k;
import p151H0.C1852h;
import p155H4.C1894b;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p822q0.C21817o;
import p822q0.C21819p;
import p822q0.C21822q0;
import p822q0.C21824r0;
import p822q0.C21835x;
import p920w0.C23995S5;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5996Z implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f20243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f20244b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f20245c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4280i f20246d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f20247e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f20248f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f20249g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f20250h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f20251j;

    public C5996Z(boolean z10, boolean z11, boolean z12, InterfaceC4280i interfaceC4280i, InterfaceC21233l interfaceC21233l, C1852h c1852h, C1852h c1852h2, String str, String str2) {
        this.f20243a = z10;
        this.f20244b = z11;
        this.f20245c = z12;
        this.f20246d = interfaceC4280i;
        this.f20247e = interfaceC21233l;
        this.f20248f = c1852h;
        this.f20249g = c1852h2;
        this.f20250h = str;
        this.f20251j = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 0;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-838770097);
            boolean z10 = this.f20243a;
            boolean zMo31813c = interfaceC25604n2.mo31813c(z10);
            boolean z11 = this.f20244b;
            boolean zMo31813c2 = zMo31813c | interfaceC25604n2.mo31813c(z11);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31813c2 || objMo31795A == c26305a) {
                if (!z10) {
                    z11 = false;
                }
                objMo31795A = C0558f.m1093h(Boolean.valueOf(z11));
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            interfaceC25604n2.mo31804J();
            final String strM1026b = ((Boolean) interfaceC25623t0.getValue()).booleanValue() ? C0532k.m1026b(interfaceC25604n2, -231908835, R.string.selected, interfaceC25604n2) : C0532k.m1026b(interfaceC25604n2, -231833381, R.string.unselected, interfaceC25604n2);
            final boolean z12 = this.f20245c;
            boolean z13 = z12 && z10;
            interfaceC25604n2.mo31810P(-838705757);
            interfaceC25604n2.mo31810P(-838729609);
            float f10 = 1.0f;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(this.f20246d, 1.0f);
            interfaceC25604n2.mo31810P(-838744277);
            if (!z12) {
                long j10 = ((C7017y) interfaceC25604n2.mo31835y(C21835x.f71034a)).f23614a;
                if (((C21817o) interfaceC25604n2.mo31835y(C21819p.f70954a)).m28497d()) {
                    C1255m.m2179D(j10);
                } else {
                    C1255m.m2179D(j10);
                }
                f10 = 0.38f;
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8211v(C5033b.m7328d(interfaceC4280iM8194e, f10), null, 3), C0953M.m1665f(interfaceC25604n2, R.dimen.preference_view_height), 0.0f, 2);
            interfaceC25604n2.mo31810P(-838728821);
            if (z13) {
                interfaceC25604n2.mo31810P(326638373);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C1894b.m3197b(interfaceC25604n2);
                }
                InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A2;
                interfaceC25604n2.mo31804J();
                C21824r0 c21824r0M28501a = C21822q0.m28501a();
                interfaceC25604n2.mo31810P(326642231);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                InterfaceC21233l<Boolean, Unit> interfaceC21233l = this.f20247e;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21233l);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5982X(interfaceC21233l, i10, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                interfaceC4280iM8197h = C2980U.m4800b(interfaceC4280iM8197h, interfaceC4709k, c21824r0M28501a, false, null, (InterfaceC21222a) objMo31795A3, 28);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(interfaceC4280iM8197h, C0953M.m1665f(interfaceC25604n2, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(interfaceC25604n2, R.dimen.settings_list_item_vertical_padding));
            interfaceC25604n2.mo31810P(-838697002);
            if (z10) {
                interfaceC25604n2.mo31810P(326671322);
                boolean zMo31809O3 = interfaceC25604n2.mo31809O(strM1026b) | interfaceC25604n2.mo31813c(z12);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new InterfaceC21233l() { // from class: Sb.Y
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            C24249H.m30474n(semantics, 1);
                            C24249H.m30476p(strM1026b, semantics);
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                interfaceC4280iM8149g = C24281v.m30493b(interfaceC4280iM8149g, true, (InterfaceC21233l) objMo31795A4);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(interfaceC4280iM8149g, "basic_preference", interfaceC25604n2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 48);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            interfaceC25604n2.mo31810P(326685578);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C1852h c1852h = this.f20248f;
            if (c1852h != null) {
                c1852h.invoke(interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8208s(aVar2, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding)), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(c5642x0, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36258l.m24823d(interfaceC25604n2);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(this.f20250h, null, ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131066);
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            interfaceC25604n3.mo31810P(-868820999);
            String str = this.f20251j;
            if (str != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(interfaceC25604n3, R.dimen.smaller_margin_4)), interfaceC25604n3);
                C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n3.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(c25519e1)).f36269w.m24823d(interfaceC25604n3), interfaceC25604n3, 0, 0, 131066);
                interfaceC25604n3 = interfaceC25604n3;
                Unit unit = Unit.f64582a;
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31831u();
            interfaceC25604n3.mo31810P(326714678);
            C1852h c1852h2 = this.f20249g;
            if (c1852h2 != null) {
                C0953M.m1662c(C5589f1.m8208s(aVar2, C0953M.m1665f(interfaceC25604n3, R.dimen.default_padding)), interfaceC25604n3);
                c1852h2.invoke(interfaceC25604n3, 0);
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(326721106);
            if (z10) {
                C0953M.m1662c(C5589f1.m8208s(aVar2, C6012b0.f20301a), interfaceC25604n3);
                C5879I0.m8335a(C5589f1.m8192c(aVar2, 1.0f), ((Boolean) interfaceC25623t0.getValue()).booleanValue(), 0, 0, interfaceC25604n3, 6);
            }
            InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
            interfaceC25604n4.mo31804J();
            interfaceC25604n4.mo31831u();
        }
        return Unit.f64582a;
    }
}
