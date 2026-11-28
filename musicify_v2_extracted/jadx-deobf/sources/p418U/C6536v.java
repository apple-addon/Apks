package p418U;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p048C4.C0558f;
import p116F7.C1320c;
import p170I.C2044B0;
import p212K.C3045r1;
import p212K.InterfaceC2987X0;
import p292Nj.InterfaceC4052G;
import p293O.C4147C;
import p293O.EnumC4150D0;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p377S.C5584e;
import p438V0.InterfaceC6963I;
import p457W.C7297K0;
import p457W.C7308U;
import p457W.C7338m;
import p457W.C7345p0;
import p457W.C7365z0;
import p457W.InterfaceC7309V;
import p457W.InterfaceC7343o0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p902ui.C23535f;
import p984z0.C25506A0;
import p984z0.C25538M;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25567a1;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: U.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6536v {
    /* JADX INFO: renamed from: a */
    public static final void m8793a(final InterfaceC4280i interfaceC4280i, final C6509L c6509l, final C5559T0 c5559t0, final boolean z10, final C4147C c4147c, final boolean z11, final InterfaceC2987X0 interfaceC2987X0, C4276e.a aVar, C5584e.m mVar, C4276e.b bVar, C5584e.e eVar, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        C25613q c25613q;
        final C4276e.a aVar2;
        final C5584e.m mVar2;
        final C4276e.b bVar2;
        final C5584e.e eVar2;
        int i15;
        C4276e.a aVar3;
        C4276e.b bVar3;
        C5584e.m mVar3;
        C5584e.e eVar3;
        C25613q c25613q2;
        int i16;
        boolean z12;
        C4276e.a aVar4;
        InterfaceC23824m interfaceC23824m;
        InterfaceC4280i interfaceC4280iM9785a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(924924659);
        if ((i10 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c6509l) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c5559t0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31813c(false) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c4147c) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z11) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC2987X0) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= 33554432;
        }
        int i17 = i12 & 512;
        if (i17 != 0) {
            i13 |= C16311C.ENCODING_PCM_32BIT;
        } else if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c25613qMo31819i.mo31809O(aVar) ? 536870912 : 268435456;
        }
        int i18 = i12 & 1024;
        if (i18 != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = i11 | (c25613qMo31819i.mo31809O(mVar) ? 4 : 2);
        } else {
            i14 = i11;
        }
        int i19 = i12 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i19 != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31809O(bVar) ? 32 : 16;
        }
        int i20 = i14;
        int i21 = i12 & 4096;
        if (i21 != 0) {
            i20 |= C13449BR.showDescription;
        } else if ((i11 & C13449BR.showDescription) == 0) {
            i20 |= c25613qMo31819i.mo31809O(eVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i20 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c25613qMo31819i.mo31829s(i13 & 1, ((306783379 & i13) == 306783378 && (i20 & 1171) == 1170) ? false : true)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i15 = i13 & (-234881025);
                aVar3 = i17 != 0 ? null : aVar;
                C5584e.m mVar4 = i18 != 0 ? null : mVar;
                bVar3 = i19 != 0 ? null : bVar;
                if (i21 != 0) {
                    mVar3 = mVar4;
                    eVar3 = null;
                } else {
                    mVar3 = mVar4;
                    eVar3 = eVar;
                }
            } else {
                c25613qMo31819i.mo31803I();
                i15 = i13 & (-234881025);
                aVar3 = aVar;
                bVar3 = bVar;
                eVar3 = eVar;
                mVar3 = mVar;
            }
            c25613qMo31819i.m31918Z();
            int i22 = i15 >> 3;
            int i23 = i22 & 14;
            int i24 = i23 | ((i20 >> 6) & 112);
            int i25 = i15;
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21233l, c25613qMo31819i);
            int i26 = i20;
            boolean z13 = (((i24 & 14) ^ 6) > 4 && c25613qMo31819i.mo31809O(c6509l)) || (i24 & 6) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z13 || objMo31795A == c26305a) {
                final C6519e c6519e = new C6519e();
                c6519e.f21930a = new C25506A0(Log.LOG_LEVEL_OFF);
                c6519e.f21931b = new C25506A0(Log.LOG_LEVEL_OFF);
                C25567a1 c25567a1 = C25567a1.f87906a;
                final C25538M c25538mM1092g = C0558f.m1092g(new C1320c(interfaceC25623t0M1095j, 1), c25567a1);
                objMo31795A = new C6532r(C0558f.m1092g(new InterfaceC21222a() { // from class: U.q
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C6525k c6525k = (C6525k) c25538mM1092g.getValue();
                        C6509L c6509l2 = c6509l;
                        return new C6530p(c6509l2, c6525k, c6519e, new C7365z0((C23535f) c6509l2.f21877e.f21861e.getValue(), c6525k));
                    }
                }, c25567a1), InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC23824m interfaceC23824m2 = (InterfaceC23824m) objMo31795A;
            int i27 = i25 >> 9;
            int i28 = i23 | (i27 & 112);
            boolean z14 = ((((i28 & 112) ^ 48) > 32 && c25613qMo31819i.mo31813c(z10)) || (i28 & 48) == 32) | ((((i28 & 14) ^ 6) > 4 && c25613qMo31819i.mo31809O(c6509l)) || (i28 & 6) == 4);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z14 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6520f(c6509l, z10);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC7343o0 interfaceC7343o0 = (InterfaceC7343o0) objMo31795A2;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A3 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A3;
            InterfaceC6963I interfaceC6963I = (InterfaceC6963I) c25613qMo31819i.mo31835y(C21471o0.f69650g);
            C7297K0.a aVar5 = ((Boolean) c25613qMo31819i.mo31835y(C21471o0.f69665v)).booleanValue() ? null : C7297K0.f24743a;
            int i29 = i26 << 18;
            int i30 = (i25 & 65520) | (i27 & 3670016) | (i29 & 29360128) | (i29 & 234881024) | ((i26 << 27) & 1879048192);
            boolean zMo31815e = ((((i30 & 112) ^ 48) > 32 && c25613qMo31819i.mo31809O(c6509l)) || (i30 & 48) == 32) | ((((i30 & 896) ^ C13449BR.showDescription) > 256 && c25613qMo31819i.mo31809O(c5559t0)) || (i30 & C13449BR.showDescription) == 256) | ((((i30 & 7168) ^ 3072) > 2048 && c25613qMo31819i.mo31813c(false)) || (i30 & 3072) == 2048) | ((((57344 & i30) ^ 24576) > 16384 && c25613qMo31819i.mo31813c(z10)) || (i30 & 24576) == 16384) | c25613qMo31819i.mo31815e(0) | ((((i30 & 3670016) ^ 1572864) > 1048576 && c25613qMo31819i.mo31809O(aVar3)) || (i30 & 1572864) == 1048576) | ((((i30 & 29360128) ^ 12582912) > 8388608 && c25613qMo31819i.mo31809O(bVar3)) || (i30 & 12582912) == 8388608) | ((((i30 & 234881024) ^ 100663296) > 67108864 && c25613qMo31819i.mo31809O(eVar3)) || (i30 & 100663296) == 67108864) | ((((i30 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) > 536870912 && c25613qMo31819i.mo31809O(mVar3)) || (i30 & C16311C.ENCODING_PCM_32BIT) == 536870912) | c25613qMo31819i.mo31809O(interfaceC6963I) | c25613qMo31819i.mo31809O(aVar5);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A4 == c26305a) {
                c25613q2 = c25613qMo31819i;
                i16 = 4;
                z12 = true;
                aVar4 = aVar3;
                C6535u c6535u = new C6535u(c6509l, z10, c5559t0, interfaceC23824m2, mVar3, eVar3, interfaceC4052G, interfaceC6963I, aVar5, aVar4, bVar3);
                interfaceC23824m = interfaceC23824m2;
                c25613q2.mo31830t(c6535u);
                objMo31795A4 = c6535u;
            } else {
                interfaceC23824m = interfaceC23824m2;
                aVar4 = aVar3;
                c25613q2 = c25613qMo31819i;
                i16 = 4;
                z12 = true;
            }
            InterfaceC7309V interfaceC7309V = (InterfaceC7309V) objMo31795A4;
            EnumC4150D0 enumC4150D0 = z10 ? EnumC4150D0.Vertical : EnumC4150D0.Horizontal;
            if (z11) {
                c25613q2.mo31810P(-2077147368);
                boolean zMo31815e2 = c25613q2.mo31815e(0) | (((((i22 & 14) ^ 6) <= i16 || !c25613q2.mo31809O(c6509l)) && (i22 & 6) != i16) ? false : z12);
                Object objMo31795A5 = c25613q2.mo31795A();
                if (zMo31815e2 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C6521g(c6509l);
                    c25613q2.mo31830t(objMo31795A5);
                }
                interfaceC4280iM9785a = C7338m.m9785a((C6521g) objMo31795A5, c6509l.f21887o, enumC4150D0);
                c25613q2.m31917Y(false);
            } else {
                c25613q2.mo31810P(-2076718545);
                c25613q2.m31917Y(false);
                interfaceC4280iM9785a = InterfaceC4280i.a.f14547a;
            }
            c25613q = c25613q2;
            C7308U.m9769a(interfaceC23824m, C3045r1.m4870a(C7345p0.m9794a(interfaceC4280i.mo6436d1(c6509l.f21884l).mo6436d1(c6509l.f21885m), interfaceC23824m, interfaceC7343o0, enumC4150D0, z11).mo6436d1(interfaceC4280iM9785a).mo6436d1(c6509l.f21886n.f24672k), c6509l, enumC4150D0, interfaceC2987X0, z11, c4147c, c6509l.f21879g, null), c6509l.f21888p, interfaceC7309V, c25613q, 0);
            mVar2 = mVar3;
            aVar2 = aVar4;
            eVar2 = eVar3;
            bVar2 = bVar3;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            aVar2 = aVar;
            mVar2 = mVar;
            bVar2 = bVar;
            eVar2 = eVar;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: U.s
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    int i31 = i12;
                    C6536v.m8793a(interfaceC4280i, c6509l, c5559t0, z10, c4147c, z11, interfaceC2987X0, aVar2, mVar2, bVar2, eVar2, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m, iM16738m2, i31);
                    return Unit.f64582a;
                }
            };
        }
    }
}
