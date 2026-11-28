package p446w0;

import C4.f;
import H0.h;
import I.C1230b0;
import K.i1;
import K.p1;
import O0.i;
import O1.c;
import S.T0;
import S1.C2116k;
import S1.T;
import V0.C2558y;
import V0.f0;
import V0.l0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p009a7.b;
import p308oi.a;
import p308oi.p;
import p312p1.C5675o0;
import p466x0.Y;
import p486y0.y;
import p486y0.z;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f79667a = new T(true, 14);

    /* JADX WARN: Code duplicated, block: B:102:0x020e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0224  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0126  */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:93:0x018d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x01bd  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final boolean z10, final a aVar, i iVar, long j10, p1 p1Var, T t9, f0 f0Var, long j11, float f10, float f11, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        a aVar2;
        i iVar2;
        int i12;
        f0 f0Var2;
        int i13;
        long jE;
        int i14;
        int i15;
        float f12;
        int i16;
        boolean z11;
        C6994q c6994q;
        final p1 p1Var2;
        final T t10;
        final float f13;
        final i iVar3;
        final f0 f0Var3;
        final long j12;
        final long j13;
        final float f14;
        S0 s0A0;
        i iVar4;
        long jFloatToRawIntBits;
        int i17;
        int i18;
        f0 f0VarB;
        T t11;
        i iVar5;
        float f15;
        p1 p1Var3;
        f0 f0Var4;
        int i19;
        long j14;
        float f16;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        C1230b0 c1230b0;
        Object objA2;
        InterfaceC7000t0 interfaceC7000t0;
        c cVar;
        boolean zO;
        Object objA3;
        C6994q c6994qI = interfaceC6988n.i(1725609375);
        int i20 = i10 | (c6994qI.c(z10) ? 4 : 2);
        if ((i10 & 48) == 0) {
            aVar2 = aVar;
            i20 |= c6994qI.C(aVar2) ? 32 : 16;
        } else {
            aVar2 = aVar;
        }
        int i21 = 4 & i11;
        if (i21 != 0) {
            i12 = i20 | BR.showDescription;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = i20 | (c6994qI.O(iVar2) ? 256 : 128);
        }
        int i22 = i12 | 207872;
        if ((i11 & 64) == 0) {
            f0Var2 = f0Var;
            int i23 = c6994qI.O(f0Var2) ? 1048576 : 524288;
            i13 = i22 | i23;
            if ((i10 & 12582912) == 0) {
                if ((i11 & 128) == 0) {
                    jE = j11;
                    int i24 = c6994qI.f(jE) ? 8388608 : 4194304;
                    i13 |= i24;
                } else {
                    jE = j11;
                }
                i13 |= i24;
            } else {
                jE = j11;
            }
            i14 = 100663296 | i13;
            i15 = i11 & 512;
            if (i15 != 0) {
                if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
                    f12 = f11;
                    if (c6994qI.d(f12)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i14 |= i16;
                }
                if ((306783379 & i14) == 306783378) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i14 & 1, z11)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i21 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        float f17 = 0;
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L);
                        p1 p1VarB = i1.b(c6994qI);
                        i17 = i14 & (-57345);
                        if ((i11 & 64) != 0) {
                            float f18 = C6368a2.f78882a;
                            f0VarB = C6391d4.b(z.f84793c, c6994qI);
                            i18 = i14 & (-3727361);
                        } else {
                            f0 f0Var5 = f0Var2;
                            i18 = i17;
                            f0VarB = f0Var5;
                        }
                        if ((128 & i11) != 0) {
                            float f19 = C6368a2.f78882a;
                            jE = C6478q0.e(z.f84791a, c6994qI);
                            i18 &= -29360129;
                        }
                        float f20 = C6368a2.f78882a;
                        if (i15 != 0) {
                            f12 = C6368a2.f78883b;
                        }
                        t11 = f79667a;
                        iVar5 = iVar4;
                        f15 = f12;
                        p1Var3 = p1VarB;
                        f0Var4 = f0VarB;
                        i19 = i18;
                        j14 = jE;
                        f16 = f20;
                    } else {
                        c6994qI.I();
                        i19 = i14 & (-57345);
                        if ((i11 & 64) != 0) {
                            i19 = i14 & (-3727361);
                        }
                        if ((128 & i11) != 0) {
                            i19 &= -29360129;
                        }
                        jFloatToRawIntBits = j10;
                        p1Var3 = p1Var;
                        t11 = t9;
                        f16 = f10;
                        f15 = f12;
                        iVar5 = iVar2;
                        f0Var4 = f0Var2;
                        j14 = jE;
                    }
                    c6994qI.Z();
                    objA = c6994qI.A();
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = new C1230b0(Boolean.FALSE);
                        c6994qI.t(objA);
                    }
                    c1230b0 = (C1230b0) objA;
                    c1230b0.I(Boolean.valueOf(z10));
                    if (!((Boolean) c1230b0.f6712b.getValue()).booleanValue() || ((Boolean) c1230b0.f6713c.getValue()).booleanValue()) {
                        c6994qI.P(1165905588);
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = f.h(new l0(l0.f23288b));
                            c6994qI.t(objA2);
                        }
                        interfaceC7000t0 = (InterfaceC7000t0) objA2;
                        cVar = (c) c6994qI.y(C5675o0.f67966h);
                        zO = c6994qI.O(cVar);
                        objA3 = c6994qI.A();
                        if (zO || objA3 == c0912a) {
                            objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                            c6994qI.t(objA3);
                        }
                        C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                        c6994q = c6994qI;
                        c6994q.Y(false);
                    } else {
                        c6994qI.P(1166965571);
                        c6994qI.Y(false);
                        c6994q = c6994qI;
                    }
                    j13 = jFloatToRawIntBits;
                    t10 = t11;
                    iVar3 = iVar5;
                    p1Var2 = p1Var3;
                    f0Var3 = f0Var4;
                    j12 = j14;
                    f14 = f16;
                    f13 = f15;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    p1Var2 = p1Var;
                    t10 = t9;
                    f13 = f12;
                    iVar3 = iVar2;
                    f0Var3 = f0Var2;
                    j12 = jE;
                    j13 = j10;
                    f14 = f10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar2 = hVar;
                            int i25 = i11;
                            r.a(z10, aVar, iVar3, j13, p1Var2, t10, f0Var3, j12, f14, f13, hVar2, (InterfaceC6988n) obj, iM, i25);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 = 905969664 | i13;
            f12 = f11;
            if ((306783379 & i14) == 306783378) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i14 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    float f110 = 0;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f110)) << 32) | (((long) Float.floatToRawIntBits(f110)) & 4294967295L);
                    p1 p1VarB2 = i1.b(c6994qI);
                    i17 = i14 & (-57345);
                    if ((i11 & 64) != 0) {
                        float f111 = C6368a2.f78882a;
                        f0VarB = C6391d4.b(z.f84793c, c6994qI);
                        i18 = i14 & (-3727361);
                    } else {
                        f0 f0Var6 = f0Var2;
                        i18 = i17;
                        f0VarB = f0Var6;
                    }
                    if ((128 & i11) != 0) {
                        float f112 = C6368a2.f78882a;
                        jE = C6478q0.e(z.f84791a, c6994qI);
                        i18 &= -29360129;
                    }
                    float f21 = C6368a2.f78882a;
                    if (i15 != 0) {
                        f12 = C6368a2.f78883b;
                    }
                    t11 = f79667a;
                    iVar5 = iVar4;
                    f15 = f12;
                    p1Var3 = p1VarB2;
                    f0Var4 = f0VarB;
                    i19 = i18;
                    j14 = jE;
                    f16 = f21;
                } else {
                    if (i21 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    float f113 = 0;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f113)) << 32) | (((long) Float.floatToRawIntBits(f113)) & 4294967295L);
                    p1 p1VarB3 = i1.b(c6994qI);
                    i17 = i14 & (-57345);
                    if ((i11 & 64) != 0) {
                        float f114 = C6368a2.f78882a;
                        f0VarB = C6391d4.b(z.f84793c, c6994qI);
                        i18 = i14 & (-3727361);
                    } else {
                        f0 f0Var7 = f0Var2;
                        i18 = i17;
                        f0VarB = f0Var7;
                    }
                    if ((128 & i11) != 0) {
                        float f115 = C6368a2.f78882a;
                        jE = C6478q0.e(z.f84791a, c6994qI);
                        i18 &= -29360129;
                    }
                    float f22 = C6368a2.f78882a;
                    if (i15 != 0) {
                        f12 = C6368a2.f78883b;
                    }
                    t11 = f79667a;
                    iVar5 = iVar4;
                    f15 = f12;
                    p1Var3 = p1VarB3;
                    f0Var4 = f0VarB;
                    i19 = i18;
                    j14 = jE;
                    f16 = f22;
                }
                c6994qI.Z();
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new C1230b0(Boolean.FALSE);
                    c6994qI.t(objA);
                }
                c1230b0 = (C1230b0) objA;
                c1230b0.I(Boolean.valueOf(z10));
                if (((Boolean) c1230b0.f6712b.getValue()).booleanValue()) {
                    c6994qI.P(1165905588);
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = f.h(new l0(l0.f23288b));
                        c6994qI.t(objA2);
                    }
                    interfaceC7000t0 = (InterfaceC7000t0) objA2;
                    cVar = (c) c6994qI.y(C5675o0.f67966h);
                    zO = c6994qI.O(cVar);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    }
                    C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                    c6994q = c6994qI;
                    c6994q.Y(false);
                } else {
                    c6994qI.P(1165905588);
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = f.h(new l0(l0.f23288b));
                        c6994qI.t(objA2);
                    }
                    interfaceC7000t0 = (InterfaceC7000t0) objA2;
                    cVar = (c) c6994qI.y(C5675o0.f67966h);
                    zO = c6994qI.O(cVar);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    }
                    C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                    c6994q = c6994qI;
                    c6994q.Y(false);
                }
                j13 = jFloatToRawIntBits;
                t10 = t11;
                iVar3 = iVar5;
                p1Var2 = p1Var3;
                f0Var3 = f0Var4;
                j12 = j14;
                f14 = f16;
                f13 = f15;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                p1Var2 = p1Var;
                t10 = t9;
                f13 = f12;
                iVar3 = iVar2;
                f0Var3 = f0Var2;
                j12 = jE;
                j13 = j10;
                f14 = f10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        int i25 = i11;
                        r.a(z10, aVar, iVar3, j13, p1Var2, t10, f0Var3, j12, f14, f13, hVar2, (InterfaceC6988n) obj, iM, i25);
                        return Unit.f62964a;
                    }
                };
            }
        }
        f0Var2 = f0Var;
        i13 = i22 | i23;
        if ((i10 & 12582912) == 0) {
            if ((i11 & 128) == 0) {
                jE = j11;
                if (c6994qI.f(jE)) {
                }
                i13 |= i24;
            } else {
                jE = j11;
            }
            i13 |= i24;
        } else {
            jE = j11;
        }
        i14 = 100663296 | i13;
        i15 = i11 & 512;
        if (i15 != 0) {
            if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
                f12 = f11;
                if (c6994qI.d(f12)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i14 |= i16;
            }
            if ((306783379 & i14) == 306783378) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i14 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    float f116 = 0;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f116)) << 32) | (((long) Float.floatToRawIntBits(f116)) & 4294967295L);
                    p1 p1VarB4 = i1.b(c6994qI);
                    i17 = i14 & (-57345);
                    if ((i11 & 64) != 0) {
                        float f117 = C6368a2.f78882a;
                        f0VarB = C6391d4.b(z.f84793c, c6994qI);
                        i18 = i14 & (-3727361);
                    } else {
                        f0 f0Var8 = f0Var2;
                        i18 = i17;
                        f0VarB = f0Var8;
                    }
                    if ((128 & i11) != 0) {
                        float f118 = C6368a2.f78882a;
                        jE = C6478q0.e(z.f84791a, c6994qI);
                        i18 &= -29360129;
                    }
                    float f23 = C6368a2.f78882a;
                    if (i15 != 0) {
                        f12 = C6368a2.f78883b;
                    }
                    t11 = f79667a;
                    iVar5 = iVar4;
                    f15 = f12;
                    p1Var3 = p1VarB4;
                    f0Var4 = f0VarB;
                    i19 = i18;
                    j14 = jE;
                    f16 = f23;
                } else {
                    if (i21 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    float f119 = 0;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f119)) << 32) | (((long) Float.floatToRawIntBits(f119)) & 4294967295L);
                    p1 p1VarB5 = i1.b(c6994qI);
                    i17 = i14 & (-57345);
                    if ((i11 & 64) != 0) {
                        float f1110 = C6368a2.f78882a;
                        f0VarB = C6391d4.b(z.f84793c, c6994qI);
                        i18 = i14 & (-3727361);
                    } else {
                        f0 f0Var9 = f0Var2;
                        i18 = i17;
                        f0VarB = f0Var9;
                    }
                    if ((128 & i11) != 0) {
                        float f1111 = C6368a2.f78882a;
                        jE = C6478q0.e(z.f84791a, c6994qI);
                        i18 &= -29360129;
                    }
                    float f24 = C6368a2.f78882a;
                    if (i15 != 0) {
                        f12 = C6368a2.f78883b;
                    }
                    t11 = f79667a;
                    iVar5 = iVar4;
                    f15 = f12;
                    p1Var3 = p1VarB5;
                    f0Var4 = f0VarB;
                    i19 = i18;
                    j14 = jE;
                    f16 = f24;
                }
                c6994qI.Z();
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new C1230b0(Boolean.FALSE);
                    c6994qI.t(objA);
                }
                c1230b0 = (C1230b0) objA;
                c1230b0.I(Boolean.valueOf(z10));
                if (((Boolean) c1230b0.f6712b.getValue()).booleanValue()) {
                    c6994qI.P(1165905588);
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = f.h(new l0(l0.f23288b));
                        c6994qI.t(objA2);
                    }
                    interfaceC7000t0 = (InterfaceC7000t0) objA2;
                    cVar = (c) c6994qI.y(C5675o0.f67966h);
                    zO = c6994qI.O(cVar);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    }
                    C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                    c6994q = c6994qI;
                    c6994q.Y(false);
                } else {
                    c6994qI.P(1165905588);
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = f.h(new l0(l0.f23288b));
                        c6994qI.t(objA2);
                    }
                    interfaceC7000t0 = (InterfaceC7000t0) objA2;
                    cVar = (c) c6994qI.y(C5675o0.f67966h);
                    zO = c6994qI.O(cVar);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                        c6994qI.t(objA3);
                    }
                    C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                    c6994q = c6994qI;
                    c6994q.Y(false);
                }
                j13 = jFloatToRawIntBits;
                t10 = t11;
                iVar3 = iVar5;
                p1Var2 = p1Var3;
                f0Var3 = f0Var4;
                j12 = j14;
                f14 = f16;
                f13 = f15;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                p1Var2 = p1Var;
                t10 = t9;
                f13 = f12;
                iVar3 = iVar2;
                f0Var3 = f0Var2;
                j12 = jE;
                j13 = j10;
                f14 = f10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        int i25 = i11;
                        r.a(z10, aVar, iVar3, j13, p1Var2, t10, f0Var3, j12, f14, f13, hVar2, (InterfaceC6988n) obj, iM, i25);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 = 905969664 | i13;
        f12 = f11;
        if ((306783379 & i14) == 306783378) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (c6994qI.s(i14 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                float f1112 = 0;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f1112)) << 32) | (((long) Float.floatToRawIntBits(f1112)) & 4294967295L);
                p1 p1VarB6 = i1.b(c6994qI);
                i17 = i14 & (-57345);
                if ((i11 & 64) != 0) {
                    float f1113 = C6368a2.f78882a;
                    f0VarB = C6391d4.b(z.f84793c, c6994qI);
                    i18 = i14 & (-3727361);
                } else {
                    f0 f0Var10 = f0Var2;
                    i18 = i17;
                    f0VarB = f0Var10;
                }
                if ((128 & i11) != 0) {
                    float f1114 = C6368a2.f78882a;
                    jE = C6478q0.e(z.f84791a, c6994qI);
                    i18 &= -29360129;
                }
                float f25 = C6368a2.f78882a;
                if (i15 != 0) {
                    f12 = C6368a2.f78883b;
                }
                t11 = f79667a;
                iVar5 = iVar4;
                f15 = f12;
                p1Var3 = p1VarB6;
                f0Var4 = f0VarB;
                i19 = i18;
                j14 = jE;
                f16 = f25;
            } else {
                if (i21 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                float f1115 = 0;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f1115)) << 32) | (((long) Float.floatToRawIntBits(f1115)) & 4294967295L);
                p1 p1VarB7 = i1.b(c6994qI);
                i17 = i14 & (-57345);
                if ((i11 & 64) != 0) {
                    float f1116 = C6368a2.f78882a;
                    f0VarB = C6391d4.b(z.f84793c, c6994qI);
                    i18 = i14 & (-3727361);
                } else {
                    f0 f0Var11 = f0Var2;
                    i18 = i17;
                    f0VarB = f0Var11;
                }
                if ((128 & i11) != 0) {
                    float f1117 = C6368a2.f78882a;
                    jE = C6478q0.e(z.f84791a, c6994qI);
                    i18 &= -29360129;
                }
                float f26 = C6368a2.f78882a;
                if (i15 != 0) {
                    f12 = C6368a2.f78883b;
                }
                t11 = f79667a;
                iVar5 = iVar4;
                f15 = f12;
                p1Var3 = p1VarB7;
                f0Var4 = f0VarB;
                i19 = i18;
                j14 = jE;
                f16 = f26;
            }
            c6994qI.Z();
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C1230b0(Boolean.FALSE);
                c6994qI.t(objA);
            }
            c1230b0 = (C1230b0) objA;
            c1230b0.I(Boolean.valueOf(z10));
            if (((Boolean) c1230b0.f6712b.getValue()).booleanValue()) {
                c6994qI.P(1165905588);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = f.h(new l0(l0.f23288b));
                    c6994qI.t(objA2);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA2;
                cVar = (c) c6994qI.y(C5675o0.f67966h);
                zO = c6994qI.O(cVar);
                objA3 = c6994qI.A();
                if (zO) {
                    objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                    c6994qI.t(objA3);
                } else {
                    objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                    c6994qI.t(objA3);
                }
                C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                c6994q = c6994qI;
                c6994q.Y(false);
            } else {
                c6994qI.P(1165905588);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = f.h(new l0(l0.f23288b));
                    c6994qI.t(objA2);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA2;
                cVar = (c) c6994qI.y(C5675o0.f67966h);
                zO = c6994qI.O(cVar);
                objA3 = c6994qI.A();
                if (zO) {
                    objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                    c6994qI.t(objA3);
                } else {
                    objA3 = new Y(jFloatToRawIntBits, cVar, new b(interfaceC7000t0, 3));
                    c6994qI.t(objA3);
                }
                C2116k.a((Y) objA3, aVar2, t11, H0.i.c(-917492520, true, new C6477q(iVar5, c1230b0, interfaceC7000t0, p1Var3, f0Var4, j14, f16, f15, hVar), c6994qI), c6994qI, (i19 & 112) | 3456, 0);
                c6994q = c6994qI;
                c6994q.Y(false);
            }
            j13 = jFloatToRawIntBits;
            t10 = t11;
            iVar3 = iVar5;
            p1Var2 = p1Var3;
            f0Var3 = f0Var4;
            j12 = j14;
            f14 = f16;
            f13 = f15;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            p1Var2 = p1Var;
            t10 = t9;
            f13 = f12;
            iVar3 = iVar2;
            f0Var3 = f0Var2;
            j12 = jE;
            j13 = j10;
            f14 = f10;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    int i25 = i11;
                    r.a(z10, aVar, iVar3, j13, p1Var2, t10, f0Var3, j12, f14, f13, hVar2, (InterfaceC6988n) obj, iM, i25);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void b(final h hVar, final a aVar, i.a aVar2, h hVar2, boolean z10, C6375b2 c6375b2, T0 t9, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        h hVar3;
        int i12;
        boolean z11;
        C6994q c6994q;
        final i.a aVar3;
        final boolean z12;
        final C6375b2 c6375b3;
        final T0 t10;
        final h hVar4;
        S0 s0A0;
        C6464o0 c6464o0;
        C6375b2 c6375b4;
        int i13;
        T0 t11;
        i.a aVar4;
        C6375b2 c6375b5;
        boolean z13;
        C6994q c6994qI = interfaceC6988n.i(-532959117);
        int i14 = (c6994qI.C(aVar) ? 32 : 16) | i10;
        int i15 = i14 | BR.showDescription;
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                hVar3 = hVar2;
                i15 |= c6994qI.C(hVar3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i12 = i15 | 113991680;
            if ((38347923 & i12) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i12 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    i.a aVar5 = i.a.f14365a;
                    if (i16 != 0) {
                        hVar3 = null;
                    }
                    float f10 = C6368a2.f78882a;
                    c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                    c6375b4 = c6464o0.f79526h0;
                    if (c6375b4 == null) {
                        C6375b2 c6375b6 = new C6375b2(C6478q0.d(c6464o0, y.f84787g), C6478q0.d(c6464o0, y.f84788h), C6478q0.d(c6464o0, y.f84790j), C2558y.b(C6478q0.d(c6464o0, y.f84781a), y.f84782b), C2558y.b(C6478q0.d(c6464o0, y.f84783c), y.f84784d), C2558y.b(C6478q0.d(c6464o0, y.f84785e), y.f84786f));
                        c6464o0.f79526h0 = c6375b6;
                        c6375b4 = c6375b6;
                    }
                    i13 = i12 & (-3670017);
                    t11 = C6368a2.f78884c;
                    aVar4 = aVar5;
                    c6375b5 = c6375b4;
                    z13 = true;
                } else {
                    c6994qI.I();
                    i13 = i12 & (-3670017);
                    aVar4 = aVar2;
                    z13 = z10;
                    c6375b5 = c6375b2;
                    t11 = t9;
                    c6994qI = c6994qI;
                }
                h hVar5 = hVar3;
                c6994qI.Z();
                c6994q = c6994qI;
                C6431j2.b(hVar, aVar, aVar4, hVar5, z13, c6375b5, t11, c6994q, i13 & 268435454);
                aVar3 = aVar4;
                hVar4 = hVar5;
                z12 = z13;
                c6375b3 = c6375b5;
                t10 = t11;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                aVar3 = aVar2;
                z12 = z10;
                c6375b3 = c6375b2;
                t10 = t9;
                hVar4 = hVar3;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.p
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar6 = hVar;
                        T0 t12 = t10;
                        r.b(hVar6, aVar, aVar3, hVar4, z12, c6375b3, t12, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 = i14 | 3456;
        hVar3 = hVar2;
        i12 = i15 | 113991680;
        if ((38347923 & i12) != 38347922) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c6994qI.s(i12 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                i.a aVar6 = i.a.f14365a;
                if (i16 != 0) {
                    hVar3 = null;
                }
                float f11 = C6368a2.f78882a;
                c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                c6375b4 = c6464o0.f79526h0;
                if (c6375b4 == null) {
                    C6375b2 c6375b7 = new C6375b2(C6478q0.d(c6464o0, y.f84787g), C6478q0.d(c6464o0, y.f84788h), C6478q0.d(c6464o0, y.f84790j), C2558y.b(C6478q0.d(c6464o0, y.f84781a), y.f84782b), C2558y.b(C6478q0.d(c6464o0, y.f84783c), y.f84784d), C2558y.b(C6478q0.d(c6464o0, y.f84785e), y.f84786f));
                    c6464o0.f79526h0 = c6375b7;
                    c6375b4 = c6375b7;
                }
                i13 = i12 & (-3670017);
                t11 = C6368a2.f78884c;
                aVar4 = aVar6;
                c6375b5 = c6375b4;
                z13 = true;
            } else {
                i.a aVar7 = i.a.f14365a;
                if (i16 != 0) {
                    hVar3 = null;
                }
                float f12 = C6368a2.f78882a;
                c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                c6375b4 = c6464o0.f79526h0;
                if (c6375b4 == null) {
                    C6375b2 c6375b8 = new C6375b2(C6478q0.d(c6464o0, y.f84787g), C6478q0.d(c6464o0, y.f84788h), C6478q0.d(c6464o0, y.f84790j), C2558y.b(C6478q0.d(c6464o0, y.f84781a), y.f84782b), C2558y.b(C6478q0.d(c6464o0, y.f84783c), y.f84784d), C2558y.b(C6478q0.d(c6464o0, y.f84785e), y.f84786f));
                    c6464o0.f79526h0 = c6375b8;
                    c6375b4 = c6375b8;
                }
                i13 = i12 & (-3670017);
                t11 = C6368a2.f78884c;
                aVar4 = aVar7;
                c6375b5 = c6375b4;
                z13 = true;
            }
            h hVar6 = hVar3;
            c6994qI.Z();
            c6994q = c6994qI;
            C6431j2.b(hVar, aVar, aVar4, hVar6, z13, c6375b5, t11, c6994q, i13 & 268435454);
            aVar3 = aVar4;
            hVar4 = hVar6;
            z12 = z13;
            c6375b3 = c6375b5;
            t10 = t11;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            aVar3 = aVar2;
            z12 = z10;
            c6375b3 = c6375b2;
            t10 = t9;
            hVar4 = hVar3;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.p
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar7 = hVar;
                    T0 t12 = t10;
                    r.b(hVar7, aVar, aVar3, hVar4, z12, c6375b3, t12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
