package p446w0;

import Aa.g;
import F9.b;
import H0.h;
import J3.C1344j;
import K.C1565w;
import K.U;
import Kf.f;
import O0.c;
import O0.i;
import Q.k;
import Re.M;
import S.C2062f1;
import S.C2076l;
import V0.C2558y;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p447w1.C6557l;
import p447w1.v;
import p486y0.N;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N1 {
    public static final void a(a aVar, f0 f0Var, H1 h3, h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        a aVar2;
        final h hVar2;
        final H1 h10;
        final f0 f0Var2;
        i.a aVar3 = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(-399178234);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(aVar3) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(true) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(h3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11 | 196608;
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        if (c6994qI.s(i12 & 1, (599187 & i12) != 599186)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                f0Var = C6391d4.b(N.f84307b, c6994qI);
            } else {
                c6994qI.I();
            }
            int i13 = i12 & (-7169);
            f0 f0Var3 = f0Var;
            c6994qI.Z();
            int i14 = (i13 & 14) | 196608 | (i13 & 112) | (i13 & 896) | (57344 & i13);
            int i15 = i13 << 3;
            aVar2 = aVar;
            d(aVar2, f0Var3, h3, hVar, c6994qI, i14 | (3670016 & i15) | (i15 & 29360128));
            h10 = h3;
            hVar2 = hVar;
            f0Var2 = f0Var3;
        } else {
            aVar2 = aVar;
            hVar2 = hVar;
            h10 = h3;
            c6994qI.I();
            f0Var2 = f0Var;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final a aVar4 = aVar2;
            s0A0.f85921d = new p() { // from class: w0.L1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    H1 h11 = h10;
                    h hVar3 = hVar2;
                    N1.a(aVar4, f0Var2, h11, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void b(final a aVar, i iVar, boolean z10, H1 h3, f0 f0Var, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final i iVar2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        boolean z12;
        final f0 f0Var2;
        final boolean z13;
        final H1 h10;
        S0 s0A0;
        i iVar3;
        H1 h1A;
        f0 f0VarB;
        boolean z14;
        i iVar4;
        int i16;
        int i17;
        C6994q c6994qI = interfaceC6988n.i(1413012038);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    z11 = z10;
                    if (c6994qI.c(z11)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    i12 |= 1024;
                }
                i15 = i12 | 24576;
                if ((196608 & i10) == 0) {
                    i15 = 90112 | i12;
                }
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i15 |= i17;
                }
                if ((599187 & i15) != 599186) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c6994qI.s(i15 & 1, z12)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i18 != 0) {
                            iVar3 = i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        boolean z15 = i13 == 0 ? z11 : true;
                        h1A = I1.a(c6994qI);
                        f0VarB = C6391d4.b(N.f84307b, c6994qI);
                        z14 = z15;
                        iVar4 = iVar3;
                        i16 = i15 & (-465921);
                    } else {
                        c6994qI.I();
                        i16 = i15 & (-465921);
                        h1A = h3;
                        f0VarB = f0Var;
                        iVar4 = iVar2;
                        z14 = z11;
                    }
                    c6994qI.Z();
                    int i19 = i16 << 3;
                    c(iVar4, aVar, z14, f0VarB, h1A, hVar, c6994qI, ((i16 >> 3) & 14) | (i19 & 112) | (i16 & 896) | (i19 & 458752) | (i16 & 3670016));
                    iVar2 = iVar4;
                    z13 = z14;
                    f0Var2 = f0VarB;
                    h10 = h1A;
                } else {
                    c6994qI.I();
                    f0Var2 = f0Var;
                    z13 = z11;
                    h10 = h3;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.J1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar2 = hVar;
                            N1.b(aVar, iVar2, z13, h10, f0Var2, hVar2, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            z11 = z10;
            if ((i10 & 3072) == 0) {
                i12 |= 1024;
            }
            i15 = i12 | 24576;
            if ((196608 & i10) == 0) {
                i15 = 90112 | i12;
            }
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(hVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i15 |= i17;
            }
            if ((599187 & i15) != 599186) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i15 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        iVar3 = i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 == 0) {
                    }
                    h1A = I1.a(c6994qI);
                    f0VarB = C6391d4.b(N.f84307b, c6994qI);
                    z14 = z15;
                    iVar4 = iVar3;
                    i16 = i15 & (-465921);
                } else {
                    if (i18 != 0) {
                        iVar3 = i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 == 0) {
                    }
                    h1A = I1.a(c6994qI);
                    f0VarB = C6391d4.b(N.f84307b, c6994qI);
                    z14 = z15;
                    iVar4 = iVar3;
                    i16 = i15 & (-465921);
                }
                c6994qI.Z();
                int i110 = i16 << 3;
                c(iVar4, aVar, z14, f0VarB, h1A, hVar, c6994qI, ((i16 >> 3) & 14) | (i110 & 112) | (i16 & 896) | (i110 & 458752) | (i16 & 3670016));
                iVar2 = iVar4;
                z13 = z14;
                f0Var2 = f0VarB;
                h10 = h1A;
            } else {
                c6994qI.I();
                f0Var2 = f0Var;
                z13 = z11;
                h10 = h3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.J1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        N1.b(aVar, iVar2, z13, h10, f0Var2, hVar2, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                z11 = z10;
                if (c6994qI.c(z11)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                i12 |= 1024;
            }
            i15 = i12 | 24576;
            if ((196608 & i10) == 0) {
                i15 = 90112 | i12;
            }
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(hVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i15 |= i17;
            }
            if ((599187 & i15) != 599186) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i15 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        iVar3 = i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 == 0) {
                    }
                    h1A = I1.a(c6994qI);
                    f0VarB = C6391d4.b(N.f84307b, c6994qI);
                    z14 = z15;
                    iVar4 = iVar3;
                    i16 = i15 & (-465921);
                } else {
                    if (i18 != 0) {
                        iVar3 = i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 == 0) {
                    }
                    h1A = I1.a(c6994qI);
                    f0VarB = C6391d4.b(N.f84307b, c6994qI);
                    z14 = z15;
                    iVar4 = iVar3;
                    i16 = i15 & (-465921);
                }
                c6994qI.Z();
                int i111 = i16 << 3;
                c(iVar4, aVar, z14, f0VarB, h1A, hVar, c6994qI, ((i16 >> 3) & 14) | (i111 & 112) | (i16 & 896) | (i111 & 458752) | (i16 & 3670016));
                iVar2 = iVar4;
                z13 = z14;
                f0Var2 = f0VarB;
                h10 = h1A;
            } else {
                c6994qI.I();
                f0Var2 = f0Var;
                z13 = z11;
                h10 = h3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.J1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        N1.b(aVar, iVar2, z13, h10, f0Var2, hVar2, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z11 = z10;
        if ((i10 & 3072) == 0) {
            i12 |= 1024;
        }
        i15 = i12 | 24576;
        if ((196608 & i10) == 0) {
            i15 = 90112 | i12;
        }
        if ((1572864 & i10) == 0) {
            if (c6994qI.C(hVar)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i15 |= i17;
        }
        if ((599187 & i15) != 599186) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c6994qI.s(i15 & 1, z12)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    iVar3 = i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 == 0) {
                }
                h1A = I1.a(c6994qI);
                f0VarB = C6391d4.b(N.f84307b, c6994qI);
                z14 = z15;
                iVar4 = iVar3;
                i16 = i15 & (-465921);
            } else {
                if (i18 != 0) {
                    iVar3 = i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 == 0) {
                }
                h1A = I1.a(c6994qI);
                f0VarB = C6391d4.b(N.f84307b, c6994qI);
                z14 = z15;
                iVar4 = iVar3;
                i16 = i15 & (-465921);
            }
            c6994qI.Z();
            int i112 = i16 << 3;
            c(iVar4, aVar, z14, f0VarB, h1A, hVar, c6994qI, ((i16 >> 3) & 14) | (i112 & 112) | (i16 & 896) | (i112 & 458752) | (i16 & 3670016));
            iVar2 = iVar4;
            z13 = z14;
            f0Var2 = f0VarB;
            h10 = h1A;
        } else {
            c6994qI.I();
            f0Var2 = f0Var;
            z13 = z11;
            h10 = h3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.J1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    N1.b(aVar, iVar2, z13, h10, f0Var2, hVar2, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final i iVar, final a aVar, final boolean z10, final f0 f0Var, final H1 h3, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1134296466);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(f0Var) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(h3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(null) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        int i12 = i11;
        if (c6994qI.s(i12 & 1, (599187 & i12) != 599186)) {
            c6994qI.P(977045485);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C1344j.c(c6994qI);
            }
            k kVar = (k) objA;
            c6994qI.Y(false);
            C5461o c5461o = W1.f78708a;
            i iVarC = M.c(U.b(C1565w.b(f.f(C2062f1.o(I1.b(), iVar.d1(C6438k2.f79316a)), f0Var), z10 ? h3.f78235a : h3.f78237c, f0Var), kVar, C3.a(0.0f, 7, 0L, false), z10, new C6557l(0), aVar, 8));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            c6994q = c6994qI;
            i iVarC2 = O0.h.c(iVarC, c6994q);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994q);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994q.f86139S || !l.c(c6994q.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994q, iK, bVar);
            }
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994q);
            F.a(C6519w0.f79895a.b(new C2558y(z10 ? h3.f78236b : h3.f78238d)), hVar, c6994q, ((i12 >> 15) & 112) | 8);
            c6994q.Y(true);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.K1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    N1.c(iVar, aVar, z10, f0Var, h3, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(a aVar, f0 f0Var, H1 h3, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994q;
        i.a aVar2 = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(-171935091);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(aVar2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(true) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(f0Var) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(h3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(null) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(null) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 8388608 : 4194304;
        }
        if (c6994qI.s(i11 & 1, (4793491 & i11) != 4793490)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new g(8);
                c6994qI.t(objA);
            }
            int i12 = i11 & 8078;
            int i13 = i11 << 9;
            c6994q = c6994qI;
            C6455m5.c(aVar, v.b(aVar2, false, (p308oi.l) objA), true, f0Var, h3.f78235a, h3.f78236b, 0.0f, null, null, H0.i.c(669231714, true, new M1(hVar), c6994qI), c6994q, i12 | (234881024 & i13) | (i13 & 1879048192), 192);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.mediaservices.amsuikit.pageview.webcontainer.M(aVar, f0Var, h3, hVar, i10);
        }
    }
}
