package p648g0;

import kotlin.Unit;
import p134G4.C1521c;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p379S1.C5695T;
import p424U5.C6623G;
import p581cb.C10223b1;
import p682i0.C19031c;
import p682i0.C19035g;
import p682i0.C19038j;
import p757m1.C20534n0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.C25629v0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: g0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18615u {
    /* JADX INFO: renamed from: a */
    public static final void m24740a(final InterfaceC4280i interfaceC4280i, final C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(790527681);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25512C0 c25512c0 = new C25512C0(null, C25629v0.f88111a);
                c25613qMo31819i.mo31830t(c25512c0);
                objMo31795A = c25512c0;
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C18613s(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            C5695T c5695t = C18609o.f59981a;
            final C19031c c19031cM25255b = C19035g.m25255b(C18605k.f59971b, c25613qMo31819i, 6);
            C25520F.m31682b(new C25545P0[]{C19038j.f60969b.mo31680b(C18602h.m24735c(interfaceC21222a, c25613qMo31819i, 2)), C19038j.f60968a.mo31680b(c19031cM25255b)}, C1853i.m3073c(1070596993, true, new InterfaceC21237p() { // from class: g0.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (objMo31795A3 == InterfaceC25604n.a.f87992a) {
                            objMo31795A3 = new C6623G(interfaceC25623t0, 8);
                            interfaceC25604n2.mo31830t(objMo31795A3);
                        }
                        InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280i, (InterfaceC21233l) objMo31795A3);
                        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM27074a, interfaceC25604n2);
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
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        c1852h.invoke(interfaceC25604n2, 0);
                        c19031cM25255b.m25253b(interfaceC21222a, interfaceC25604n2, 6);
                        interfaceC25604n2.mo31831u();
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, 56);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10223b1(interfaceC4280i, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m24741b(InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(155925518);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            boolean z10 = c25613qMo31819i.mo31835y(C19038j.f60968a) != null;
            boolean z11 = c25613qMo31819i.mo31835y(C19038j.f60969b) != null;
            if (z10 && z11) {
                c25613qMo31819i.mo31810P(-1977187922);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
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
                C1521c.m2625e((i11 >> 3) & 14, c1852h, c25613qMo31819i, true, false);
            } else if (z10) {
                c25613qMo31819i.mo31810P(-1976997706);
                C18602h.m24733a(interfaceC4280i, c1852h, c25613qMo31819i, i11 & 126);
                c25613qMo31819i.m31917Y(false);
            } else if (z11) {
                c25613qMo31819i.mo31810P(-1976846922);
                C18609o.m24739d(interfaceC4280i, c1852h, c25613qMo31819i, i11 & 126);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1976716505);
                m24740a(interfaceC4280i, c1852h, c25613qMo31819i, i11 & 126);
                c25613qMo31819i.m31917Y(false);
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C18612r(interfaceC4280i, c1852h, i10, 0);
        }
    }
}
