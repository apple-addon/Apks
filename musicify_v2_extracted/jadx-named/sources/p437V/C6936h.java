package p437V;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p150H.C1801e1;
import p170I.InterfaceC2164y;
import p212K.C2994a1;
import p212K.InterfaceC2987X0;
import p293O.C4147C;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p377S.C5584e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6936h {
    /* JADX INFO: renamed from: a */
    public static final void m9324a(final InterfaceC6927b.a aVar, final InterfaceC4280i interfaceC4280i, final C6924Z c6924z, final C5559T0 c5559t0, C5584e.m mVar, final C5584e.e eVar, C4147C c4147c, boolean z10, InterfaceC2987X0 interfaceC2987X0, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        C5559T0 c5559t1;
        final C5584e.m mVar2;
        final C4147C c4147c2;
        final boolean z11;
        final InterfaceC2987X0 interfaceC2987X1;
        C5584e.m mVar3;
        C4147C c4147c3;
        InterfaceC2987X0 interfaceC2987X0M4818a;
        int i13;
        boolean z12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2072102870);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c6924z) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c5559t1 = c5559t0;
            i12 |= c25613qMo31819i.mo31809O(c5559t1) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c5559t1 = c5559t0;
        }
        int i14 = i12 | 24576;
        if ((i10 & 196608) == 0) {
            i14 |= ((i11 & 32) == 0 && c25613qMo31819i.mo31809O(mVar)) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i14 |= c25613qMo31819i.mo31809O(eVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i14 |= 4194304;
        }
        int i15 = 100663296 | i14;
        if ((805306368 & i10) == 0) {
            i15 = 369098752 | i14;
        }
        int i16 = c25613qMo31819i.mo31797C(interfaceC21233l) ? 4 : 2;
        if (c25613qMo31819i.mo31829s(i15 & 1, ((306783379 & i15) == 306783378 && (i16 & 3) == 2) ? false : true)) {
            c25613qMo31819i.m31941z0();
            int i17 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i17 == 0 || c25613qMo31819i.m31925g0()) {
                if ((i11 & 32) != 0) {
                    mVar3 = C5584e.f18974c;
                    i15 &= -458753;
                } else {
                    mVar3 = mVar;
                }
                InterfaceC2164y interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c4147c3 = (C4147C) objMo31795A;
                interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                i13 = i15 & (-1908408321);
                z12 = true;
            } else {
                c25613qMo31819i.mo31803I();
                if ((i11 & 32) != 0) {
                    i15 &= -458753;
                }
                int i18 = i15 & (-1908408321);
                c4147c3 = c4147c;
                z12 = z10;
                interfaceC2987X0M4818a = interfaceC2987X0;
                i13 = i18;
                mVar3 = mVar;
            }
            c25613qMo31819i.m31918Z();
            int i19 = (i13 & 14) | ((i13 >> 15) & 112);
            boolean z13 = ((((i19 & 14) ^ 6) > 4 && c25613qMo31819i.mo31809O(aVar)) || (i19 & 6) == 4) | ((((i19 & 112) ^ 48) > 32 && c25613qMo31819i.mo31809O(eVar)) || (i19 & 48) == 32);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6931d(new C6935g(aVar, eVar));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            int i20 = i13 >> 3;
            int i21 = ((i16 << 3) & 112) | ((i13 >> 18) & 14);
            boolean z14 = z12;
            C4147C c4147c4 = c4147c3;
            InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
            C5559T0 c5559t2 = c5559t1;
            C5584e.m mVar4 = mVar3;
            C6903D.m9279a(interfaceC4280i3, c6924z, (InterfaceC6916Q) objMo31795A2, c5559t2, c4147c4, z14, interfaceC2987X0M4818a, mVar4, eVar, interfaceC21233l, c25613qMo31819i, (i20 & 29360128) | (i20 & 14) | 196608 | (i20 & 112) | (i13 & 7168) | (57344 & i13) | ((i13 << 12) & 1879048192), i21);
            mVar2 = mVar4;
            interfaceC2987X1 = interfaceC2987X0M4818a;
            z11 = z14;
            c4147c2 = c4147c4;
        } else {
            c25613qMo31819i.mo31803I();
            mVar2 = mVar;
            c4147c2 = c4147c;
            z11 = z10;
            interfaceC2987X1 = interfaceC2987X0;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: V.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC6927b.a aVar2 = aVar;
                    C5559T0 c5559t3 = c5559t0;
                    C5584e.e eVar2 = eVar;
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    C6936h.m9324a(aVar2, interfaceC4280i, c6924z, c5559t3, mVar2, eVar2, c4147c2, z11, interfaceC2987X1, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
