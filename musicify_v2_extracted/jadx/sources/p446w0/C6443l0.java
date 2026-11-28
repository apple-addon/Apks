package p446w0;

import Bd.c;
import C4.f;
import H0.h;
import H0.i;
import I.C1231c;
import I.C1253n;
import I.i1;
import J3.C1344j;
import K.M;
import M0.q;
import Nj.B;
import Q.b;
import Q.d;
import Q.g;
import Q.j;
import Q.k;
import Q.m;
import S.O0;
import S.T0;
import V0.C2558y;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p486y0.C6902w;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.P0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: renamed from: w0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6443l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0 f79343b;

    static {
        float f10 = 8;
        f79342a = f10;
        O0.a(f10, 2);
        f79343b = O0.a(f10, 2);
        O0.a(f10, 2);
    }

    public static final void a(final h hVar, final X x10, final long j10, final h hVar2, final long j11, final long j12, final float f10, final T0 t9, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2070754602);
        int i11 = i10 | (c6994qI.C(hVar) ? 4 : 2) | (c6994qI.O(x10) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(null) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(null) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.f(j11) ? 1048576 : 524288) | (c6994qI.f(j12) ? 8388608 : 4194304) | (c6994qI.d(f10) ? 67108864 : 33554432) | (c6994qI.O(t9) ? 536870912 : 268435456);
        if (c6994qI.s(i11 & 1, (306783379 & i11) != 306783378)) {
            F.b(new P0[]{C6519w0.f79895a.b(new C2558y(j10)), S5.f78580a.b(x10)}, i.c(-668234218, true, new C6422i0(f10, t9, hVar2, j11, hVar, j12), c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(x10, j10, hVar2, j11, j12, f10, t9, i10) { // from class: w0.f0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ X f79121b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f79122c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ h f79123d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f79124e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f79125f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f79126g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ T0 f79127h;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    h hVar3 = this.f79120a;
                    float f11 = this.f79126g;
                    T0 t10 = this.f79127h;
                    C6443l0.a(hVar3, this.f79121b, this.f79122c, this.f79123d, this.f79124e, this.f79125f, f11, t10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x0146  */
    public static final void b(final boolean z10, final a aVar, final h hVar, final O0.i iVar, boolean z11, h hVar2, final f0 f0Var, final V3 v9, Y3 y10, M m10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        h hVar3;
        O0.i iVar2;
        boolean z12;
        int i13;
        h hVar4;
        int i14;
        int i15;
        V3 v10;
        boolean z13;
        final boolean z14;
        final h hVar5;
        final Y3 y11;
        final M mB;
        S0 s0A0;
        int i16;
        long jE;
        long j10;
        long jB;
        float f10;
        float f11;
        boolean z15;
        int i17;
        int i18;
        C6994q c6994qI = interfaceC6988n.i(-1385473344);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            hVar3 = hVar;
            i12 |= c6994qI.C(hVar3) ? 256 : 128;
        } else {
            hVar3 = hVar;
        }
        if ((i10 & 3072) == 0) {
            iVar2 = iVar;
            i12 |= c6994qI.O(iVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            iVar2 = iVar;
        }
        int i19 = i11 & 16;
        if (i19 == 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                i12 |= c6994qI.c(z12) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    hVar4 = hVar2;
                    if (c6994qI.C(hVar4)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
                i15 = i12 | 1572864;
                if ((i10 & 12582912) != 0) {
                    if (c6994qI.O(f0Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i15 |= i18;
                }
                if ((100663296 & i10) == 0) {
                    v10 = v9;
                    if (c6994qI.O(v10)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i15 |= i17;
                } else {
                    v10 = v9;
                }
                if ((805306368 & i10) == 0) {
                    i15 |= 268435456;
                }
                if ((306783379 & i15) == 306783378) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (c6994qI.s(i15 & 1, z13)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i19 != 0) {
                            z12 = true;
                        }
                        if (i13 != 0) {
                            hVar4 = null;
                        }
                        float f12 = G1.f78194a;
                        float f13 = C6902w.f84758e;
                        Y3 y12 = new Y3(f13, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f13);
                        i16 = i15 & (-1879048193);
                        jE = C6478q0.e(C6902w.f84767o, c6994qI);
                        j10 = C2558y.f23310h;
                        jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                        f10 = C6902w.f84768p;
                        f11 = C6902w.f84765m;
                        if (z12) {
                            if (z10) {
                                jE = j10;
                            }
                        } else if (z10) {
                            jE = j10;
                        } else {
                            jE = jB;
                        }
                        if (z10) {
                            f10 = f11;
                        }
                        hVar5 = hVar4;
                        mB = c.b(jE, f10);
                        z15 = z12;
                        y11 = y12;
                    } else {
                        c6994qI.I();
                        i16 = i15 & (-1879048193);
                        z15 = z12;
                        hVar5 = hVar4;
                        y11 = y10;
                        mB = m10;
                    }
                    c6994qI.Z();
                    int i20 = i16 << 3;
                    int i21 = i16 << 6;
                    h hVar6 = hVar3;
                    c(z10, iVar2, aVar, z15, hVar6, o6.a(C6902w.f84769q, c6994qI), hVar5, f0Var, v10, y11, mB, G1.f78194a, f79343b, c6994qI, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i20 & 896) | ((i16 >> 3) & 7168) | (i21 & 57344) | (i20 & 3670016) | (234881024 & i21) | (1879048192 & i21), ((i16 >> 24) & 14) | 224256);
                    z14 = z15;
                } else {
                    c6994qI.I();
                    z14 = z12;
                    hVar5 = hVar4;
                    y11 = y10;
                    mB = m10;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.d0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar7 = hVar;
                            V3 v11 = v9;
                            M m11 = mB;
                            C6443l0.b(z10, aVar, hVar7, iVar, z14, hVar5, f0Var, v11, y11, m11, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 196608;
            hVar4 = hVar2;
            i15 = i12 | 1572864;
            if ((i10 & 12582912) != 0) {
                if (c6994qI.O(f0Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i15 |= i18;
            }
            if ((100663296 & i10) == 0) {
                v10 = v9;
                if (c6994qI.O(v10)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i15 |= i17;
            } else {
                v10 = v9;
            }
            if ((805306368 & i10) == 0) {
                i15 |= 268435456;
            }
            if ((306783379 & i15) == 306783378) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (c6994qI.s(i15 & 1, z13)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        hVar4 = null;
                    }
                    float f14 = G1.f78194a;
                    float f15 = C6902w.f84758e;
                    Y3 y13 = new Y3(f15, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f15);
                    i16 = i15 & (-1879048193);
                    jE = C6478q0.e(C6902w.f84767o, c6994qI);
                    j10 = C2558y.f23310h;
                    jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                    f10 = C6902w.f84768p;
                    f11 = C6902w.f84765m;
                    if (z12) {
                        if (z10) {
                            jE = j10;
                        }
                    } else if (z10) {
                        jE = j10;
                    } else {
                        jE = jB;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    hVar5 = hVar4;
                    mB = c.b(jE, f10);
                    z15 = z12;
                    y11 = y13;
                } else {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        hVar4 = null;
                    }
                    float f16 = G1.f78194a;
                    float f17 = C6902w.f84758e;
                    Y3 y14 = new Y3(f17, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f17);
                    i16 = i15 & (-1879048193);
                    jE = C6478q0.e(C6902w.f84767o, c6994qI);
                    j10 = C2558y.f23310h;
                    jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                    f10 = C6902w.f84768p;
                    f11 = C6902w.f84765m;
                    if (z12) {
                        if (z10) {
                            jE = j10;
                        }
                    } else if (z10) {
                        jE = j10;
                    } else {
                        jE = jB;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    hVar5 = hVar4;
                    mB = c.b(jE, f10);
                    z15 = z12;
                    y11 = y14;
                }
                c6994qI.Z();
                int i22 = i16 << 3;
                int i23 = i16 << 6;
                h hVar7 = hVar3;
                c(z10, iVar2, aVar, z15, hVar7, o6.a(C6902w.f84769q, c6994qI), hVar5, f0Var, v10, y11, mB, G1.f78194a, f79343b, c6994qI, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i22 & 896) | ((i16 >> 3) & 7168) | (i23 & 57344) | (i22 & 3670016) | (234881024 & i23) | (1879048192 & i23), ((i16 >> 24) & 14) | 224256);
                z14 = z15;
            } else {
                c6994qI.I();
                z14 = z12;
                hVar5 = hVar4;
                y11 = y10;
                mB = m10;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.d0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar8 = hVar;
                        V3 v11 = v9;
                        M m11 = mB;
                        C6443l0.b(z10, aVar, hVar8, iVar, z14, hVar5, f0Var, v11, y11, m11, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 24576;
        z12 = z11;
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                hVar4 = hVar2;
                if (c6994qI.C(hVar4)) {
                    i14 = 131072;
                } else {
                    i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i14;
            }
            i15 = i12 | 1572864;
            if ((i10 & 12582912) != 0) {
                if (c6994qI.O(f0Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i15 |= i18;
            }
            if ((100663296 & i10) == 0) {
                v10 = v9;
                if (c6994qI.O(v10)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i15 |= i17;
            } else {
                v10 = v9;
            }
            if ((805306368 & i10) == 0) {
                i15 |= 268435456;
            }
            if ((306783379 & i15) == 306783378) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (c6994qI.s(i15 & 1, z13)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        hVar4 = null;
                    }
                    float f18 = G1.f78194a;
                    float f19 = C6902w.f84758e;
                    Y3 y15 = new Y3(f19, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f19);
                    i16 = i15 & (-1879048193);
                    jE = C6478q0.e(C6902w.f84767o, c6994qI);
                    j10 = C2558y.f23310h;
                    jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                    f10 = C6902w.f84768p;
                    f11 = C6902w.f84765m;
                    if (z12) {
                        if (z10) {
                            jE = j10;
                        }
                    } else if (z10) {
                        jE = j10;
                    } else {
                        jE = jB;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    hVar5 = hVar4;
                    mB = c.b(jE, f10);
                    z15 = z12;
                    y11 = y15;
                } else {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        hVar4 = null;
                    }
                    float f110 = G1.f78194a;
                    float f111 = C6902w.f84758e;
                    Y3 y16 = new Y3(f111, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f111);
                    i16 = i15 & (-1879048193);
                    jE = C6478q0.e(C6902w.f84767o, c6994qI);
                    j10 = C2558y.f23310h;
                    jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                    f10 = C6902w.f84768p;
                    f11 = C6902w.f84765m;
                    if (z12) {
                        if (z10) {
                            jE = j10;
                        }
                    } else if (z10) {
                        jE = j10;
                    } else {
                        jE = jB;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    hVar5 = hVar4;
                    mB = c.b(jE, f10);
                    z15 = z12;
                    y11 = y16;
                }
                c6994qI.Z();
                int i24 = i16 << 3;
                int i25 = i16 << 6;
                h hVar8 = hVar3;
                c(z10, iVar2, aVar, z15, hVar8, o6.a(C6902w.f84769q, c6994qI), hVar5, f0Var, v10, y11, mB, G1.f78194a, f79343b, c6994qI, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i24 & 896) | ((i16 >> 3) & 7168) | (i25 & 57344) | (i24 & 3670016) | (234881024 & i25) | (1879048192 & i25), ((i16 >> 24) & 14) | 224256);
                z14 = z15;
            } else {
                c6994qI.I();
                z14 = z12;
                hVar5 = hVar4;
                y11 = y10;
                mB = m10;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.d0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar9 = hVar;
                        V3 v11 = v9;
                        M m11 = mB;
                        C6443l0.b(z10, aVar, hVar9, iVar, z14, hVar5, f0Var, v11, y11, m11, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        hVar4 = hVar2;
        i15 = i12 | 1572864;
        if ((i10 & 12582912) != 0) {
            if (c6994qI.O(f0Var)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i15 |= i18;
        }
        if ((100663296 & i10) == 0) {
            v10 = v9;
            if (c6994qI.O(v10)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i15 |= i17;
        } else {
            v10 = v9;
        }
        if ((805306368 & i10) == 0) {
            i15 |= 268435456;
        }
        if ((306783379 & i15) == 306783378) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (c6994qI.s(i15 & 1, z13)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    hVar4 = null;
                }
                float f112 = G1.f78194a;
                float f113 = C6902w.f84758e;
                Y3 y17 = new Y3(f113, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f113);
                i16 = i15 & (-1879048193);
                jE = C6478q0.e(C6902w.f84767o, c6994qI);
                j10 = C2558y.f23310h;
                jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                f10 = C6902w.f84768p;
                f11 = C6902w.f84765m;
                if (z12) {
                    if (z10) {
                        jE = j10;
                    }
                } else if (z10) {
                    jE = j10;
                } else {
                    jE = jB;
                }
                if (z10) {
                    f10 = f11;
                }
                hVar5 = hVar4;
                mB = c.b(jE, f10);
                z15 = z12;
                y11 = y17;
            } else {
                if (i19 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    hVar4 = null;
                }
                float f114 = G1.f78194a;
                float f115 = C6902w.f84758e;
                Y3 y18 = new Y3(f115, C6902w.f84766n, C6902w.f84764k, C6902w.l, C6902w.f84757d, f115);
                i16 = i15 & (-1879048193);
                jE = C6478q0.e(C6902w.f84767o, c6994qI);
                j10 = C2558y.f23310h;
                jB = C2558y.b(C6478q0.e(C6902w.f84761h, c6994qI), C6902w.f84762i);
                f10 = C6902w.f84768p;
                f11 = C6902w.f84765m;
                if (z12) {
                    if (z10) {
                        jE = j10;
                    }
                } else if (z10) {
                    jE = j10;
                } else {
                    jE = jB;
                }
                if (z10) {
                    f10 = f11;
                }
                hVar5 = hVar4;
                mB = c.b(jE, f10);
                z15 = z12;
                y11 = y18;
            }
            c6994qI.Z();
            int i26 = i16 << 3;
            int i27 = i16 << 6;
            h hVar9 = hVar3;
            c(z10, iVar2, aVar, z15, hVar9, o6.a(C6902w.f84769q, c6994qI), hVar5, f0Var, v10, y11, mB, G1.f78194a, f79343b, c6994qI, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i26 & 896) | ((i16 >> 3) & 7168) | (i27 & 57344) | (i26 & 3670016) | (234881024 & i27) | (1879048192 & i27), ((i16 >> 24) & 14) | 224256);
            z14 = z15;
        } else {
            c6994qI.I();
            z14 = z12;
            hVar5 = hVar4;
            y11 = y10;
            mB = m10;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.d0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar10 = hVar;
                    V3 v11 = v9;
                    M m11 = mB;
                    C6443l0.b(z10, aVar, hVar10, iVar, z14, hVar5, f0Var, v11, y11, m11, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    public static final void c(final boolean z10, final O0.i iVar, final a aVar, final boolean z11, final h hVar, final X x10, final h hVar2, final f0 f0Var, final V3 v9, final Y3 y10, final M m10, final float f10, final T0 t9, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        C6994q c6994q;
        long j10;
        float f11;
        C1231c c1231c;
        boolean z12;
        boolean z13;
        C1253n c1253n;
        ?? r10;
        C6994q c6994qI = interfaceC6988n.i(1786844928);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.c(z11) ? 2048 : 1024;
        }
        int i14 = i10 & 24576;
        int i15 = C.ROLE_FLAG_EASY_TO_READ;
        if (i14 == 0) {
            i12 |= c6994qI.C(hVar) ? 16384 : 8192;
        }
        int i16 = i10 & 196608;
        int i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i16 == 0) {
            i12 |= c6994qI.O(x10) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c6994qI.C(hVar2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c6994qI.C(null) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c6994qI.C(null) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.O(f0Var) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.O(v9) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(y10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(m10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.d(f10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c6994qI.O(t9)) {
                i15 = 16384;
            }
            i13 |= i15;
        }
        if ((i11 & 196608) == 0) {
            if (c6994qI.O(null)) {
                i17 = 131072;
            }
            i13 |= i17;
        }
        int i18 = i12;
        if (c6994qI.s(i18 & 1, ((306783379 & i12) == 306783378 && (i13 & 74899) == 74898) ? false : true)) {
            c6994qI.P(73215547);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            k kVar = (k) objA;
            c6994qI.Y(false);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new B(8);
                c6994qI.t(objA2);
            }
            O0.i iVarB = v.b(iVar, false, (l) objA2);
            if (z11) {
                j10 = !z10 ? v9.f78689a : v9.f78697i;
            } else {
                j10 = z10 ? v9.f78698j : v9.f78693e;
            }
            long j11 = j10;
            if (y10 == null) {
                c6994qI.P(73531126);
                c6994qI.Y(false);
                kVar = kVar;
                r10 = 0;
                c1253n = null;
                z13 = true;
            } else {
                c6994qI.P(-828912021);
                int i19 = ((i18 >> 9) & 14) | ((i13 << 3) & 896);
                Object objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new q();
                    c6994qI.t(objA3);
                }
                q qVar = (q) objA3;
                Object objA4 = c6994qI.A();
                if (objA4 == c0912a) {
                    objA4 = f.h(null);
                    c6994qI.t(objA4);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA4;
                boolean zO = c6994qI.O(kVar);
                Object objA5 = c6994qI.A();
                if (zO || objA5 == c0912a) {
                    objA5 = new W3(kVar, qVar, null);
                    c6994qI.t(objA5);
                }
                V.g(kVar, (p) objA5, c6994qI);
                j jVar = (j) p042bi.v.m0(qVar);
                if (!z11) {
                    f11 = y10.f78805f;
                } else if (jVar instanceof m.b) {
                    f11 = y10.f78801b;
                } else if (jVar instanceof g) {
                    f11 = y10.f78803d;
                } else if (jVar instanceof d) {
                    f11 = y10.f78802c;
                } else {
                    f11 = jVar instanceof b ? y10.f78804e : y10.f78800a;
                }
                Object objA6 = c6994qI.A();
                if (objA6 == c0912a) {
                    objA6 = new C1231c(new O1.f(f11), i1.f6770c, null, 12);
                    c6994qI.t(objA6);
                }
                C1231c c1231c2 = (C1231c) objA6;
                O1.f fVar = new O1.f(f11);
                boolean zC = c6994qI.C(c1231c2) | c6994qI.d(f11) | ((((i19 & 14) ^ 6) > 4 && c6994qI.c(z11)) || (i19 & 6) == 4) | c6994qI.C(jVar);
                Object objA7 = c6994qI.A();
                if (zC || objA7 == c0912a) {
                    c1231c = c1231c2;
                    z12 = false;
                    z13 = true;
                    X3 x11 = new X3(c1231c, f11, z11, jVar, interfaceC7000t0, null);
                    c6994qI.t(x11);
                    objA7 = x11;
                } else {
                    c1231c = c1231c2;
                    z12 = false;
                    z13 = true;
                }
                V.g(fVar, (p) objA7, c6994qI);
                c1253n = c1231c.f6717c;
                c6994qI.Y(z12);
                r10 = z12;
            }
            C6994q c6994q2 = c6994qI;
            C6455m5.b(z10, aVar, iVarB, z11, f0Var, j11, c1253n != null ? ((O1.f) c1253n.f6803b.getValue()).f14397a : (float) r10, m10, kVar, i.c(-990050154, z13, new C6429j0(v9, z11, z10, hVar, x10, hVar2, f10, t9), c6994qI), c6994q2, (i18 & 14) | ((i18 >> 3) & 112) | (i18 & 7168) | ((i18 >> 15) & 57344) | ((i13 << 21) & 1879048192), 192);
            c6994q = c6994q2;
        } else {
            C6994q c6994q3 = c6994qI;
            c6994q3.I();
            c6994q = c6994q3;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.e0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    h hVar3 = hVar;
                    V3 v10 = v9;
                    float f12 = f10;
                    T0 t10 = t9;
                    C6443l0.c(z10, iVar, aVar, z11, hVar3, x10, hVar2, f0Var, v10, y10, m10, f12, t10, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
