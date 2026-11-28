package Sb;

import Rb.C1872a;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.R;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2330z3 {

    /* JADX INFO: renamed from: Sb.z3$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20607a;

        static {
            int[] iArr = new int[A3.values().length];
            try {
                iArr[A3.PopularityIcon.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A3.FavoriteIcon.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A3.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20607a = iArr;
        }
    }

    public static final void a(O0.i iVar, long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final O0.i iVar2;
        final long j11;
        C6994q c6994qI = interfaceC6988n.i(1470572494);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            j11 = j10;
        } else {
            int i12 = i11 << 6;
            iVar2 = iVar;
            j11 = j10;
            p446w0.R1.c(p411u1.f.b(R.drawable.list_item_favorite_icon, c6994qI, 54), null, iVar2, j11, c6994qI, (i12 & 896) | 48 | (i12 & 7168), 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.y3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C2330z3.a(iVar2, j11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(O0.i iVar, long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final O0.i iVar2;
        final long j11;
        C6994q c6994qI = interfaceC6988n.i(-646469785);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            j11 = j10;
        } else {
            int i12 = i11 << 6;
            iVar2 = iVar;
            j11 = j10;
            p446w0.R1.c(p411u1.f.b(R.drawable.ic_track_popular, c6994qI, 54), null, iVar2, j11, c6994qI, (i12 & 896) | 48 | (i12 & 7168), 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.x3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C2330z3.b(iVar2, j11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x0116  */
    /* JADX WARN: Code duplicated, block: B:66:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void c(O0.i iVar, O0.i iVar2, final A3 spacerIcon, long j10, long j11, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar3;
        int i12;
        long jE;
        long j12;
        int i13;
        int i14;
        O0.i.a aVar;
        O0.i iVarN;
        o1.E.a aVar2;
        int i15;
        final O0.i iVar4;
        final O0.i iVar5;
        final long j13;
        final long j14;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(spacerIcon, "spacerIcon");
        C6994q c6994qI = interfaceC6988n.i(-783972353);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            iVar3 = iVar;
        } else {
            iVar3 = iVar;
            i12 = i10 | (c6994qI.O(iVar3) ? 4 : 2);
        }
        int i17 = i12 | 48 | (c6994qI.O(spacerIcon) ? 256 : 128);
        if ((i11 & 8) == 0) {
            jE = j10;
            int i18 = c6994qI.f(jE) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            int i19 = i17 | i18;
            if ((i11 & 16) == 0) {
                j12 = j11;
                if (c6994qI.f(j12)) {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i14 = i19 | i13;
                if ((i14 & 9363) == 9362 || !c6994qI.j()) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        aVar = O0.i.a.f14365a;
                        if (i16 != 0) {
                            iVar3 = aVar;
                        }
                        iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                        if ((i11 & 8) != 0) {
                            jE = C1872a.e(c6994qI);
                            i14 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                            i14 &= -57345;
                        }
                    } else {
                        c6994qI.I();
                        if ((i11 & 8) != 0) {
                            i14 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i14 &= -57345;
                        }
                        iVarN = iVar2;
                    }
                    c6994qI.Z();
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    i15 = a.f20607a[spacerIcon.ordinal()];
                    if (i15 == 1) {
                        c6994qI.P(1876531584);
                        b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                        c6994qI.Y(false);
                    } else if (i15 == 2) {
                        c6994qI.P(1876730852);
                        a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                        c6994qI.Y(false);
                    } else {
                        if (i15 != 3) {
                            throw J3.A.a(1307457629, c6994qI, false);
                        }
                        c6994qI.P(1876917782);
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(true);
                    iVar4 = iVarN;
                } else {
                    c6994qI.I();
                    iVar4 = iVar2;
                }
                iVar5 = iVar3;
                j13 = jE;
                j14 = j12;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p(iVar4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ O0.i f20534b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ A3 f20535c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ long f20536d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ long f20537e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ int f20538f;

                        {
                            this.f20538f = i11;
                        }

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(1);
                            long j15 = this.f20537e;
                            int i20 = this.f20538f;
                            C2330z3.c(this.f20533a, this.f20534b, this.f20535c, this.f20536d, j15, (InterfaceC6988n) obj, iM, i20);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            j12 = j11;
            i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            i14 = i19 | i13;
            if ((i14 & 9363) == 9362) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                }
                c6994qI.Z();
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                i15 = a.f20607a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c6994qI.P(1876531584);
                    b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                    c6994qI.Y(false);
                } else if (i15 == 2) {
                    c6994qI.P(1876730852);
                    a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                    c6994qI.Y(false);
                } else {
                    if (i15 != 3) {
                        throw J3.A.a(1307457629, c6994qI, false);
                    }
                    c6994qI.P(1876917782);
                    c6994qI.Y(false);
                }
                c6994qI.Y(true);
                iVar4 = iVarN;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                }
                c6994qI.Z();
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T3 = c6994qI.T();
                O0.i iVarC3 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                i15 = a.f20607a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c6994qI.P(1876531584);
                    b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                    c6994qI.Y(false);
                } else if (i15 == 2) {
                    c6994qI.P(1876730852);
                    a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                    c6994qI.Y(false);
                } else {
                    if (i15 != 3) {
                        throw J3.A.a(1307457629, c6994qI, false);
                    }
                    c6994qI.P(1876917782);
                    c6994qI.Y(false);
                }
                c6994qI.Y(true);
                iVar4 = iVarN;
            }
            iVar5 = iVar3;
            j13 = jE;
            j14 = j12;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(iVar4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ O0.i f20534b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ A3 f20535c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ long f20536d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ long f20537e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f20538f;

                    {
                        this.f20538f = i11;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1);
                        long j15 = this.f20537e;
                        int i20 = this.f20538f;
                        C2330z3.c(this.f20533a, this.f20534b, this.f20535c, this.f20536d, j15, (InterfaceC6988n) obj, iM, i20);
                        return Unit.f62964a;
                    }
                };
            }
        }
        jE = j10;
        int i110 = i17 | i18;
        if ((i11 & 16) == 0) {
            j12 = j11;
            if (c6994qI.f(j12)) {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i14 = i110 | i13;
            if ((i14 & 9363) == 9362) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                }
                c6994qI.Z();
                InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T4 = c6994qI.T();
                O0.i iVarC4 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(interfaceC5434a0D4, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
                i15 = a.f20607a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c6994qI.P(1876531584);
                    b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                    c6994qI.Y(false);
                } else if (i15 == 2) {
                    c6994qI.P(1876730852);
                    a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                    c6994qI.Y(false);
                } else {
                    if (i15 != 3) {
                        throw J3.A.a(1307457629, c6994qI, false);
                    }
                    c6994qI.P(1876917782);
                    c6994qI.Y(false);
                }
                c6994qI.Y(true);
                iVar4 = iVarN;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i16 != 0) {
                        iVar3 = aVar;
                    }
                    iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                    if ((i11 & 8) != 0) {
                        jE = C1872a.e(c6994qI);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                        i14 &= -57345;
                    }
                }
                c6994qI.Z();
                InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T5 = c6994qI.T();
                O0.i iVarC5 = O0.h.c(iVar3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(interfaceC5434a0D5, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994qI);
                i15 = a.f20607a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c6994qI.P(1876531584);
                    b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                    c6994qI.Y(false);
                } else if (i15 == 2) {
                    c6994qI.P(1876730852);
                    a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                    c6994qI.Y(false);
                } else {
                    if (i15 != 3) {
                        throw J3.A.a(1307457629, c6994qI, false);
                    }
                    c6994qI.P(1876917782);
                    c6994qI.Y(false);
                }
                c6994qI.Y(true);
                iVar4 = iVarN;
            }
            iVar5 = iVar3;
            j13 = jE;
            j14 = j12;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(iVar4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ O0.i f20534b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ A3 f20535c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ long f20536d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ long f20537e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f20538f;

                    {
                        this.f20538f = i11;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1);
                        long j15 = this.f20537e;
                        int i20 = this.f20538f;
                        C2330z3.c(this.f20533a, this.f20534b, this.f20535c, this.f20536d, j15, (InterfaceC6988n) obj, iM, i20);
                        return Unit.f62964a;
                    }
                };
            }
        }
        j12 = j11;
        i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        i14 = i110 | i13;
        if ((i14 & 9363) == 9362) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                aVar = O0.i.a.f14365a;
                if (i16 != 0) {
                    iVar3 = aVar;
                }
                iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                if ((i11 & 8) != 0) {
                    jE = C1872a.e(c6994qI);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                    i14 &= -57345;
                }
            } else {
                aVar = O0.i.a.f14365a;
                if (i16 != 0) {
                    iVar3 = aVar;
                }
                iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                if ((i11 & 8) != 0) {
                    jE = C1872a.e(c6994qI);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                    i14 &= -57345;
                }
            }
            c6994qI.Z();
            InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T6 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D6, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
            i15 = a.f20607a[spacerIcon.ordinal()];
            if (i15 == 1) {
                c6994qI.P(1876531584);
                b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                c6994qI.Y(false);
            } else if (i15 == 2) {
                c6994qI.P(1876730852);
                a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                c6994qI.Y(false);
            } else {
                if (i15 != 3) {
                    throw J3.A.a(1307457629, c6994qI, false);
                }
                c6994qI.P(1876917782);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
            iVar4 = iVarN;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                aVar = O0.i.a.f14365a;
                if (i16 != 0) {
                    iVar3 = aVar;
                }
                iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                if ((i11 & 8) != 0) {
                    jE = C1872a.e(c6994qI);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                    i14 &= -57345;
                }
            } else {
                aVar = O0.i.a.f14365a;
                if (i16 != 0) {
                    iVar3 = aVar;
                }
                iVarN = C2062f1.n(aVar, C2302v3.f20511a);
                if ((i11 & 8) != 0) {
                    jE = C1872a.e(c6994qI);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                    i14 &= -57345;
                }
            }
            c6994qI.Z();
            InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode7 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T7 = c6994qI.T();
            O0.i iVarC7 = O0.h.c(iVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D7, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994qI);
            i15 = a.f20607a[spacerIcon.ordinal()];
            if (i15 == 1) {
                c6994qI.P(1876531584);
                b(iVarN, j12, c6994qI, ((i14 >> 9) & 112) | 6);
                c6994qI.Y(false);
            } else if (i15 == 2) {
                c6994qI.P(1876730852);
                a(iVarN, jE, c6994qI, ((i14 >> 6) & 112) | 6);
                c6994qI.Y(false);
            } else {
                if (i15 != 3) {
                    throw J3.A.a(1307457629, c6994qI, false);
                }
                c6994qI.P(1876917782);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
            iVar4 = iVarN;
        }
        iVar5 = iVar3;
        j13 = jE;
        j14 = j12;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(iVar4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O0.i f20534b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ A3 f20535c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f20536d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f20537e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f20538f;

                {
                    this.f20538f = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j15 = this.f20537e;
                    int i20 = this.f20538f;
                    C2330z3.c(this.f20533a, this.f20534b, this.f20535c, this.f20536d, j15, (InterfaceC6988n) obj, iM, i20);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final A3 d(boolean z10, boolean z11) {
        if (z10 || z11) {
            return z11 ? A3.FavoriteIcon : A3.PopularityIcon;
        }
        return A3.None;
    }
}
