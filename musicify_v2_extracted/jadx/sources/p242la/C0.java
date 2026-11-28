package p242la;

import E1.M;
import Gj.A;
import Gj.f;
import I.W;
import J3.C1366x;
import K.A0;
import K.C1565w;
import K.K0;
import O0.i;
import O1.q;
import O4.C1810u;
import R6.b;
import Rb.C1872a;
import Rb.I;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import S.Z;
import S0.x;
import Sb.C2181e0;
import Sb.F0;
import V0.C2558y;
import V0.L;
import V0.a0;
import V0.r;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.h;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5511h;
import p268mh.C5525w;
import p268mh.z;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p411u1.c;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f63493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f63494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f63495c;

        public a(int i10, long j10, String str) {
            this.f63493a = i10;
            this.f63494b = str;
            this.f63495c = j10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                A0.a(c.a(this.f63493a, interfaceC6988n2, 0), this.f63494b, null, null, InterfaceC5453k.a.f64980b, 0.0f, new r(this.f63495c, 5), interfaceC6988n2, 24584, 44);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0142  */
    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0171  */
    /* JADX WARN: Code duplicated, block: B:113:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123 A[ADDED_TO_REGION] */
    public static final void a(final C5525w c5525w, final p308oi.a<Unit> aVar, final int i10, final String str, final float f10, final long j10, final long j11, boolean z10, boolean z11, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        boolean z12;
        int i14;
        int i15;
        boolean z13;
        boolean z14;
        boolean z15;
        long jB;
        float f11;
        boolean z16;
        boolean z17;
        i iVarB;
        i iVarK;
        i iVarD1;
        i iVar;
        final boolean z18;
        C6994q c6994q;
        final boolean z19;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-1872415497);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(c5525w) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.e(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i13 |= c6994qI.f(j10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i13 |= c6994qI.f(j11) ? 1048576 : 524288;
        }
        int i16 = i12 & 128;
        if (i16 == 0) {
            if ((12582912 & i11) == 0) {
                z12 = z10;
                i13 |= c6994qI.c(z12) ? 8388608 : 4194304;
            }
            i14 = i12 & 256;
            if (i14 != 0) {
                i13 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (c6994qI.c(z11)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i13 |= i15;
            }
            if ((i13 & 38347923) == 38347922 || !c6994qI.j()) {
                if (i16 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z11;
                }
                long jB2 = C2558y.b(C2558y.f23307e, 0.04f);
                int i17 = i13;
                z15 = z14;
                jB = C2558y.b(j11, 0.08f);
                if (z15) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.35f;
                }
                boolean zE = I.e(c6994qI);
                if (z13 && zE) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = z13;
                iVarB = i.a.f14365a;
                if (!z17 || zE) {
                    i iVarD2 = b.d(iVarB, f11).d1(new x(h.f28635a, D0.l));
                    if (z16) {
                        iVarK = f.k(iVarB, c5525w, 0.0f, 6);
                    } else {
                        iVarK = iVarB;
                    }
                    iVarD1 = iVarD2.d1(iVarK);
                } else {
                    iVarD1 = null;
                }
                i iVarF = Kf.f.f(iVarB, h.f28635a);
                if (z16) {
                    iVar = iVarD1;
                    iVarB = C5511h.b(iVarB, c5525w, new p268mh.x(C2558y.f23310h, new z(jB, 17, null), D0.f63509j, 0.0f, 16), null, 4);
                } else {
                    iVar = iVarD1;
                    if (!z17) {
                        iVarB = C1565w.b(iVarB, jB, a0.f23213a);
                    }
                }
                z18 = z15;
                c6994q = c6994qI;
                C2181e0.a(b.d(iVarF.d1(iVarB), f11), iVar, f10, z18, aVar, j11, jB2, D0.f63510k, 1, D0.f63511m, H0.i.c(1995404042, true, new a(i10, j10, str), c6994qI), c6994q, ((i17 >> 6) & 896) | 819462144 | ((i17 >> 15) & 7168) | ((i17 << 9) & 57344) | ((i17 >> 3) & 458752), 0);
                z19 = z17;
            } else {
                c6994qI.I();
                z18 = z11;
                c6994q = c6994qI;
                z19 = z12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: la.w0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        C5525w c5525w2 = c5525w;
                        boolean z20 = z18;
                        int i18 = i12;
                        C0.a(c5525w2, aVar, i10, str, f10, j10, j11, z19, z20, (InterfaceC6988n) obj, iM, i18);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 12582912;
        z12 = z10;
        i14 = i12 & 256;
        if (i14 != 0) {
            i13 |= 100663296;
        } else if ((i11 & 100663296) == 0) {
            if (c6994qI.c(z11)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i13 |= i15;
        }
        if ((i13 & 38347923) == 38347922) {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i14 != 0) {
                z14 = true;
            } else {
                z14 = z11;
            }
            long jB3 = C2558y.b(C2558y.f23307e, 0.04f);
            int i18 = i13;
            z15 = z14;
            jB = C2558y.b(j11, 0.08f);
            if (z15) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            boolean zE2 = I.e(c6994qI);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            z17 = z13;
            iVarB = i.a.f14365a;
            if (z17) {
                i iVarD3 = b.d(iVarB, f11).d1(new x(h.f28635a, D0.l));
                if (z16) {
                    iVarK = f.k(iVarB, c5525w, 0.0f, 6);
                } else {
                    iVarK = iVarB;
                }
                iVarD1 = iVarD3.d1(iVarK);
            } else {
                i iVarD4 = b.d(iVarB, f11).d1(new x(h.f28635a, D0.l));
                if (z16) {
                    iVarK = f.k(iVarB, c5525w, 0.0f, 6);
                } else {
                    iVarK = iVarB;
                }
                iVarD1 = iVarD4.d1(iVarK);
            }
            i iVarF2 = Kf.f.f(iVarB, h.f28635a);
            if (z16) {
                iVar = iVarD1;
                iVarB = C5511h.b(iVarB, c5525w, new p268mh.x(C2558y.f23310h, new z(jB, 17, null), D0.f63509j, 0.0f, 16), null, 4);
            } else {
                iVar = iVarD1;
                if (!z17) {
                    iVarB = C1565w.b(iVarB, jB, a0.f23213a);
                }
            }
            z18 = z15;
            c6994q = c6994qI;
            C2181e0.a(b.d(iVarF2.d1(iVarB), f11), iVar, f10, z18, aVar, j11, jB3, D0.f63510k, 1, D0.f63511m, H0.i.c(1995404042, true, new a(i10, j10, str), c6994qI), c6994q, ((i18 >> 6) & 896) | 819462144 | ((i18 >> 15) & 7168) | ((i18 << 9) & 57344) | ((i18 >> 3) & 458752), 0);
            z19 = z17;
        } else {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i14 != 0) {
                z14 = true;
            } else {
                z14 = z11;
            }
            long jB4 = C2558y.b(C2558y.f23307e, 0.04f);
            int i19 = i13;
            z15 = z14;
            jB = C2558y.b(j11, 0.08f);
            if (z15) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            boolean zE3 = I.e(c6994qI);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            z17 = z13;
            iVarB = i.a.f14365a;
            if (z17) {
                i iVarD5 = b.d(iVarB, f11).d1(new x(h.f28635a, D0.l));
                if (z16) {
                    iVarK = f.k(iVarB, c5525w, 0.0f, 6);
                } else {
                    iVarK = iVarB;
                }
                iVarD1 = iVarD5.d1(iVarK);
            } else {
                i iVarD6 = b.d(iVarB, f11).d1(new x(h.f28635a, D0.l));
                if (z16) {
                    iVarK = f.k(iVarB, c5525w, 0.0f, 6);
                } else {
                    iVarK = iVarB;
                }
                iVarD1 = iVarD6.d1(iVarK);
            }
            i iVarF3 = Kf.f.f(iVarB, h.f28635a);
            if (z16) {
                iVar = iVarD1;
                iVarB = C5511h.b(iVarB, c5525w, new p268mh.x(C2558y.f23310h, new z(jB, 17, null), D0.f63509j, 0.0f, 16), null, 4);
            } else {
                iVar = iVarD1;
                if (!z17) {
                    iVarB = C1565w.b(iVarB, jB, a0.f23213a);
                }
            }
            z18 = z15;
            c6994q = c6994qI;
            C2181e0.a(b.d(iVarF3.d1(iVarB), f11), iVar, f10, z18, aVar, j11, jB4, D0.f63510k, 1, D0.f63511m, H0.i.c(1995404042, true, new a(i10, j10, str), c6994qI), c6994q, ((i19 >> 6) & 896) | 819462144 | ((i19 >> 15) & 7168) | ((i19 << 9) & 57344) | ((i19 >> 3) & 458752), 0);
            z19 = z17;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.w0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    C5525w c5525w2 = c5525w;
                    boolean z20 = z18;
                    int i110 = i12;
                    C0.a(c5525w2, aVar, i10, str, f10, j10, j11, z19, z20, (InterfaceC6988n) obj, iM, i110);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(C5382v0 headerInfo, final i.a aVar, float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String str;
        final C5382v0 c5382v0;
        final float f11;
        l.g(headerInfo, "headerInfo");
        C6994q c6994qI = interfaceC6988n.i(-975658960);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(headerInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c5382v0 = headerInfo;
            f11 = f10;
        } else {
            aVar = i.a.f14365a;
            String str2 = headerInfo.f64193b;
            boolean z10 = ((str2 == null || A.Q(str2)) && ((str = headerInfo.f64195d) == null || A.Q(str))) ? false : true;
            c6994qI.P(1588971654);
            long jA = z10 ? C1872a.a(0L, c6994qI, 1) : C2558y.f23310h;
            c6994qI.Y(false);
            i iVarV = C2062f1.v(C2062f1.e(aVar, 1.0f), null, 3);
            c6994qI.P(1588978803);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new Z(5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarA = L.a(iVarV, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarA, c6994qI);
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
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c5382v0 = headerInfo;
            f11 = f10;
            C5365p0.a(c5382v0, jA, C2062f1.e(C1565w.b(aVar, jA, a0.f23213a), 1.0f), false, f11, null, c6994qI, (i12 & 14) | ((i12 << 6) & 57344), 40);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.x0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    i.a aVar3 = aVar;
                    float f12 = f11;
                    C0.b(c5382v0, aVar3, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(i.a aVar, final C5525w c5525w, final boolean z10, final long j10, final p308oi.a aVar2, final p308oi.a aVar3, final p308oi.a aVar4, final boolean z11, final boolean z12, InterfaceC6988n interfaceC6988n, final int i10) {
        final i.a aVar5;
        int i11;
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-393121021);
        int i13 = i10 | 6;
        if ((i10 & 48) == 0) {
            i13 |= c6994qI.O(c5525w) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c6994qI.f(j10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c6994qI.C(aVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= c6994qI.C(aVar3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= c6994qI.C(aVar4) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i13 |= c6994qI.c(z11) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i13 |= c6994qI.c(z12) ? 67108864 : 33554432;
        }
        if ((38347923 & i13) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            aVar5 = aVar;
        } else {
            i.a aVar6 = i.a.f14365a;
            long jB = C2558y.b(C2558y.f23307e, 0.02f);
            long jB2 = C2558y.b(j10, 0.02f);
            i iVarE = C2062f1.e(aVar6, 1.0f);
            int i14 = i13;
            C2047a1 c2047a1A = Y0.a(C2057e.f18735e, O0.c.a.f14349k, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar7 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            String strS = q.s(c6994qI, R.string.ax_artist_information_button);
            aVar5 = aVar6;
            float f10 = D0.f63500a;
            int i15 = (i14 >> 3) & 14;
            int i16 = (i14 << 6) & 458752;
            a(c5525w, aVar2, R.drawable.artist_headerbutton_info, strS, f10, j10, jB, false, z11, c6994qI, i15 | 24960 | ((i14 >> 9) & 112) | i16 | ((i14 << 3) & 234881024), 128);
            float f11 = D0.f63502c;
            M.c(C2062f1.s(aVar5, f11), c6994qI);
            a(c5525w, aVar3, R.drawable.artist_headerbutton_play, q.s(c6994qI, R.string.play_button), D0.f63501b, j10, jB2, true, false, c6994qI, 12607872 | i15 | ((i14 >> 12) & 112) | i16, 256);
            M.c(C2062f1.s(aVar5, f11), c6994qI);
            int i17 = z10 ? R.drawable.ic_navbar_favorite_selected : R.drawable.ic_navbar_favorite;
            if (z10) {
                i11 = 360890436;
                i12 = R.string.undo_favorite_button;
            } else {
                i11 = 360972617;
                i12 = R.string.favorite_button;
            }
            a(c5525w, aVar4, i17, W.c(c6994qI, i11, i12, c6994qI, false), f10, j10, jB, false, z12, c6994qI, i15 | 24576 | ((i14 >> 15) & 112) | i16 | (i14 & 234881024), 128);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.B0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C5525w c5525w2 = c5525w;
                    boolean z13 = z11;
                    boolean z14 = z12;
                    C0.c(aVar5, c5525w2, z10, j10, aVar2, aVar3, aVar4, z13, z14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final C5382v0 c5382v0, C5525w c5525w, i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        InterfaceC5563g.a.C0784a c0784a;
        C6994q c6994q;
        E.a aVar2;
        boolean z10;
        final i.a aVar3;
        C6994q c6994q2;
        final C5525w c5525w2 = c5525w;
        C6994q c6994qI = interfaceC6988n.i(-1560292976);
        int i11 = (c6994qI.O(c5382v0) ? 4 : 2) | i10 | (c6994qI.O(c5525w2) ? 32 : 16) | BR.showDescription;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            c6994q2 = c6994qI;
        } else {
            i.a aVar4 = i.a.f14365a;
            long jB = C1872a.b(c6994qI);
            String str = c5382v0.f64196e;
            boolean z11 = str == null || A.Q(str);
            i iVarE = C2062f1.e(aVar4, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            M.c(C2062f1.f(aVar4, J1.f63598a), c6994qI);
            c6994qI.P(-683968654);
            String str2 = c5382v0.f64204n;
            if (str2 != null) {
                c6994q = c6994qI;
                aVar2 = aVar5;
                c0784a = c0784a2;
                C5376t0.c(null, str2, c5525w, c5382v0.f64205o, c6994q, (i11 << 3) & 896);
                M.c(C2062f1.f(aVar4, !z11 ? D0.f63505f : D0.f63506g), c6994q);
            } else {
                c0784a = c0784a2;
                c6994q = c6994qI;
                aVar2 = aVar5;
            }
            c6994q.Y(false);
            if (z11) {
                z10 = false;
                String str3 = c5382v0.f64198g;
                if (str3 == null || A.Q(str3)) {
                    c6994q.P(273455889);
                    c6994q.Y(false);
                } else {
                    c6994q.P(273190653);
                    i iVarH = O0.h(aVar4, ((p036bc.l) c6994q.y(n.f17008c)).f35817b, 0.0f, 2);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode2 = Long.hashCode(c6994q.f86140T);
                    J0 j0T2 = c6994q.T();
                    i iVarC2 = O0.h.c(iVarH, c6994q);
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar2);
                    } else {
                        c6994q.r();
                    }
                    H1.c(interfaceC5434a0D, cVar, c6994q);
                    H1.c(j0T2, eVar, c6994q);
                    C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
                    H1.c(iVarC2, dVar, c6994q);
                    C5376t0.b(0, null, str3, c6994q);
                    c6994q.Y(true);
                    c6994q.Y(false);
                }
            } else {
                c6994q.P(272408833);
                z10 = false;
                F0.a(C2062f1.h(C2062f1.s(aVar4, D0.f63503d), 0.0f, D0.f63504e, 1), 3.0f, c5382v0.f64196e, p199j7.a.BOUNDED_BOX.a(), com.apple.android.music.common.coil.a.PNG.a(), InterfaceC5453k.a.f64980b, null, null, 0, null, null, null, null, c6994q, 221238, 0, 8128);
                c6994q.Y(false);
            }
            M.c(C2062f1.f(aVar4, J1.f63599b), c6994q);
            c6994q.P(-683906825);
            int i12 = i11 & 14;
            boolean z12 = i12 == 4 ? true : z10;
            Object objA = c6994q.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z12 || objA == c0912a) {
                objA = new K0(c5382v0, 7);
                c6994q.t(objA);
            }
            p308oi.a aVar6 = (p308oi.a) objA;
            c6994q.Y(z10);
            c6994q.P(-683904713);
            boolean z13 = i12 == 4 ? true : z10;
            Object objA2 = c6994q.A();
            if (z13 || objA2 == c0912a) {
                objA2 = new C1810u(c5382v0, 9);
                c6994q.t(objA2);
            }
            p308oi.a aVar7 = (p308oi.a) objA2;
            c6994q.Y(z10);
            c6994q.P(-683902469);
            boolean z14 = i12 == 4 ? true : z10;
            Object objA3 = c6994q.A();
            if (z14 || objA3 == c0912a) {
                objA3 = new F7.l(c5382v0, 12);
                c6994q.t(objA3);
            }
            c6994q.Y(z10);
            aVar3 = aVar4;
            C6994q c6994q3 = c6994q;
            c5525w2 = c5525w;
            c(null, c5525w2, c5382v0.f64202k, jB, aVar6, aVar7, (p308oi.a) objA3, c5382v0.l, c5382v0.f64203m, c6994q3, i11 & 112);
            c6994q2 = c6994q3;
            c6994q2.Y(true);
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c5525w2, aVar3, i10) { // from class: la.y0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C5525w f64267b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i.a f64268c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C0.d(this.f64266a, this.f64267b, this.f64268c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final MediaEntity mediaEntity, final String str, final String str2, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(617060247);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String id2 = mediaEntity != null ? mediaEntity.getId() : null;
            Attributes attributes = mediaEntity != null ? mediaEntity.getAttributes() : null;
            c6994qI.P(2084757416);
            boolean zO = ((i11 & 112) == 32) | c6994qI.O(id2) | c6994qI.O(attributes) | ((i11 & 896) == 256);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C5382v0(mediaEntity != null ? mediaEntity.getId() : null, str, null, str2, null, mediaEntity != null ? mediaEntity.getTitle() : null, null, null, null, false, false, false, null, null, 32660);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            b((C5382v0) objA, null, f10, c6994qI, (i11 >> 3) & 896);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.A0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    String str3 = str2;
                    float f11 = f10;
                    C0.e(mediaEntity, str, str3, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final C5382v0 c5382v0, C5525w c5525w, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        InterfaceC5563g.a.e eVar;
        C6994q c6994q;
        i.a aVar;
        boolean z10;
        C6994q c6994q2;
        final C5525w c5525w2 = c5525w;
        C6994q c6994qI = interfaceC6988n.i(-1712987804);
        int i11 = (c6994qI.O(c5382v0) ? 4 : 2) | i10 | (c6994qI.O(c5525w2) ? 32 : 16) | (c6994qI.d(f10) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q2 = c6994qI;
        } else {
            String str = c5382v0.f64196e;
            boolean z11 = str == null || A.Q(str);
            long jB = C1872a.b(c6994qI);
            O1.f fVar = new O1.f(D0.f63508i + f10 + D0.f63501b);
            O1.f fVar2 = new O1.f(D0.f63512n);
            if (fVar.compareTo(fVar2) < 0) {
                fVar = fVar2;
            }
            i.a aVar2 = i.a.f14365a;
            i iVarF = C2062f1.f(C2062f1.e(aVar2, 1.0f), fVar.f14397a);
            C2103z c2103zA = C2099x.a(C2057e.f18734d, O0.c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarF, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            c6994qI.P(2040259198);
            String str2 = c5382v0.f64204n;
            if (str2 != null) {
                c6994q = c6994qI;
                aVar = aVar2;
                eVar = eVar2;
                C5376t0.c(null, str2, c5525w, c5382v0.f64205o, c6994q, (i11 << 3) & 896);
                M.c(C2062f1.f(aVar, !z11 ? D0.f63505f : D0.f63506g), c6994q);
            } else {
                eVar = eVar2;
                c6994q = c6994qI;
                aVar = aVar2;
            }
            c6994q.Y(false);
            if (z11) {
                String str3 = c5382v0.f64198g;
                if (str3 == null || A.Q(str3)) {
                    z10 = true;
                    c6994q.P(-1174691118);
                    c6994q.Y(false);
                } else {
                    c6994q.P(-1174956354);
                    i iVarH = O0.h(aVar, ((p036bc.l) c6994q.y(n.f17008c)).f35817b, 0.0f, 2);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode2 = Long.hashCode(c6994q.f86140T);
                    J0 j0T2 = c6994q.T();
                    i iVarC2 = O0.h.c(iVarH, c6994q);
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar3);
                    } else {
                        c6994q.r();
                    }
                    H1.c(interfaceC5434a0D, cVar, c6994q);
                    H1.c(j0T2, eVar, c6994q);
                    C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
                    H1.c(iVarC2, dVar, c6994q);
                    C5376t0.b(0, null, str3, c6994q);
                    z10 = true;
                    c6994q.Y(true);
                    c6994q.Y(false);
                }
            } else {
                c6994q.P(-1175738174);
                i iVarH2 = C2062f1.h(C2062f1.s(aVar, D0.f63503d), 0.0f, D0.f63504e, 1);
                InterfaceC5453k.a.e eVar3 = InterfaceC5453k.a.f64980b;
                F0.a(iVarH2, 3.0f, c5382v0.f64196e, p199j7.a.BOUNDED_BOX.a(), com.apple.android.music.common.coil.a.PNG.a(), eVar3, null, null, 0, null, null, null, null, c6994q, 221238, 0, 8128);
                c6994q.Y(false);
                z10 = true;
            }
            M.c(C2062f1.f(aVar, D0.f63507h), c6994q);
            c6994q.P(2040325366);
            int i12 = i11 & 14;
            boolean z12 = i12 == 4 ? z10 : false;
            Object objA = c6994q.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z12 || objA == c0912a) {
                objA = new F7.n(c5382v0, 9);
                c6994q.t(objA);
            }
            p308oi.a aVar4 = (p308oi.a) objA;
            c6994q.Y(false);
            c6994q.P(2040327478);
            boolean z13 = i12 == 4 ? z10 : false;
            Object objA2 = c6994q.A();
            if (z13 || objA2 == c0912a) {
                objA2 = new F7.o(c5382v0, 5);
                c6994q.t(objA2);
            }
            p308oi.a aVar5 = (p308oi.a) objA2;
            c6994q.Y(false);
            c6994q.P(2040329722);
            boolean z14 = i12 == 4 ? z10 : false;
            Object objA3 = c6994q.A();
            if (z14 || objA3 == c0912a) {
                objA3 = new F7.p(c5382v0, 5);
                c6994q.t(objA3);
            }
            c6994q.Y(false);
            c5525w2 = c5525w;
            C6994q c6994q3 = c6994q;
            c(null, c5525w2, c5382v0.f64202k, jB, aVar4, aVar5, (p308oi.a) objA3, c5382v0.l, c5382v0.f64203m, c6994q3, i11 & 112);
            c6994q2 = c6994q3;
            c6994q2.Y(z10);
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c5525w2, f10, i10) { // from class: la.z0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C5525w f64283b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f64284c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C0.f(this.f64282a, this.f64283b, this.f64284c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
