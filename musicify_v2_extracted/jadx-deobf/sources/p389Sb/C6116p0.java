package p389Sb;

import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p418U.InterfaceC6518d;
import p438V0.C6966L;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6116p0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8435a(final InterfaceC6518d interfaceC6518d, final C5948S0 dragDropState, final int i10, InterfaceC4280i interfaceC4280i, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280iM8770b;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(interfaceC6518d, "<this>");
        C19981l.m26525g(dragDropState, "dragDropState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1417707581);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC6518d) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(dragDropState) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        int i13 = i12 | 3072;
        if ((i11 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i13 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            Integer numM8359a = dragDropState.m8359a();
            boolean z10 = numM8359a != null && i10 == numM8359a.intValue();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10) {
                c25613qMo31819i.mo31810P(-361636079);
                InterfaceC4280i interfaceC4280iM16708j = C12960X0.m16708j(aVar);
                c25613qMo31819i.mo31810P(1096715509);
                boolean zMo31797C = c25613qMo31819i.mo31797C(dragDropState);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C6074j0(dragDropState, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM8770b = C6966L.m9336a(interfaceC4280iM16708j, (InterfaceC21233l) objMo31795A);
                c25613qMo31819i.m31917Y(false);
            } else {
                Integer num = (Integer) dragDropState.f20038j.getValue();
                if (num != null && i10 == num.intValue()) {
                    c25613qMo31819i.mo31810P(-361397813);
                    InterfaceC4280i interfaceC4280iM16708j2 = C12960X0.m16708j(aVar);
                    c25613qMo31819i.mo31810P(1096723195);
                    boolean zMo31797C2 = c25613qMo31819i.mo31797C(dragDropState);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C6081k0(dragDropState, 0);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM8770b = C6966L.m9336a(interfaceC4280iM16708j2, (InterfaceC21233l) objMo31795A2);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-361212650);
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM8770b = InterfaceC6518d.m8770b(interfaceC6518d, aVar);
                }
            }
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8770b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c1852h.invoke(Boolean.valueOf(z10), c25613qMo31819i, Integer.valueOf((i13 >> 9) & 112));
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i2 = aVar;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.l0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C1852h c1852h2 = c1852h;
                    C6116p0.m8435a(interfaceC6518d, dragDropState, i10, interfaceC4280i2, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
