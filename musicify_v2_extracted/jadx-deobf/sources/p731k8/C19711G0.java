package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15368D0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p170I.C2044B0;
import p195J3.C2533x;
import p212K.C3018i1;
import p212K.C3039p1;
import p214K1.C3076h;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p438V0.C6966L;
import p438V0.InterfaceC6967M;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19711G0 {
    /* JADX INFO: renamed from: a */
    public static final void m26279a(C1852h c1852h, InterfaceC21222a interfaceC21222a, final boolean z10, final InterfaceC21222a interfaceC21222a2, final C4292f c4292f, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21222a interfaceC21222a3;
        final C1852h c1852h2 = c1852h;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1815640313);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c1852h2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c4292f) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a3 = interfaceC21222a;
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            C3039p1 c3039p1M4849b = C3018i1.m4849b(c25613qMo31819i);
            float f10 = C19693A0.f63505a;
            final float fM29859g = 1.0f - C23539j.m29859g(c3039p1M4849b.f9871a.mo31950p() / 120.0f, 0.0f, 1.0f);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "concert_hub_genre_bottom_sheet", c25613qMo31819i);
            if (c4292f != null) {
                interfaceC4280iM19296b = C5589f1.m8197h(interfaceC4280iM19296b, 0.0f, c4292f.f14580a, 1);
            }
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            int i12 = i11;
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14524e);
            c25613qMo31819i.mo31810P(-195970151);
            boolean zMo31814d = c25613qMo31819i.mo31814d(fM29859g);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: k8.E0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.mo9354r(fM29859g);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.genres), C6966L.m9336a(interfaceC4280iMo8226a, (InterfaceC21233l) objMo31795A), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36259m.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 130040);
            c25613qMo31819i = c25613qMo31819i;
            C19843u0.m26327a(C4303q.m6520s(c25613qMo31819i, R.string.clear), false, interfaceC21222a2, C5033b.m7328d(c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f), z10 ? 1.0f : 0.0f), c25613qMo31819i, ((i12 >> 3) & 896) | 48, 0);
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(aVar, c3039p1M4849b, true, true);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM4850c.mo6436d1(new C5642x0(1.0f, false));
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c1852h2 = c1852h;
            C2044B0.m3393g(i12 & 14, c1852h2, c25613qMo31819i, true);
            interfaceC21222a3 = interfaceC21222a;
            C15368D0.m19250a(C4303q.m6520s(c25613qMo31819i, R.string.show_concerts), interfaceC21222a3, c25613qMo31819i, i12 & 112);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a interfaceC21222a4 = interfaceC21222a3;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.F0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h2;
                    InterfaceC21222a interfaceC21222a5 = interfaceC21222a2;
                    C4292f c4292f2 = c4292f;
                    C19711G0.m26279a(c1852h3, interfaceC21222a4, z10, interfaceC21222a5, c4292f2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
