package p437V;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p170I.C2044B0;
import p212K.C3045r1;
import p212K.InterfaceC2987X0;
import p292Nj.InterfaceC4052G;
import p293O.C4147C;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p377S.C5584e;
import p438V0.InterfaceC6963I;
import p457W.C7297K0;
import p457W.C7308U;
import p457W.C7338m;
import p457W.C7345p0;
import p457W.InterfaceC7309V;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25567a1;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: V.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6903D {
    /* JADX INFO: renamed from: a */
    public static final void m9279a(final InterfaceC4280i interfaceC4280i, C6924Z c6924z, final InterfaceC6916Q interfaceC6916Q, final C5559T0 c5559t0, final C4147C c4147c, final boolean z10, final InterfaceC2987X0 interfaceC2987X0, final C5584e.m mVar, final C5584e.e eVar, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        C25613q c25613q;
        final C6924Z c6924z2;
        C25613q c25613q2;
        int i14;
        boolean z11;
        C6924Z c6924z3;
        InterfaceC23824m interfaceC23824m;
        InterfaceC4280i interfaceC4280iM9785a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(708740370);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c6924z) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(interfaceC6916Q) : c25613qMo31819i.mo31797C(interfaceC6916Q) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c5559t0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31813c(false) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c25613qMo31819i.mo31813c(true) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c4147c) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC2987X0) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31809O(mVar) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c25613qMo31819i.mo31809O(eVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 19) == 18) ? false : true)) {
            c25613qMo31819i.m31941z0();
            int i15 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i15 != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            int i16 = i12 >> 3;
            int i17 = i16 & 14;
            int i18 = i17 | (i13 & 112);
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21233l, c25613qMo31819i);
            int i19 = i12;
            boolean z12 = (((i18 & 14) ^ 6) > 4 && c25613qMo31819i.mo31809O(c6924z)) || (i18 & 6) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == c26305a) {
                C25567a1 c25567a1 = C25567a1.f87906a;
                objMo31795A = new C6949u(C0558f.m1092g(new C6948t(C0558f.m1092g(new C6947s(interfaceC25623t0M1095j, 0), c25567a1), 0, c6924z), c25567a1), InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC23824m interfaceC23824m2 = (InterfaceC23824m) objMo31795A;
            int i20 = i17 | ((i19 >> 9) & 112);
            boolean z13 = ((((i20 & 112) ^ 48) > 32 && c25613qMo31819i.mo31813c(false)) || (i20 & 48) == 32) | ((((i20 & 14) ^ 6) > 4 && c25613qMo31819i.mo31809O(c6924z)) || (i20 & 6) == 4);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6932d0(c6924z);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C6932d0 c6932d0 = (C6932d0) objMo31795A2;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A3 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A3;
            InterfaceC6963I interfaceC6963I = (InterfaceC6963I) c25613qMo31819i.mo31835y(C21471o0.f69650g);
            int i21 = (i19 & 524272) | ((i13 << 18) & 3670016) | ((i19 >> 6) & 29360128);
            C7297K0.a aVar = !((Boolean) c25613qMo31819i.mo31835y(C21471o0.f69665v)).booleanValue() ? C7297K0.f24743a : null;
            boolean zMo31809O = ((((i21 & 896) ^ C13449BR.showDescription) > 256 && c25613qMo31819i.mo31809O(interfaceC6916Q)) || (i21 & C13449BR.showDescription) == 256) | ((((i21 & 112) ^ 48) > 32 && c25613qMo31819i.mo31809O(c6924z)) || (i21 & 48) == 32) | ((((i21 & 7168) ^ 3072) > 2048 && c25613qMo31819i.mo31809O(c5559t0)) || (i21 & 3072) == 2048) | ((((57344 & i21) ^ 24576) > 16384 && c25613qMo31819i.mo31813c(false)) || (i21 & 24576) == 16384) | ((((458752 & i21) ^ 196608) > 131072 && c25613qMo31819i.mo31813c(true)) || (i21 & 196608) == 131072) | ((((i21 & 3670016) ^ 1572864) > 1048576 && c25613qMo31819i.mo31809O(eVar)) || (i21 & 1572864) == 1048576) | ((((i21 & 29360128) ^ 12582912) > 8388608 && c25613qMo31819i.mo31809O(mVar)) || (i21 & 12582912) == 8388608) | c25613qMo31819i.mo31809O(interfaceC6963I);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a) {
                c25613q2 = c25613qMo31819i;
                i14 = 4;
                z11 = true;
                c6924z3 = c6924z;
                C6902C c6902c = new C6902C(c6924z3, c5559t0, interfaceC23824m2, interfaceC6916Q, mVar, eVar, interfaceC4052G, interfaceC6963I, aVar);
                interfaceC23824m = interfaceC23824m2;
                c25613q2.mo31830t(c6902c);
                objMo31795A4 = c6902c;
            } else {
                c6924z3 = c6924z;
                c25613q2 = c25613qMo31819i;
                interfaceC23824m = interfaceC23824m2;
                i14 = 4;
                z11 = true;
            }
            InterfaceC7309V interfaceC7309V = (InterfaceC7309V) objMo31795A4;
            EnumC4150D0 enumC4150D0 = EnumC4150D0.Vertical;
            if (z10) {
                c25613q2.mo31810P(27281635);
                if (((i17 ^ 6) <= i14 || !c25613q2.mo31809O(c6924z3)) && (i16 & 6) != i14) {
                    z11 = false;
                }
                Object objMo31795A5 = c25613q2.mo31795A();
                if (z11 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C6933e(c6924z3);
                    c25613q2.mo31830t(objMo31795A5);
                }
                interfaceC4280iM9785a = C7338m.m9785a((C6933e) objMo31795A5, c6924z3.f23389n, enumC4150D0);
                c25613q2.m31917Y(false);
            } else {
                c25613q2.mo31810P(27577840);
                c25613q2.m31917Y(false);
                interfaceC4280iM9785a = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280iM4870a = C3045r1.m4870a(C7345p0.m9794a(interfaceC4280i.mo6436d1(c6924z3.f23386k).mo6436d1(c6924z3.f23387l), interfaceC23824m, c6932d0, enumC4150D0, z10).mo6436d1(interfaceC4280iM9785a).mo6436d1(c6924z3.f23388m.f24672k), c6924z3, enumC4150D0, interfaceC2987X0, z10, c4147c, c6924z3.f23381f, null);
            c6924z2 = c6924z3;
            C25613q c25613q3 = c25613q2;
            C7308U.m9769a(interfaceC23824m, interfaceC4280iM4870a, c6924z2.f23390o, interfaceC7309V, c25613q3, 0);
            c25613q = c25613q3;
        } else {
            c25613q = c25613qMo31819i;
            c6924z2 = c6924z;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: V.y
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C5559T0 c5559t1 = c5559t0;
                    C5584e.e eVar2 = eVar;
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    C6903D.m9279a(interfaceC4280i, c6924z2, interfaceC6916Q, c5559t1, c4147c, z10, interfaceC2987X0, mVar, eVar2, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }
}
