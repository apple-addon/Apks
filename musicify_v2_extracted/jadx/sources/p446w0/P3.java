package p446w0;

import H0.h;
import O0.i;
import O1.a;
import O1.b;
import O1.n;
import Q7.j;
import S.C2079m0;
import S.O0;
import S.T0;
import S.k1;
import S.t1;
import S.w1;
import S.y1;
import android.view.View;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import kotlin.Unit;
import p042bi.v;
import p042bi.y;
import p252m1.K0;
import p252m1.N0;
import p252m1.Z;
import p252m1.y0;
import p308oi.l;
import p308oi.p;
import p466x0.C6739i0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78473a = 16;

    /* JADX WARN: Code duplicated, block: B:100:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x010a  */
    /* JADX WARN: Code duplicated, block: B:78:0x010d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x0121  */
    /* JADX WARN: Code duplicated, block: B:89:0x0130  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    public static final void a(i iVar, h hVar, h hVar2, h hVar3, h hVar4, int i10, long j10, long j11, k1 k1Var, final h hVar5, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        i iVar2;
        int i13;
        h hVar6;
        int i14;
        h hVar7;
        int i15;
        int i16;
        long j12;
        boolean z10;
        int i17;
        long jB;
        int i18;
        boolean z11;
        boolean z12;
        C6994q c6994q;
        final h hVar8;
        final i iVar3;
        final h hVar9;
        final long j13;
        final int i19;
        final k1 k1Var2;
        final h hVar10;
        final h hVar11;
        final long j14;
        S0 s0A0;
        i iVar4;
        h hVar12;
        h hVar13;
        h hVar14;
        long j15;
        k1 k1Var3;
        int i20;
        int i21;
        boolean zO;
        Object objA;
        C6739i0 c6739i0;
        boolean zO2;
        Object objA2;
        C6994q c6994qI = interfaceC6988n.i(-1211482744);
        int i22 = i12 & 1;
        if (i22 != 0) {
            i13 = i11 | 6;
            iVar2 = iVar;
        } else if ((i11 & 6) == 0) {
            iVar2 = iVar;
            i13 = (c6994qI.O(iVar2) ? 4 : 2) | i11;
        } else {
            iVar2 = iVar;
            i13 = i11;
        }
        int i23 = i12 & 2;
        if (i23 == 0) {
            if ((i11 & 48) == 0) {
                hVar6 = hVar;
                i13 |= c6994qI.C(hVar6) ? 32 : 16;
            }
            i14 = 4 & i12;
            if (i14 != 0) {
                if ((i11 & BR.showDescription) == 0) {
                    hVar7 = hVar2;
                    if (c6994qI.C(hVar7)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i13 |= i15;
                }
                i16 = i13 | 224256;
                if ((1572864 & i11) == 0) {
                    if ((i12 & 64) == 0) {
                        j12 = j10;
                        int i24 = c6994qI.f(j12) ? 1048576 : 524288;
                        i16 |= i24;
                    } else {
                        j12 = j10;
                    }
                    i16 |= i24;
                } else {
                    j12 = j10;
                }
                if ((i11 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        z10 = true;
                        i17 = i22;
                        jB = j11;
                        int i25 = c6994qI.f(jB) ? 8388608 : 4194304;
                        i16 |= i25;
                    } else {
                        z10 = true;
                        i17 = i22;
                        jB = j11;
                    }
                    i16 |= i25;
                } else {
                    z10 = true;
                    i17 = i22;
                    jB = j11;
                }
                i18 = i16 | 33554432;
                z11 = z10;
                if ((i18 & 306783379) != 306783378) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                if (c6994qI.s(i18 & 1, z12)) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0 || c6994qI.g0()) {
                        if (i17 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i23 != 0) {
                            hVar12 = C6498t0.f79752a;
                        } else {
                            hVar12 = hVar6;
                        }
                        if (i14 != 0) {
                            hVar7 = C6498t0.f79753b;
                        }
                        hVar13 = C6498t0.f79754c;
                        hVar14 = C6498t0.f79755d;
                        if ((i12 & 64) != 0) {
                            j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                            i18 &= -3670017;
                        }
                        if ((128 & i12) != 0) {
                            jB = C6478q0.b(j12, c6994qI);
                            i18 &= -29360129;
                        }
                        WeakHashMap<View, w1> weakHashMap = w1.f18866x;
                        j15 = jB;
                        k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                        i20 = i18 & (-234881025);
                        i21 = 2;
                    } else {
                        c6994qI.I();
                        if ((i12 & 64) != 0) {
                            i18 &= -3670017;
                        }
                        if ((i12 & 128) != 0) {
                            i18 &= -29360129;
                        }
                        hVar14 = hVar4;
                        i21 = i10;
                        j15 = jB;
                        iVar4 = iVar2;
                        hVar12 = hVar6;
                        k1Var3 = k1Var;
                        i20 = i18 & (-234881025);
                        hVar13 = hVar3;
                    }
                    long j16 = j12;
                    c6994qI.Z();
                    zO = c6994qI.O(k1Var3);
                    objA = c6994qI.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (zO || objA == c0912a) {
                        objA = new C6739i0(k1Var3);
                        c6994qI.t(objA);
                    }
                    c6739i0 = (C6739i0) objA;
                    zO2 = c6994qI.O(c6739i0) | c6994qI.O(k1Var3);
                    objA2 = c6994qI.A();
                    if (zO2 || objA2 == c0912a) {
                        objA2 = new j(c6739i0, 5, k1Var3);
                        c6994qI.t(objA2);
                    }
                    int i26 = i20 >> 12;
                    c6994q = c6994qI;
                    C6455m5.a(y1.b(iVar4, (l) objA2), null, j16, j15, 0.0f, 0.0f, null, H0.i.c(848889571, true, new I3(i21, hVar12, hVar5, hVar13, hVar14, c6739i0, hVar7), c6994qI), c6994q, (i26 & 896) | 12582912 | (i26 & 7168), 114);
                    hVar10 = hVar13;
                    k1Var2 = k1Var3;
                    hVar9 = hVar12;
                    hVar11 = hVar7;
                    j14 = j15;
                    i19 = i21;
                    iVar3 = iVar4;
                    hVar8 = hVar14;
                    j13 = j16;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    hVar8 = hVar4;
                    iVar3 = iVar2;
                    hVar9 = hVar6;
                    j13 = j12;
                    i19 = i10;
                    k1Var2 = k1Var;
                    long j17 = jB;
                    hVar10 = hVar3;
                    hVar11 = hVar7;
                    j14 = j17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.E3
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i11 | 1);
                            h hVar15 = hVar5;
                            int i27 = i12;
                            P3.a(iVar3, hVar9, hVar11, hVar10, hVar8, i19, j13, j14, k1Var2, hVar15, (InterfaceC6988n) obj, iM, i27);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 |= BR.showDescription;
            hVar7 = hVar2;
            i16 = i13 | 224256;
            if ((1572864 & i11) == 0) {
                if ((i12 & 64) == 0) {
                    j12 = j10;
                    if (c6994qI.f(j12)) {
                    }
                    i16 |= i24;
                } else {
                    j12 = j10;
                }
                i16 |= i24;
            } else {
                j12 = j10;
            }
            if ((i11 & 12582912) == 0) {
                if ((i12 & 128) == 0) {
                    z10 = true;
                    i17 = i22;
                    jB = j11;
                    if (c6994qI.f(jB)) {
                    }
                    i16 |= i25;
                } else {
                    z10 = true;
                    i17 = i22;
                    jB = j11;
                }
                i16 |= i25;
            } else {
                z10 = true;
                i17 = i22;
                jB = j11;
            }
            i18 = i16 | 33554432;
            z11 = z10;
            if ((i18 & 306783379) != 306783378) {
                z12 = z11;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i18 & 1, z12)) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i17 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i23 != 0) {
                        hVar12 = C6498t0.f79752a;
                    } else {
                        hVar12 = hVar6;
                    }
                    if (i14 != 0) {
                        hVar7 = C6498t0.f79753b;
                    }
                    hVar13 = C6498t0.f79754c;
                    hVar14 = C6498t0.f79755d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jB = C6478q0.b(j12, c6994qI);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, w1> weakHashMap2 = w1.f18866x;
                    j15 = jB;
                    k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                } else {
                    if (i17 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i23 != 0) {
                        hVar12 = C6498t0.f79752a;
                    } else {
                        hVar12 = hVar6;
                    }
                    if (i14 != 0) {
                        hVar7 = C6498t0.f79753b;
                    }
                    hVar13 = C6498t0.f79754c;
                    hVar14 = C6498t0.f79755d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jB = C6478q0.b(j12, c6994qI);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, w1> weakHashMap3 = w1.f18866x;
                    j15 = jB;
                    k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                }
                long j18 = j12;
                c6994qI.Z();
                zO = c6994qI.O(k1Var3);
                objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
                if (zO) {
                    objA = new C6739i0(k1Var3);
                    c6994qI.t(objA);
                } else {
                    objA = new C6739i0(k1Var3);
                    c6994qI.t(objA);
                }
                c6739i0 = (C6739i0) objA;
                zO2 = c6994qI.O(c6739i0) | c6994qI.O(k1Var3);
                objA2 = c6994qI.A();
                if (zO2) {
                    objA2 = new j(c6739i0, 5, k1Var3);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new j(c6739i0, 5, k1Var3);
                    c6994qI.t(objA2);
                }
                int i27 = i20 >> 12;
                c6994q = c6994qI;
                C6455m5.a(y1.b(iVar4, (l) objA2), null, j18, j15, 0.0f, 0.0f, null, H0.i.c(848889571, true, new I3(i21, hVar12, hVar5, hVar13, hVar14, c6739i0, hVar7), c6994qI), c6994q, (i27 & 896) | 12582912 | (i27 & 7168), 114);
                hVar10 = hVar13;
                k1Var2 = k1Var3;
                hVar9 = hVar12;
                hVar11 = hVar7;
                j14 = j15;
                i19 = i21;
                iVar3 = iVar4;
                hVar8 = hVar14;
                j13 = j18;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                hVar8 = hVar4;
                iVar3 = iVar2;
                hVar9 = hVar6;
                j13 = j12;
                i19 = i10;
                k1Var2 = k1Var;
                long j19 = jB;
                hVar10 = hVar3;
                hVar11 = hVar7;
                j14 = j19;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.E3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        h hVar15 = hVar5;
                        int i28 = i12;
                        P3.a(iVar3, hVar9, hVar11, hVar10, hVar8, i19, j13, j14, k1Var2, hVar15, (InterfaceC6988n) obj, iM, i28);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 48;
        hVar6 = hVar;
        i14 = 4 & i12;
        if (i14 != 0) {
            if ((i11 & BR.showDescription) == 0) {
                hVar7 = hVar2;
                if (c6994qI.C(hVar7)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i13 |= i15;
            }
            i16 = i13 | 224256;
            if ((1572864 & i11) == 0) {
                if ((i12 & 64) == 0) {
                    j12 = j10;
                    if (c6994qI.f(j12)) {
                    }
                    i16 |= i24;
                } else {
                    j12 = j10;
                }
                i16 |= i24;
            } else {
                j12 = j10;
            }
            if ((i11 & 12582912) == 0) {
                if ((i12 & 128) == 0) {
                    z10 = true;
                    i17 = i22;
                    jB = j11;
                    if (c6994qI.f(jB)) {
                    }
                    i16 |= i25;
                } else {
                    z10 = true;
                    i17 = i22;
                    jB = j11;
                }
                i16 |= i25;
            } else {
                z10 = true;
                i17 = i22;
                jB = j11;
            }
            i18 = i16 | 33554432;
            z11 = z10;
            if ((i18 & 306783379) != 306783378) {
                z12 = z11;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i18 & 1, z12)) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i17 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i23 != 0) {
                        hVar12 = C6498t0.f79752a;
                    } else {
                        hVar12 = hVar6;
                    }
                    if (i14 != 0) {
                        hVar7 = C6498t0.f79753b;
                    }
                    hVar13 = C6498t0.f79754c;
                    hVar14 = C6498t0.f79755d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jB = C6478q0.b(j12, c6994qI);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, w1> weakHashMap4 = w1.f18866x;
                    j15 = jB;
                    k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                } else {
                    if (i17 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i23 != 0) {
                        hVar12 = C6498t0.f79752a;
                    } else {
                        hVar12 = hVar6;
                    }
                    if (i14 != 0) {
                        hVar7 = C6498t0.f79753b;
                    }
                    hVar13 = C6498t0.f79754c;
                    hVar14 = C6498t0.f79755d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jB = C6478q0.b(j12, c6994qI);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, w1> weakHashMap5 = w1.f18866x;
                    j15 = jB;
                    k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                }
                long j110 = j12;
                c6994qI.Z();
                zO = c6994qI.O(k1Var3);
                objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
                if (zO) {
                    objA = new C6739i0(k1Var3);
                    c6994qI.t(objA);
                } else {
                    objA = new C6739i0(k1Var3);
                    c6994qI.t(objA);
                }
                c6739i0 = (C6739i0) objA;
                zO2 = c6994qI.O(c6739i0) | c6994qI.O(k1Var3);
                objA2 = c6994qI.A();
                if (zO2) {
                    objA2 = new j(c6739i0, 5, k1Var3);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new j(c6739i0, 5, k1Var3);
                    c6994qI.t(objA2);
                }
                int i28 = i20 >> 12;
                c6994q = c6994qI;
                C6455m5.a(y1.b(iVar4, (l) objA2), null, j110, j15, 0.0f, 0.0f, null, H0.i.c(848889571, true, new I3(i21, hVar12, hVar5, hVar13, hVar14, c6739i0, hVar7), c6994qI), c6994q, (i28 & 896) | 12582912 | (i28 & 7168), 114);
                hVar10 = hVar13;
                k1Var2 = k1Var3;
                hVar9 = hVar12;
                hVar11 = hVar7;
                j14 = j15;
                i19 = i21;
                iVar3 = iVar4;
                hVar8 = hVar14;
                j13 = j110;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                hVar8 = hVar4;
                iVar3 = iVar2;
                hVar9 = hVar6;
                j13 = j12;
                i19 = i10;
                k1Var2 = k1Var;
                long j111 = jB;
                hVar10 = hVar3;
                hVar11 = hVar7;
                j14 = j111;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.E3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        h hVar15 = hVar5;
                        int i29 = i12;
                        P3.a(iVar3, hVar9, hVar11, hVar10, hVar8, i19, j13, j14, k1Var2, hVar15, (InterfaceC6988n) obj, iM, i29);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= BR.showDescription;
        hVar7 = hVar2;
        i16 = i13 | 224256;
        if ((1572864 & i11) == 0) {
            if ((i12 & 64) == 0) {
                j12 = j10;
                if (c6994qI.f(j12)) {
                }
                i16 |= i24;
            } else {
                j12 = j10;
            }
            i16 |= i24;
        } else {
            j12 = j10;
        }
        if ((i11 & 12582912) == 0) {
            if ((i12 & 128) == 0) {
                z10 = true;
                i17 = i22;
                jB = j11;
                if (c6994qI.f(jB)) {
                }
                i16 |= i25;
            } else {
                z10 = true;
                i17 = i22;
                jB = j11;
            }
            i16 |= i25;
        } else {
            z10 = true;
            i17 = i22;
            jB = j11;
        }
        i18 = i16 | 33554432;
        z11 = z10;
        if ((i18 & 306783379) != 306783378) {
            z12 = z11;
        } else {
            z12 = false;
        }
        if (c6994qI.s(i18 & 1, z12)) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i17 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i23 != 0) {
                    hVar12 = C6498t0.f79752a;
                } else {
                    hVar12 = hVar6;
                }
                if (i14 != 0) {
                    hVar7 = C6498t0.f79753b;
                }
                hVar13 = C6498t0.f79754c;
                hVar14 = C6498t0.f79755d;
                if ((i12 & 64) != 0) {
                    j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                    i18 &= -3670017;
                }
                if ((128 & i12) != 0) {
                    jB = C6478q0.b(j12, c6994qI);
                    i18 &= -29360129;
                }
                WeakHashMap<View, w1> weakHashMap6 = w1.f18866x;
                j15 = jB;
                k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                i20 = i18 & (-234881025);
                i21 = 2;
            } else {
                if (i17 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i23 != 0) {
                    hVar12 = C6498t0.f79752a;
                } else {
                    hVar12 = hVar6;
                }
                if (i14 != 0) {
                    hVar7 = C6498t0.f79753b;
                }
                hVar13 = C6498t0.f79754c;
                hVar14 = C6498t0.f79755d;
                if ((i12 & 64) != 0) {
                    j12 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79535n;
                    i18 &= -3670017;
                }
                if ((128 & i12) != 0) {
                    jB = C6478q0.b(j12, c6994qI);
                    i18 &= -29360129;
                }
                WeakHashMap<View, w1> weakHashMap7 = w1.f18866x;
                j15 = jB;
                k1Var3 = new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b);
                i20 = i18 & (-234881025);
                i21 = 2;
            }
            long j112 = j12;
            c6994qI.Z();
            zO = c6994qI.O(k1Var3);
            objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a4 = InterfaceC6988n.a.f86081a;
            if (zO) {
                objA = new C6739i0(k1Var3);
                c6994qI.t(objA);
            } else {
                objA = new C6739i0(k1Var3);
                c6994qI.t(objA);
            }
            c6739i0 = (C6739i0) objA;
            zO2 = c6994qI.O(c6739i0) | c6994qI.O(k1Var3);
            objA2 = c6994qI.A();
            if (zO2) {
                objA2 = new j(c6739i0, 5, k1Var3);
                c6994qI.t(objA2);
            } else {
                objA2 = new j(c6739i0, 5, k1Var3);
                c6994qI.t(objA2);
            }
            int i29 = i20 >> 12;
            c6994q = c6994qI;
            C6455m5.a(y1.b(iVar4, (l) objA2), null, j112, j15, 0.0f, 0.0f, null, H0.i.c(848889571, true, new I3(i21, hVar12, hVar5, hVar13, hVar14, c6739i0, hVar7), c6994qI), c6994q, (i29 & 896) | 12582912 | (i29 & 7168), 114);
            hVar10 = hVar13;
            k1Var2 = k1Var3;
            hVar9 = hVar12;
            hVar11 = hVar7;
            j14 = j15;
            i19 = i21;
            iVar3 = iVar4;
            hVar8 = hVar14;
            j13 = j112;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            hVar8 = hVar4;
            iVar3 = iVar2;
            hVar9 = hVar6;
            j13 = j12;
            i19 = i10;
            k1Var2 = k1Var;
            long j113 = jB;
            hVar10 = hVar3;
            hVar11 = hVar7;
            j14 = j113;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.E3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    h hVar15 = hVar5;
                    int i210 = i12;
                    P3.a(iVar3, hVar9, hVar11, hVar10, hVar8, i19, j13, j14, k1Var2, hVar15, (InterfaceC6988n) obj, iM, i210);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final int i10, final h hVar, final h hVar2, final h hVar3, final h hVar4, final t1 t1Var, final h hVar5, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(-280287501);
        int i14 = i11 | (c6994qI.e(i10) ? 4 : 2) | (c6994qI.C(hVar) ? 32 : 16) | (c6994qI.C(hVar2) ? 256 : 128) | (c6994qI.C(hVar3) ? 2048 : 1024) | (c6994qI.C(hVar4) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(t1Var) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(hVar5) ? 1048576 : 524288);
        if (c6994qI.s(i14 & 1, (599187 & i14) != 599186)) {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new L3();
                c6994qI.t(objA);
            }
            final L3 l10 = (L3) objA;
            boolean z10 = (i14 & 112) == 32;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new h(605195056, new O3(hVar), true);
                c6994qI.t(objA2);
            }
            final p pVar = (p) objA2;
            boolean z11 = (i14 & 7168) == 2048;
            Object objA3 = c6994qI.A();
            if (z11 || objA3 == c0912a) {
                objA3 = new h(418899191, new N3(hVar3), true);
                c6994qI.t(objA3);
            }
            final p pVar2 = (p) objA3;
            boolean z12 = (57344 & i14) == 16384;
            Object objA4 = c6994qI.A();
            if (z12 || objA4 == c0912a) {
                objA4 = new h(338600263, new M3(hVar4, 0), true);
                c6994qI.t(objA4);
            }
            final p pVar3 = (p) objA4;
            boolean z13 = (i14 & 896) == 256;
            Object objA5 = c6994qI.A();
            if (z13 || objA5 == c0912a) {
                objA5 = new h(-1776388365, new J3(hVar2, l10), true);
                c6994qI.t(objA5);
            }
            final p pVar4 = (p) objA5;
            boolean z14 = (i14 & 3670016) == 1048576;
            Object objA6 = c6994qI.A();
            if (z14 || objA6 == c0912a) {
                objA6 = new h(-1731662488, new K3(hVar5), true);
                c6994qI.t(objA6);
            }
            final p pVar5 = (p) objA6;
            boolean zO = ((i14 & 458752) == 131072) | c6994qI.O(pVar) | c6994qI.O(pVar2) | c6994qI.O(pVar3) | ((i14 & 14) == 4) | c6994qI.O(pVar5) | c6994qI.O(pVar4);
            Object objA7 = c6994qI.A();
            if (zO || objA7 == c0912a) {
                i12 = 1;
                i13 = 0;
                p pVar6 = new p() { // from class: w0.F3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int i15;
                        int i16;
                        int iX0;
                        int iX1;
                        int i17;
                        D1 d10;
                        final Integer numValueOf;
                        int i18;
                        int iIntValue;
                        int iX2;
                        int iA;
                        final N0 n10 = (N0) obj;
                        a aVar = (a) obj2;
                        int iH = a.h(aVar.f14391a);
                        final int iG = a.g(aVar.f14391a);
                        long jA = a.a(aVar.f14391a, 0, 0, 0, 0, 10);
                        n layoutDirection = n10.getLayoutDirection();
                        final t1 t1Var2 = t1Var;
                        int iC = t1Var2.c(n10, layoutDirection);
                        int iB = t1Var2.b(n10, n10.getLayoutDirection());
                        int iA2 = t1Var2.a(n10);
                        final y0 y0VarZ = ((Z) v.b0(n10.S(Q3.TopBar, pVar))).z(jA);
                        int i19 = (-iC) - iB;
                        int i20 = -iA2;
                        final y0 y0VarZ2 = ((Z) v.b0(n10.S(Q3.Snackbar, pVar2))).z(b.i(i19, i20, jA));
                        final y0 y0VarZ3 = ((Z) v.b0(n10.S(Q3.Fab, pVar3))).z(b.i(i19, i20, jA));
                        int i21 = y0VarZ3.f65019a;
                        float f10 = P3.f78473a;
                        int i22 = i10;
                        if (i21 == 0 && y0VarZ3.f65020b == 0) {
                            i16 = iH;
                            d10 = null;
                        } else {
                            int i23 = y0VarZ3.f65020b;
                            if (i22 == 0) {
                                i15 = iC;
                                i16 = iH;
                                if (n10.getLayoutDirection() == n.Ltr) {
                                    iX0 = n10.x0(f10);
                                    i17 = iX0 + i15;
                                } else {
                                    iX1 = n10.x0(f10);
                                    i17 = ((i16 - iX1) - i21) - iB;
                                }
                            } else {
                                i15 = iC;
                                i16 = iH;
                                if (i22 != 2 && i22 != 3) {
                                    i17 = (((i16 - i21) + i15) - iB) / 2;
                                } else if (n10.getLayoutDirection() == n.Ltr) {
                                    iX1 = n10.x0(f10);
                                    i17 = ((i16 - iX1) - i21) - iB;
                                } else {
                                    iX0 = n10.x0(f10);
                                    i17 = iX0 + i15;
                                }
                            }
                            d10 = new D1(i17, i23);
                        }
                        final y0 y0VarZ4 = ((Z) v.b0(n10.S(Q3.BottomBar, pVar5))).z(jA);
                        boolean z15 = y0VarZ4.f65019a == 0 && y0VarZ4.f65020b == 0;
                        if (d10 != null) {
                            int i24 = d10.f78049b;
                            if (z15 || i22 == 3) {
                                iX2 = n10.x0(f10) + i24;
                                iA = t1Var2.a(n10);
                            } else {
                                iX2 = y0VarZ4.f65020b + i24;
                                iA = n10.x0(f10);
                            }
                            numValueOf = Integer.valueOf(iA + iX2);
                        } else {
                            numValueOf = null;
                        }
                        int i25 = y0VarZ2.f65020b;
                        if (i25 != 0) {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                Integer numValueOf2 = z15 ? null : Integer.valueOf(y0VarZ4.f65020b);
                                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : t1Var2.a(n10);
                            }
                            i18 = i25 + iIntValue;
                        } else {
                            i18 = 0;
                        }
                        C2079m0 c2079m0 = new C2079m0(t1Var2, n10);
                        final D1 d11 = d10;
                        l10.f78357b.setValue(new T0(O0.d(c2079m0, n10.getLayoutDirection()), (y0VarZ.f65019a == 0 && y0VarZ.f65020b == 0) ? c2079m0.d() : n10.q1(y0VarZ.f65020b), O0.c(c2079m0, n10.getLayoutDirection()), z15 ? c2079m0.a() : n10.q1(y0VarZ4.f65020b)));
                        final y0 y0VarZ5 = ((Z) v.b0(n10.S(Q3.MainContent, pVar4))).z(jA);
                        final int i26 = i18;
                        final int i27 = i16;
                        return n10.G0(i27, iG, y.f36259a, new l() { // from class: w0.H3
                            @Override // p308oi.l
                            public final Object invoke(Object obj3) {
                                y0.a aVar2 = (y0.a) obj3;
                                aVar2.h(y0VarZ5, 0, 0, 0.0f);
                                aVar2.h(y0VarZ, 0, 0, 0.0f);
                                y0 y0Var = y0VarZ2;
                                int i28 = i27 - y0Var.f65019a;
                                N0 n11 = n10;
                                n layoutDirection2 = n11.getLayoutDirection();
                                t1 t1Var3 = t1Var2;
                                int iC2 = ((t1Var3.c(n11, layoutDirection2) + i28) - t1Var3.b(n11, n11.getLayoutDirection())) / 2;
                                int i29 = i26;
                                int i30 = iG;
                                aVar2.h(y0Var, iC2, i30 - i29, 0.0f);
                                y0 y0Var2 = y0VarZ4;
                                aVar2.h(y0Var2, 0, i30 - y0Var2.f65020b, 0.0f);
                                D1 d12 = d11;
                                if (d12 != null) {
                                    Integer num = numValueOf;
                                    kotlin.jvm.internal.l.d(num);
                                    aVar2.h(y0VarZ3, d12.f78048a, i30 - num.intValue(), 0.0f);
                                }
                                return Unit.f62964a;
                            }
                        });
                    }
                };
                c6994qI.t(pVar6);
                objA7 = pVar6;
            } else {
                i12 = 1;
                i13 = 0;
            }
            K0.a(null, (p) objA7, c6994qI, i13, i12);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, hVar, hVar2, hVar3, hVar4, t1Var, hVar5, i11) { // from class: w0.G3

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f78202a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h f78203b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ h f78204c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ h f78205d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ h f78206e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ t1 f78207f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ h f78208g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    h hVar6 = this.f78204c;
                    t1 t1Var2 = this.f78207f;
                    h hVar7 = this.f78208g;
                    P3.b(this.f78202a, this.f78203b, hVar6, this.f78205d, this.f78206e, t1Var2, hVar7, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
