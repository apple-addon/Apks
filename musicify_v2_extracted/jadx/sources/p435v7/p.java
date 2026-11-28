package p435v7;

import Ba.X;
import E1.M;
import Gj.r;
import I.b1;
import J3.A;
import J3.C1366x;
import K.C1565w;
import O0.h;
import O0.i;
import Rb.C1874c;
import Rb.C1875d;
import Rb.n;
import S.B0;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S0.f;
import S0.w;
import Sb.F0;
import Sb.O1;
import Sb.V1;
import U5.V;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.L;
import V0.N;
import V0.S;
import V0.a0;
import Vb.A0;
import Y0.e;
import Y5.b;
import Z0.c;
import android.view.animation.PathInterpolator;
import com.apple.android.music.collection.mediaapi.fragment.C3286h0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import p003a0.g;
import p036bc.a;
import p042bi.y;
import p057cb.a1;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5453k;
import p252m1.O;
import p252m1.Z;
import p252m1.y0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.q;
import p397t7.d;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathInterpolator f77522a = new PathInterpolator(0.49f, 0.0f, 0.65f, 1.0f);

    public static final void a(final i iVar, final String str, final float f10, final int i10, final C2558y c2558y, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        String str2;
        C6994q c6994qI = interfaceC6988n.i(2021219502);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            str2 = str;
            i12 |= c6994qI.O(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.O(c2558y) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC5453k.a.e eVar = InterfaceC5453k.a.f64980b;
            c6994qI.P(1933717696);
            int i13 = i12 & 112;
            boolean z10 = i13 == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3286h0(5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            b(iVar, str2, f10, eVar, c2558y, i10, (l) objA, c6994qI, (i12 & 14) | 3072 | i13 | (i12 & 896) | (57344 & i12) | ((i12 << 6) & 458752), 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: v7.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    int i14 = i10;
                    C2558y c2558y2 = c2558y;
                    p.a(iVar, str, f10, i14, c2558y2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x0167  */
    public static final void b(final i iVar, final String str, final float f10, InterfaceC5453k interfaceC5453k, final C2558y c2558y, int i10, l<? super b.AbstractC0289b.C0290b, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        InterfaceC5453k interfaceC5453k2;
        int i14;
        int i15;
        int i16;
        int i17;
        l<? super b.AbstractC0289b.C0290b, Unit> lVar2;
        int i18;
        int i19;
        l<? super b.AbstractC0289b.C0290b, Unit> lVar3;
        c cVarA;
        a0.a aVar;
        long j10;
        int i20;
        final InterfaceC5453k interfaceC5453k3;
        final l<? super b.AbstractC0289b.C0290b, Unit> lVar4;
        final int i21;
        long j11;
        S0 s0A0;
        int i22;
        C6994q c6994qI = interfaceC6988n.i(1122797217);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.d(f10) ? 256 : 128;
        }
        int i23 = i12 & 8;
        if (i23 == 0) {
            if ((i11 & 3072) == 0) {
                interfaceC5453k2 = interfaceC5453k;
                i13 |= c6994qI.O(interfaceC5453k2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i11 & 24576) == 0) {
                if (c6994qI.O(c2558y)) {
                    i22 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i22 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i22;
            }
            i14 = i12 & 32;
            if (i14 != 0) {
                if ((196608 & i11) == 0) {
                    i15 = i10;
                    if (c6994qI.e(i15)) {
                        i16 = 131072;
                    } else {
                        i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i16;
                }
                i17 = i12 & 64;
                if (i17 != 0) {
                    if ((i11 & 1572864) == 0) {
                        lVar2 = lVar;
                        if (c6994qI.C(lVar2)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((599187 & i13) == 599186 || !c6994qI.j()) {
                        if (i23 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                        }
                        if (i14 != 0) {
                            i19 = 0;
                        } else {
                            i19 = i15;
                        }
                        if (i17 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar2;
                        }
                        c6994qI.P(-634623615);
                        cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                        c6994qI.Y(false);
                        aVar = a0.f23213a;
                        if (str == null) {
                            c6994qI.P(1801638895);
                            c6994qI.P(-634614821);
                            if (c2558y == null) {
                                j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                            } else {
                                j11 = c2558y.f23313a;
                            }
                            c6994qI.Y(false);
                            C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                            c6994qI.Y(false);
                            i20 = i19;
                        } else {
                            c6994qI.P(1801862684);
                            if (c2558y != null) {
                                j10 = c2558y.f23313a;
                            } else {
                                j10 = C2558y.f23310h;
                            }
                            interfaceC5453k2 = interfaceC5453k2;
                            i20 = i19;
                            F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                            c6994qI.Y(false);
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        lVar4 = lVar3;
                        i21 = i20;
                    } else {
                        c6994qI.I();
                        interfaceC5453k3 = interfaceC5453k2;
                        i21 = i15;
                        lVar4 = lVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: v7.j
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i11 | 1);
                                l lVar5 = lVar4;
                                p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i13 |= 1572864;
                lVar2 = lVar;
                if ((599187 & i13) == 599186) {
                    if (i23 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar2;
                    }
                    c6994qI.P(-634623615);
                    cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                    c6994qI.Y(false);
                    aVar = a0.f23213a;
                    if (str == null) {
                        c6994qI.P(1801638895);
                        c6994qI.P(-634614821);
                        if (c2558y == null) {
                            j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                        } else {
                            j11 = c2558y.f23313a;
                        }
                        c6994qI.Y(false);
                        C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                        c6994qI.Y(false);
                        i20 = i19;
                    } else {
                        c6994qI.P(1801862684);
                        if (c2558y != null) {
                            j10 = c2558y.f23313a;
                        } else {
                            j10 = C2558y.f23310h;
                        }
                        interfaceC5453k2 = interfaceC5453k2;
                        i20 = i19;
                        F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c6994qI.Y(false);
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    lVar4 = lVar3;
                    i21 = i20;
                } else {
                    if (i23 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar2;
                    }
                    c6994qI.P(-634623615);
                    cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                    c6994qI.Y(false);
                    aVar = a0.f23213a;
                    if (str == null) {
                        c6994qI.P(1801638895);
                        c6994qI.P(-634614821);
                        if (c2558y == null) {
                            j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                        } else {
                            j11 = c2558y.f23313a;
                        }
                        c6994qI.Y(false);
                        C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                        c6994qI.Y(false);
                        i20 = i19;
                    } else {
                        c6994qI.P(1801862684);
                        if (c2558y != null) {
                            j10 = c2558y.f23313a;
                        } else {
                            j10 = C2558y.f23310h;
                        }
                        interfaceC5453k2 = interfaceC5453k2;
                        i20 = i19;
                        F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c6994qI.Y(false);
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    lVar4 = lVar3;
                    i21 = i20;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: v7.j
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i11 | 1);
                            l lVar5 = lVar4;
                            p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 |= 196608;
            i15 = i10;
            i17 = i12 & 64;
            if (i17 != 0) {
                if ((i11 & 1572864) == 0) {
                    lVar2 = lVar;
                    if (c6994qI.C(lVar2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((599187 & i13) == 599186) {
                    if (i23 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar2;
                    }
                    c6994qI.P(-634623615);
                    cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                    c6994qI.Y(false);
                    aVar = a0.f23213a;
                    if (str == null) {
                        c6994qI.P(1801638895);
                        c6994qI.P(-634614821);
                        if (c2558y == null) {
                            j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                        } else {
                            j11 = c2558y.f23313a;
                        }
                        c6994qI.Y(false);
                        C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                        c6994qI.Y(false);
                        i20 = i19;
                    } else {
                        c6994qI.P(1801862684);
                        if (c2558y != null) {
                            j10 = c2558y.f23313a;
                        } else {
                            j10 = C2558y.f23310h;
                        }
                        interfaceC5453k2 = interfaceC5453k2;
                        i20 = i19;
                        F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c6994qI.Y(false);
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    lVar4 = lVar3;
                    i21 = i20;
                } else {
                    if (i23 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar2;
                    }
                    c6994qI.P(-634623615);
                    cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                    c6994qI.Y(false);
                    aVar = a0.f23213a;
                    if (str == null) {
                        c6994qI.P(1801638895);
                        c6994qI.P(-634614821);
                        if (c2558y == null) {
                            j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                        } else {
                            j11 = c2558y.f23313a;
                        }
                        c6994qI.Y(false);
                        C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                        c6994qI.Y(false);
                        i20 = i19;
                    } else {
                        c6994qI.P(1801862684);
                        if (c2558y != null) {
                            j10 = c2558y.f23313a;
                        } else {
                            j10 = C2558y.f23310h;
                        }
                        interfaceC5453k2 = interfaceC5453k2;
                        i20 = i19;
                        F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c6994qI.Y(false);
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    lVar4 = lVar3;
                    i21 = i20;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: v7.j
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i11 | 1);
                            l lVar5 = lVar4;
                            p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 |= 1572864;
            lVar2 = lVar;
            if ((599187 & i13) == 599186) {
                if (i23 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar2;
                }
                c6994qI.P(-634623615);
                cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                c6994qI.Y(false);
                aVar = a0.f23213a;
                if (str == null) {
                    c6994qI.P(1801638895);
                    c6994qI.P(-634614821);
                    if (c2558y == null) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                    } else {
                        j11 = c2558y.f23313a;
                    }
                    c6994qI.Y(false);
                    C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                    c6994qI.Y(false);
                    i20 = i19;
                } else {
                    c6994qI.P(1801862684);
                    if (c2558y != null) {
                        j10 = c2558y.f23313a;
                    } else {
                        j10 = C2558y.f23310h;
                    }
                    interfaceC5453k2 = interfaceC5453k2;
                    i20 = i19;
                    F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c6994qI.Y(false);
                }
                interfaceC5453k3 = interfaceC5453k2;
                lVar4 = lVar3;
                i21 = i20;
            } else {
                if (i23 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar2;
                }
                c6994qI.P(-634623615);
                cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                c6994qI.Y(false);
                aVar = a0.f23213a;
                if (str == null) {
                    c6994qI.P(1801638895);
                    c6994qI.P(-634614821);
                    if (c2558y == null) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                    } else {
                        j11 = c2558y.f23313a;
                    }
                    c6994qI.Y(false);
                    C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                    c6994qI.Y(false);
                    i20 = i19;
                } else {
                    c6994qI.P(1801862684);
                    if (c2558y != null) {
                        j10 = c2558y.f23313a;
                    } else {
                        j10 = C2558y.f23310h;
                    }
                    interfaceC5453k2 = interfaceC5453k2;
                    i20 = i19;
                    F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c6994qI.Y(false);
                }
                interfaceC5453k3 = interfaceC5453k2;
                lVar4 = lVar3;
                i21 = i20;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: v7.j
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        l lVar5 = lVar4;
                        p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 3072;
        interfaceC5453k2 = interfaceC5453k;
        if ((i11 & 24576) == 0) {
            if (c6994qI.O(c2558y)) {
                i22 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i22 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 |= i22;
        }
        i14 = i12 & 32;
        if (i14 != 0) {
            if ((196608 & i11) == 0) {
                i15 = i10;
                if (c6994qI.e(i15)) {
                    i16 = 131072;
                } else {
                    i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i16;
            }
            i17 = i12 & 64;
            if (i17 != 0) {
                if ((i11 & 1572864) == 0) {
                    lVar2 = lVar;
                    if (c6994qI.C(lVar2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((599187 & i13) == 599186) {
                    if (i23 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar2;
                    }
                    c6994qI.P(-634623615);
                    cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                    c6994qI.Y(false);
                    aVar = a0.f23213a;
                    if (str == null) {
                        c6994qI.P(1801638895);
                        c6994qI.P(-634614821);
                        if (c2558y == null) {
                            j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                        } else {
                            j11 = c2558y.f23313a;
                        }
                        c6994qI.Y(false);
                        C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                        c6994qI.Y(false);
                        i20 = i19;
                    } else {
                        c6994qI.P(1801862684);
                        if (c2558y != null) {
                            j10 = c2558y.f23313a;
                        } else {
                            j10 = C2558y.f23310h;
                        }
                        interfaceC5453k2 = interfaceC5453k2;
                        i20 = i19;
                        F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c6994qI.Y(false);
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    lVar4 = lVar3;
                    i21 = i20;
                } else {
                    if (i23 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar2;
                    }
                    c6994qI.P(-634623615);
                    cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                    c6994qI.Y(false);
                    aVar = a0.f23213a;
                    if (str == null) {
                        c6994qI.P(1801638895);
                        c6994qI.P(-634614821);
                        if (c2558y == null) {
                            j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                        } else {
                            j11 = c2558y.f23313a;
                        }
                        c6994qI.Y(false);
                        C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                        c6994qI.Y(false);
                        i20 = i19;
                    } else {
                        c6994qI.P(1801862684);
                        if (c2558y != null) {
                            j10 = c2558y.f23313a;
                        } else {
                            j10 = C2558y.f23310h;
                        }
                        interfaceC5453k2 = interfaceC5453k2;
                        i20 = i19;
                        F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c6994qI.Y(false);
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    lVar4 = lVar3;
                    i21 = i20;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: v7.j
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i11 | 1);
                            l lVar5 = lVar4;
                            p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 |= 1572864;
            lVar2 = lVar;
            if ((599187 & i13) == 599186) {
                if (i23 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar2;
                }
                c6994qI.P(-634623615);
                cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                c6994qI.Y(false);
                aVar = a0.f23213a;
                if (str == null) {
                    c6994qI.P(1801638895);
                    c6994qI.P(-634614821);
                    if (c2558y == null) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                    } else {
                        j11 = c2558y.f23313a;
                    }
                    c6994qI.Y(false);
                    C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                    c6994qI.Y(false);
                    i20 = i19;
                } else {
                    c6994qI.P(1801862684);
                    if (c2558y != null) {
                        j10 = c2558y.f23313a;
                    } else {
                        j10 = C2558y.f23310h;
                    }
                    interfaceC5453k2 = interfaceC5453k2;
                    i20 = i19;
                    F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c6994qI.Y(false);
                }
                interfaceC5453k3 = interfaceC5453k2;
                lVar4 = lVar3;
                i21 = i20;
            } else {
                if (i23 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar2;
                }
                c6994qI.P(-634623615);
                cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                c6994qI.Y(false);
                aVar = a0.f23213a;
                if (str == null) {
                    c6994qI.P(1801638895);
                    c6994qI.P(-634614821);
                    if (c2558y == null) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                    } else {
                        j11 = c2558y.f23313a;
                    }
                    c6994qI.Y(false);
                    C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                    c6994qI.Y(false);
                    i20 = i19;
                } else {
                    c6994qI.P(1801862684);
                    if (c2558y != null) {
                        j10 = c2558y.f23313a;
                    } else {
                        j10 = C2558y.f23310h;
                    }
                    interfaceC5453k2 = interfaceC5453k2;
                    i20 = i19;
                    F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c6994qI.Y(false);
                }
                interfaceC5453k3 = interfaceC5453k2;
                lVar4 = lVar3;
                i21 = i20;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: v7.j
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        l lVar5 = lVar4;
                        p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 196608;
        i15 = i10;
        i17 = i12 & 64;
        if (i17 != 0) {
            if ((i11 & 1572864) == 0) {
                lVar2 = lVar;
                if (c6994qI.C(lVar2)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((599187 & i13) == 599186) {
                if (i23 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar2;
                }
                c6994qI.P(-634623615);
                cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                c6994qI.Y(false);
                aVar = a0.f23213a;
                if (str == null) {
                    c6994qI.P(1801638895);
                    c6994qI.P(-634614821);
                    if (c2558y == null) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                    } else {
                        j11 = c2558y.f23313a;
                    }
                    c6994qI.Y(false);
                    C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                    c6994qI.Y(false);
                    i20 = i19;
                } else {
                    c6994qI.P(1801862684);
                    if (c2558y != null) {
                        j10 = c2558y.f23313a;
                    } else {
                        j10 = C2558y.f23310h;
                    }
                    interfaceC5453k2 = interfaceC5453k2;
                    i20 = i19;
                    F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c6994qI.Y(false);
                }
                interfaceC5453k3 = interfaceC5453k2;
                lVar4 = lVar3;
                i21 = i20;
            } else {
                if (i23 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64979a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar2;
                }
                c6994qI.P(-634623615);
                cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
                c6994qI.Y(false);
                aVar = a0.f23213a;
                if (str == null) {
                    c6994qI.P(1801638895);
                    c6994qI.P(-634614821);
                    if (c2558y == null) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                    } else {
                        j11 = c2558y.f23313a;
                    }
                    c6994qI.Y(false);
                    C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                    c6994qI.Y(false);
                    i20 = i19;
                } else {
                    c6994qI.P(1801862684);
                    if (c2558y != null) {
                        j10 = c2558y.f23313a;
                    } else {
                        j10 = C2558y.f23310h;
                    }
                    interfaceC5453k2 = interfaceC5453k2;
                    i20 = i19;
                    F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c6994qI.Y(false);
                }
                interfaceC5453k3 = interfaceC5453k2;
                lVar4 = lVar3;
                i21 = i20;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: v7.j
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        l lVar5 = lVar4;
                        p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 1572864;
        lVar2 = lVar;
        if ((599187 & i13) == 599186) {
            if (i23 != 0) {
                interfaceC5453k2 = InterfaceC5453k.a.f64979a;
            }
            if (i14 != 0) {
                i19 = 0;
            } else {
                i19 = i15;
            }
            if (i17 != 0) {
                lVar3 = null;
            } else {
                lVar3 = lVar2;
            }
            c6994qI.P(-634623615);
            cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
            c6994qI.Y(false);
            aVar = a0.f23213a;
            if (str == null) {
                c6994qI.P(1801638895);
                c6994qI.P(-634614821);
                if (c2558y == null) {
                    j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                } else {
                    j11 = c2558y.f23313a;
                }
                c6994qI.Y(false);
                C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                c6994qI.Y(false);
                i20 = i19;
            } else {
                c6994qI.P(1801862684);
                if (c2558y != null) {
                    j10 = c2558y.f23313a;
                } else {
                    j10 = C2558y.f23310h;
                }
                interfaceC5453k2 = interfaceC5453k2;
                i20 = i19;
                F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                c6994qI.Y(false);
            }
            interfaceC5453k3 = interfaceC5453k2;
            lVar4 = lVar3;
            i21 = i20;
        } else {
            if (i23 != 0) {
                interfaceC5453k2 = InterfaceC5453k.a.f64979a;
            }
            if (i14 != 0) {
                i19 = 0;
            } else {
                i19 = i15;
            }
            if (i17 != 0) {
                lVar3 = null;
            } else {
                lVar3 = lVar2;
            }
            c6994qI.P(-634623615);
            cVarA = i19 != 0 ? p411u1.c.a(i19, c6994qI, (i13 >> 15) & 14) : null;
            c6994qI.Y(false);
            aVar = a0.f23213a;
            if (str == null) {
                c6994qI.P(1801638895);
                c6994qI.P(-634614821);
                if (c2558y == null) {
                    j11 = ((a) c6994qI.y(n.f17009d)).f35659q;
                } else {
                    j11 = c2558y.f23313a;
                }
                c6994qI.Y(false);
                C2076l.a(C1565w.b(iVar, j11, aVar), c6994qI, 0);
                c6994qI.Y(false);
                i20 = i19;
            } else {
                c6994qI.P(1801862684);
                if (c2558y != null) {
                    j10 = c2558y.f23313a;
                } else {
                    j10 = C2558y.f23310h;
                }
                interfaceC5453k2 = interfaceC5453k2;
                i20 = i19;
                F0.a(C1565w.b(iVar, j10, aVar), f10, str, null, null, interfaceC5453k2, null, null, 0, null, cVarA, null, lVar3, c6994qI, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                c6994qI.Y(false);
            }
            interfaceC5453k3 = interfaceC5453k2;
            lVar4 = lVar3;
            i21 = i20;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: v7.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    l lVar5 = lVar4;
                    p.b(iVar, str, f10, interfaceC5453k3, c2558y, i21, lVar5, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final i iVar, final String str, final String str2, final C2558y c2558y, final float f10, final String str3, final String str4, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String str5;
        C6994q c6994qI = interfaceC6988n.i(-1939318580);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            str5 = str2;
            i11 |= c6994qI.O(str5) ? 256 : 128;
        } else {
            str5 = str2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(c2558y) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c6994qI.O(str3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(str4) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.O("EditorialHero") ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            int i12 = i11 >> 6;
            b(c2086q.b(), str, f10, InterfaceC5453k.a.f64979a, c2558y, 0, null, c6994qI, (i11 & 112) | 3072 | (i12 & 896) | ((i11 << 3) & 57344), 96);
            V1.a(c2086q.b(), str5, str4, str3, "EditorialHero", O1.PlainTexture, null, c6994qI, ((i11 >> 3) & 112) | 196608 | ((i11 >> 12) & 896) | (i12 & 7168) | ((i11 >> 9) & 57344), 64);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: v7.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    String str6 = str2;
                    String str7 = str3;
                    String str8 = str4;
                    p.c(iVar, str, str6, c2558y, f10, str7, str8, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-877713383);
        int i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i iVarD = C2062f1.d(i.a.f14365a, 1.0f);
            c6994qI.P(-784024548);
            boolean z10 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new l() { // from class: v7.o
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        f drawWithCache = (f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        return drawWithCache.b(new B0(AbstractC2555v.a.f(new Pair[]{new Pair(Float.valueOf(0.5f), new C2558y(j10)), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.f23310h))}, 0L, 0.0f, 14), 7));
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            M.c(S0.l.b(iVarD, (l) objA), c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, i10) { // from class: v7.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f77457a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    p.d(this.f77457a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final i iVar, final B7.a aVar, final float f10, final String str, final String str2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(863418171);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(aVar) : c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O("EditorialHero") ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else if (aVar instanceof B7.a.C0013a) {
            c6994qI.P(1332907855);
            B7.a.C0013a c0013a = (B7.a.C0013a) aVar;
            int i12 = i11 & 14;
            int i13 = i11 << 6;
            c(iVar, c0013a.f920b, c0013a.f919a, c0013a.f921c, f10, str, str2, c6994qI, i12 | (57344 & i13) | (458752 & i13) | (3670016 & i13) | (i13 & 29360128));
            c6994qI = c6994qI;
            c6994qI.Y(false);
        } else {
            if (!(aVar instanceof B7.a.b)) {
                throw A.a(1332906190, c6994qI, false);
            }
            c6994qI.P(1332920754);
            B7.a.b bVar = (B7.a.b) aVar;
            a(iVar, bVar.f922a, f10, bVar.f923b, bVar.f924c, c6994qI, i11 & 910);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: v7.c
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    B7.a aVar2 = aVar;
                    String str3 = str;
                    String str4 = str2;
                    p.e(iVar, aVar2, f10, str3, str4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final i iVar, final B7.a aVar, final float f10, final float f11, long j10, final p308oi.a scrollEffect, final C5525w c5525w, final boolean z10, final String str, final String str2, String str3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float f12;
        boolean z11;
        final String str4;
        long j11 = j10;
        kotlin.jvm.internal.l.g(scrollEffect, "scrollEffect");
        C6994q c6994qI = interfaceC6988n.i(767585437);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(aVar) : c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            f12 = f11;
            i11 |= c6994qI.d(f12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            f12 = f11;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.f(j11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c6994qI.C(scrollEffect) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(c5525w) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.O(str) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i11 |= c6994qI.O(str2) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            str4 = str3;
        } else {
            c6994qI.P(336684209);
            boolean z12 = (i11 & 7168) == 2048;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z12 || objA == c0912a) {
                objA = p003a0.h.a(f12);
                c6994qI.t(objA);
            }
            g gVar = (g) objA;
            c6994qI.Y(false);
            C1875d c1875dB = C1874c.b(c6994qI);
            final float f13 = z10 ? 2.0f : 1.0f;
            int i12 = i11;
            kotlin.jvm.internal.l.g(iVar, "<this>");
            i iVarA = L.a(iVar, new V(scrollEffect, 8));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            i.a aVar3 = i.a.f14365a;
            i iVarC2 = r.c(O.a(c2086q.b(), new q() { // from class: v7.d
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC5440d0 layout = (InterfaceC5440d0) obj;
                    Z measurable = (Z) obj2;
                    final O1.a aVar4 = (O1.a) obj3;
                    kotlin.jvm.internal.l.g(layout, "$this$layout");
                    kotlin.jvm.internal.l.g(measurable, "measurable");
                    float fH = O1.a.h(aVar4.f14391a);
                    float f14 = f13;
                    final int iB = p347qi.a.b(fH * f14);
                    long j12 = aVar4.f14391a;
                    final int iB2 = p347qi.a.b(O1.a.g(j12) * f14);
                    if (!((iB2 >= 0) & (iB >= 0))) {
                        O1.i.a("width and height must be >= 0");
                    }
                    final y0 y0VarZ = measurable.z(O1.b.h(iB, iB, iB2, iB2));
                    return layout.G0(O1.a.h(j12), O1.a.g(j12), y.f36259a, new l() { // from class: v7.h
                        @Override // p308oi.l
                        public final Object invoke(Object obj4) {
                            y0.a layout2 = (y0.a) obj4;
                            kotlin.jvm.internal.l.g(layout2, "$this$layout");
                            O1.a aVar5 = aVar4;
                            layout2.h(y0VarZ, (O1.a.h(aVar5.f14391a) - iB) / 2, (O1.a.g(aVar5.f14391a) - iB2) / 2, 0.0f);
                            return Unit.f62964a;
                        }
                    });
                }
            }), c5525w, d.Artwork);
            kotlin.jvm.internal.l.g(iVarC2, "<this>");
            i iVarA2 = L.a(iVarC2, new X(scrollEffect, 11));
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC3 = h.c(iVarA2, c6994qI);
            c6994qI.G();
            float f14 = f13;
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(-226618376);
            if (z10) {
                z11 = false;
                d(c1875dB.f16995e, c6994qI, 0);
            } else {
                z11 = false;
            }
            c6994qI.Y(z11);
            c6994qI.P(-226611281);
            boolean z13 = (i12 & 458752) == 131072;
            Object objA2 = c6994qI.A();
            if (z13 || objA2 == c0912a) {
                objA2 = new a1(1, scrollEffect);
                c6994qI.t(objA2);
            }
            p308oi.a aVar4 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(-347674231);
            c6994qI.P(-1569240149);
            boolean zO = c6994qI.O(aVar4);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new A0(aVar4, 6);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            i iVarA3 = L.a(aVar3, (l) objA3);
            c6994qI.Y(false);
            j11 = j10;
            int i13 = i12 >> 15;
            e(Kf.f.f(K.E.a(1, j11, w.a(C2062f1.d(iVarA3, 1.0f / f14), f10, gVar, false, C2558y.f23304b, 12), gVar), gVar), aVar, 1.0f, str, str2, c6994qI, (i12 & 112) | BR.showDescription | (i13 & 7168) | (i13 & 57344) | 196608);
            c6994qI.Y(true);
            c6994qI.Y(true);
            str4 = "EditorialHero";
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final long j12 = j11;
            s0A0.f85921d = new p308oi.p() { // from class: v7.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    B7.a aVar5 = aVar;
                    C5525w c5525w2 = c5525w;
                    String str5 = str2;
                    String str6 = str4;
                    p.f(iVar, aVar5, f10, f11, j12, scrollEffect, c5525w2, z10, str, str5, str6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(final B7.a aVar, final p308oi.a scrollEffect, final C5525w c5525w, final i iVar, final String str, final String str2, String str3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String str4;
        kotlin.jvm.internal.l.g(scrollEffect, "scrollEffect");
        C6994q c6994qI = interfaceC6988n.i(2018458950);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(aVar) : c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(scrollEffect) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(c5525w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11 | 24576;
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.O(str) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.O(str2) ? 1048576 : 524288;
        }
        int i13 = i12 | 12582912;
        if ((4793491 & i13) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            str4 = str3;
        } else {
            e eVarA = N.a(c6994qI);
            i iVarC = S0.l.c(r.c(iVar, c5525w, d.Artwork), new b1(7));
            kotlin.jvm.internal.l.g(iVarC, "<this>");
            i iVarA = L.a(iVarC, new X(scrollEffect, 11));
            kotlin.jvm.internal.l.g(iVarA, "<this>");
            i iVarA2 = L.a(iVarA, new p397t7.c(0, scrollEffect));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarA2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            i iVarA3 = S.J0.a(C2062f1.e(i.a.f14365a, 1.0f), 0.75f, false);
            c6994qI.P(68751766);
            boolean zC = c6994qI.C(eVarA) | ((i13 & 57344) == 16384);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new U5.N(eVarA, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarB = S0.l.b(iVarA3, (l) objA);
            int i14 = ((i13 << 3) & 112) | BR.showDescription;
            int i15 = i13 >> 6;
            e(iVarB, aVar, 0.75f, str, str2, c6994qI, i14 | (i15 & 7168) | (i15 & 57344) | (i15 & 458752));
            c6994qI.Y(true);
            str4 = "EditorialHero";
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final String str5 = str4;
            s0A0.f85921d = new p308oi.p() { // from class: v7.k
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    B7.a aVar3 = aVar;
                    C5525w c5525w2 = c5525w;
                    String str6 = str2;
                    String str7 = str5;
                    p.g(aVar3, scrollEffect, c5525w2, iVar, str, str6, str7, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void h(final i iVar, final long j10, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1510819711);
        int i11 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.f(j10) ? 32 : 16) | BR.showDescription;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            f10 = C6336a.f77456a;
            c6994qI.P(1072156612);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new l() { // from class: v7.l
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        f drawWithCache = (f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        float density = drawWithCache.getDensity() * f10;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                        if (density > fIntBitsToFloat) {
                            density = fIntBitsToFloat;
                        }
                        Pair[] pairArr = new Pair[20];
                        for (int i12 = 0; i12 < 20; i12++) {
                            float f11 = i12 / (20 - 1.0f);
                            Float fValueOf = Float.valueOf(f11);
                            long j11 = j10;
                            pairArr[i12] = new Pair(fValueOf, new C2558y(C2558y.b(j11, p.f77522a.getInterpolation(f11) * C2558y.d(j11))));
                        }
                        final S sH = AbstractC2555v.a.h((Pair[]) Arrays.copyOf(pairArr, 20), Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)) - density, Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)), 8);
                        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)) - density)) & 4294967295L);
                        final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(density)) & 4294967295L);
                        return drawWithCache.b(new p308oi.l() { // from class: v7.e
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                X0.e onDrawBehind = (X0.e) obj2;
                                kotlin.jvm.internal.l.g(onDrawBehind, "$this$onDrawBehind");
                                X0.e.J1(onDrawBehind, sH, jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, null, null, 0, 120);
                                return Unit.f62964a;
                            }
                        });
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            M.c(S0.l.b(iVar, (l) objA), c6994qI);
        }
        final float f11 = f10;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, f11, i10) { // from class: v7.m

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f77517b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f77518c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    long j11 = this.f77517b;
                    float f12 = this.f77518c;
                    p.h(this.f77516a, j11, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
