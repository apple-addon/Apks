package p920w0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0287J;
import p118F9.C1360f;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2131n;
import p170I.InterfaceC2049E;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p438V0.C6966L;
import p580c9.C10161b;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p963y0.EnumC25222A;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: w0.R4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23987R4 implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23960N4 f80338a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC23960N4 f80339b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23901F1<InterfaceC23960N4> f80340c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f80341d;

    public C23987R4(InterfaceC23960N4 interfaceC23960N4, InterfaceC23960N4 interfaceC23960N5, C23901F1<InterfaceC23960N4> c23901f1, String str) {
        this.f80338a = interfaceC23960N4;
        this.f80339b = interfaceC23960N5;
        this.f80340c = c23901f1;
        this.f80341d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p2 = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(interfaceC21237p2) ? 4 : 2;
        }
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            InterfaceC23960N4 interfaceC23960N4 = this.f80339b;
            final InterfaceC23960N4 interfaceC23960N5 = this.f80338a;
            final boolean zM26521c = C19981l.m26521c(interfaceC23960N5, interfaceC23960N4);
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.FastEffects, interfaceC25604n2);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC23960N5);
            C23901F1<InterfaceC23960N4> c23901f1 = this.f80340c;
            boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(c23901f1);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C10161b(interfaceC23960N5, 4, c23901f1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C2104e.m3484a(!zM26521c ? 1.0f : 0.0f);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            C2098c c2098c = (C2098c) objMo31795A2;
            Boolean boolValueOf = Boolean.valueOf(zM26521c);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(c2098c) | interfaceC25604n2.mo31813c(zM26521c) | interfaceC25604n2.mo31797C(interfaceC2049EM30346b) | interfaceC25604n2.mo31809O(interfaceC21222a);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                C24008U4 c24008u4 = new C24008U4(c2098c, zM26521c, interfaceC2049EM30346b, interfaceC21222a, null);
                interfaceC25604n2.mo31830t(c24008u4);
                objMo31795A3 = c24008u4;
            }
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
            C2131n<T, V> c2131n = c2098c.f6782c;
            InterfaceC2049E interfaceC2049EM30346b2 = C24006U2.m30346b(EnumC25222A.FastSpatial, interfaceC25604n2);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = C2104e.m3484a(zM26521c ? 0.8f : 1.0f);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            C2098c c2098c2 = (C2098c) objMo31795A4;
            Boolean boolValueOf2 = Boolean.valueOf(zM26521c);
            boolean zMo31797C3 = interfaceC25604n2.mo31797C(c2098c2) | interfaceC25604n2.mo31813c(zM26521c) | interfaceC25604n2.mo31797C(interfaceC2049EM30346b2);
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            if (zMo31797C3 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C24015V4(c2098c2, zM26521c, interfaceC2049EM30346b2, null);
                interfaceC25604n2.mo31830t(objMo31795A5);
            }
            C25555V.m31754g(boolValueOf2, (InterfaceC21237p) objMo31795A5, interfaceC25604n2);
            C2131n<T, V> c2131n2 = c2098c2.f6782c;
            InterfaceC4280i interfaceC4280iM9337b = C6966L.m9337b(InterfaceC4280i.a.f14547a, ((Number) c2131n2.f6868b.getValue()).floatValue(), ((Number) c2131n2.f6868b.getValue()).floatValue(), ((Number) c2131n.f6868b.getValue()).floatValue(), 0.0f, null, 131064);
            boolean zMo31813c = interfaceC25604n2.mo31813c(zM26521c) | interfaceC25604n2.mo31809O(interfaceC23960N5);
            final String str = this.f80341d;
            boolean zMo31809O2 = zMo31813c | interfaceC25604n2.mo31809O(str);
            Object objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A6 == c26305a) {
                objMo31795A6 = new InterfaceC21233l() { // from class: w0.Q4
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                        if (zM26521c) {
                            C24249H.m30471k(interfaceC24253L, 0);
                        }
                        C0287J c0287j = new C0287J(interfaceC23960N5, 12);
                        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                        interfaceC24253L.mo11527d(C24275p.f81999v, new C24260a(null, c0287j));
                        C24249H.m30472l(str, interfaceC24253L);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A6);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM9337b, false, (InterfaceC21233l) objMo31795A6);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC21237p2.invoke(interfaceC25604n2, Integer.valueOf(iIntValue & 14));
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
