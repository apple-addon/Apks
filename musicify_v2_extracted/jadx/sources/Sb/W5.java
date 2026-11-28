package Sb;

import J3.C1366x;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5440d0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W5 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f19926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X5 f19927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f19928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f19929d;

        public a(O0.i iVar, X5 x10, long j10, boolean z10) {
            this.f19926a = iVar;
            this.f19927b = x10;
            this.f19928c = j10;
            this.f19929d = z10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                X5 x10 = this.f19927b;
                W5.c(this.f19926a, x10, x10.f19955b, this.f19928c, this.f19929d, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ X5 f19930a;

        public b(X5 x10) {
            this.f19930a = x10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                W5.d(null, this.f19930a, interfaceC6988n2, 0, 1);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final O0.i iVar, final long j10, final H0.h hVar, final H0.h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-782197025);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(2058548404);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new V5(j10);
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
            c6994qI.Y(false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            hVar.invoke(c6994qI, Integer.valueOf((i11 >> 6) & 14));
            I.B0.g((i11 >> 9) & 14, hVar2, c6994qI, true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.S5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar3 = hVar;
                    H0.h hVar4 = hVar2;
                    W5.a(iVar, j10, hVar3, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0160  */
    /* JADX WARN: Code duplicated, block: B:92:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x016d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    public static final void b(final O0.i iVar, O0.i iVar2, final boolean z10, final long j10, final X5 x10, X5 x11, boolean z11, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar3;
        int i13;
        final X5 x12;
        int i14;
        int i15;
        boolean z12;
        int i16;
        O0.i iVar4;
        final boolean z13;
        H0.h hVarC;
        H0.h hVarC2;
        X5 x13;
        H0.h hVar;
        final O0.i iVar5;
        o1.E.a aVar;
        p506z0.S0 s0A0;
        p506z0.S0 s0A1;
        int i17;
        int i18;
        int i19;
        C6994q c6994qI = interfaceC6988n.i(-13733146);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                iVar3 = iVar2;
                i12 |= c6994qI.O(iVar3) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.c(z10)) {
                    i19 = 256;
                } else {
                    i19 = 128;
                }
                i12 |= i19;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.f(j10)) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i12 |= i18;
            }
            if ((i10 & 24576) == 0) {
                if (c6994qI.O(x10)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i17;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    x12 = x11;
                    if (c6994qI.O(x12)) {
                        i14 = 131072;
                    } else {
                        i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    if ((1572864 & i10) == 0) {
                        z12 = z11;
                        if (c6994qI.c(z12)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i12 |= i16;
                    }
                    if ((599187 & i12) == 599186 || !c6994qI.j()) {
                        if (i20 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar3;
                        }
                        if (i13 != 0) {
                            x12 = null;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        } else {
                            z13 = z12;
                        }
                        hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                        c6994qI.P(-286326534);
                        if (x12 == null) {
                            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                            int iHashCode = Long.hashCode(c6994qI.f86140T);
                            p506z0.J0 j0T = c6994qI.T();
                            O0.i iVarC = O0.h.c(iVar, c6994qI);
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
                            hVarC.invoke(c6994qI, 6);
                            c6994qI.Y(true);
                            c6994qI.Y(false);
                            s0A0 = c6994qI.a0();
                            if (s0A0 != null) {
                                final O0.i iVar6 = iVar4;
                                s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                        O0.i iVar7 = iVar;
                                        X5 x14 = x10;
                                        boolean z14 = z13;
                                        W5.b(iVar7, iVar6, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                        return Unit.f62964a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        c6994qI.Y(false);
                        hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                        if (z13) {
                            x13 = x12;
                        } else {
                            x13 = x10;
                        }
                        long j11 = x13.f19956c.f86332b.f86422c;
                        if (z13) {
                            hVarC = hVarC2;
                        }
                        if (z13) {
                            hVar = hVarC;
                        } else {
                            hVar = hVarC2;
                        }
                        a(iVar, j11, hVarC, hVar, c6994qI, i12 & 14);
                        iVar5 = iVar4;
                    } else {
                        c6994qI.I();
                        iVar5 = iVar3;
                        z13 = z12;
                    }
                    s0A1 = c6994qI.a0();
                    if (s0A1 != null) {
                        s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                z12 = z11;
                if ((599187 & i12) == 599186) {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar3;
                    }
                    if (i13 != 0) {
                        x12 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                    c6994qI.P(-286326534);
                    if (x12 == null) {
                        C2103z c2103zA2 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                        int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T2 = c6994qI.T();
                        O0.i iVarC2 = O0.h.c(iVar, c6994qI);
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
                        hVarC.invoke(c6994qI, 6);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            final O0.i iVar7 = iVar4;
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    O0.i iVar8 = iVar;
                                    X5 x14 = x10;
                                    boolean z14 = z13;
                                    W5.b(iVar8, iVar7, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c6994qI.Y(false);
                    hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                    if (z13) {
                        x13 = x12;
                    } else {
                        x13 = x10;
                    }
                    long j12 = x13.f19956c.f86332b.f86422c;
                    if (z13) {
                        hVarC = hVarC2;
                    }
                    if (z13) {
                        hVar = hVarC;
                    } else {
                        hVar = hVarC2;
                    }
                    a(iVar, j12, hVarC, hVar, c6994qI, i12 & 14);
                    iVar5 = iVar4;
                } else {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar3;
                    }
                    if (i13 != 0) {
                        x12 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                    c6994qI.P(-286326534);
                    if (x12 == null) {
                        C2103z c2103zA3 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                        int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T3 = c6994qI.T();
                        O0.i iVarC3 = O0.h.c(iVar, c6994qI);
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
                        hVarC.invoke(c6994qI, 6);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            final O0.i iVar8 = iVar4;
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    O0.i iVar9 = iVar;
                                    X5 x14 = x10;
                                    boolean z14 = z13;
                                    W5.b(iVar9, iVar8, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c6994qI.Y(false);
                    hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                    if (z13) {
                        x13 = x12;
                    } else {
                        x13 = x10;
                    }
                    long j13 = x13.f19956c.f86332b.f86422c;
                    if (z13) {
                        hVarC = hVarC2;
                    }
                    if (z13) {
                        hVar = hVarC;
                    } else {
                        hVar = hVarC2;
                    }
                    a(iVar, j13, hVarC, hVar, c6994qI, i12 & 14);
                    iVar5 = iVar4;
                }
                s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            X5 x14 = x10;
                            boolean z14 = z13;
                            W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 196608;
            x12 = x11;
            i15 = i11 & 64;
            if (i15 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (c6994qI.c(z12)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
                if ((599187 & i12) == 599186) {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar3;
                    }
                    if (i13 != 0) {
                        x12 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                    c6994qI.P(-286326534);
                    if (x12 == null) {
                        C2103z c2103zA4 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                        int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T4 = c6994qI.T();
                        O0.i iVarC4 = O0.h.c(iVar, c6994qI);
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
                        hVarC.invoke(c6994qI, 6);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            final O0.i iVar9 = iVar4;
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    O0.i iVar10 = iVar;
                                    X5 x14 = x10;
                                    boolean z14 = z13;
                                    W5.b(iVar10, iVar9, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c6994qI.Y(false);
                    hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                    if (z13) {
                        x13 = x12;
                    } else {
                        x13 = x10;
                    }
                    long j14 = x13.f19956c.f86332b.f86422c;
                    if (z13) {
                        hVarC = hVarC2;
                    }
                    if (z13) {
                        hVar = hVarC;
                    } else {
                        hVar = hVarC2;
                    }
                    a(iVar, j14, hVarC, hVar, c6994qI, i12 & 14);
                    iVar5 = iVar4;
                } else {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar3;
                    }
                    if (i13 != 0) {
                        x12 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                    c6994qI.P(-286326534);
                    if (x12 == null) {
                        C2103z c2103zA5 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                        int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T5 = c6994qI.T();
                        O0.i iVarC5 = O0.h.c(iVar, c6994qI);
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
                        hVarC.invoke(c6994qI, 6);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            final O0.i iVar10 = iVar4;
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    O0.i iVar11 = iVar;
                                    X5 x14 = x10;
                                    boolean z14 = z13;
                                    W5.b(iVar11, iVar10, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c6994qI.Y(false);
                    hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                    if (z13) {
                        x13 = x12;
                    } else {
                        x13 = x10;
                    }
                    long j15 = x13.f19956c.f86332b.f86422c;
                    if (z13) {
                        hVarC = hVarC2;
                    }
                    if (z13) {
                        hVar = hVarC;
                    } else {
                        hVar = hVarC2;
                    }
                    a(iVar, j15, hVarC, hVar, c6994qI, i12 & 14);
                    iVar5 = iVar4;
                }
                s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            X5 x14 = x10;
                            boolean z14 = z13;
                            W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((599187 & i12) == 599186) {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar3;
                }
                if (i13 != 0) {
                    x12 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                c6994qI.P(-286326534);
                if (x12 == null) {
                    C2103z c2103zA6 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T6 = c6994qI.T();
                    O0.i iVarC6 = O0.h.c(iVar, c6994qI);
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
                    hVarC.invoke(c6994qI, 6);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar11 = iVar4;
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                O0.i iVar12 = iVar;
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar12, iVar11, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.Y(false);
                hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                if (z13) {
                    x13 = x12;
                } else {
                    x13 = x10;
                }
                long j16 = x13.f19956c.f86332b.f86422c;
                if (z13) {
                    hVarC = hVarC2;
                }
                if (z13) {
                    hVar = hVarC;
                } else {
                    hVar = hVarC2;
                }
                a(iVar, j16, hVarC, hVar, c6994qI, i12 & 14);
                iVar5 = iVar4;
            } else {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar3;
                }
                if (i13 != 0) {
                    x12 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                c6994qI.P(-286326534);
                if (x12 == null) {
                    C2103z c2103zA7 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T7 = c6994qI.T();
                    O0.i iVarC7 = O0.h.c(iVar, c6994qI);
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
                    hVarC.invoke(c6994qI, 6);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar12 = iVar4;
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                O0.i iVar13 = iVar;
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar13, iVar12, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.Y(false);
                hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                if (z13) {
                    x13 = x12;
                } else {
                    x13 = x10;
                }
                long j17 = x13.f19956c.f86332b.f86422c;
                if (z13) {
                    hVarC = hVarC2;
                }
                if (z13) {
                    hVar = hVarC;
                } else {
                    hVar = hVarC2;
                }
                a(iVar, j17, hVarC, hVar, c6994qI, i12 & 14);
                iVar5 = iVar4;
            }
            s0A1 = c6994qI.a0();
            if (s0A1 != null) {
                s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        X5 x14 = x10;
                        boolean z14 = z13;
                        W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        iVar3 = iVar2;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.c(z10)) {
                i19 = 256;
            } else {
                i19 = 128;
            }
            i12 |= i19;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.f(j10)) {
                i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i18 = 1024;
            }
            i12 |= i18;
        }
        if ((i10 & 24576) == 0) {
            if (c6994qI.O(x10)) {
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i17;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                x12 = x11;
                if (c6994qI.O(x12)) {
                    i14 = 131072;
                } else {
                    i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i14;
            }
            i15 = i11 & 64;
            if (i15 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (c6994qI.c(z12)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
                if ((599187 & i12) == 599186) {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar3;
                    }
                    if (i13 != 0) {
                        x12 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                    c6994qI.P(-286326534);
                    if (x12 == null) {
                        C2103z c2103zA8 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                        int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T8 = c6994qI.T();
                        O0.i iVarC8 = O0.h.c(iVar, c6994qI);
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
                        hVarC.invoke(c6994qI, 6);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            final O0.i iVar13 = iVar4;
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    O0.i iVar14 = iVar;
                                    X5 x14 = x10;
                                    boolean z14 = z13;
                                    W5.b(iVar14, iVar13, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c6994qI.Y(false);
                    hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                    if (z13) {
                        x13 = x12;
                    } else {
                        x13 = x10;
                    }
                    long j18 = x13.f19956c.f86332b.f86422c;
                    if (z13) {
                        hVarC = hVarC2;
                    }
                    if (z13) {
                        hVar = hVarC;
                    } else {
                        hVar = hVarC2;
                    }
                    a(iVar, j18, hVarC, hVar, c6994qI, i12 & 14);
                    iVar5 = iVar4;
                } else {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar3;
                    }
                    if (i13 != 0) {
                        x12 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                    c6994qI.P(-286326534);
                    if (x12 == null) {
                        C2103z c2103zA9 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                        int iHashCode9 = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T9 = c6994qI.T();
                        O0.i iVarC9 = O0.h.c(iVar, c6994qI);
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
                        hVarC.invoke(c6994qI, 6);
                        c6994qI.Y(true);
                        c6994qI.Y(false);
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            final O0.i iVar14 = iVar4;
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    O0.i iVar15 = iVar;
                                    X5 x14 = x10;
                                    boolean z14 = z13;
                                    W5.b(iVar15, iVar14, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c6994qI.Y(false);
                    hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                    if (z13) {
                        x13 = x12;
                    } else {
                        x13 = x10;
                    }
                    long j19 = x13.f19956c.f86332b.f86422c;
                    if (z13) {
                        hVarC = hVarC2;
                    }
                    if (z13) {
                        hVar = hVarC;
                    } else {
                        hVar = hVarC2;
                    }
                    a(iVar, j19, hVarC, hVar, c6994qI, i12 & 14);
                    iVar5 = iVar4;
                }
                s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            X5 x14 = x10;
                            boolean z14 = z13;
                            W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((599187 & i12) == 599186) {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar3;
                }
                if (i13 != 0) {
                    x12 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                c6994qI.P(-286326534);
                if (x12 == null) {
                    C2103z c2103zA10 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode10 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T10 = c6994qI.T();
                    O0.i iVarC10 = O0.h.c(iVar, c6994qI);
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
                    hVarC.invoke(c6994qI, 6);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar15 = iVar4;
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                O0.i iVar16 = iVar;
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar16, iVar15, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.Y(false);
                hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                if (z13) {
                    x13 = x12;
                } else {
                    x13 = x10;
                }
                long j110 = x13.f19956c.f86332b.f86422c;
                if (z13) {
                    hVarC = hVarC2;
                }
                if (z13) {
                    hVar = hVarC;
                } else {
                    hVar = hVarC2;
                }
                a(iVar, j110, hVarC, hVar, c6994qI, i12 & 14);
                iVar5 = iVar4;
            } else {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar3;
                }
                if (i13 != 0) {
                    x12 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                c6994qI.P(-286326534);
                if (x12 == null) {
                    C2103z c2103zA11 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T11 = c6994qI.T();
                    O0.i iVarC11 = O0.h.c(iVar, c6994qI);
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
                    hVarC.invoke(c6994qI, 6);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar16 = iVar4;
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                O0.i iVar17 = iVar;
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar17, iVar16, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.Y(false);
                hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                if (z13) {
                    x13 = x12;
                } else {
                    x13 = x10;
                }
                long j111 = x13.f19956c.f86332b.f86422c;
                if (z13) {
                    hVarC = hVarC2;
                }
                if (z13) {
                    hVar = hVarC;
                } else {
                    hVar = hVarC2;
                }
                a(iVar, j111, hVarC, hVar, c6994qI, i12 & 14);
                iVar5 = iVar4;
            }
            s0A1 = c6994qI.a0();
            if (s0A1 != null) {
                s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        X5 x14 = x10;
                        boolean z14 = z13;
                        W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        x12 = x11;
        i15 = i11 & 64;
        if (i15 != 0) {
            if ((1572864 & i10) == 0) {
                z12 = z11;
                if (c6994qI.c(z12)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            }
            if ((599187 & i12) == 599186) {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar3;
                }
                if (i13 != 0) {
                    x12 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                c6994qI.P(-286326534);
                if (x12 == null) {
                    C2103z c2103zA12 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode12 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T12 = c6994qI.T();
                    O0.i iVarC12 = O0.h.c(iVar, c6994qI);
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
                    hVarC.invoke(c6994qI, 6);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar17 = iVar4;
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                O0.i iVar18 = iVar;
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar18, iVar17, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.Y(false);
                hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                if (z13) {
                    x13 = x12;
                } else {
                    x13 = x10;
                }
                long j112 = x13.f19956c.f86332b.f86422c;
                if (z13) {
                    hVarC = hVarC2;
                }
                if (z13) {
                    hVar = hVarC;
                } else {
                    hVar = hVarC2;
                }
                a(iVar, j112, hVarC, hVar, c6994qI, i12 & 14);
                iVar5 = iVar4;
            } else {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar3;
                }
                if (i13 != 0) {
                    x12 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
                c6994qI.P(-286326534);
                if (x12 == null) {
                    C2103z c2103zA13 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode13 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T13 = c6994qI.T();
                    O0.i iVarC13 = O0.h.c(iVar, c6994qI);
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
                    hVarC.invoke(c6994qI, 6);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar18 = iVar4;
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                O0.i iVar19 = iVar;
                                X5 x14 = x10;
                                boolean z14 = z13;
                                W5.b(iVar19, iVar18, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.Y(false);
                hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
                if (z13) {
                    x13 = x12;
                } else {
                    x13 = x10;
                }
                long j113 = x13.f19956c.f86332b.f86422c;
                if (z13) {
                    hVarC = hVarC2;
                }
                if (z13) {
                    hVar = hVarC;
                } else {
                    hVar = hVarC2;
                }
                a(iVar, j113, hVarC, hVar, c6994qI, i12 & 14);
                iVar5 = iVar4;
            }
            s0A1 = c6994qI.a0();
            if (s0A1 != null) {
                s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        X5 x14 = x10;
                        boolean z14 = z13;
                        W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 1572864;
        z12 = z11;
        if ((599187 & i12) == 599186) {
            if (i20 != 0) {
                iVar4 = O0.i.a.f14365a;
            } else {
                iVar4 = iVar3;
            }
            if (i13 != 0) {
                x12 = null;
            }
            if (i15 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
            c6994qI.P(-286326534);
            if (x12 == null) {
                C2103z c2103zA14 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode14 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T14 = c6994qI.T();
                O0.i iVarC14 = O0.h.c(iVar, c6994qI);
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
                hVarC.invoke(c6994qI, 6);
                c6994qI.Y(true);
                c6994qI.Y(false);
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    final O0.i iVar19 = iVar4;
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            O0.i iVar110 = iVar;
                            X5 x14 = x10;
                            boolean z14 = z13;
                            W5.b(iVar110, iVar19, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994qI.Y(false);
            hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
            if (z13) {
                x13 = x12;
            } else {
                x13 = x10;
            }
            long j114 = x13.f19956c.f86332b.f86422c;
            if (z13) {
                hVarC = hVarC2;
            }
            if (z13) {
                hVar = hVarC;
            } else {
                hVar = hVarC2;
            }
            a(iVar, j114, hVarC, hVar, c6994qI, i12 & 14);
            iVar5 = iVar4;
        } else {
            if (i20 != 0) {
                iVar4 = O0.i.a.f14365a;
            } else {
                iVar4 = iVar3;
            }
            if (i13 != 0) {
                x12 = null;
            }
            if (i15 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            hVarC = H0.i.c(-2015699364, true, new a(iVar4, x10, j10, z10), c6994qI);
            c6994qI.P(-286326534);
            if (x12 == null) {
                C2103z c2103zA15 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode15 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T15 = c6994qI.T();
                O0.i iVarC15 = O0.h.c(iVar, c6994qI);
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
                hVarC.invoke(c6994qI, 6);
                c6994qI.Y(true);
                c6994qI.Y(false);
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    final O0.i iVar110 = iVar4;
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.N5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            O0.i iVar111 = iVar;
                            X5 x14 = x10;
                            boolean z14 = z13;
                            W5.b(iVar111, iVar110, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994qI.Y(false);
            hVarC2 = H0.i.c(1847388010, true, new b(x12), c6994qI);
            if (z13) {
                x13 = x12;
            } else {
                x13 = x10;
            }
            long j115 = x13.f19956c.f86332b.f86422c;
            if (z13) {
                hVarC = hVarC2;
            }
            if (z13) {
                hVar = hVarC;
            } else {
                hVar = hVarC2;
            }
            a(iVar, j115, hVarC, hVar, c6994qI, i12 & 14);
            iVar5 = iVar4;
        }
        s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p() { // from class: Sb.O5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    X5 x14 = x10;
                    boolean z14 = z13;
                    W5.b(iVar, iVar5, z10, j10, x14, x12, z14, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final O0.i firstLineCenter, final X5 x10, final long j10, final long j11, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(615988575);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(firstLineCenter) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(x10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.f(j11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            final long j12 = x10.f19956c.f86332b.f86422c;
            kotlin.jvm.internal.l.g(firstLineCenter, "$this$firstLineCenter");
            c6994qI.P(1381352510);
            c6994qI.P(-1487777017);
            boolean zF = c6994qI.f(j12);
            final int i12 = x10.f19957d;
            boolean zE = zF | c6994qI.e(i12);
            Object objA = c6994qI.A();
            if (zE || objA == InterfaceC6988n.a.f86081a) {
                objA = p252m1.O.a(O0.i.a.f14365a, new p308oi.q() { // from class: Sb.E5
                    @Override // p308oi.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        InterfaceC5440d0 layout = (InterfaceC5440d0) obj;
                        p252m1.Z measurable = (p252m1.Z) obj2;
                        kotlin.jvm.internal.l.g(layout, "$this$layout");
                        kotlin.jvm.internal.l.g(measurable, "measurable");
                        p252m1.y0 y0VarZ = measurable.z(((O1.a) obj3).f14391a);
                        long j13 = j12;
                        int iH = 1;
                        if (O1.p.d(j13) && O1.p.c(j13) > 0.0f) {
                            int iB = p347qi.a.b(y0VarZ.f65020b / layout.H0(j13));
                            int i13 = i12;
                            if (i13 < 1) {
                                i13 = 1;
                            }
                            iH = p425ui.j.h(iB, 1, i13);
                        }
                        int i14 = y0VarZ.f65020b;
                        return layout.G0(y0VarZ.f65019a, i14, p042bi.G.o(new Pair(ExtensionsKt.f51081a, Integer.valueOf((i14 / iH) / 2))), new F5(y0VarZ, 0));
                    }
                });
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarD1 = firstLineCenter.d1((O0.i) objA);
            c6994qI.Y(false);
            c6994q = c6994qI;
            Xb.f.a(iVarD1, x10.f19954a, x10.f19956c, x10.f19957d, 0, j10, 0L, j11, false, z10, null, c6994q, ((i11 << 9) & 458752) | ((i11 << 12) & 29360128) | ((i11 << 15) & 1879048192), 1360);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.Q5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    X5 x11 = x10;
                    long j13 = j11;
                    boolean z11 = z10;
                    W5.c(firstLineCenter, x11, j10, j13, z11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(O0.i iVar, final X5 text, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        final O0.i iVar2;
        int i12;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-2114095481);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        }
        int i14 = i12 | (c6994qI.O(text) ? 32 : 16);
        if ((i14 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            if (i13 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            c6994q = c6994qI;
            p446w0.S5.b(text.f19954a, iVar2, text.f19955b, 0L, null, null, null, 0L, null, null, 0L, 2, false, text.f19957d, 0, null, text.f19956c, c6994q, (i14 << 3) & 112, BR.showDescription, 110584);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(text, i10, i11) { // from class: Sb.P5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ X5 f19701b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f19702c;

                {
                    this.f19702c = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    X5 x10 = this.f19701b;
                    int i15 = this.f19702c;
                    W5.d(this.f19700a, x10, (InterfaceC6988n) obj, iM, i15);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(O0.i iVar, O0.i iVar2, final B5 config, final X5 x10, final X5 x11, X5 x12, final long j10, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        final O0.i iVar3;
        int i12;
        O0.i iVar4;
        int i13;
        X5 x13;
        int i14;
        O0.i iVar5;
        kotlin.jvm.internal.l.g(config, "config");
        C6994q c6994qI = interfaceC6988n.i(2014693033);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            iVar3 = iVar;
        } else {
            iVar3 = iVar;
            i12 = i10 | (c6994qI.O(iVar3) ? 4 : 2);
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i13 = i12 | 48;
            iVar4 = iVar2;
        } else {
            iVar4 = iVar2;
            i13 = i12 | (c6994qI.O(iVar4) ? 32 : 16);
        }
        int i17 = i13 | (c6994qI.O(config) ? 256 : 128) | (c6994qI.O(x10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(x11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        int i18 = i11 & 32;
        if (i18 != 0) {
            i14 = i17 | 196608;
            x13 = x12;
        } else {
            x13 = x12;
            i14 = i17 | (c6994qI.O(x13) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i19 = i14 | (c6994qI.f(j10) ? 1048576 : 524288) | (c6994qI.c(z10) ? 8388608 : 4194304);
        if ((4793491 & i19) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            if (i15 != 0) {
                iVar3 = aVar;
            }
            if (i16 != 0) {
                iVar4 = aVar;
            }
            X5 x14 = i18 != 0 ? null : x13;
            if (config instanceof B5.a) {
                c6994qI.P(1399642906);
                int i20 = ((i19 >> 15) & 896) | (i19 & 112) | ((i19 >> 9) & 7168);
                int i21 = i19 << 3;
                b(C2062f1.e(iVar3, 1.0f), iVar4, z10, j10, x10, x11, false, c6994qI, (i21 & 458752) | i20 | (57344 & i21), 64);
                c6994qI.Y(false);
                x13 = x14;
                iVar5 = iVar3;
            } else {
                if (!(config instanceof B5.c)) {
                    throw J3.A.a(1399641122, c6994qI, false);
                }
                c6994qI.P(439621595);
                int i22 = i19 << 3;
                x13 = x14;
                iVar5 = iVar3;
                f(iVar5, iVar4, (B5.c) config, x13, x10, x11, j10, z10, c6994qI, (i19 & 126) | ((i19 >> 6) & 7168) | (57344 & i22) | (i22 & 458752) | (3670016 & i19) | (i19 & 29360128));
                c6994qI = c6994qI;
                c6994qI.Y(false);
            }
            iVar3 = iVar5;
        }
        final O0.i iVar6 = iVar4;
        final X5 x15 = x13;
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(iVar6, config, x10, x11, x15, j10, z10, i10, i11) { // from class: Sb.R5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O0.i f19760b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ B5 f19761c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ X5 f19762d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ X5 f19763e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ X5 f19764f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ long f19765g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f19766h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f19767j;

                {
                    this.f19767j = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    X5 x16 = this.f19762d;
                    boolean z11 = this.f19766h;
                    int i23 = this.f19767j;
                    W5.e(this.f19759a, this.f19760b, this.f19761c, x16, this.f19763e, this.f19764f, this.f19765g, z11, (InterfaceC6988n) obj, iM, i23);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final O0.i iVar, final O0.i iVar2, final B5.c cVar, X5 x10, final X5 x11, final X5 x12, final long j10, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z11;
        X5 x13;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        C6994q c6994qI = interfaceC6988n.i(1326932932);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(cVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(x10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(x11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(x12) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.f(j10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            z11 = z10;
            i11 |= c6994qI.c(z11) ? 8388608 : 4194304;
        } else {
            z11 = z10;
        }
        if ((4793491 & i11) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            x13 = x10;
        } else {
            boolean z16 = cVar.f19370e && x10 != null;
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(c2047a1A, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a);
            int i12 = i11;
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar, c6994qI);
            O0.i.a aVar2 = O0.i.a.f14365a;
            float f10 = z16 ? 0.3f : 0.45f;
            float f11 = cVar.f19371f;
            O0.i iVarS = C2062f1.s(aVar2, f11 * f10);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarS, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, cVar2, c6994qI);
            p506z0.H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            p506z0.H1.c(iVarC2, dVar, c6994qI);
            int i13 = i12 >> 9;
            c(iVar2, x11, x11.f19955b, j10, z11, c6994qI, ((i12 >> 3) & 14) | (i13 & 112) | (i13 & 7168) | (i13 & 57344));
            c6994qI.Y(true);
            float f12 = M5.f19642a;
            E1.M.c(C2062f1.s(aVar2, f12), c6994qI);
            if (z16) {
                c6994qI.P(-1133555914);
                c6994qI.P(-175111284);
                if (x12 == null) {
                    z14 = false;
                } else {
                    z14 = false;
                    d(C2062f1.s(aVar2, 0.25f * f11), x12, c6994qI, 0, 0);
                }
                c6994qI.Y(z14);
                E1.M.c(C2062f1.s(aVar2, f12), c6994qI);
                if (x10 == null) {
                    x13 = x10;
                    z15 = false;
                } else {
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    x13 = x10;
                    z15 = false;
                    d(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), x13, c6994qI, 0, 0);
                    Unit unit = Unit.f62964a;
                }
                c6994qI.Y(z15);
                z12 = true;
            } else {
                x13 = x10;
                c6994qI.P(-1133041469);
                if (x12 == null) {
                    z12 = true;
                    z13 = false;
                } else {
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    z12 = true;
                    z13 = false;
                    d(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), x12, c6994qI, 0, 0);
                    Unit unit2 = Unit.f62964a;
                }
                c6994qI.Y(z13);
            }
            c6994qI.Y(z12);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final X5 x14 = x13;
            s0A0.f85921d = new p308oi.p() { // from class: Sb.T5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    X5 x15 = x11;
                    long j11 = j10;
                    boolean z17 = z10;
                    W5.f(iVar, iVar2, cVar, x14, x15, x12, j11, z17, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
