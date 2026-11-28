package Sb;

import J3.C1366x;
import K.C1565w;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2185e4 {
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078 A[PHI: r3
      0x0078: PHI (r3v18 int) = (r3v8 int), (r3v8 int), (r3v20 int) binds: [B:37:0x0080, B:33:0x0074, B:34:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x016f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0173  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0218  */
    /* JADX WARN: Code duplicated, block: B:63:0x021e  */
    /* JADX WARN: Code duplicated, block: B:66:0x024f  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x0327  */
    /* JADX WARN: Code duplicated, block: B:74:0x035e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0364  */
    /* JADX WARN: Code duplicated, block: B:82:0x0371  */
    /* JADX WARN: Code duplicated, block: B:84:0x0375  */
    /* JADX WARN: Code duplicated, block: B:87:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:89:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:93:0x0407  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void a(final O0.i iVar, final String str, C2199g4 c2199g4, final p308oi.a<Unit> onButtonClick, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        C2199g4 c2199g5;
        int i12;
        int i13;
        int i14;
        C2199g4 c2199g6;
        boolean z10;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        o1.E.a aVar;
        O0.i.a aVar2;
        long j10;
        int i15;
        Object objA2;
        C2199g4 c2199g7;
        long j11;
        o1.E.a aVar3;
        O0.i.a aVar4;
        C2199g4 c2199g8;
        boolean z11;
        Object objA3;
        final C2199g4 c2199g9;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(onButtonClick, "onButtonClick");
        C6994q c6994qI = interfaceC6988n.i(1507289408);
        int i16 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16);
        if ((i11 & 4) == 0) {
            c2199g5 = c2199g4;
            int i17 = c6994qI.O(c2199g5) ? 256 : 128;
            int i18 = i16 | i17;
            if (c6994qI.C(onButtonClick)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i13 = i18 | i12;
            if ((i13 & 1171) == 1170 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if ((i11 & 4) != 0) {
                        c6994qI.P(1834471286);
                        long j12 = C2558y.f23307e;
                        p506z0.E1 e10 = Rb.n.f17009d;
                        C2199g4 c2199g10 = new C2199g4(j12, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).f35639Z);
                        c6994qI.Y(false);
                        i14 = i13 & (-897);
                        c2199g6 = c2199g10;
                    }
                    c6994qI.Z();
                    O0.i iVarB = C1565w.b(Kf.f.f(C2062f1.v(C2062f1.h(iVar, C2192f4.f20156b, 0.0f, 2), null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k), c2199g6.f20177b, V0.a0.f23213a);
                    c6994qI.P(475890196);
                    if ((i14 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objA = c6994qI.A();
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (z10 || objA == c0912a) {
                        objA = new O4.B(onButtonClick, 1);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVarC = K.U.c(iVarB, false, null, null, (p308oi.a) objA, 15);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14342d, false);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T = c6994qI.T();
                    O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                    p506z0.H1.c(interfaceC5434a0D, cVar, c6994qI);
                    InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                    p506z0.H1.c(j0T, eVar, c6994qI);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                    p506z0.H1.a(c6994qI, numValueOf, bVar);
                    InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                    p506z0.H1.b(c6994qI, c0784a);
                    InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                    p506z0.H1.c(iVarC2, dVar, c6994qI);
                    C2057e.k kVar = C2057e.f18731a;
                    O0.e.b bVar2 = O0.c.a.f14349k;
                    aVar2 = O0.i.a.f14365a;
                    C2047a1 c2047a1A = S.Y0.a(kVar, bVar2, c6994qI, 54);
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T2 = c6994qI.T();
                    O0.i iVarC3 = O0.h.c(aVar2, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2047a1A, cVar, c6994qI);
                    p506z0.H1.c(j0T2, eVar, c6994qI);
                    C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                    p506z0.H1.c(iVarC3, dVar, c6994qI);
                    E1.M.c(C2062f1.s(aVar2, C2192f4.f20159e), c6994qI);
                    O0.i iVarN = C2062f1.n(aVar2, C2192f4.f20160f);
                    Z0.c cVarA = p411u1.c.a(R.drawable.app_icon_music_note_cropped_tight, c6994qI, 6);
                    j10 = c2199g6.f20176a;
                    i15 = i14;
                    K.A0.a(cVarA, null, iVarN, null, null, 0.0f, new V0.r(j10, 5), c6994qI, BR.timeCaption, 56);
                    E1.M.c(C2062f1.s(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35822g), c6994qI);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    O0.i iVarH = S.O0.h(new C2100x0(1.0f, true), 0.0f, C2192f4.f20165k, 1);
                    C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T3 = c6994qI.T();
                    O0.i iVarC4 = O0.h.c(iVarH, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA, cVar, c6994qI);
                    p506z0.H1.c(j0T3, eVar, c6994qI);
                    C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                    p506z0.H1.c(iVarC4, dVar, c6994qI);
                    O0.i iVarF = C2062f1.f(aVar2, E1.M.f(c6994qI, R.dimen.wordmark_default_height));
                    c6994qI.P(-2055641204);
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = new I.V0(2);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    K.A0.a(p411u1.c.a(R.drawable.apple_music_wordmark, c6994qI, 6), null, S.D0.c(V0.L.a(iVarF, (p308oi.l) objA2), C2192f4.f20163i, 0.0f, 2), null, null, 0.0f, new V0.r(j10, 5), c6994qI, 56, 56);
                    c6994qI.P(-2055626963);
                    if (str != null) {
                        E1.M.c(C2062f1.f(aVar2, C2192f4.f20157c), c6994qI);
                        aVar3 = aVar;
                        aVar4 = aVar2;
                        c2199g7 = c2199g6;
                        j11 = j10;
                        p446w0.S5.b(str, null, c2199g6.f20176a, 0L, null, null, null, 0L, null, null, O1.q.p(8589934592L, (float) 1.2d), 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), c6994qI, (i15 >> 3) & 14, 48, 129018);
                        c6994qI = c6994qI;
                    } else {
                        c2199g7 = c2199g6;
                        j11 = j10;
                        aVar3 = aVar;
                        aVar4 = aVar2;
                    }
                    c6994qI.Y(false);
                    c6994qI.Y(true);
                    E1.M.c(C2062f1.s(aVar4, C2192f4.f20158d), c6994qI);
                    O0.i iVarW = C2062f1.w(aVar4, null, 3);
                    float f10 = C2192f4.f20161g;
                    O0.i iVarN2 = C2062f1.n(iVarW, f10);
                    c6994qI.P(561486158);
                    c2199g8 = c2199g7;
                    z11 = (((i15 & 896) ^ BR.showDescription) <= 256 && c6994qI.O(c2199g8)) || (i15 & BR.showDescription) == 256;
                    objA3 = c6994qI.A();
                    if (z11 || objA3 == c0912a) {
                        objA3 = new S.M0(c2199g8, 2);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    O0.i iVarA = S0.l.a(iVarN2, (p308oi.l) objA3);
                    InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, false);
                    int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T4 = c6994qI.T();
                    O0.i iVarC5 = O0.h.c(iVarA, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar3);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(interfaceC5434a0D2, cVar, c6994qI);
                    p506z0.H1.c(j0T4, eVar, c6994qI);
                    C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
                    p506z0.H1.c(iVarC5, dVar, c6994qI);
                    float f11 = C2192f4.f20162h;
                    float f12 = (f10 - f11) / 2;
                    K.A0.a(p411u1.c.a(R.drawable.ic_asset_chevron, c6994qI, 6), null, S.D0.b(C2062f1.n(aVar4, f11), f12, f12), O0.c.a.f14343e, null, 0.0f, new V0.r(j11, 5), c6994qI, 3512, 48);
                    c6994qI.Y(true);
                    E1.M.c(C2062f1.s(aVar4, C2192f4.f20164j), c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    c2199g9 = c2199g8;
                } else {
                    c6994qI.I();
                    if ((i11 & 4) != 0) {
                        i13 &= -897;
                    }
                }
                C2199g4 c2199g11 = c2199g5;
                i14 = i13;
                c2199g6 = c2199g11;
                c6994qI.Z();
                O0.i iVarB2 = C1565w.b(Kf.f.f(C2062f1.v(C2062f1.h(iVar, C2192f4.f20156b, 0.0f, 2), null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k), c2199g6.f20177b, V0.a0.f23213a);
                c6994qI.P(475890196);
                if ((i14 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (z10) {
                    objA = new O4.B(onButtonClick, 1);
                    c6994qI.t(objA);
                } else {
                    objA = new O4.B(onButtonClick, 1);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVarC6 = K.U.c(iVarB2, false, null, null, (p308oi.a) objA, 15);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14342d, false);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T5 = c6994qI.T();
                O0.i iVarC7 = O0.h.c(iVarC6, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
                p506z0.H1.c(interfaceC5434a0D3, cVar2, c6994qI);
                InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                p506z0.H1.c(j0T5, eVar2, c6994qI);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
                p506z0.H1.a(c6994qI, numValueOf2, bVar3);
                InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
                p506z0.H1.b(c6994qI, c0784a2);
                InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
                p506z0.H1.c(iVarC7, dVar2, c6994qI);
                C2057e.k kVar2 = C2057e.f18731a;
                O0.e.b bVar4 = O0.c.a.f14349k;
                aVar2 = O0.i.a.f14365a;
                C2047a1 c2047a1A2 = S.Y0.a(kVar2, bVar4, c6994qI, 54);
                int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T6 = c6994qI.T();
                O0.i iVarC8 = O0.h.c(aVar2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A2, cVar2, c6994qI);
                p506z0.H1.c(j0T6, eVar2, c6994qI);
                C1366x.f(iHashCode6, c6994qI, bVar3, c6994qI, c0784a2);
                p506z0.H1.c(iVarC8, dVar2, c6994qI);
                E1.M.c(C2062f1.s(aVar2, C2192f4.f20159e), c6994qI);
                O0.i iVarN3 = C2062f1.n(aVar2, C2192f4.f20160f);
                Z0.c cVarA2 = p411u1.c.a(R.drawable.app_icon_music_note_cropped_tight, c6994qI, 6);
                j10 = c2199g6.f20176a;
                i15 = i14;
                K.A0.a(cVarA2, null, iVarN3, null, null, 0.0f, new V0.r(j10, 5), c6994qI, BR.timeCaption, 56);
                E1.M.c(C2062f1.s(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35822g), c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                O0.i iVarH2 = S.O0.h(new C2100x0(1.0f, true), 0.0f, C2192f4.f20165k, 1);
                C2103z c2103zA2 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T7 = c6994qI.T();
                O0.i iVarC9 = O0.h.c(iVarH2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA2, cVar2, c6994qI);
                p506z0.H1.c(j0T7, eVar2, c6994qI);
                C1366x.f(iHashCode7, c6994qI, bVar3, c6994qI, c0784a2);
                p506z0.H1.c(iVarC9, dVar2, c6994qI);
                O0.i iVarF2 = C2062f1.f(aVar2, E1.M.f(c6994qI, R.dimen.wordmark_default_height));
                c6994qI.P(-2055641204);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new I.V0(2);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                K.A0.a(p411u1.c.a(R.drawable.apple_music_wordmark, c6994qI, 6), null, S.D0.c(V0.L.a(iVarF2, (p308oi.l) objA2), C2192f4.f20163i, 0.0f, 2), null, null, 0.0f, new V0.r(j10, 5), c6994qI, 56, 56);
                c6994qI.P(-2055626963);
                if (str != null) {
                    E1.M.c(C2062f1.f(aVar2, C2192f4.f20157c), c6994qI);
                    aVar3 = aVar;
                    aVar4 = aVar2;
                    c2199g7 = c2199g6;
                    j11 = j10;
                    p446w0.S5.b(str, null, c2199g6.f20176a, 0L, null, null, null, 0L, null, null, O1.q.p(8589934592L, (float) 1.2d), 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), c6994qI, (i15 >> 3) & 14, 48, 129018);
                    c6994qI = c6994qI;
                } else {
                    c2199g7 = c2199g6;
                    j11 = j10;
                    aVar3 = aVar;
                    aVar4 = aVar2;
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                E1.M.c(C2062f1.s(aVar4, C2192f4.f20158d), c6994qI);
                O0.i iVarW2 = C2062f1.w(aVar4, null, 3);
                float f13 = C2192f4.f20161g;
                O0.i iVarN4 = C2062f1.n(iVarW2, f13);
                c6994qI.P(561486158);
                c2199g8 = c2199g7;
                if (((i15 & 896) ^ BR.showDescription) <= 256) {
                }
                objA3 = c6994qI.A();
                if (z11) {
                    objA3 = new S.M0(c2199g8, 2);
                    c6994qI.t(objA3);
                } else {
                    objA3 = new S.M0(c2199g8, 2);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                O0.i iVarA2 = S0.l.a(iVarN4, (p308oi.l) objA3);
                InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T8 = c6994qI.T();
                O0.i iVarC10 = O0.h.c(iVarA2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(interfaceC5434a0D4, cVar2, c6994qI);
                p506z0.H1.c(j0T8, eVar2, c6994qI);
                C1366x.f(iHashCode8, c6994qI, bVar3, c6994qI, c0784a2);
                p506z0.H1.c(iVarC10, dVar2, c6994qI);
                float f14 = C2192f4.f20162h;
                float f15 = (f13 - f14) / 2;
                K.A0.a(p411u1.c.a(R.drawable.ic_asset_chevron, c6994qI, 6), null, S.D0.b(C2062f1.n(aVar4, f14), f15, f15), O0.c.a.f14343e, null, 0.0f, new V0.r(j11, 5), c6994qI, 3512, 48);
                c6994qI.Y(true);
                E1.M.c(C2062f1.s(aVar4, C2192f4.f20164j), c6994qI);
                c6994qI.Y(true);
                c6994qI.Y(true);
                c2199g9 = c2199g8;
            } else {
                c6994qI.I();
                c2199g9 = c2199g5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(str, c2199g9, onButtonClick, i10, i11) { // from class: Sb.d4

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ String f20122b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ C2199g4 f20123c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ p308oi.a f20124d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ int f20125e;

                    {
                        this.f20125e = i11;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1);
                        p308oi.a aVar5 = this.f20124d;
                        int i19 = this.f20125e;
                        C2185e4.a(this.f20121a, this.f20122b, this.f20123c, aVar5, (InterfaceC6988n) obj, iM, i19);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c2199g5 = c2199g4;
        int i19 = i16 | i17;
        if (c6994qI.C(onButtonClick)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        i13 = i19 | i12;
        if ((i13 & 1171) == 1170) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    c6994qI.P(1834471286);
                    long j13 = C2558y.f23307e;
                    p506z0.E1 e11 = Rb.n.f17009d;
                    C2199g4 c2199g12 = new C2199g4(j13, ((p036bc.a) c6994qI.y(e11)).f35623J, ((p036bc.a) c6994qI.y(e11)).f35639Z);
                    c6994qI.Y(false);
                    i14 = i13 & (-897);
                    c2199g6 = c2199g12;
                } else {
                    C2199g4 c2199g13 = c2199g5;
                    i14 = i13;
                    c2199g6 = c2199g13;
                }
            } else if ((i11 & 4) != 0) {
                c6994qI.P(1834471286);
                long j14 = C2558y.f23307e;
                p506z0.E1 e12 = Rb.n.f17009d;
                C2199g4 c2199g14 = new C2199g4(j14, ((p036bc.a) c6994qI.y(e12)).f35623J, ((p036bc.a) c6994qI.y(e12)).f35639Z);
                c6994qI.Y(false);
                i14 = i13 & (-897);
                c2199g6 = c2199g14;
            } else {
                C2199g4 c2199g15 = c2199g5;
                i14 = i13;
                c2199g6 = c2199g15;
            }
            c6994qI.Z();
            O0.i iVarB3 = C1565w.b(Kf.f.f(C2062f1.v(C2062f1.h(iVar, C2192f4.f20156b, 0.0f, 2), null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k), c2199g6.f20177b, V0.a0.f23213a);
            c6994qI.P(475890196);
            if ((i14 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (z10) {
                objA = new O4.B(onButtonClick, 1);
                c6994qI.t(objA);
            } else {
                objA = new O4.B(onButtonClick, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarC11 = K.U.c(iVarB3, false, null, null, (p308oi.a) objA, 15);
            InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14342d, false);
            int iHashCode9 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T9 = c6994qI.T();
            O0.i iVarC12 = O0.h.c(iVarC11, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar3 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D5, cVar3, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T9, eVar3, c6994qI);
            Integer numValueOf3 = Integer.valueOf(iHashCode9);
            InterfaceC5563g.a.b bVar5 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf3, bVar5);
            InterfaceC5563g.a.C0784a c0784a3 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a3);
            InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC12, dVar3, c6994qI);
            C2057e.k kVar3 = C2057e.f18731a;
            O0.e.b bVar6 = O0.c.a.f14349k;
            aVar2 = O0.i.a.f14365a;
            C2047a1 c2047a1A3 = S.Y0.a(kVar3, bVar6, c6994qI, 54);
            int iHashCode10 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T10 = c6994qI.T();
            O0.i iVarC13 = O0.h.c(aVar2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A3, cVar3, c6994qI);
            p506z0.H1.c(j0T10, eVar3, c6994qI);
            C1366x.f(iHashCode10, c6994qI, bVar5, c6994qI, c0784a3);
            p506z0.H1.c(iVarC13, dVar3, c6994qI);
            E1.M.c(C2062f1.s(aVar2, C2192f4.f20159e), c6994qI);
            O0.i iVarN5 = C2062f1.n(aVar2, C2192f4.f20160f);
            Z0.c cVarA3 = p411u1.c.a(R.drawable.app_icon_music_note_cropped_tight, c6994qI, 6);
            j10 = c2199g6.f20176a;
            i15 = i14;
            K.A0.a(cVarA3, null, iVarN5, null, null, 0.0f, new V0.r(j10, 5), c6994qI, BR.timeCaption, 56);
            E1.M.c(C2062f1.s(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35822g), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarH3 = S.O0.h(new C2100x0(1.0f, true), 0.0f, C2192f4.f20165k, 1);
            C2103z c2103zA3 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode11 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T11 = c6994qI.T();
            O0.i iVarC14 = O0.h.c(iVarH3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA3, cVar3, c6994qI);
            p506z0.H1.c(j0T11, eVar3, c6994qI);
            C1366x.f(iHashCode11, c6994qI, bVar5, c6994qI, c0784a3);
            p506z0.H1.c(iVarC14, dVar3, c6994qI);
            O0.i iVarF3 = C2062f1.f(aVar2, E1.M.f(c6994qI, R.dimen.wordmark_default_height));
            c6994qI.P(-2055641204);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new I.V0(2);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            K.A0.a(p411u1.c.a(R.drawable.apple_music_wordmark, c6994qI, 6), null, S.D0.c(V0.L.a(iVarF3, (p308oi.l) objA2), C2192f4.f20163i, 0.0f, 2), null, null, 0.0f, new V0.r(j10, 5), c6994qI, 56, 56);
            c6994qI.P(-2055626963);
            if (str != null) {
                E1.M.c(C2062f1.f(aVar2, C2192f4.f20157c), c6994qI);
                aVar3 = aVar;
                aVar4 = aVar2;
                c2199g7 = c2199g6;
                j11 = j10;
                p446w0.S5.b(str, null, c2199g6.f20176a, 0L, null, null, null, 0L, null, null, O1.q.p(8589934592L, (float) 1.2d), 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), c6994qI, (i15 >> 3) & 14, 48, 129018);
                c6994qI = c6994qI;
            } else {
                c2199g7 = c2199g6;
                j11 = j10;
                aVar3 = aVar;
                aVar4 = aVar2;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            E1.M.c(C2062f1.s(aVar4, C2192f4.f20158d), c6994qI);
            O0.i iVarW3 = C2062f1.w(aVar4, null, 3);
            float f16 = C2192f4.f20161g;
            O0.i iVarN6 = C2062f1.n(iVarW3, f16);
            c6994qI.P(561486158);
            c2199g8 = c2199g7;
            if (((i15 & 896) ^ BR.showDescription) <= 256) {
            }
            objA3 = c6994qI.A();
            if (z11) {
                objA3 = new S.M0(c2199g8, 2);
                c6994qI.t(objA3);
            } else {
                objA3 = new S.M0(c2199g8, 2);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA3 = S0.l.a(iVarN6, (p308oi.l) objA3);
            InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode12 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T12 = c6994qI.T();
            O0.i iVarC15 = O0.h.c(iVarA3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D6, cVar3, c6994qI);
            p506z0.H1.c(j0T12, eVar3, c6994qI);
            C1366x.f(iHashCode12, c6994qI, bVar5, c6994qI, c0784a3);
            p506z0.H1.c(iVarC15, dVar3, c6994qI);
            float f17 = C2192f4.f20162h;
            float f18 = (f16 - f17) / 2;
            K.A0.a(p411u1.c.a(R.drawable.ic_asset_chevron, c6994qI, 6), null, S.D0.b(C2062f1.n(aVar4, f17), f18, f18), O0.c.a.f14343e, null, 0.0f, new V0.r(j11, 5), c6994qI, 3512, 48);
            c6994qI.Y(true);
            E1.M.c(C2062f1.s(aVar4, C2192f4.f20164j), c6994qI);
            c6994qI.Y(true);
            c6994qI.Y(true);
            c2199g9 = c2199g8;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    c6994qI.P(1834471286);
                    long j15 = C2558y.f23307e;
                    p506z0.E1 e13 = Rb.n.f17009d;
                    C2199g4 c2199g16 = new C2199g4(j15, ((p036bc.a) c6994qI.y(e13)).f35623J, ((p036bc.a) c6994qI.y(e13)).f35639Z);
                    c6994qI.Y(false);
                    i14 = i13 & (-897);
                    c2199g6 = c2199g16;
                } else {
                    C2199g4 c2199g17 = c2199g5;
                    i14 = i13;
                    c2199g6 = c2199g17;
                }
            } else if ((i11 & 4) != 0) {
                c6994qI.P(1834471286);
                long j16 = C2558y.f23307e;
                p506z0.E1 e14 = Rb.n.f17009d;
                C2199g4 c2199g18 = new C2199g4(j16, ((p036bc.a) c6994qI.y(e14)).f35623J, ((p036bc.a) c6994qI.y(e14)).f35639Z);
                c6994qI.Y(false);
                i14 = i13 & (-897);
                c2199g6 = c2199g18;
            } else {
                C2199g4 c2199g19 = c2199g5;
                i14 = i13;
                c2199g6 = c2199g19;
            }
            c6994qI.Z();
            O0.i iVarB4 = C1565w.b(Kf.f.f(C2062f1.v(C2062f1.h(iVar, C2192f4.f20156b, 0.0f, 2), null, 3), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k), c2199g6.f20177b, V0.a0.f23213a);
            c6994qI.P(475890196);
            if ((i14 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (z10) {
                objA = new O4.B(onButtonClick, 1);
                c6994qI.t(objA);
            } else {
                objA = new O4.B(onButtonClick, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarC16 = K.U.c(iVarB4, false, null, null, (p308oi.a) objA, 15);
            InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(O0.c.a.f14342d, false);
            int iHashCode13 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T13 = c6994qI.T();
            O0.i iVarC17 = O0.h.c(iVarC16, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar4 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D7, cVar4, c6994qI);
            InterfaceC5563g.a.e eVar4 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T13, eVar4, c6994qI);
            Integer numValueOf4 = Integer.valueOf(iHashCode13);
            InterfaceC5563g.a.b bVar7 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf4, bVar7);
            InterfaceC5563g.a.C0784a c0784a4 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a4);
            InterfaceC5563g.a.d dVar4 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC17, dVar4, c6994qI);
            C2057e.k kVar4 = C2057e.f18731a;
            O0.e.b bVar8 = O0.c.a.f14349k;
            aVar2 = O0.i.a.f14365a;
            C2047a1 c2047a1A4 = S.Y0.a(kVar4, bVar8, c6994qI, 54);
            int iHashCode14 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T14 = c6994qI.T();
            O0.i iVarC18 = O0.h.c(aVar2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A4, cVar4, c6994qI);
            p506z0.H1.c(j0T14, eVar4, c6994qI);
            C1366x.f(iHashCode14, c6994qI, bVar7, c6994qI, c0784a4);
            p506z0.H1.c(iVarC18, dVar4, c6994qI);
            E1.M.c(C2062f1.s(aVar2, C2192f4.f20159e), c6994qI);
            O0.i iVarN7 = C2062f1.n(aVar2, C2192f4.f20160f);
            Z0.c cVarA4 = p411u1.c.a(R.drawable.app_icon_music_note_cropped_tight, c6994qI, 6);
            j10 = c2199g6.f20176a;
            i15 = i14;
            K.A0.a(cVarA4, null, iVarN7, null, null, 0.0f, new V0.r(j10, 5), c6994qI, BR.timeCaption, 56);
            E1.M.c(C2062f1.s(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35822g), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarH4 = S.O0.h(new C2100x0(1.0f, true), 0.0f, C2192f4.f20165k, 1);
            C2103z c2103zA4 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode15 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T15 = c6994qI.T();
            O0.i iVarC19 = O0.h.c(iVarH4, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA4, cVar4, c6994qI);
            p506z0.H1.c(j0T15, eVar4, c6994qI);
            C1366x.f(iHashCode15, c6994qI, bVar7, c6994qI, c0784a4);
            p506z0.H1.c(iVarC19, dVar4, c6994qI);
            O0.i iVarF4 = C2062f1.f(aVar2, E1.M.f(c6994qI, R.dimen.wordmark_default_height));
            c6994qI.P(-2055641204);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new I.V0(2);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            K.A0.a(p411u1.c.a(R.drawable.apple_music_wordmark, c6994qI, 6), null, S.D0.c(V0.L.a(iVarF4, (p308oi.l) objA2), C2192f4.f20163i, 0.0f, 2), null, null, 0.0f, new V0.r(j10, 5), c6994qI, 56, 56);
            c6994qI.P(-2055626963);
            if (str != null) {
                E1.M.c(C2062f1.f(aVar2, C2192f4.f20157c), c6994qI);
                aVar3 = aVar;
                aVar4 = aVar2;
                c2199g7 = c2199g6;
                j11 = j10;
                p446w0.S5.b(str, null, c2199g6.f20176a, 0L, null, null, null, 0L, null, null, O1.q.p(8589934592L, (float) 1.2d), 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), c6994qI, (i15 >> 3) & 14, 48, 129018);
                c6994qI = c6994qI;
            } else {
                c2199g7 = c2199g6;
                j11 = j10;
                aVar3 = aVar;
                aVar4 = aVar2;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            E1.M.c(C2062f1.s(aVar4, C2192f4.f20158d), c6994qI);
            O0.i iVarW4 = C2062f1.w(aVar4, null, 3);
            float f19 = C2192f4.f20161g;
            O0.i iVarN8 = C2062f1.n(iVarW4, f19);
            c6994qI.P(561486158);
            c2199g8 = c2199g7;
            if (((i15 & 896) ^ BR.showDescription) <= 256) {
            }
            objA3 = c6994qI.A();
            if (z11) {
                objA3 = new S.M0(c2199g8, 2);
                c6994qI.t(objA3);
            } else {
                objA3 = new S.M0(c2199g8, 2);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA4 = S0.l.a(iVarN8, (p308oi.l) objA3);
            InterfaceC5434a0 interfaceC5434a0D8 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode16 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T16 = c6994qI.T();
            O0.i iVarC110 = O0.h.c(iVarA4, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D8, cVar4, c6994qI);
            p506z0.H1.c(j0T16, eVar4, c6994qI);
            C1366x.f(iHashCode16, c6994qI, bVar7, c6994qI, c0784a4);
            p506z0.H1.c(iVarC110, dVar4, c6994qI);
            float f110 = C2192f4.f20162h;
            float f111 = (f19 - f110) / 2;
            K.A0.a(p411u1.c.a(R.drawable.ic_asset_chevron, c6994qI, 6), null, S.D0.b(C2062f1.n(aVar4, f110), f111, f111), O0.c.a.f14343e, null, 0.0f, new V0.r(j11, 5), c6994qI, 3512, 48);
            c6994qI.Y(true);
            E1.M.c(C2062f1.s(aVar4, C2192f4.f20164j), c6994qI);
            c6994qI.Y(true);
            c6994qI.Y(true);
            c2199g9 = c2199g8;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, c2199g9, onButtonClick, i10, i11) { // from class: Sb.d4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f20122b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2199g4 f20123c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20124d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f20125e;

                {
                    this.f20125e = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar5 = this.f20124d;
                    int i110 = this.f20125e;
                    C2185e4.a(this.f20121a, this.f20122b, this.f20123c, aVar5, (InterfaceC6988n) obj, iM, i110);
                    return Unit.f62964a;
                }
            };
        }
    }
}
