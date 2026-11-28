package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p195J3.C2533x;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p478X0.InterfaceC7568e;
import p568bc.C9927l;
import p757m1.C20464D;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p970y7.C25296G;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.I5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5884I5 {
    /* JADX INFO: renamed from: a */
    public static final void m8337a(final InterfaceC4280i interfaceC4280i, final float f10, final long j10, final long j11, final float f11, float f12, final InterfaceC5828A5 interfaceC5828A5, final C1852h c1852h, C1852h c1852h2, C1852h c1852h3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        float f13;
        C1852h c1852h4;
        C1852h c1852h5;
        final float f14;
        final C1852h c1852h6;
        final C1852h c1852h7;
        C25613q c25613q;
        C1852h c1852h8 = c1852h2;
        C1852h c1852h9 = c1852h3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-467430242);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11 | 196608;
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC5828A5) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h8) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h9) ? 536870912 : 268435456;
        }
        if ((306783379 & i12) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f14 = f12;
            c25613q = c25613qMo31819i;
            c1852h7 = c1852h8;
            c1852h6 = c1852h9;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                f13 = C25296G.f86801i;
            } else {
                c25613qMo31819i.mo31803I();
                f13 = f12;
            }
            c25613qMo31819i.m31918Z();
            float f15 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b;
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8194e(interfaceC4280i, 1.0f), f10, 0.0f, 2);
            c25613qMo31819i.mo31810P(778323550);
            boolean z10 = (i12 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            boolean z11 = z10;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11 || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.C5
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
            InterfaceC4280i interfaceC4280iM8256a = C5662l.m8256a(interfaceC4280iM8197h, (InterfaceC21233l) objMo31795A);
            c25613qMo31819i.mo31810P(778355401);
            boolean zMo31814d = c25613qMo31819i.mo31814d(f15) | ((3670016 & i12) == 1048576) | ((458752 & i12) == 131072);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A2 == c26305a) {
                objMo31795A2 = new C5877H5(f15, interfaceC5828A5, f13);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8256a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            int i13 = i12;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C20464D.m27011b(aVar2, EnumC5905L5.Leading), 0.0f, f11, 1);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            float f16 = f13;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1307467143);
            if (c1852h != null) {
                c1852h.invoke(c25613qMo31819i, Integer.valueOf((i13 >> 21) & 14));
                Unit unit = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C20464D.m27011b(aVar2, EnumC5905L5.Main), 0.0f, f11, 1);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1307471783);
            if (c1852h2 == null) {
                c1852h4 = c1852h2;
            } else {
                C1852h c1852h10 = c1852h2;
                c1852h10.invoke(c25613qMo31819i, Integer.valueOf((i13 >> 24) & 14));
                Unit unit2 = Unit.f64582a;
                c1852h4 = c1852h10;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iM8150h3 = C5550O0.m8150h(C20464D.m27011b(aVar2, EnumC5905L5.Trailing), 0.0f, f11, 1);
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, false);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h3, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1307476679);
            if (c1852h3 == null) {
                c1852h5 = c1852h3;
            } else {
                C1852h c1852h11 = c1852h3;
                c1852h11.invoke(c25613qMo31819i, Integer.valueOf((i13 >> 27) & 14));
                Unit unit3 = Unit.f64582a;
                c1852h5 = c1852h11;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            C23880C1.m30274a(C20464D.m27011b(aVar2, EnumC5905L5.Divider), f16, j11, c25613qMo31819i, ((i13 >> 12) & 112) | 6 | ((i13 >> 3) & 896), 0);
            C25613q c25613q2 = c25613qMo31819i;
            c25613q2.m31917Y(true);
            f14 = f16;
            c25613q = c25613q2;
            c1852h7 = c1852h4;
            c1852h6 = c1852h5;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.D5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h12 = c1852h7;
                    C1852h c1852h13 = c1852h6;
                    C5884I5.m8337a(interfaceC4280i, f10, j10, j11, f11, f14, interfaceC5828A5, c1852h, c1852h12, c1852h13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
