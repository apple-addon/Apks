package Sb;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K2 {
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118  */
    /* JADX WARN: Code duplicated, block: B:83:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0166  */
    /* JADX WARN: Code duplicated, block: B:87:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void a(O0.i iVar, p308oi.p pVar, p308oi.p pVar2, final H0.h hVar, long j10, boolean z10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        final O0.i iVar2;
        int i12;
        p308oi.p pVar3;
        int i13;
        p308oi.p pVar4;
        int i14;
        long j11;
        int i15;
        int i16;
        int i17;
        boolean z11;
        int i18;
        O0.i iVar3;
        p308oi.p pVar5;
        int i19;
        boolean z12;
        p308oi.p pVar6;
        p308oi.p pVar7;
        long j12;
        o1.E.a aVar;
        K.M mB;
        final p308oi.p pVar8;
        final p308oi.p pVar9;
        final long j13;
        final boolean z13;
        p506z0.S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-1718497947);
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 48) == 0) {
                pVar3 = pVar;
                i12 |= c6994qI.C(pVar3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    pVar4 = pVar2;
                    if (c6994qI.C(pVar4)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                j11 = j10;
                if ((i11 & 16) == 0 || !c6994qI.f(j11)) {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                } else {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i16 = i12 | i15;
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        z11 = z10;
                        if (c6994qI.c(z11)) {
                            i18 = 131072;
                        } else {
                            i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i16 |= i18;
                    }
                    if ((74899 & i16) == 74898 || !c6994qI.j()) {
                        c6994qI.z0();
                        if ((i10 & 1) != 0 || c6994qI.g0()) {
                            if (i20 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i21 != 0) {
                                pVar5 = C2202h0.f20183a;
                            } else {
                                pVar5 = pVar3;
                            }
                            if (i13 != 0) {
                                pVar4 = C2202h0.f20184b;
                            }
                            if ((i11 & 16) != 0) {
                                i16 &= -57345;
                                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                            }
                            i19 = i16;
                            if (i17 != 0) {
                                z12 = false;
                            } else {
                                z12 = z11;
                            }
                            long j14 = j11;
                            pVar6 = pVar5;
                            pVar7 = pVar4;
                            j12 = j14;
                        } else {
                            c6994qI.I();
                            if ((i11 & 16) != 0) {
                                i16 &= -57345;
                            }
                            iVar3 = iVar2;
                            i19 = i16;
                            j12 = j11;
                            z12 = z11;
                            pVar6 = pVar3;
                            pVar7 = pVar4;
                        }
                        c6994qI.Z();
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                        int iHashCode = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T = c6994qI.T();
                        O0.i iVarC = O0.h.c(iVar3, c6994qI);
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
                        p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                        p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                        pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                        p446w0.N nA = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                        p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                        c6994qI.P(1279510923);
                        if (z12) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(false);
                        pVar8 = pVar7;
                        p446w0.T.a(null, gVar, nA, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                        pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                        c6994qI.Y(true);
                        pVar9 = pVar6;
                        j13 = j12;
                        iVar2 = iVar3;
                        z13 = z12;
                    } else {
                        c6994qI.I();
                        pVar9 = pVar3;
                        pVar8 = pVar4;
                        j13 = j11;
                        z13 = z11;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                H0.h hVar2 = hVar;
                                boolean z14 = z13;
                                K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i16 |= 196608;
                z11 = z10;
                if ((74899 & i16) == 74898) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j15 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j15;
                    } else {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j16 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j16;
                    }
                    c6994qI.Z();
                    C2103z c2103zA2 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T2 = c6994qI.T();
                    O0.i iVarC2 = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA2, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                    pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                    p446w0.N nA2 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                    p003a0.g gVar2 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                    c6994qI.P(1279510923);
                    if (z12) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(false);
                    pVar8 = pVar7;
                    p446w0.T.a(null, gVar2, nA2, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                    pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                    c6994qI.Y(true);
                    pVar9 = pVar6;
                    j13 = j12;
                    iVar2 = iVar3;
                    z13 = z12;
                } else {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j17 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j17;
                    } else {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j18 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j18;
                    }
                    c6994qI.Z();
                    C2103z c2103zA3 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T3 = c6994qI.T();
                    O0.i iVarC3 = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA3, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                    pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                    p446w0.N nA3 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                    p003a0.g gVar3 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                    c6994qI.P(1279510923);
                    if (z12) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(false);
                    pVar8 = pVar7;
                    p446w0.T.a(null, gVar3, nA3, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                    pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                    c6994qI.Y(true);
                    pVar9 = pVar6;
                    j13 = j12;
                    iVar2 = iVar3;
                    z13 = z12;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar2 = hVar;
                            boolean z14 = z13;
                            K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            pVar4 = pVar2;
            j11 = j10;
            if ((i11 & 16) == 0) {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            } else {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i16 = i12 | i15;
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    z11 = z10;
                    if (c6994qI.c(z11)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i16 |= i18;
                }
                if ((74899 & i16) == 74898) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j19 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j19;
                    } else {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j110 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j110;
                    }
                    c6994qI.Z();
                    C2103z c2103zA4 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T4 = c6994qI.T();
                    O0.i iVarC4 = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA4, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
                    pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                    p446w0.N nA4 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                    p003a0.g gVar4 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                    c6994qI.P(1279510923);
                    if (z12) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(false);
                    pVar8 = pVar7;
                    p446w0.T.a(null, gVar4, nA4, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                    pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                    c6994qI.Y(true);
                    pVar9 = pVar6;
                    j13 = j12;
                    iVar2 = iVar3;
                    z13 = z12;
                } else {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j111 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j111;
                    } else {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j112 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j112;
                    }
                    c6994qI.Z();
                    C2103z c2103zA5 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T5 = c6994qI.T();
                    O0.i iVarC5 = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA5, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994qI);
                    pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                    p446w0.N nA5 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                    p003a0.g gVar5 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                    c6994qI.P(1279510923);
                    if (z12) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(false);
                    pVar8 = pVar7;
                    p446w0.T.a(null, gVar5, nA5, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                    pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                    c6994qI.Y(true);
                    pVar9 = pVar6;
                    j13 = j12;
                    iVar2 = iVar3;
                    z13 = z12;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar2 = hVar;
                            boolean z14 = z13;
                            K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= 196608;
            z11 = z10;
            if ((74899 & i16) == 74898) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j113 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j113;
                } else {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j114 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j114;
                }
                c6994qI.Z();
                C2103z c2103zA6 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T6 = c6994qI.T();
                O0.i iVarC6 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA6, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
                pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                p446w0.N nA6 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                p003a0.g gVar6 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                c6994qI.P(1279510923);
                if (z12) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                } else {
                    mB = null;
                }
                c6994qI.Y(false);
                pVar8 = pVar7;
                p446w0.T.a(null, gVar6, nA6, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                c6994qI.Y(true);
                pVar9 = pVar6;
                j13 = j12;
                iVar2 = iVar3;
                z13 = z12;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j115 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j115;
                } else {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j116 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j116;
                }
                c6994qI.Z();
                C2103z c2103zA7 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T7 = c6994qI.T();
                O0.i iVarC7 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA7, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994qI);
                pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                p446w0.N nA7 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                p003a0.g gVar7 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                c6994qI.P(1279510923);
                if (z12) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                } else {
                    mB = null;
                }
                c6994qI.Y(false);
                pVar8 = pVar7;
                p446w0.T.a(null, gVar7, nA7, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                c6994qI.Y(true);
                pVar9 = pVar6;
                j13 = j12;
                iVar2 = iVar3;
                z13 = z12;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        boolean z14 = z13;
                        K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        pVar3 = pVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                pVar4 = pVar2;
                if (c6994qI.C(pVar4)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            j11 = j10;
            if ((i11 & 16) == 0) {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            } else {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i16 = i12 | i15;
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    z11 = z10;
                    if (c6994qI.c(z11)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i16 |= i18;
                }
                if ((74899 & i16) == 74898) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j117 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j117;
                    } else {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j118 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j118;
                    }
                    c6994qI.Z();
                    C2103z c2103zA8 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T8 = c6994qI.T();
                    O0.i iVarC8 = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA8, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T8, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode8), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC8, InterfaceC5563g.a.f66769d, c6994qI);
                    pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                    p446w0.N nA8 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                    p003a0.g gVar8 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                    c6994qI.P(1279510923);
                    if (z12) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(false);
                    pVar8 = pVar7;
                    p446w0.T.a(null, gVar8, nA8, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                    pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                    c6994qI.Y(true);
                    pVar9 = pVar6;
                    j13 = j12;
                    iVar2 = iVar3;
                    z13 = z12;
                } else {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j119 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j119;
                    } else {
                        if (i20 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i21 != 0) {
                            pVar5 = C2202h0.f20183a;
                        } else {
                            pVar5 = pVar3;
                        }
                        if (i13 != 0) {
                            pVar4 = C2202h0.f20184b;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                        }
                        i19 = i16;
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        long j1110 = j11;
                        pVar6 = pVar5;
                        pVar7 = pVar4;
                        j12 = j1110;
                    }
                    c6994qI.Z();
                    C2103z c2103zA9 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode9 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T9 = c6994qI.T();
                    O0.i iVarC9 = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA9, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T9, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode9), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC9, InterfaceC5563g.a.f66769d, c6994qI);
                    pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                    p446w0.N nA9 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                    p003a0.g gVar9 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                    c6994qI.P(1279510923);
                    if (z12) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(false);
                    pVar8 = pVar7;
                    p446w0.T.a(null, gVar9, nA9, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                    pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                    c6994qI.Y(true);
                    pVar9 = pVar6;
                    j13 = j12;
                    iVar2 = iVar3;
                    z13 = z12;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar2 = hVar;
                            boolean z14 = z13;
                            K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= 196608;
            z11 = z10;
            if ((74899 & i16) == 74898) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1111 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1111;
                } else {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1112 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1112;
                }
                c6994qI.Z();
                C2103z c2103zA10 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode10 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T10 = c6994qI.T();
                O0.i iVarC10 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA10, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T10, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode10), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC10, InterfaceC5563g.a.f66769d, c6994qI);
                pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                p446w0.N nA10 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                p003a0.g gVar10 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                c6994qI.P(1279510923);
                if (z12) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                } else {
                    mB = null;
                }
                c6994qI.Y(false);
                pVar8 = pVar7;
                p446w0.T.a(null, gVar10, nA10, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                c6994qI.Y(true);
                pVar9 = pVar6;
                j13 = j12;
                iVar2 = iVar3;
                z13 = z12;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1113 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1113;
                } else {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1114 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1114;
                }
                c6994qI.Z();
                C2103z c2103zA11 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T11 = c6994qI.T();
                O0.i iVarC11 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA11, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T11, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode11), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC11, InterfaceC5563g.a.f66769d, c6994qI);
                pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                p446w0.N nA11 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                p003a0.g gVar11 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                c6994qI.P(1279510923);
                if (z12) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                } else {
                    mB = null;
                }
                c6994qI.Y(false);
                pVar8 = pVar7;
                p446w0.T.a(null, gVar11, nA11, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                c6994qI.Y(true);
                pVar9 = pVar6;
                j13 = j12;
                iVar2 = iVar3;
                z13 = z12;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        boolean z14 = z13;
                        K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        pVar4 = pVar2;
        j11 = j10;
        if ((i11 & 16) == 0) {
            i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        i16 = i12 | i15;
        i17 = i11 & 32;
        if (i17 != 0) {
            if ((196608 & i10) == 0) {
                z11 = z10;
                if (c6994qI.c(z11)) {
                    i18 = 131072;
                } else {
                    i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i16 |= i18;
            }
            if ((74899 & i16) == 74898) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1115 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1115;
                } else {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1116 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1116;
                }
                c6994qI.Z();
                C2103z c2103zA12 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode12 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T12 = c6994qI.T();
                O0.i iVarC12 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA12, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T12, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode12), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC12, InterfaceC5563g.a.f66769d, c6994qI);
                pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                p446w0.N nA12 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                p003a0.g gVar12 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                c6994qI.P(1279510923);
                if (z12) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                } else {
                    mB = null;
                }
                c6994qI.Y(false);
                pVar8 = pVar7;
                p446w0.T.a(null, gVar12, nA12, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                c6994qI.Y(true);
                pVar9 = pVar6;
                j13 = j12;
                iVar2 = iVar3;
                z13 = z12;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1117 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1117;
                } else {
                    if (i20 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i21 != 0) {
                        pVar5 = C2202h0.f20183a;
                    } else {
                        pVar5 = pVar3;
                    }
                    if (i13 != 0) {
                        pVar4 = C2202h0.f20184b;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                    }
                    i19 = i16;
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    long j1118 = j11;
                    pVar6 = pVar5;
                    pVar7 = pVar4;
                    j12 = j1118;
                }
                c6994qI.Z();
                C2103z c2103zA13 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode13 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T13 = c6994qI.T();
                O0.i iVarC13 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA13, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T13, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode13), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC13, InterfaceC5563g.a.f66769d, c6994qI);
                pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
                p446w0.N nA13 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
                p003a0.g gVar13 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
                c6994qI.P(1279510923);
                if (z12) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
                } else {
                    mB = null;
                }
                c6994qI.Y(false);
                pVar8 = pVar7;
                p446w0.T.a(null, gVar13, nA13, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
                pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
                c6994qI.Y(true);
                pVar9 = pVar6;
                j13 = j12;
                iVar2 = iVar3;
                z13 = z12;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        boolean z14 = z13;
                        K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= 196608;
        z11 = z10;
        if ((74899 & i16) == 74898) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i21 != 0) {
                    pVar5 = C2202h0.f20183a;
                } else {
                    pVar5 = pVar3;
                }
                if (i13 != 0) {
                    pVar4 = C2202h0.f20184b;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                }
                i19 = i16;
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                long j1119 = j11;
                pVar6 = pVar5;
                pVar7 = pVar4;
                j12 = j1119;
            } else {
                if (i20 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i21 != 0) {
                    pVar5 = C2202h0.f20183a;
                } else {
                    pVar5 = pVar3;
                }
                if (i13 != 0) {
                    pVar4 = C2202h0.f20184b;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                }
                i19 = i16;
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                long j11110 = j11;
                pVar6 = pVar5;
                pVar7 = pVar4;
                j12 = j11110;
            }
            c6994qI.Z();
            C2103z c2103zA14 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode14 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T14 = c6994qI.T();
            O0.i iVarC14 = O0.h.c(iVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA14, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T14, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode14), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC14, InterfaceC5563g.a.f66769d, c6994qI);
            pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
            p446w0.N nA14 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
            p003a0.g gVar14 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
            c6994qI.P(1279510923);
            if (z12) {
                mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
            } else {
                mB = null;
            }
            c6994qI.Y(false);
            pVar8 = pVar7;
            p446w0.T.a(null, gVar14, nA14, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
            pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
            c6994qI.Y(true);
            pVar9 = pVar6;
            j13 = j12;
            iVar2 = iVar3;
            z13 = z12;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i21 != 0) {
                    pVar5 = C2202h0.f20183a;
                } else {
                    pVar5 = pVar3;
                }
                if (i13 != 0) {
                    pVar4 = C2202h0.f20184b;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                }
                i19 = i16;
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                long j11111 = j11;
                pVar6 = pVar5;
                pVar7 = pVar4;
                j12 = j11111;
            } else {
                if (i20 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i21 != 0) {
                    pVar5 = C2202h0.f20183a;
                } else {
                    pVar5 = pVar3;
                }
                if (i13 != 0) {
                    pVar4 = C2202h0.f20184b;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35660r;
                }
                i19 = i16;
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                long j11112 = j11;
                pVar6 = pVar5;
                pVar7 = pVar4;
                j12 = j11112;
            }
            c6994qI.Z();
            C2103z c2103zA15 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode15 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T15 = c6994qI.T();
            O0.i iVarC15 = O0.h.c(iVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA15, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T15, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode15), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC15, InterfaceC5563g.a.f66769d, c6994qI);
            pVar6.invoke(c6994qI, Integer.valueOf((i19 >> 3) & 14));
            p446w0.N nA15 = p446w0.O.a(j12, 0L, c6994qI, (i19 >> 12) & 14, 14);
            p003a0.g gVar15 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
            c6994qI.P(1279510923);
            if (z12) {
                mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width));
            } else {
                mB = null;
            }
            c6994qI.Y(false);
            pVar8 = pVar7;
            p446w0.T.a(null, gVar15, nA15, null, mB, H0.i.c(-996897155, true, new J2(hVar), c6994qI), c6994qI, 196608, 9);
            pVar8.invoke(c6994qI, Integer.valueOf((i19 >> 6) & 14));
            c6994qI.Y(true);
            pVar9 = pVar6;
            j13 = j12;
            iVar2 = iVar3;
            z13 = z12;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.I2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    boolean z14 = z13;
                    K2.a(iVar2, pVar9, pVar8, hVar2, j13, z14, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
