package p682i0;

import com.apple.android.music.collection.mediaapi.fragment.C10847N0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p457W.C7340n;
import p558b0.C9620N;
import p648g0.C18598d;
import p648g0.C18605k;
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
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25629v0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: i0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19035g {
    /* JADX INFO: renamed from: a */
    public static final void m25254a(final InterfaceC4280i interfaceC4280i, C25551T c25551t, final C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C1852h c1852h2 = C18605k.f59970a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-714464401);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c25551t) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 1171) != 1170)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                C25512C0 c25512c0 = new C25512C0(null, C25629v0.f88111a);
                c25613qMo31819i.mo31830t(c25512c0);
                objMo31795A = c25512c0;
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            final C19031c c19031cM25255b = m25255b(c1852h2, c25613qMo31819i, (i11 >> 6) & 14);
            C25520F.m31681a(c25551t.mo31680b(c19031cM25255b), C1853i.m3073c(274270255, true, new InterfaceC21237p() { // from class: i0.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objMo31795A2 = interfaceC25604n2.mo31795A();
                        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = new C9620N(interfaceC25623t1, 1);
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280i, (InterfaceC21233l) objMo31795A2);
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
                        Object objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (objMo31795A3 == c26305a) {
                            objMo31795A3 = new C18598d(interfaceC25623t1, 1);
                            interfaceC25604n2.mo31830t(objMo31795A3);
                        }
                        c19031cM25255b.m25253b((InterfaceC21222a) objMo31795A3, interfaceC25604n2, 6);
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
            c25550s0M31919a0.f87827d = new C10847N0(interfaceC4280i, c25551t, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C19031c m25255b(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(c1852h)) || (i10 & 6) == 4;
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (z10 || objMo31795A == obj) {
            objMo31795A = new C19031c(c1852h);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C19031c c19031c = (C19031c) objMo31795A;
        boolean zMo31809O = interfaceC25604n.mo31809O(c19031c);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C7340n(c19031c, 11);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31750c(c19031c, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        return c19031c;
    }
}
