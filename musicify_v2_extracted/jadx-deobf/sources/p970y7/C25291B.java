package p970y7;

import com.apple.android.music.utils.C15550d0;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.C0808n;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5523D1;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5642x0;
import p389Sb.C5981W5;
import p389Sb.C5988X5;
import p389Sb.C5998Z1;
import p389Sb.C6191z5;
import p389Sb.InterfaceC5835B5;
import p397T.C6218a;
import p568bc.C9934s;
import p757m1.C20486O;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25291B implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0808n f86775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6191z5 f86776b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f86777c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC5835B5 f86778d;

    public C25291B(C0808n c0808n, C6191z5 c6191z5, boolean z10, InterfaceC5835B5 interfaceC5835B5) {
        this.f86775a = c0808n;
        this.f86776b = c6191z5;
        this.f86777c = z10;
        this.f86778d = interfaceC5835B5;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1720701045);
            C0808n c0808n = this.f86775a;
            boolean z10 = c0808n.f2719g;
            C6191z5 c6191z5 = this.f86776b;
            boolean z11 = this.f86777c;
            if (z10) {
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(new C5523D1(ExtensionsKt.f52459a), 0.0f, 0.0f, C25296G.f86808p, 0.0f, 11);
                C19981l.m26525g(interfaceC4280iM8152j, "<this>");
                C5998Z1.m8385a(C20486O.m27037a(interfaceC4280iM8152j, new C15550d0()), c6191z5.f20874b.m14197a(z11), 0.0f, interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true).mo6436d1(new C5523D1(ExtensionsKt.f52459a));
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "com.apple.android.music:id/title", interfaceC25604n2);
            long jM14197a = c6191z5.f20873a.m14197a(z11);
            InterfaceC5835B5 interfaceC5835B5 = this.f86778d;
            C5988X5 c5988x5 = new C5988X5(c0808n.f2715c, jM14197a, interfaceC5835B5.mo8316c(), interfaceC5835B5.mo8318e());
            C9934s c9934s = c6191z5.f20874b;
            String str = c0808n.f2716d;
            C5981W5.m8380e(interfaceC4280iMo6436d1, interfaceC4280iM19296b, interfaceC5835B5, c5988x5, str != null ? new C5988X5(str, c9934s.m14197a(z11), interfaceC5835B5.mo8315b(), interfaceC5835B5.mo8317d()) : null, null, c6191z5.f20876d.m14197a(z11), c0808n.f2720h, interfaceC25604n2, 0, 0);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
