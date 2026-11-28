package p446w0;

import A.c;
import E1.L;
import E1.Z;
import F9.b;
import G4.C1135c;
import H0.h;
import J3.C1344j;
import O0.e;
import O0.i;
import O1.n;
import Q.k;
import S.C2062f1;
import S.C2076l;
import S.O0;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p024b0.S0;
import p024b0.T0;
import p252m1.InterfaceC5434a0;
import p252m1.O;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p311p0.B0;
import p312p1.C5675o0;
import p466x0.G0;
import p466x0.o0;
import p486y0.D;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: renamed from: w0.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6432j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79286a = 4;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final L l, final l lVar, final i iVar, boolean z10, X x10, final h hVar, final h hVar2, final h hVar3, final boolean z11, final Z z12, final T0 t9, S0 s10, final boolean z13, int i10, int i11, f0 f0Var, final C6510u5 c6510u5, InterfaceC6988n interfaceC6988n, final int i12) {
        L l10;
        int i13;
        l lVar2;
        i iVar2;
        h hVar4;
        final boolean z14;
        final X x11;
        final S0 s11;
        final int i14;
        final int i15;
        final f0 f0Var2;
        int i16;
        f0 f0VarB;
        int i17;
        S0 s12;
        X x12;
        boolean z15;
        C6994q c6994qI = interfaceC6988n.i(2057288437);
        if ((i12 & 6) == 0) {
            l10 = l;
            i13 = (c6994qI.O(l10) ? 4 : 2) | i12;
        } else {
            l10 = l;
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            lVar2 = lVar;
            i13 |= c6994qI.C(lVar2) ? 32 : 16;
        } else {
            lVar2 = lVar;
        }
        if ((i12 & BR.showDescription) == 0) {
            iVar2 = iVar;
            i13 |= c6994qI.O(iVar2) ? 256 : 128;
        } else {
            iVar2 = iVar;
        }
        int i18 = i13 | 27648;
        if ((196608 & i12) == 0) {
            i18 = 93184 | i13;
        }
        if ((1572864 & i12) == 0) {
            hVar4 = hVar;
            i18 |= c6994qI.C(hVar4) ? 1048576 : 524288;
        } else {
            hVar4 = hVar;
        }
        if ((12582912 & i12) == 0) {
            i18 |= c6994qI.C(hVar2) ? 8388608 : 4194304;
        }
        int i19 = i18 | 905969664;
        if (c6994qI.s(i19 & 1, ((i19 & 306783379) == 306783378 && (((((c6994qI.c(z11) ? (char) 2048 : (char) 1024) | 438) | (c6994qI.O(z12) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ)) | 840433664) & 306783379) == 306783378 && (((c6994qI.O(c6510u5) ? (char) 256 : (char) 128) | 22) & BR.forceLyricsButtonEnabled) == 146) ? false : true)) {
            c6994qI.z0();
            if ((i12 & 1) == 0 || c6994qI.g0()) {
                X x13 = (X) c6994qI.y(S5.f78580a);
                S0 s13 = S0.f34355f;
                int i20 = z13 ? 1 : Log.LOG_LEVEL_OFF;
                Y2 y10 = Y2.f78795a;
                i16 = i20;
                f0VarB = C6391d4.b(D.f84191b, c6994qI);
                i17 = 1;
                s12 = s13;
                x12 = x13;
                z15 = true;
            } else {
                c6994qI.I();
                z15 = z10;
                x12 = x10;
                s12 = s10;
                i16 = i10;
                i17 = i11;
                f0VarB = f0Var;
            }
            c6994qI.Z();
            c6994qI.P(-502250010);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C1344j.c(c6994qI);
            }
            k kVar = (k) objA;
            c6994qI.Y(false);
            c6994qI.P(1369277167);
            long jB = x12.b();
            if (jB == 16) {
                jB = c6510u5.d(z15, z11, ((Boolean) G4.L.c(kVar, c6994qI, 0).getValue()).booleanValue());
            }
            long j10 = jB;
            c6994qI.Y(false);
            boolean z16 = z15;
            S0 s14 = s12;
            c6994qI = c6994qI;
            F.a(B0.f67495a.b(c6510u5.f79846k), H0.i.c(-2094276683, true, new C6425i3(iVar2, hVar4, z11, c6510u5, l10, lVar2, z16, x12.d(new X(j10, 0L, null, null, null, null, 0L, 0, 0, 0L, 16777214)), t9, s14, z13, i16, i17, z12, kVar, hVar2, hVar3, f0VarB), c6994qI), c6994qI, 56);
            i14 = i16;
            i15 = i17;
            z14 = z16;
            f0Var2 = f0VarB;
            x11 = x12;
            s11 = s14;
        } else {
            c6994qI.I();
            z14 = z10;
            x11 = x10;
            s11 = s10;
            i14 = i10;
            i15 = i11;
            f0Var2 = f0Var;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.Z2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    Z z17 = z12;
                    T0 t10 = t9;
                    f0 f0Var3 = f0Var2;
                    C6510u5 c6510u6 = c6510u5;
                    C6432j3.a(l, lVar, iVar, z14, x11, hVar, hVar2, hVar3, z11, z17, t10, s11, z13, i14, i15, f0Var3, c6510u6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0129  */
    /* JADX WARN: Code duplicated, block: B:83:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final String str, final l lVar, final i iVar, boolean z10, final X x10, final h hVar, c cVar, T0 t9, S0 s10, int i10, int i11, final f0 f0Var, final C6510u5 c6510u5, InterfaceC6988n interfaceC6988n, final int i12, final int i13, final int i14) {
        h hVar2;
        T0 t10;
        int i15;
        int i16;
        char c10;
        boolean z11;
        final c cVar2;
        final S0 s11;
        final int i17;
        final T0 t11;
        final int i18;
        final boolean z12;
        p506z0.S0 s0A0;
        c cVar3;
        S0 s12;
        int i19;
        boolean z13;
        Object objA;
        k kVar;
        long jB;
        C6994q c6994qI = interfaceC6988n.i(1901501544);
        int i20 = i12 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(lVar) ? 32 : 16) | (c6994qI.O(iVar) ? 256 : 128) | 27648;
        boolean zO = c6994qI.O(x10);
        int i21 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i22 = i20 | (zO ? 131072 : 65536) | 1572864;
        if ((i12 & 12582912) == 0) {
            hVar2 = hVar;
            i22 |= c6994qI.C(hVar2) ? 8388608 : 4194304;
        } else {
            hVar2 = hVar;
        }
        int i23 = i22 | 905969664;
        int i24 = i13 | 28086;
        int i25 = i14 & 32768;
        if (i25 != 0) {
            i15 = 224694 | i13;
            t10 = t9;
        } else {
            t10 = t9;
            if (c6994qI.O(t10)) {
                i21 = 131072;
            }
            i15 = i21 | i24;
        }
        int i26 = 47710208 | i15;
        int i27 = i14 & 524288;
        if (i27 == 0) {
            if ((805306368 & i13) == 0) {
                i16 = i11;
                i26 |= c6994qI.e(i16) ? 536870912 : 268435456;
            }
            if (c6994qI.O(f0Var)) {
                c10 = ' ';
            } else {
                c10 = 16;
            }
            int i28 = 6 | c10 | (c6994qI.O(c6510u5) ? (char) 256 : (char) 128);
            if ((i23 & 306783379) != 306783378 && (i26 & 306783379) == 306783378 && (i28 & BR.forceLyricsButtonEnabled) == 146) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i23 & 1, z11)) {
                c6994qI.z0();
                if ((i12 & 1) != 0 || c6994qI.g0()) {
                    c cVar4 = Z.a.f3106a;
                    if (i25 != 0) {
                        t10 = T0.f34369g;
                    }
                    S0 s13 = S0.f34355f;
                    if (i27 != 0) {
                        i16 = 1;
                    }
                    cVar3 = cVar4;
                    s12 = s13;
                    i19 = Integer.MAX_VALUE;
                    z13 = true;
                } else {
                    c6994qI.I();
                    z13 = z10;
                    cVar3 = cVar;
                    s12 = s10;
                    i19 = i10;
                }
                int i29 = i16;
                T0 t12 = t10;
                c6994qI.Z();
                c6994qI.P(1310051731);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = C1344j.c(c6994qI);
                }
                kVar = (k) objA;
                c6994qI.Y(false);
                c6994qI.P(1981927842);
                jB = x10.b();
                if (jB == 16) {
                    jB = c6510u5.d(z13, false, ((Boolean) G4.L.c(kVar, c6994qI, 0).getValue()).booleanValue());
                }
                long j10 = jB;
                c6994qI.Y(false);
                F.a(B0.f67495a.b(c6510u5.f79846k), H0.i.c(1874034984, true, new C6404f3(iVar, c6510u5, str, lVar, z13, x10.d(new X(j10, 0L, null, null, null, null, 0L, 0, 0, 0L, 16777214)), t12, s12, i19, i29, cVar3, kVar, hVar2, f0Var), c6994qI), c6994qI, 56);
                z12 = z13;
                t11 = t12;
                s11 = s12;
                i17 = i19;
                i18 = i29;
                cVar2 = cVar3;
            } else {
                c6994qI.I();
                cVar2 = cVar;
                s11 = s10;
                i17 = i10;
                t11 = t10;
                i18 = i16;
                z12 = z10;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.a3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i12 | 1);
                        int iM2 = o.m(i13);
                        X x11 = x10;
                        C6510u5 c6510u6 = c6510u5;
                        int i30 = i14;
                        C6432j3.b(str, lVar, iVar, z12, x11, hVar, cVar2, t11, s11, i17, i18, f0Var, c6510u6, (InterfaceC6988n) obj, iM, iM2, i30);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i26 = 853016576 | i15;
        i16 = i11;
        if (c6994qI.O(f0Var)) {
            c10 = ' ';
        } else {
            c10 = 16;
        }
        int i210 = 6 | c10 | (c6994qI.O(c6510u5) ? (char) 256 : (char) 128);
        if ((i23 & 306783379) != 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (c6994qI.s(i23 & 1, z11)) {
            c6994qI.z0();
            if ((i12 & 1) != 0) {
                c cVar5 = Z.a.f3106a;
                if (i25 != 0) {
                    t10 = T0.f34369g;
                }
                S0 s14 = S0.f34355f;
                if (i27 != 0) {
                    i16 = 1;
                }
                cVar3 = cVar5;
                s12 = s14;
                i19 = Integer.MAX_VALUE;
                z13 = true;
            } else {
                c cVar6 = Z.a.f3106a;
                if (i25 != 0) {
                    t10 = T0.f34369g;
                }
                S0 s15 = S0.f34355f;
                if (i27 != 0) {
                    i16 = 1;
                }
                cVar3 = cVar6;
                s12 = s15;
                i19 = Integer.MAX_VALUE;
                z13 = true;
            }
            int i211 = i16;
            T0 t13 = t10;
            c6994qI.Z();
            c6994qI.P(1310051731);
            objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C1344j.c(c6994qI);
            }
            kVar = (k) objA;
            c6994qI.Y(false);
            c6994qI.P(1981927842);
            jB = x10.b();
            if (jB == 16) {
                jB = c6510u5.d(z13, false, ((Boolean) G4.L.c(kVar, c6994qI, 0).getValue()).booleanValue());
            }
            long j11 = jB;
            c6994qI.Y(false);
            F.a(B0.f67495a.b(c6510u5.f79846k), H0.i.c(1874034984, true, new C6404f3(iVar, c6510u5, str, lVar, z13, x10.d(new X(j11, 0L, null, null, null, null, 0L, 0, 0, 0L, 16777214)), t13, s12, i19, i211, cVar3, kVar, hVar2, f0Var), c6994qI), c6994qI, 56);
            z12 = z13;
            t11 = t13;
            s11 = s12;
            i17 = i19;
            i18 = i211;
            cVar2 = cVar3;
        } else {
            c6994qI.I();
            cVar2 = cVar;
            s11 = s10;
            i17 = i10;
            t11 = t10;
            i18 = i16;
            z12 = z10;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.a3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    int iM2 = o.m(i13);
                    X x11 = x10;
                    C6510u5 c6510u6 = c6510u5;
                    int i30 = i14;
                    C6432j3.b(str, lVar, iVar, z12, x11, hVar, cVar2, t11, s11, i17, i18, f0Var, c6510u6, (InterfaceC6988n) obj, iM, iM2, i30);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:254:0x050b  */
    /* JADX WARN: Code duplicated, block: B:256:0x050f  */
    /* JADX WARN: Code duplicated, block: B:259:0x054b  */
    /* JADX WARN: Code duplicated, block: B:260:0x054f  */
    /* JADX WARN: Code duplicated, block: B:263:0x055c  */
    /* JADX WARN: Code duplicated, block: B:265:0x056a  */
    public static final void c(final p pVar, h hVar, h hVar2, final h hVar3, final h hVar4, final h hVar5, h hVar6, final boolean z10, final J5.b bVar, final G0.b bVar2, final l lVar, final h hVar7, h hVar8, final S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        h hVar9;
        h hVar10;
        h hVar11;
        C6994q c6994q;
        int i14;
        h hVar12;
        int i15;
        boolean z11;
        Object obj;
        boolean z12;
        Object objA;
        int iK;
        final h hVar13 = hVar6;
        i.a aVar = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(753699262);
        if ((i10 & 6) == 0) {
            i12 = i10 | (c6994qI.O(aVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(pVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(hVar2) ? 2048 : 1024;
        }
        int i16 = i10 & 24576;
        int i17 = C.ROLE_FLAG_EASY_TO_READ;
        if (i16 == 0) {
            i12 |= c6994qI.C(hVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c6994qI.C(hVar4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c6994qI.C(hVar5) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c6994qI.C(hVar13) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c6994qI.c(z10) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.O(bVar) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | ((i11 & 8) == 0 ? c6994qI.O(bVar2) : c6994qI.C(bVar2) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.C(lVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(hVar7) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.C(hVar8) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c6994qI.O(t9)) {
                i17 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i13 |= i17;
        }
        int i18 = i13;
        if (c6994qI.s(i12 & 1, ((i12 & 306783379) == 306783378 && (i18 & 9363) == 9362) ? false : true)) {
            float fH = G0.h(c6994qI);
            int i19 = i18 & 14;
            boolean zD = ((i18 & 57344) == 16384) | ((i18 & 112) == 32) | ((i12 & 234881024) == 67108864) | ((i12 & 1879048192) == 536870912) | (i19 == 4 || ((i18 & 8) != 0 && c6994qI.O(bVar2))) | c6994qI.d(fH);
            Object objA2 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zD || objA2 == c0912a) {
                c6994q = c6994qI;
                C6453m3 c6453m3 = new C6453m3(lVar, z10, bVar, bVar2, t9, fH);
                c6994q.t(c6453m3);
                objA2 = c6453m3;
            } else {
                c6994q = c6994qI;
            }
            C6453m3 c6453m4 = (C6453m3) objA2;
            n nVar = (n) c6994q.y(C5675o0.f67971n);
            int iK2 = c6994q.K();
            J0 j0T = c6994q.T();
            i iVarC = O0.h.c(r19, c6994q);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c6453m4, cVar, c6994q);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994q);
            InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
            if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK2))) {
                b.b(iK2, c6994q, iK2, bVar3);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994q);
            hVar7.invoke(c6994q, Integer.valueOf((i18 >> 6) & 14));
            e eVar2 = O0.c.a.f14343e;
            if (hVar3 != null) {
                c6994q.P(2145628269);
                i iVarD1 = p252m1.D.b(aVar, "Leading").d1(C6438k2.f79316a);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
                int iK3 = c6994q.K();
                J0 j0T2 = c6994q.T();
                i iVarC2 = O0.h.c(iVarD1, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D, cVar, c6994q);
                H1.c(j0T2, eVar, c6994q);
                if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK3))) {
                    b.b(iK3, c6994q, iK3, bVar3);
                }
                H1.c(iVarC2, dVar, c6994q);
                C1135c.e((i12 >> 12) & 14, hVar3, c6994q, true, false);
            } else {
                c6994q.P(2145874285);
                c6994q.Y(false);
            }
            if (hVar4 != null) {
                c6994q.P(2145917003);
                i iVarD2 = p252m1.D.b(r19, "Trailing").d1(C6438k2.f79316a);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
                int iK4 = c6994q.K();
                J0 j0T3 = c6994q.T();
                i iVarC3 = O0.h.c(iVarD2, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994q);
                H1.c(j0T3, eVar, c6994q);
                if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK4))) {
                    b.b(iK4, c6994q, iK4, bVar3);
                }
                H1.c(iVarC3, dVar, c6994q);
                i14 = 0;
                C1135c.e((i12 >> 15) & 14, hVar4, c6994q, true, false);
            } else {
                i14 = 0;
                c6994q.P(2146164941);
                c6994q.Y(false);
            }
            float fD = O0.d(t9, nVar);
            float fC = O0.c(t9, nVar);
            if (hVar3 != null) {
                fD -= fH;
                float f10 = i14;
                if (fD < f10) {
                    fD = f10;
                }
            }
            float f11 = fD;
            if (hVar4 != null) {
                fC -= fH;
                float f12 = i14;
                if (fC < f12) {
                    fC = f12;
                }
            }
            e eVar3 = O0.c.a.f14339a;
            if (hVar5 != null) {
                c6994q.P(2146868920);
                i iVarJ = O0.j(C2062f1.v(C2062f1.h(p252m1.D.b(r19, "Prefix"), G0.f82516f, 0.0f, 2), null, 3), f11, 0.0f, G0.f82515e, 0.0f, 10);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar3, false);
                int iK5 = c6994q.K();
                J0 j0T4 = c6994q.T();
                i iVarC4 = O0.h.c(iVarJ, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D3, cVar, c6994q);
                H1.c(j0T4, eVar, c6994q);
                if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK5))) {
                    b.b(iK5, c6994q, iK5, bVar3);
                }
                H1.c(iVarC4, dVar, c6994q);
                hVar12 = hVar5;
                C1135c.e((i12 >> 18) & 14, hVar12, c6994q, true, false);
            } else {
                hVar12 = hVar5;
                c6994q.P(2147196621);
                c6994q.Y(false);
            }
            if (hVar6 != null) {
                c6994q.P(2147239866);
                i iVarJ2 = O0.j(C2062f1.v(C2062f1.h(p252m1.D.b(r19, "Suffix"), G0.f82516f, 0.0f, 2), null, 3), G0.f82515e, 0.0f, fC, 0.0f, 10);
                InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(eVar3, false);
                int iK6 = c6994q.K();
                J0 j0T5 = c6994q.T();
                i iVarC5 = O0.h.c(iVarJ2, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D4, cVar, c6994q);
                H1.c(j0T5, eVar, c6994q);
                if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK6))) {
                    b.b(iK6, c6994q, iK6, bVar3);
                }
                H1.c(iVarC5, dVar, c6994q);
                hVar13 = hVar6;
                i15 = 0;
                C1135c.e((i12 >> 21) & 14, hVar13, c6994q, true, false);
            } else {
                hVar13 = hVar6;
                i15 = 0;
                c6994q.P(-2147401651);
                c6994q.Y(false);
            }
            i iVarJ3 = O0.j(C2062f1.v(C2062f1.h(r19, G0.f82516f, 0.0f, 2), null, 3), hVar12 == null ? f11 : i15, 0.0f, hVar13 == null ? fC : i15, 0.0f, 10);
            if (hVar != null) {
                c6994q.P(-2147031666);
                hVar10 = hVar;
                hVar10.invoke(p252m1.D.b(r19, "Hint").d1(iVarJ3), c6994q, Integer.valueOf((i12 >> 3) & 112));
                c6994q.Y(false);
            } else {
                hVar10 = hVar;
                c6994q.P(-2146940371);
                c6994q.Y(false);
            }
            i iVarD3 = p252m1.D.b(r19, "TextField").d1(iVarJ3);
            InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(eVar3, true);
            int iK7 = c6994q.K();
            J0 j0T6 = c6994q.T();
            i iVarC6 = O0.h.c(iVarD3, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            H1.c(interfaceC5434a0D5, cVar, c6994q);
            H1.c(j0T6, eVar, c6994q);
            if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK7))) {
                b.b(iK7, c6994q, iK7, bVar3);
            }
            H1.c(iVarC6, dVar, c6994q);
            pVar.invoke(c6994q, Integer.valueOf((i12 >> 3) & 14));
            c6994q.Y(true);
            if (hVar2 != null) {
                c6994q.P(-2146287790);
                if (i19 != 4) {
                    if ((i18 & 8) != 0) {
                        obj = bVar2;
                        if (c6994q.C(obj)) {
                        }
                        objA = c6994q.A();
                        if (z12 || objA == c0912a) {
                            objA = new O4.C(obj, 7);
                            c6994q.t(objA);
                        }
                        i iVarD4 = p252m1.D.b(C2062f1.v(O.a(r19, new o0((a) objA)), null, 3), "Label").d1(r19);
                        InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(eVar3, false);
                        iK = c6994q.K();
                        J0 j0T7 = c6994q.T();
                        i iVarC7 = O0.h.c(iVarD4, c6994q);
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar2);
                        } else {
                            c6994q.r();
                        }
                        H1.c(interfaceC5434a0D6, cVar, c6994q);
                        H1.c(j0T7, eVar, c6994q);
                        if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK))) {
                            b.b(iK, c6994q, iK, bVar3);
                        }
                        H1.c(iVarC7, dVar, c6994q);
                        hVar11 = hVar2;
                        C1135c.e((i12 >> 9) & 14, hVar11, c6994q, true, false);
                    } else {
                        obj = bVar2;
                    }
                    z12 = false;
                    objA = c6994q.A();
                    if (z12) {
                        objA = new O4.C(obj, 7);
                        c6994q.t(objA);
                    } else {
                        objA = new O4.C(obj, 7);
                        c6994q.t(objA);
                    }
                    i iVarD5 = p252m1.D.b(C2062f1.v(O.a(r19, new o0((a) objA)), null, 3), "Label").d1(r19);
                    InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(eVar3, false);
                    iK = c6994q.K();
                    J0 j0T8 = c6994q.T();
                    i iVarC8 = O0.h.c(iVarD5, c6994q);
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar2);
                    } else {
                        c6994q.r();
                    }
                    H1.c(interfaceC5434a0D7, cVar, c6994q);
                    H1.c(j0T8, eVar, c6994q);
                    if (c6994q.f86139S) {
                        b.b(iK, c6994q, iK, bVar3);
                    } else {
                        b.b(iK, c6994q, iK, bVar3);
                    }
                    H1.c(iVarC8, dVar, c6994q);
                    hVar11 = hVar2;
                    C1135c.e((i12 >> 9) & 14, hVar11, c6994q, true, false);
                } else {
                    obj = bVar2;
                }
                z12 = true;
                objA = c6994q.A();
                if (z12) {
                    objA = new O4.C(obj, 7);
                    c6994q.t(objA);
                } else {
                    objA = new O4.C(obj, 7);
                    c6994q.t(objA);
                }
                i iVarD6 = p252m1.D.b(C2062f1.v(O.a(r19, new o0((a) objA)), null, 3), "Label").d1(r19);
                InterfaceC5434a0 interfaceC5434a0D8 = C2076l.d(eVar3, false);
                iK = c6994q.K();
                J0 j0T9 = c6994q.T();
                i iVarC9 = O0.h.c(iVarD6, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D8, cVar, c6994q);
                H1.c(j0T9, eVar, c6994q);
                if (c6994q.f86139S) {
                    b.b(iK, c6994q, iK, bVar3);
                } else {
                    b.b(iK, c6994q, iK, bVar3);
                }
                H1.c(iVarC9, dVar, c6994q);
                hVar11 = hVar2;
                C1135c.e((i12 >> 9) & 14, hVar11, c6994q, true, false);
            } else {
                hVar11 = hVar2;
                c6994q.P(-2145892819);
                c6994q.Y(false);
            }
            if (hVar8 != null) {
                c6994q.P(-2145844304);
                i iVarE = O0.e(C2062f1.v(C2062f1.h(p252m1.D.b(r19, "Supporting"), G0.f82518h, 0.0f, 2), null, 3), B5.g());
                InterfaceC5434a0 interfaceC5434a0D9 = C2076l.d(eVar3, false);
                int iK8 = c6994q.K();
                J0 j0T10 = c6994q.T();
                i iVarC10 = O0.h.c(iVarE, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D9, cVar, c6994q);
                H1.c(j0T10, eVar, c6994q);
                if (c6994q.f86139S || !kotlin.jvm.internal.l.c(c6994q.A(), Integer.valueOf(iK8))) {
                    b.b(iK8, c6994q, iK8, bVar3);
                }
                H1.c(iVarC10, dVar, c6994q);
                hVar9 = hVar8;
                z11 = true;
                C1135c.e((i18 >> 9) & 14, hVar9, c6994q, true, false);
            } else {
                hVar9 = hVar8;
                z11 = true;
                c6994q.P(-2145508915);
                c6994q.Y(false);
            }
            c6994q.Y(z11);
        } else {
            hVar9 = hVar8;
            hVar10 = hVar;
            hVar11 = hVar2;
            c6994q = c6994qI;
            c6994q.I();
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final h hVar14 = hVar11;
            final h hVar15 = hVar10;
            final h hVar16 = hVar9;
            s0A0.f85921d = new p() { // from class: w0.c3
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    G0.b bVar4 = bVar2;
                    h hVar17 = hVar7;
                    h hVar18 = hVar16;
                    S.T0 t10 = t9;
                    C6432j3.c(pVar, hVar15, hVar14, hVar3, hVar4, hVar5, hVar13, z10, bVar, bVar4, lVar, hVar17, hVar18, t10, (InterfaceC6988n) obj2, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
