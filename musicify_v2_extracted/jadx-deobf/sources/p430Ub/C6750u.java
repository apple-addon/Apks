package p430Ub;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p212K.C2980U;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p378S0.C5662l;
import p438V0.C6966L;
import p438V0.InterfaceC6991f0;
import p478X0.InterfaceC7568e;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ub.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6750u {
    /* JADX INFO: renamed from: a */
    public static final void m9057a(final InterfaceC4280i interfaceC4280i, final long j10, final InterfaceC6991f0 interfaceC6991f0, final InterfaceC21222a interfaceC21222a, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC4280i.a aVar;
        InterfaceC4280i interfaceC4280iM4801c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1374578953);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280i, interfaceC6991f0);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            if (interfaceC21222a != null) {
                aVar = aVar2;
                interfaceC4280iM4801c = C2980U.m4801c(aVar, false, null, null, interfaceC21222a, 15);
            } else {
                aVar = aVar2;
                interfaceC4280iM4801c = aVar;
            }
            InterfaceC4280i interfaceC4280iM9338c = C6966L.m9338c(interfaceC4280iM5179f.mo6436d1(interfaceC4280iM4801c), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
            c25613qMo31819i.mo31810P(-1570925994);
            boolean z10 = (i12 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: Ub.s
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
                        C19981l.m26525g(drawBehind, "$this$drawBehind");
                        InterfaceC7568e.m10047u1(drawBehind, j10, 0L, 0L, 0.0f, 0, 126);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8256a = C5662l.m8256a(interfaceC4280iM9338c, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8256a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c1852h.invoke(C6966L.m9338c(aVar, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 393215), c25613qMo31819i, Integer.valueOf((i12 >> 9) & 112));
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ub.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC6991f0 interfaceC6991f1 = interfaceC6991f0;
                    C1852h c1852h2 = c1852h;
                    C6750u.m9057a(interfaceC4280i, j10, interfaceC6991f1, interfaceC21222a, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
