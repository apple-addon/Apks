package p482xh;

import H0.h;
import Nj.G;
import O.C1737a0;
import O.D0;
import O0.i;
import O1.c;
import S.C2062f1;
import V0.f0;
import com.apple.android.music.common.C3467g0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.jvm.internal.l;
import p154h1.f;
import p252m1.C5467r0;
import p252m1.K0;
import p308oi.a;
import p308oi.p;
import p312p1.C5675o0;
import p446w0.A;
import p446w0.C6391d4;
import p446w0.C6455m5;
import p446w0.C6478q0;
import p446w0.W4;
import p486y0.L;
import p506z0.C6967e1;
import p506z0.C6994q;
import p506z0.I;
import p506z0.InterfaceC6988n;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N {
    public static final void a(P scaffoldState, h hVar, i iVar, float f10, f0 f0Var, long j10, long j11, float f11, float f12, h hVar2, boolean z10, h hVar3, h hVar4, long j12, long j13, h hVar5, InterfaceC6988n interfaceC6988n, int i10, int i11, int i12) {
        int i13;
        h hVar6;
        boolean z11;
        i iVar2;
        h hVar7;
        int i14;
        int i15;
        float f13;
        long jB;
        float f14;
        h hVar8;
        f0 f0Var2;
        i iVar3;
        h hVar9;
        boolean z12;
        long j14;
        float f15;
        int i16;
        int i17;
        h hVar10;
        P p8;
        i iVar4;
        h hVar11;
        long j15;
        C6994q c6994q;
        float f16;
        f0 f0Var3;
        float f17;
        long j16;
        float f18;
        boolean z13;
        l.g(scaffoldState, "scaffoldState");
        C6994q c6994qI = interfaceC6988n.i(-1272353653);
        if ((i10 & 14) == 0) {
            i13 = (c6994qI.O(scaffoldState) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 112) == 0) {
            hVar6 = hVar;
            i13 |= c6994qI.C(hVar6) ? 32 : 16;
        } else {
            hVar6 = hVar;
        }
        int i18 = 4 & i12;
        if (i18 != 0) {
            i13 |= BR.showDescription;
            iVar2 = iVar;
            z11 = true;
        } else {
            z11 = true;
            if ((i10 & 896) == 0) {
                iVar2 = iVar;
                i13 |= c6994qI.O(iVar2) ? 256 : 128;
            } else {
                iVar2 = iVar;
            }
        }
        if ((i10 & 7168) == 0) {
            i13 |= 1024;
        }
        if ((i10 & 57344) == 0) {
            i13 |= C.ROLE_FLAG_EASY_TO_READ;
        }
        int i19 = i10 & 458752;
        int i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i19 == 0) {
            i13 |= c6994qI.f(j10) ? 131072 : 65536;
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
            i13 |= c6994qI.C(hVar2) ? 536870912 : 268435456;
        }
        int i21 = i11 | 6;
        int i22 = i12 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i22 != 0) {
            i21 = i11 | 54;
            hVar7 = hVar3;
        } else {
            hVar7 = hVar3;
            if ((i11 & 112) == 0) {
                i21 |= c6994qI.C(hVar7) ? 32 : 16;
            }
        }
        int i23 = i21 | BR.showDescription;
        if ((i11 & 7168) == 0) {
            i14 = i23 | (c6994qI.f(j12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        } else {
            i14 = i23;
        }
        if ((i11 & 57344) == 0) {
            i14 |= C.ROLE_FLAG_EASY_TO_READ;
        }
        int i24 = i14;
        if ((i11 & 458752) == 0) {
            if (c6994qI.C(hVar5)) {
                i20 = 131072;
            }
            i15 = i24 | i20;
        } else {
            i15 = i24;
        }
        if ((i13 & 1533916891) == 306783378 && (i15 & 374491) == 74898 && c6994qI.j()) {
            c6994qI.I();
            p8 = scaffoldState;
            f0Var3 = f0Var;
            f18 = f12;
            z13 = z10;
            hVar10 = hVar4;
            j15 = j13;
            hVar11 = hVar7;
            iVar4 = iVar2;
            c6994q = c6994qI;
            f16 = f10;
            j16 = j11;
            f17 = f11;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                if (i18 != 0) {
                    iVar2 = i.a.f14365a;
                }
                float f19 = A.f77937c;
                A a10 = A.f77935a;
                f0 f0VarB = C6391d4.b(L.f84287b, c6994qI);
                long jB2 = C6478q0.b(j10, c6994qI);
                f13 = A.f77936b;
                int i25 = (-267975681) & i13;
                if (i22 != 0) {
                    hVar7 = null;
                }
                h hVar12 = X.f83990a;
                jB = C6478q0.b(j12, c6994qI);
                int i26 = i15 & (-57345);
                f14 = f19;
                hVar8 = hVar7;
                f0Var2 = f0VarB;
                iVar3 = iVar2;
                hVar9 = hVar12;
                z12 = z11;
                j14 = jB2;
                f15 = f13;
                i16 = i25;
                i17 = i26;
            } else {
                c6994qI.I();
                int i27 = i13 & (-267975681);
                f14 = f10;
                f0Var2 = f0Var;
                f13 = f11;
                f15 = f12;
                jB = j13;
                i16 = i27;
                i17 = i15 & (-57345);
                hVar8 = hVar7;
                iVar3 = iVar2;
                j14 = j11;
                z12 = z10;
                hVar9 = hVar4;
            }
            c6994qI.Z();
            hVar10 = hVar9;
            C6877w c6877w = new C6877w(scaffoldState, (c) c6994qI.y(C5675o0.f67966h), f14, z12, f0Var2, j10, j14, f13, f15, hVar2, hVar6);
            p8 = scaffoldState;
            float f20 = f14;
            boolean z14 = z12;
            f0 f0Var4 = f0Var2;
            long j17 = j14;
            float f21 = f15;
            h hVarB = H0.i.b(c6994qI, -1561972662, c6877w);
            h hVarB2 = H0.i.b(c6994qI, -644643664, new C6878x(hVar10, p8));
            c6994qI.z(-1811412627);
            boolean zO = c6994qI.O(p8);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3467g0(p8, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVar5 = iVar3;
            h hVar13 = hVar8;
            long j18 = jB;
            b(iVar5, hVar13, hVar5, hVarB, hVarB2, (a) objA, j12, j18, c6994qI, ((i16 >> 6) & 14) | 27648 | (i17 & 112) | ((i17 >> 9) & 896) | ((i17 << 9) & 3670016));
            iVar4 = iVar5;
            hVar11 = hVar13;
            j15 = j18;
            c6994q = c6994qI;
            f16 = f20;
            f0Var3 = f0Var4;
            f17 = f13;
            j16 = j17;
            f18 = f21;
            z13 = z14;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C6879y(p8, hVar, iVar4, f16, f0Var3, j10, j16, f17, f18, hVar2, z13, hVar11, hVar10, j12, j15, hVar5, i10, i11, i12);
        }
    }

    public static final void b(i modifier, h hVar, h hVar2, h hVar3, h hVar4, a sheetOffset, long j10, long j11, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        l.g(modifier, "modifier");
        l.g(sheetOffset, "sheetOffset");
        C6994q c6994qI = interfaceC6988n.i(268160570);
        if ((i10 & 14) == 0) {
            i11 = (c6994qI.O(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= c6994qI.C(hVar2) ? 256 : 128;
        }
        if ((i10 & 7168) == 0) {
            i11 |= c6994qI.C(hVar3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((57344 & i10) == 0) {
            i11 |= c6994qI.C(hVar4) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((458752 & i10) == 0) {
            i11 |= c6994qI.C(sheetOffset) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((3670016 & i10) == 0) {
            i11 |= c6994qI.f(j10) ? 1048576 : 524288;
        }
        if ((29360128 & i10) == 0) {
            i11 |= c6994qI.f(j11) ? 8388608 : 4194304;
        }
        if ((i11 & 23967451) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c cVar = (c) c6994qI.y(C5675o0.f67966h);
            c6994qI.z(-1811410695);
            boolean zC = c6994qI.C(hVar3) | c6994qI.C(hVar) | c6994qI.O(modifier) | c6994qI.f(j10) | c6994qI.f(j11) | c6994qI.C(hVar2) | c6994qI.O(cVar) | c6994qI.C(hVar4) | c6994qI.C(sheetOffset);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                D d10 = new D(hVar, hVar4, hVar3, modifier, j10, j11, hVar2, cVar, sheetOffset);
                c6994qI.t(d10);
                objA = d10;
            }
            c6994qI.Y(false);
            K0.a(null, (p) objA, c6994qI, 0, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new E(modifier, hVar, hVar2, hVar3, hVar4, sheetOffset, j10, j11, i10);
        }
    }

    public static final void c(Q state, p308oi.l calculateAnchors, float f10, boolean z10, f0 shape, long j10, long j11, float f11, float f12, h hVar, h hVar2, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(state, "state");
        l.g(calculateAnchors, "calculateAnchors");
        l.g(shape, "shape");
        C6994q c6994qI = interfaceC6988n.i(-1298944552);
        int i11 = i10 | (c6994qI.O(state) ? 4 : 2) | (c6994qI.C(calculateAnchors) ? 32 : 16) | (c6994qI.d(f10) ? 256 : 128) | (c6994qI.c(z10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(shape) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.f(j10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.f(j11) ? 1048576 : 524288) | (c6994qI.d(f11) ? 8388608 : 4194304) | (c6994qI.d(f12) ? 67108864 : 33554432) | (c6994qI.C(hVar) ? 536870912 : 268435456);
        char c10 = c6994qI.C(hVar2) ? (char) 4 : (char) 2;
        if ((i11 & 1533916891) == 306783378 && (c10 & 11) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z(773894976);
            c6994qI.z(-492369756);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                S s10 = V.f85954a;
                objA = new I(new C6967e1(c6994qI.p()));
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            G g10 = ((I) objA).f85887a;
            c6994qI.Y(false);
            D0 orientation = D0.Vertical;
            V.c(state, new H(g10, calculateAnchors, state), c6994qI);
            i iVarE = C2062f1.e(C2062f1.t(i.a.f14365a, 0.0f, f10, 1), 1.0f);
            c6994qI.z(1157296644);
            boolean zO = c6994qI.O(state);
            Object objA2 = c6994qI.A();
            C6870o<T> draggableState = state.f83967a;
            if (zO || objA2 == c0912a) {
                J j12 = new J(g10, state);
                l.g(draggableState, "draggableState");
                l.g(orientation, "orientation");
                objA2 = new C6873s(draggableState, j12, orientation);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            i iVarA = f.a(iVarE, (p154h1.a) objA2, null);
            boolean z11 = draggableState.l.getValue() != 0;
            l.g(iVarA, "<this>");
            l.g(orientation, "orientation");
            i iVarA2 = C1737a0.a(iVarA, draggableState.f84071f, orientation, z10, null, z11, new C6860e(draggableState, null), false, 32);
            c6994qI.z(-1811406678);
            boolean zO2 = c6994qI.O(state) | c6994qI.C(calculateAnchors);
            Object objA3 = c6994qI.A();
            if (zO2 || objA3 == c0912a) {
                objA3 = new K(state, calculateAnchors);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            int i12 = i11 >> 9;
            C6455m5.a(C5467r0.a(iVarA2, (p308oi.l) objA3), shape, j10, j11, f11, f12, null, H0.i.b(c6994qI, 1286207133, new L(hVar, hVar2)), c6994qI, (i12 & 112) | 12582912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 64);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new M(state, calculateAnchors, f10, z10, shape, j10, j11, f11, f12, hVar, hVar2, i10);
        }
    }

    public static final P d(Q sheetState, InterfaceC6988n interfaceC6988n) {
        l.g(sheetState, "sheetState");
        interfaceC6988n.z(-1936578969);
        Object obj = InterfaceC6988n.a.f86081a;
        interfaceC6988n.z(-492369756);
        Object objA = interfaceC6988n.A();
        if (objA == obj) {
            objA = new W4();
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.N();
        W4 w10 = (W4) objA;
        interfaceC6988n.z(511388516);
        boolean zO = interfaceC6988n.O(sheetState) | interfaceC6988n.O(w10);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new P(sheetState, w10);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.N();
        P p8 = (P) objA2;
        interfaceC6988n.N();
        return p8;
    }
}
