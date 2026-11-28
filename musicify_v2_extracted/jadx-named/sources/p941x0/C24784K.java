package p941x0;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13604K0;
import com.apple.mediaservices.amsuikit.pageview.sheets.C16083h;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0310d0;
import p048C4.C0558f;
import p064Ck.C0674W;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5605l;
import p379S1.C5695T;
import p379S1.C5708k;
import p398T0.C6241e;
import p649g1.C18625e;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C24076d6;
import p920w0.C24116i6;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: x0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24784K {
    /* JADX INFO: renamed from: a */
    public static final void m30860a(final C24076d6 c24076d6, final C1852h c1852h, final C24116i6 c24116i6, final C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC25623t0 interfaceC25623t0;
        boolean z10;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1221877520);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c24076d6) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(c24116i6) : c25613qMo31819i.mo31797C(c24116i6) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c25613qMo31819i.mo31813c(false) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(true) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 67108864 : 33554432;
        }
        int i12 = i11;
        if (c25613qMo31819i.mo31829s(i12 & 1, (38347923 & i12) != 38347922)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A2;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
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
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            if (c24116i6.m30380b()) {
                c25613qMo31819i.mo31810P(-1891243071);
                interfaceC25623t0 = interfaceC25623t1;
                m30861b(c24076d6, c24116i6, interfaceC4052G, false, interfaceC25623t0, c1852h, c25613qMo31819i, (i12 & 14) | 196608 | ((i12 >> 3) & 112) | ((i12 >> 6) & 896) | ((i12 << 15) & 3670016));
                z10 = false;
                c25613qMo31819i.m31917Y(false);
            } else {
                interfaceC25623t0 = interfaceC25623t1;
                z10 = false;
                c25613qMo31819i.mo31810P(-1890863476);
                c25613qMo31819i.m31917Y(false);
            }
            m30862c(c24116i6, interfaceC25623t0, c1852h2, c25613qMo31819i, ((i12 >> 18) & 14) | C13449BR.showDescription | ((i12 >> 3) & 112) | ((i12 >> 12) & 7168) | (57344 & (i12 << 3)) | ((i12 >> 9) & 458752));
            c25613qMo31819i.m31917Y(true);
            boolean z11 = ((i12 & 896) == 256 || ((i12 & 512) != 0 && c25613qMo31819i.mo31797C(c24116i6))) ? true : z10;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0674W(c24116i6, 8);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C25555V.m31750c(c24116i6, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: x0.A
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C24784K.m30860a(c24076d6, c1852h3, c24116i6, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30861b(C24076d6 c24076d6, final C24116i6 c24116i6, final InterfaceC4052G interfaceC4052G, final boolean z10, final InterfaceC25623t0 interfaceC25623t0, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C24076d6 c24076d7;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1413720282);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c24076d6) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(c24116i6) : c25613qMo31819i.mo31797C(c24116i6) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(null) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC4052G) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC25623t0) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 1048576 : 524288;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (599187 & i11) != 599186)) {
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.tooltip_description);
            boolean zMo31797C = ((i11 & 112) == 32 || ((i11 & 64) != 0 && c25613qMo31819i.mo31797C(c24116i6))) | ((i11 & 896) == 256) | c25613qMo31819i.mo31797C(interfaceC4052G) | ((458752 & i11) == 131072);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C13604K0(c24116i6, interfaceC4052G, interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c24076d7 = c24076d6;
            C5708k.m8288a(c24076d7, (InterfaceC21222a) objMo31795A, new C5695T(z10, 14), C1853i.m3073c(-1287705660, true, new C24772E(strM6520s, c1852h), c25613qMo31819i), c25613qMo31819i, (i11 & 14) | 3072, 0);
        } else {
            c24076d7 = c24076d6;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C24076d6 c24076d8 = c24076d7;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: x0.B
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C24784K.m30861b(c24076d8, c24116i6, interfaceC4052G, z10, interfaceC25623t0, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30862c(C24116i6 c24116i6, InterfaceC25623t0 interfaceC25623t0, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1873232064);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31813c(true) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(c24116i6) : c25613qMo31819i.mo31797C(c24116i6) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC25623t0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(false) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (74899 & i11) != 74898)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            InterfaceC4280i interfaceC4280iM24760b = C18625e.m24760b(C6241e.m8546a(C19051M.m25265b(C19051M.m25265b(aVar, c24116i6, new C24776G(c24116i6)), c24116i6, new C24778H(c24116i6)).mo6436d1(new C24820k0(new C24849z(C4303q.m6520s(c25613qMo31819i, R.string.tooltip_label), interfaceC4052G, c24116i6))), new C0310d0(interfaceC4052G, 6, c24116i6)), new C24782J(c24116i6, interfaceC25623t0));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM24760b, c25613qMo31819i);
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
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C2044B0.m3393g((i11 >> 15) & 14, c1852h, c25613qMo31819i, true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16083h(c24116i6, interfaceC25623t0, c1852h, i10);
        }
    }
}
