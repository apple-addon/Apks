package sc;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p067D1.C0761p;
import p089E1.C0953M;
import p118F9.C1365k;
import p149Gj.C1708A;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C7017y;
import p539a0.C8365h;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23172m implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f77368b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f77369c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23176q f77370d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f77371e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f77372f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ List<C23170k> f77373g;

    public C23172m(String str, int i10, String str2, C23176q c23176q, String str3, String str4, List<C23170k> list) {
        this.f77367a = str;
        this.f77368b = i10;
        this.f77369c = str2;
        this.f77370d = c23176q;
        this.f77371e = str3;
        this.f77372f = str4;
        this.f77373g = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        C20956E.a aVar;
        C20956E.a aVar2;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar3, 1.0f);
            float f10 = C21181b.f69016j;
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(interfaceC4280iM8194e, f10);
            C4276e.b bVar = InterfaceC4274c.a.f14531l;
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar, interfaceC25604n2, 48);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar4);
            } else {
                interfaceC25604n2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            float f11 = C21181b.f68998S;
            C23184y.m29477a(this.f77367a, C23184y.m29485i(f11, C8365h.m10884a(C21181b.m27875a(f11) + C21181b.f68981B), interfaceC25604n2), this.f77368b, interfaceC25604n2, 0);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar3, f10, 0.0f, 0.0f, 0.0f, 14);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8152j.mo6436d1(new C5642x0(1.0f, true));
            C5584e.b bVar3 = C5584e.f18975d;
            C4276e.a aVar5 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(bVar3, aVar5, interfaceC25604n2, 6);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d1, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar4);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar2, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            String str = this.f77369c;
            if (str == null) {
                str = "";
            }
            C23176q c23176q = this.f77370d;
            long j10 = c23176q.f77376a;
            long jM6512k = C4303q.m6512k(17);
            C0761p c0761p = C0761p.f2517e;
            String str2 = this.f77371e;
            C23995S5.m30325b(str, null, j10, jM6512k, null, c0761p, null, 0L, null, null, 0L, 2, false, (str2 == null || C1708A.m2860Q(str2)) ? 2 : 1, 0, null, null, interfaceC25604n2, 1597440, C13449BR.showDescription, 241578);
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            interfaceC25604n3.mo31810P(825901229);
            if (str2 != null && !C1708A.m2860Q(str2)) {
                C23995S5.m30325b(str2, null, c23176q.f77377b, C4303q.m6512k(17), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, interfaceC25604n3, 1597440, 24960, 241578);
                interfaceC25604n3 = interfaceC25604n3;
            }
            interfaceC25604n3.mo31804J();
            C0953M.m1662c(C5589f1.m8195f(aVar3, 8), interfaceC25604n3);
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(C3058w.m4886b(C3300f.m5179f(aVar3, C8365h.m10884a(C21181b.f68996Q)), C7017y.m9469b(c23176q.f77377b, 0.2f), C6981a0.f23513a), C21181b.f68994O, 0.0f, C21181b.f68995P, 0.0f, 10);
            C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(kVar, InterfaceC4274c.a.f14530k, interfaceC25604n3, 48);
            int iHashCode3 = Long.hashCode(interfaceC25604n3.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n3.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8152j2, interfaceC25604n3);
            if (interfaceC25604n3.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n3.mo31801G();
            if (interfaceC25604n3.mo31817g()) {
                aVar = aVar4;
                interfaceC25604n3.mo31802H(aVar);
            } else {
                aVar = aVar4;
                interfaceC25604n3.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a2, cVar, interfaceC25604n3);
            C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n3);
            C1365k.m2301e(iHashCode3, interfaceC25604n3, bVar2, interfaceC25604n3, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n3);
            InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
            C23184y.m29482f(R.drawable.appwidget_pill_play, C13449BR.showMoreOptionsButton, c23176q.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), interfaceC25604n4);
            C20956E.a aVar6 = aVar;
            C23995S5.m30325b("Play", null, c23176q.f77377b, C4303q.m6512k(13), null, c0761p, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n4, 1597446, 0, 262058);
            interfaceC25604n4.mo31831u();
            interfaceC25604n4.mo31831u();
            interfaceC25604n4.mo31831u();
            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar3, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode4 = Long.hashCode(interfaceC25604n4.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q4 = interfaceC25604n4.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8194e2, interfaceC25604n4);
            if (interfaceC25604n4.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n4.mo31801G();
            if (interfaceC25604n4.mo31817g()) {
                aVar2 = aVar6;
                interfaceC25604n4.mo31802H(aVar2);
            } else {
                aVar2 = aVar6;
                interfaceC25604n4.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n4);
            C25528H1.m31692c(interfaceC25533J0Mo31827q4, eVar, interfaceC25604n4);
            C1365k.m2301e(iHashCode4, interfaceC25604n4, bVar2, interfaceC25604n4, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, interfaceC25604n4);
            C23184y.m29481e(R.drawable.appwidget_shield, c23176q.f77380e, C5620q.f19077a.m8229b(), interfaceC25604n4, 6);
            InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(C5589f1.m8194e(aVar3, 1.0f), 0.0f, 0.0f, 0.0f, f10 - C21181b.f69019m, 7);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, aVar5, interfaceC25604n4, 0);
            int iHashCode5 = Long.hashCode(interfaceC25604n4.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q5 = interfaceC25604n4.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8152j3, interfaceC25604n4);
            if (interfaceC25604n4.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n4.mo31801G();
            if (interfaceC25604n4.mo31817g()) {
                interfaceC25604n4.mo31802H(aVar2);
            } else {
                interfaceC25604n4.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n4);
            C25528H1.m31692c(interfaceC25533J0Mo31827q5, eVar, interfaceC25604n4);
            C1365k.m2301e(iHashCode5, interfaceC25604n4, bVar2, interfaceC25604n4, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c5, dVar, interfaceC25604n4);
            C23995S5.m30325b(this.f77372f, C5550O0.m8151i(aVar3, f10, C21181b.f69004Y, f10, C21181b.f69005Z), c23176q.f77377b, C4303q.m6512k(11), null, c0761p, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n4, 1597440, 0, 262056);
            interfaceC25604n4.mo31810P(825995379);
            Iterator<T> it = this.f77373g.iterator();
            while (it.hasNext()) {
                C23184y.m29480d((C23170k) it.next(), 0.0f, false, false, interfaceC25604n4, 0, 14);
            }
            interfaceC25604n4.mo31804J();
            interfaceC25604n4.mo31831u();
            interfaceC25604n4.mo31831u();
        }
        return Unit.f64582a;
    }
}
