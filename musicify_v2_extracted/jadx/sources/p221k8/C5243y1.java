package p221k8;

import H0.h;
import K.U;
import O0.c;
import O0.i;
import O1.q;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.N;
import p446w0.S5;
import p446w0.T;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5243y1 {
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x019d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0270  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void a(final String sectionHeader, a aVar, i iVar, final h hVar, final g gVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        a aVar2;
        int i13;
        i iVar2;
        int i14;
        a aVar3;
        i.a aVar4;
        E.a aVar5;
        C2086q c2086q;
        E1 e10;
        E1 e11;
        a aVar6;
        C6994q c6994q;
        boolean zO;
        Object objA;
        boolean z10;
        E1 e12;
        C6994q c6994q2;
        final a aVar7;
        final i iVar3;
        S0 s0A0;
        int i15;
        int i16;
        l.g(sectionHeader, "sectionHeader");
        C6994q c6994qI = interfaceC6988n.i(296744814);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(sectionHeader) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                aVar2 = aVar;
                i12 |= c6994qI.C(aVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    iVar2 = iVar;
                    if (c6994qI.O(iVar2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    if (c6994qI.C(hVar)) {
                        i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((i10 & 24576) != 0) {
                    if (c6994qI.O(gVar)) {
                        i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i15 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i15;
                }
                if ((i12 & 9363) == 9362 || !c6994qI.j()) {
                    if (i17 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar2;
                    }
                    aVar4 = i.a.f14365a;
                    if (i13 != 0) {
                        iVar2 = aVar4;
                    }
                    i iVarH = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    J0 j0T = c6994qI.T();
                    i iVarC = O0.h.c(iVarH, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar5 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar5);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    c2086q = C2086q.f18836a;
                    i iVarA = c2086q.a(aVar4, c.a.f14342d);
                    e10 = n.f17009d;
                    long j10 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                    e11 = n.f17010e;
                    aVar6 = aVar3;
                    i iVar4 = iVar2;
                    int i18 = i12;
                    S5.b(sectionHeader, iVarA, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
                    c6994q = c6994qI;
                    c6994q.P(2121296481);
                    if (aVar6 == null) {
                        e12 = e10;
                        z10 = false;
                    } else {
                        i iVarA2 = c2086q.a(aVar4, c.a.f14344f);
                        c6994q.P(-538419796);
                        zO = c6994q.O(aVar6);
                        objA = c6994q.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            objA = new C5234v1(0, aVar6);
                            c6994q.t(objA);
                        }
                        z10 = false;
                        c6994q.Y(false);
                        i iVarC2 = U.c(iVarA2, false, null, null, (a) objA, 15);
                        e12 = e10;
                        S5.b(q.s(c6994q, R.string.clear), iVarC2, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                        c6994q = c6994q;
                    }
                    c6994q.Y(z10);
                    c6994q.Y(true);
                    T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar4), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i18 >> 9) & 112) | 196608, 24);
                    c6994q2 = c6994q;
                    aVar7 = aVar6;
                    iVar3 = iVar4;
                } else {
                    c6994qI.I();
                    aVar7 = aVar2;
                    iVar3 = iVar2;
                    c6994q2 = c6994qI;
                }
                s0A0 = c6994q2.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: k8.w1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar2 = hVar;
                            g gVar2 = gVar;
                            C5243y1.a(sectionHeader, aVar7, iVar3, hVar2, gVar2, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            iVar2 = iVar;
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(hVar)) {
                    i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((i10 & 24576) != 0) {
                if (c6994qI.O(gVar)) {
                    i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                if (i17 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                aVar4 = i.a.f14365a;
                if (i13 != 0) {
                    iVar2 = aVar4;
                }
                i iVarH2 = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(c.a.f14339a, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                i iVarC3 = O0.h.c(iVarH2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                c2086q = C2086q.f18836a;
                i iVarA3 = c2086q.a(aVar4, c.a.f14342d);
                e10 = n.f17009d;
                long j11 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                e11 = n.f17010e;
                aVar6 = aVar3;
                i iVar5 = iVar2;
                int i19 = i12;
                S5.b(sectionHeader, iVarA3, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
                c6994q = c6994qI;
                c6994q.P(2121296481);
                if (aVar6 == null) {
                    e12 = e10;
                    z10 = false;
                } else {
                    i iVarA4 = c2086q.a(aVar4, c.a.f14344f);
                    c6994q.P(-538419796);
                    zO = c6994q.O(aVar6);
                    objA = c6994q.A();
                    if (zO) {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    } else {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    }
                    z10 = false;
                    c6994q.Y(false);
                    i iVarC4 = U.c(iVarA4, false, null, null, (a) objA, 15);
                    e12 = e10;
                    S5.b(q.s(c6994q, R.string.clear), iVarC4, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                    c6994q = c6994q;
                }
                c6994q.Y(z10);
                c6994q.Y(true);
                T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar5), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i19 >> 9) & 112) | 196608, 24);
                c6994q2 = c6994q;
                aVar7 = aVar6;
                iVar3 = iVar5;
            } else {
                if (i17 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                aVar4 = i.a.f14365a;
                if (i13 != 0) {
                    iVar2 = aVar4;
                }
                i iVarH3 = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(c.a.f14339a, false);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                i iVarC5 = O0.h.c(iVarH3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994qI);
                c2086q = C2086q.f18836a;
                i iVarA5 = c2086q.a(aVar4, c.a.f14342d);
                e10 = n.f17009d;
                long j12 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                e11 = n.f17010e;
                aVar6 = aVar3;
                i iVar6 = iVar2;
                int i110 = i12;
                S5.b(sectionHeader, iVarA5, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
                c6994q = c6994qI;
                c6994q.P(2121296481);
                if (aVar6 == null) {
                    e12 = e10;
                    z10 = false;
                } else {
                    i iVarA6 = c2086q.a(aVar4, c.a.f14344f);
                    c6994q.P(-538419796);
                    zO = c6994q.O(aVar6);
                    objA = c6994q.A();
                    if (zO) {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    } else {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    }
                    z10 = false;
                    c6994q.Y(false);
                    i iVarC6 = U.c(iVarA6, false, null, null, (a) objA, 15);
                    e12 = e10;
                    S5.b(q.s(c6994q, R.string.clear), iVarC6, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                    c6994q = c6994q;
                }
                c6994q.Y(z10);
                c6994q.Y(true);
                T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar6), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i110 >> 9) & 112) | 196608, 24);
                c6994q2 = c6994q;
                aVar7 = aVar6;
                iVar3 = iVar6;
            }
            s0A0 = c6994q2.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.w1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        g gVar2 = gVar;
                        C5243y1.a(sectionHeader, aVar7, iVar3, hVar2, gVar2, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        aVar2 = aVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                if (c6994qI.O(iVar2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(hVar)) {
                    i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((i10 & 24576) != 0) {
                if (c6994qI.O(gVar)) {
                    i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                if (i17 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                aVar4 = i.a.f14365a;
                if (i13 != 0) {
                    iVar2 = aVar4;
                }
                i iVarH4 = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
                InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(c.a.f14339a, false);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                J0 j0T4 = c6994qI.T();
                i iVarC7 = O0.h.c(iVarH4, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D4, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994qI);
                c2086q = C2086q.f18836a;
                i iVarA7 = c2086q.a(aVar4, c.a.f14342d);
                e10 = n.f17009d;
                long j13 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                e11 = n.f17010e;
                aVar6 = aVar3;
                i iVar7 = iVar2;
                int i111 = i12;
                S5.b(sectionHeader, iVarA7, j13, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
                c6994q = c6994qI;
                c6994q.P(2121296481);
                if (aVar6 == null) {
                    e12 = e10;
                    z10 = false;
                } else {
                    i iVarA8 = c2086q.a(aVar4, c.a.f14344f);
                    c6994q.P(-538419796);
                    zO = c6994q.O(aVar6);
                    objA = c6994q.A();
                    if (zO) {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    } else {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    }
                    z10 = false;
                    c6994q.Y(false);
                    i iVarC8 = U.c(iVarA8, false, null, null, (a) objA, 15);
                    e12 = e10;
                    S5.b(q.s(c6994q, R.string.clear), iVarC8, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                    c6994q = c6994q;
                }
                c6994q.Y(z10);
                c6994q.Y(true);
                T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar7), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i111 >> 9) & 112) | 196608, 24);
                c6994q2 = c6994q;
                aVar7 = aVar6;
                iVar3 = iVar7;
            } else {
                if (i17 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                aVar4 = i.a.f14365a;
                if (i13 != 0) {
                    iVar2 = aVar4;
                }
                i iVarH5 = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
                InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(c.a.f14339a, false);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                J0 j0T5 = c6994qI.T();
                i iVarC9 = O0.h.c(iVarH5, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D5, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC9, InterfaceC5563g.a.f66769d, c6994qI);
                c2086q = C2086q.f18836a;
                i iVarA9 = c2086q.a(aVar4, c.a.f14342d);
                e10 = n.f17009d;
                long j14 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                e11 = n.f17010e;
                aVar6 = aVar3;
                i iVar8 = iVar2;
                int i112 = i12;
                S5.b(sectionHeader, iVarA9, j14, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
                c6994q = c6994qI;
                c6994q.P(2121296481);
                if (aVar6 == null) {
                    e12 = e10;
                    z10 = false;
                } else {
                    i iVarA10 = c2086q.a(aVar4, c.a.f14344f);
                    c6994q.P(-538419796);
                    zO = c6994q.O(aVar6);
                    objA = c6994q.A();
                    if (zO) {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    } else {
                        objA = new C5234v1(0, aVar6);
                        c6994q.t(objA);
                    }
                    z10 = false;
                    c6994q.Y(false);
                    i iVarC10 = U.c(iVarA10, false, null, null, (a) objA, 15);
                    e12 = e10;
                    S5.b(q.s(c6994q, R.string.clear), iVarC10, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                    c6994q = c6994q;
                }
                c6994q.Y(z10);
                c6994q.Y(true);
                T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar8), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i112 >> 9) & 112) | 196608, 24);
                c6994q2 = c6994q;
                aVar7 = aVar6;
                iVar3 = iVar8;
            }
            s0A0 = c6994q2.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.w1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        g gVar2 = gVar;
                        C5243y1.a(sectionHeader, aVar7, iVar3, hVar2, gVar2, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        if ((i10 & 3072) == 0) {
            if (c6994qI.C(hVar)) {
                i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i16 = 1024;
            }
            i12 |= i16;
        }
        if ((i10 & 24576) != 0) {
            if (c6994qI.O(gVar)) {
                i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i15 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i15;
        }
        if ((i12 & 9363) == 9362) {
            if (i17 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            aVar4 = i.a.f14365a;
            if (i13 != 0) {
                iVar2 = aVar4;
            }
            i iVarH6 = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(c.a.f14339a, false);
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            J0 j0T6 = c6994qI.T();
            i iVarC11 = O0.h.c(iVarH6, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D6, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC11, InterfaceC5563g.a.f66769d, c6994qI);
            c2086q = C2086q.f18836a;
            i iVarA11 = c2086q.a(aVar4, c.a.f14342d);
            e10 = n.f17009d;
            long j15 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            e11 = n.f17010e;
            aVar6 = aVar3;
            i iVar9 = iVar2;
            int i113 = i12;
            S5.b(sectionHeader, iVarA11, j15, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
            c6994q = c6994qI;
            c6994q.P(2121296481);
            if (aVar6 == null) {
                e12 = e10;
                z10 = false;
            } else {
                i iVarA12 = c2086q.a(aVar4, c.a.f14344f);
                c6994q.P(-538419796);
                zO = c6994q.O(aVar6);
                objA = c6994q.A();
                if (zO) {
                    objA = new C5234v1(0, aVar6);
                    c6994q.t(objA);
                } else {
                    objA = new C5234v1(0, aVar6);
                    c6994q.t(objA);
                }
                z10 = false;
                c6994q.Y(false);
                i iVarC12 = U.c(iVarA12, false, null, null, (a) objA, 15);
                e12 = e10;
                S5.b(q.s(c6994q, R.string.clear), iVarC12, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                c6994q = c6994q;
            }
            c6994q.Y(z10);
            c6994q.Y(true);
            T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar9), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i113 >> 9) & 112) | 196608, 24);
            c6994q2 = c6994q;
            aVar7 = aVar6;
            iVar3 = iVar9;
        } else {
            if (i17 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            aVar4 = i.a.f14365a;
            if (i13 != 0) {
                iVar2 = aVar4;
            }
            i iVarH7 = O0.h(O0.j(C2062f1.h(C2062f1.e(aVar4, 1.0f), C5246z1.f62577a, 0.0f, 2), 0.0f, C5246z1.f62578b, 0.0f, C5246z1.f62579c, 5), C5246z1.f62580d, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(c.a.f14339a, false);
            int iHashCode7 = Long.hashCode(c6994qI.f86140T);
            J0 j0T7 = c6994qI.T();
            i iVarC13 = O0.h.c(iVarH7, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D7, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC13, InterfaceC5563g.a.f66769d, c6994qI);
            c2086q = C2086q.f18836a;
            i iVarA13 = c2086q.a(aVar4, c.a.f14342d);
            e10 = n.f17009d;
            long j16 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            e11 = n.f17010e;
            aVar6 = aVar3;
            i iVar10 = iVar2;
            int i114 = i12;
            S5.b(sectionHeader, iVarA13, j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, i12 & 14, 24576, 114680);
            c6994q = c6994qI;
            c6994q.P(2121296481);
            if (aVar6 == null) {
                e12 = e10;
                z10 = false;
            } else {
                i iVarA14 = c2086q.a(aVar4, c.a.f14344f);
                c6994q.P(-538419796);
                zO = c6994q.O(aVar6);
                objA = c6994q.A();
                if (zO) {
                    objA = new C5234v1(0, aVar6);
                    c6994q.t(objA);
                } else {
                    objA = new C5234v1(0, aVar6);
                    c6994q.t(objA);
                }
                z10 = false;
                c6994q.Y(false);
                i iVarC14 = U.c(iVarA14, false, null, null, (a) objA, 15);
                e12 = e10;
                S5.b(q.s(c6994q, R.string.clear), iVarC14, ((p036bc.a) c6994q.y(e12)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).f35716t.d(c6994q), c6994q, 0, 0, 131064);
                c6994q = c6994q;
            }
            c6994q.Y(z10);
            c6994q.Y(true);
            T.a(ExtensionsKt.b(C2062f1.e(C2062f1.j(), 1.0f).d1(iVar10), "concert_hub_location_section", c6994q), gVar, new N(((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y, ((p036bc.a) c6994q.y(e12)).f35666y), null, null, H0.i.c(-1014065440, true, new C5240x1(hVar), c6994q), c6994q, ((i114 >> 9) & 112) | 196608, 24);
            c6994q2 = c6994q;
            aVar7 = aVar6;
            iVar3 = iVar10;
        }
        s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.w1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    g gVar2 = gVar;
                    C5243y1.a(sectionHeader, aVar7, iVar3, hVar2, gVar2, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
