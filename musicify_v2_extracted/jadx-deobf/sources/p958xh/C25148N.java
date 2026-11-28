package p958xh;

import com.apple.android.music.common.C11910g0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.InterfaceC4052G;
import p293O.C4195a0;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p377S.C5589f1;
import p438V0.InterfaceC6991f0;
import p663h1.C18866f;
import p663h1.InterfaceC18861a;
import p757m1.C20479K0;
import p757m1.C20542r0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p920w0.C23864A;
import p920w0.C24022W4;
import p920w0.C24074d4;
import p920w0.C24147m5;
import p920w0.C24173q0;
import p963y0.C25233L;
import p984z0.C25529I;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25148N {
    /* JADX INFO: renamed from: a */
    public static final void m31283a(C25150P scaffoldState, C1852h c1852h, InterfaceC4280i interfaceC4280i, float f10, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, float f11, float f12, C1852h c1852h2, boolean z10, C1852h c1852h3, C1852h c1852h4, long j12, long j13, C1852h c1852h5, InterfaceC25604n interfaceC25604n, int i10, int i11, int i12) {
        int i13;
        C1852h c1852h6;
        boolean z11;
        InterfaceC4280i interfaceC4280i2;
        C1852h c1852h7;
        int i14;
        int i15;
        float f13;
        long jM30423b;
        float f14;
        C1852h c1852h8;
        InterfaceC6991f0 interfaceC6991f1;
        InterfaceC4280i interfaceC4280i3;
        C1852h c1852h9;
        boolean z12;
        long j14;
        float f15;
        int i16;
        int i17;
        C1852h c1852h10;
        C25150P c25150p;
        InterfaceC4280i interfaceC4280i4;
        C1852h c1852h11;
        long j15;
        C25613q c25613q;
        float f16;
        InterfaceC6991f0 interfaceC6991f2;
        float f17;
        long j16;
        float f18;
        boolean z13;
        C19981l.m26525g(scaffoldState, "scaffoldState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1272353653);
        if ((i10 & 14) == 0) {
            i13 = (c25613qMo31819i.mo31809O(scaffoldState) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 112) == 0) {
            c1852h6 = c1852h;
            i13 |= c25613qMo31819i.mo31797C(c1852h6) ? 32 : 16;
        } else {
            c1852h6 = c1852h;
        }
        int i18 = 4 & i12;
        if (i18 != 0) {
            i13 |= C13449BR.showDescription;
            interfaceC4280i2 = interfaceC4280i;
            z11 = true;
        } else {
            z11 = true;
            if ((i10 & 896) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i13 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            } else {
                interfaceC4280i2 = interfaceC4280i;
            }
        }
        if ((i10 & 7168) == 0) {
            i13 |= 1024;
        }
        if ((i10 & 57344) == 0) {
            i13 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i19 = i10 & 458752;
        int i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i19 == 0) {
            i13 |= c25613qMo31819i.mo31816f(j10) ? 131072 : 65536;
        }
        if ((i10 & 3670016) == 0) {
            i13 |= 524288;
        }
        if ((i10 & 29360128) == 0) {
            i13 |= 4194304;
        }
        if ((i10 & 234881024) == 0) {
            i13 |= 33554432;
        }
        if ((i10 & 1879048192) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h2) ? 536870912 : 268435456;
        }
        int i21 = i11 | 6;
        int i22 = i12 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i22 != 0) {
            i21 = i11 | 54;
            c1852h7 = c1852h3;
        } else {
            c1852h7 = c1852h3;
            if ((i11 & 112) == 0) {
                i21 |= c25613qMo31819i.mo31797C(c1852h7) ? 32 : 16;
            }
        }
        int i23 = i21 | C13449BR.showDescription;
        if ((i11 & 7168) == 0) {
            i14 = i23 | (c25613qMo31819i.mo31816f(j12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        } else {
            i14 = i23;
        }
        if ((i11 & 57344) == 0) {
            i14 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i24 = i14;
        if ((i11 & 458752) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h5)) {
                i20 = 131072;
            }
            i15 = i24 | i20;
        } else {
            i15 = i24;
        }
        if ((i13 & 1533916891) == 306783378 && (i15 & 374491) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25150p = scaffoldState;
            interfaceC6991f2 = interfaceC6991f0;
            f18 = f12;
            z13 = z10;
            c1852h10 = c1852h4;
            j15 = j13;
            c1852h11 = c1852h7;
            interfaceC4280i4 = interfaceC4280i2;
            c25613q = c25613qMo31819i;
            f16 = f10;
            j16 = j11;
            f17 = f11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if (i18 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                float f19 = C23864A.f79702c;
                C23864A c23864a = C23864A.f79700a;
                InterfaceC6991f0 interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                long jM30423b2 = C24173q0.m30423b(j10, c25613qMo31819i);
                f13 = C23864A.f79701b;
                int i25 = (-267975681) & i13;
                if (i22 != 0) {
                    c1852h7 = null;
                }
                C1852h c1852h12 = C25157X.f85848a;
                jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                int i26 = i15 & (-57345);
                f14 = f19;
                c1852h8 = c1852h7;
                interfaceC6991f1 = interfaceC6991f0M30368b;
                interfaceC4280i3 = interfaceC4280i2;
                c1852h9 = c1852h12;
                z12 = z11;
                j14 = jM30423b2;
                f15 = f13;
                i16 = i25;
                i17 = i26;
            } else {
                c25613qMo31819i.mo31803I();
                int i27 = i13 & (-267975681);
                f14 = f10;
                interfaceC6991f1 = interfaceC6991f0;
                f13 = f11;
                f15 = f12;
                jM30423b = j13;
                i16 = i27;
                i17 = i15 & (-57345);
                c1852h8 = c1852h7;
                interfaceC4280i3 = interfaceC4280i2;
                j14 = j11;
                z12 = z10;
                c1852h9 = c1852h4;
            }
            c25613qMo31819i.m31918Z();
            c1852h10 = c1852h9;
            C25183w c25183w = new C25183w(scaffoldState, (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h), f14, z12, interfaceC6991f1, j10, j14, f13, f15, c1852h2, c1852h6);
            c25150p = scaffoldState;
            float f20 = f14;
            boolean z14 = z12;
            InterfaceC6991f0 interfaceC6991f3 = interfaceC6991f1;
            long j17 = j14;
            float f21 = f15;
            C1852h c1852hM3072b = C1853i.m3072b(c25613qMo31819i, -1561972662, c25183w);
            C1852h c1852hM3072b2 = C1853i.m3072b(c25613qMo31819i, -644643664, new C25184x(c1852h10, c25150p));
            c25613qMo31819i.mo31836z(-1811412627);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c25150p);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C11910g0(c25150p, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
            C1852h c1852h13 = c1852h8;
            long j18 = jM30423b;
            m31284b(interfaceC4280i5, c1852h13, c1852h5, c1852hM3072b, c1852hM3072b2, (InterfaceC21222a) objMo31795A, j12, j18, c25613qMo31819i, ((i16 >> 6) & 14) | 27648 | (i17 & 112) | ((i17 >> 9) & 896) | ((i17 << 9) & 3670016));
            interfaceC4280i4 = interfaceC4280i5;
            c1852h11 = c1852h13;
            j15 = j18;
            c25613q = c25613qMo31819i;
            f16 = f20;
            interfaceC6991f2 = interfaceC6991f3;
            f17 = f13;
            j16 = j17;
            f18 = f21;
            z13 = z14;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C25185y(c25150p, c1852h, interfaceC4280i4, f16, interfaceC6991f2, j10, j16, f17, f18, c1852h2, z13, c1852h11, c1852h10, j12, j15, c1852h5, i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m31284b(InterfaceC4280i modifier, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, InterfaceC21222a sheetOffset, long j10, long j11, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(sheetOffset, "sheetOffset");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(268160570);
        if ((i10 & 14) == 0) {
            i11 = (c25613qMo31819i.mo31809O(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 256 : 128;
        }
        if ((i10 & 7168) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((57344 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h4) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((458752 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(sheetOffset) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((3670016 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 1048576 : 524288;
        }
        if ((29360128 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? 8388608 : 4194304;
        }
        if ((i11 & 23967451) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            c25613qMo31819i.mo31836z(-1811410695);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c1852h3) | c25613qMo31819i.mo31797C(c1852h) | c25613qMo31819i.mo31809O(modifier) | c25613qMo31819i.mo31816f(j10) | c25613qMo31819i.mo31816f(j11) | c25613qMo31819i.mo31797C(c1852h2) | c25613qMo31819i.mo31809O(interfaceC4289c) | c25613qMo31819i.mo31797C(c1852h4) | c25613qMo31819i.mo31797C(sheetOffset);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                C25138D c25138d = new C25138D(c1852h, c1852h4, c1852h3, modifier, j10, j11, c1852h2, interfaceC4289c, sheetOffset);
                c25613qMo31819i.mo31830t(c25138d);
                objMo31795A = c25138d;
            }
            c25613qMo31819i.m31917Y(false);
            C20479K0.m27022a(null, (InterfaceC21237p) objMo31795A, c25613qMo31819i, 0, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C25139E(modifier, c1852h, c1852h2, c1852h3, c1852h4, sheetOffset, j10, j11, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m31285c(C25151Q state, InterfaceC21233l calculateAnchors, float f10, boolean z10, InterfaceC6991f0 shape, long j10, long j11, float f11, float f12, C1852h c1852h, C1852h c1852h2, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(calculateAnchors, "calculateAnchors");
        C19981l.m26525g(shape, "shape");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1298944552);
        int i11 = i10 | (c25613qMo31819i.mo31809O(state) ? 4 : 2) | (c25613qMo31819i.mo31797C(calculateAnchors) ? 32 : 16) | (c25613qMo31819i.mo31814d(f10) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(shape) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31816f(j10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31816f(j11) ? 1048576 : 524288) | (c25613qMo31819i.mo31814d(f11) ? 8388608 : 4194304) | (c25613qMo31819i.mo31814d(f12) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(c1852h) ? 536870912 : 268435456);
        char c10 = c25613qMo31819i.mo31797C(c1852h2) ? (char) 4 : (char) 2;
        if ((i11 & 1533916891) == 306783378 && (c10 & 11) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31836z(773894976);
            c25613qMo31819i.mo31836z(-492369756);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = new C25529I(new C25579e1(c25613qMo31819i.mo31826p()));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4052G interfaceC4052G = ((C25529I) objMo31795A).f87793a;
            c25613qMo31819i.m31917Y(false);
            EnumC4150D0 orientation = EnumC4150D0.Vertical;
            C25555V.m31750c(state, new C25142H(interfaceC4052G, calculateAnchors, state), c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, f10, 1), 1.0f);
            c25613qMo31819i.mo31836z(1157296644);
            boolean zMo31809O = c25613qMo31819i.mo31809O(state);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            C25175o<T> draggableState = state.f85825a;
            if (zMo31809O || objMo31795A2 == c26305a) {
                C25144J c25144j = new C25144J(interfaceC4052G, state);
                C19981l.m26525g(draggableState, "draggableState");
                C19981l.m26525g(orientation, "orientation");
                objMo31795A2 = new C25179s(draggableState, c25144j, orientation);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM25102a = C18866f.m25102a(interfaceC4280iM8194e, (InterfaceC18861a) objMo31795A2, null);
            boolean z11 = draggableState.f85935l.getValue() != 0;
            C19981l.m26525g(interfaceC4280iM25102a, "<this>");
            C19981l.m26525g(orientation, "orientation");
            InterfaceC4280i interfaceC4280iM6365a = C4195a0.m6365a(interfaceC4280iM25102a, draggableState.f85929f, orientation, z10, null, z11, new C25165e(draggableState, null), false, 32);
            c25613qMo31819i.mo31836z(-1811406678);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(state) | c25613qMo31819i.mo31797C(calculateAnchors);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C25145K(state, calculateAnchors);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            int i12 = i11 >> 9;
            C24147m5.m30401a(C20542r0.m27077a(interfaceC4280iM6365a, (InterfaceC21233l) objMo31795A3), shape, j10, j11, f11, f12, null, C1853i.m3072b(c25613qMo31819i, 1286207133, new C25146L(c1852h, c1852h2)), c25613qMo31819i, (i12 & 112) | 12582912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 64);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C25147M(state, calculateAnchors, f10, z10, shape, j10, j11, f11, f12, c1852h, c1852h2, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C25150P m31286d(C25151Q sheetState, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(sheetState, "sheetState");
        interfaceC25604n.mo31836z(-1936578969);
        Object obj = InterfaceC25604n.a.f87992a;
        interfaceC25604n.mo31836z(-492369756);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == obj) {
            objMo31795A = new C24022W4();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31808N();
        C24022W4 c24022w4 = (C24022W4) objMo31795A;
        interfaceC25604n.mo31836z(511388516);
        boolean zMo31809O = interfaceC25604n.mo31809O(sheetState) | interfaceC25604n.mo31809O(c24022w4);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C25150P(sheetState, c24022w4);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31808N();
        C25150P c25150p = (C25150P) objMo31795A2;
        interfaceC25604n.mo31808N();
        return c25150p;
    }
}
