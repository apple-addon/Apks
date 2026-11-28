package p648g0;

import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p064Ck.C0699k0;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2967N;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p424U5.C6644e;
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
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25629v0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: g0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18602h {
    /* JADX INFO: renamed from: a */
    public static final void m24733a(InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2064964257);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            m24734b(interfaceC4280i, c1852h, c25613qMo31819i, ((i11 << 3) & 896) | (i11 & 14) | 48);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2967N(interfaceC4280i, c1852h, i10, 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m24734b(final InterfaceC4280i interfaceC4280i, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(771959668);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(null) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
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
                objMo31795A2 = new C18598d(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C25520F.m31681a(C19038j.f60969b.mo31680b(m24735c((InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)), C1853i.m3073c(-291176396, true, new InterfaceC21237p() { // from class: g0.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (objMo31795A3 == InterfaceC25604n.a.f87992a) {
                            objMo31795A3 = new C6644e(interfaceC25623t0, 8);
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
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: g0.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C18602h.m24734b(interfaceC4280i, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C18596b m24735c(InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        View view = (View) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
        boolean zMo31809O = interfaceC25604n.mo31809O(view);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = new C18596b(view, null, interfaceC21222a);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C18596b c18596b = (C18596b) objMo31795A;
        boolean zMo31797C = interfaceC25604n.mo31797C(c18596b);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C0699k0(c18596b, 6);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31750c(c18596b, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        return c18596b;
    }
}
