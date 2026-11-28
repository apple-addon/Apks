package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0287J;
import p118F9.C1365k;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p389Sb.C5866G1;
import p397T.C6218a;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p709j7.EnumC19326a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19776b2 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f63932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7017y f63933b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f63934c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f63935d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f63936e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f63937f;

    public C19776b2(String str, C7017y c7017y, int i10, InterfaceC21222a<Unit> interfaceC21222a, String str2, String str3) {
        this.f63932a = str;
        this.f63933b = c7017y;
        this.f63934c = i10;
        this.f63935d = interfaceC21222a;
        this.f63936e = str2;
        this.f63937f = str3;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(aVar, C19784d2.f63957b);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 48);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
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
            C5866G1.m8330a(C5589f1.m8203n(aVar, C19784d2.f63956a), this.f63932a, null, 1.0f, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36232h, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), this.f63933b, null, null, this.f63934c, null, interfaceC25604n2, 3078, 0, 2852);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(new C5642x0(1.0f, true), C19784d2.f63958c, 0.0f, 0.0f, 0.0f, 14);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 48);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1433807043);
            String str = this.f63936e;
            if (str != null) {
                C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
                interfaceC25604n2 = interfaceC25604n2;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1433797548);
            String str2 = this.f63937f;
            if (str2 != null) {
                InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                C23995S5.m30325b(str2, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36162B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36269w.m24823d(interfaceC25604n2), interfaceC25604n3, 0, 0, 131066);
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C19784d2.f63959d);
            interfaceC25604n2.mo31810P(401989609);
            InterfaceC21222a<Unit> interfaceC21222a = this.f63935d;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0287J(interfaceC21222a, 9);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(C23401f.m29694b(R.drawable.button_icon_play, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, R.string.play_button), ExtensionsKt.m19296b(C2980U.m4801c(interfaceC4280iM8203n, false, null, null, (InterfaceC21222a) objMo31795A, 15), "concert_set_list_play_button", interfaceC25604n2), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, interfaceC25604n2, 0, 0);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
