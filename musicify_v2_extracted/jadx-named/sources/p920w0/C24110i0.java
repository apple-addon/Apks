package p920w0;

import com.google.firebase.messaging.Constants;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p150H.C1771S;
import p150H.C1824p0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.InterfaceC2049E;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p757m1.C20464D;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p963y0.EnumC25222A;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24110i0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f81019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5559T0 f81020b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f81021c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f81022d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f81023e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f81024f;

    public C24110i0(float f10, C5559T0 c5559t0, C1852h c1852h, long j10, C1852h c1852h2, long j11) {
        this.f81019a = f10;
        this.f81020b = c5559t0;
        this.f81021c = c1852h;
        this.f81022d = j10;
        this.f81023e = c1852h2;
        this.f81024f = j11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.SlowEffects, interfaceC25604n2);
            InterfaceC2049E interfaceC2049EM30346b2 = C24006U2.m30346b(EnumC25222A.FastEffects, interfaceC25604n2);
            InterfaceC2049E interfaceC2049EM30346b3 = C24006U2.m30346b(EnumC25222A.FastSpatial, interfaceC25604n2);
            InterfaceC2049E interfaceC2049EM30346b4 = C24006U2.m30346b(EnumC25222A.DefaultEffects, interfaceC25604n2);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(C5589f1.m8191b(aVar, 0.0f, this.f81019a, 1), this.f81020b);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C24150n0();
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C24150n0 c24150n0 = (C24150n0) objMo31795A;
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n2);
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
            C25528H1.m31692c(c24150n0, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            InterfaceC4280i interfaceC4280iM27011b = C20464D.m27011b(aVar, "leadingIcon");
            C1852h c1852h = this.f81021c;
            boolean z10 = c1852h != null;
            C4276e.a aVar3 = InterfaceC4274c.a.f14532m;
            C1771S.m2999d(z10, interfaceC4280iM27011b, C1824p0.m3039b(interfaceC2049EM30346b3, aVar3, 12).m2991b(C1824p0.m3042e(interfaceC2049EM30346b, 2)), C1824p0.m3046i(interfaceC2049EM30346b4, aVar3, 12).m2993b(C1824p0.m3043f(interfaceC2049EM30346b2, 2)), null, C1853i.m3073c(687705959, true, new C24094g0(this.f81022d, c1852h), interfaceC25604n2), interfaceC25604n2, 196656, 16);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C20464D.m27011b(aVar, Constants.ScionAnalytics.PARAM_LABEL), C24134l0.f81145a, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iM31805K2 = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K2))) {
                C1360f.m2288d(iM31805K2, interfaceC25604n2, iM31805K2, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            this.f81023e.invoke(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
            InterfaceC4280i interfaceC4280iM27011b2 = C20464D.m27011b(aVar, "trailingIcon");
            C4276e.a aVar4 = InterfaceC4274c.a.f14534o;
            C1771S.m2999d(false, interfaceC4280iM27011b2, C1824p0.m3039b(interfaceC2049EM30346b3, aVar4, 12).m2991b(C1824p0.m3042e(interfaceC2049EM30346b, 2)), C1824p0.m3046i(interfaceC2049EM30346b4, aVar4, 12).m2993b(C1824p0.m3043f(interfaceC2049EM30346b2, 2)), null, C1853i.m3073c(1905252304, true, new C24102h0(), interfaceC25604n2), interfaceC25604n2, 196656, 16);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
