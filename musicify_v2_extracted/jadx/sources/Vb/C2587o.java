package Vb;

import J3.C1344j;
import J3.C1366x;
import K.C1565w;
import Rb.C1872a;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.InterfaceC2050b1;
import S.O0;
import S.T0;
import S.Y0;
import Sb.C2214i5;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p446w0.C6522w3;
import p446w0.R1;
import p446w0.S5;
import p447w1.C6557l;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: Vb.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2587o {

    /* JADX INFO: renamed from: Vb.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f24015a;

        public a(long j10) {
            this.f24015a = j10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                K.A0.a(p411u1.c.a(R.drawable.actionitem_add_button, interfaceC6988n2, 6), O1.q.s(interfaceC6988n2, R.string.add_to_library), null, null, InterfaceC5453k.a.f64980b, 0.0f, new V0.r(this.f24015a, 5), interfaceC6988n2, 24584, 44);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Vb.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2590s f24016a;

        public b(C2590s c2590s) {
            this.f24016a = c2590s;
        }

        @Override // p308oi.q
        public final Unit invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            O0.i it = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(it, "it");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(it) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                long jF = C1872a.f(interfaceC6988n2);
                long jH = C1872a.h(0L, interfaceC6988n2, 1);
                float f10 = C2588p.f24034h;
                float f11 = 0;
                interfaceC6988n2.P(1342999618);
                C2590s c2590s = this.f24016a;
                boolean zC = interfaceC6988n2.C(c2590s);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new N5.Q(c2590s, 2);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C6522w3.b((p308oi.a) objA, it, jF, f10, jH, 1, f11, interfaceC6988n2, ((iIntValue << 3) & 112) | 1575936, 0);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final String str, final O0.i iVar, final String str2, final float f10, final boolean z10, final boolean z11, final int i10, final C2558y c2558y, final String str3, final String str4, C2214i5 c2214i5, final p308oi.a aVar, final p308oi.a aVar2, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.d dVar;
        o1.E.a aVar3;
        float f11;
        int i16;
        C2214i5 c2214i6 = c2214i5;
        C6994q c6994qI = interfaceC6988n.i(-2076524543);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.d(f10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i13 |= c6994qI.c(z11) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i11 & 1572864) == 0) {
            i14 = i13 | (c6994qI.e(i10) ? 1048576 : 524288);
        } else {
            i14 = i13;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= c6994qI.O(c2558y) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= c6994qI.O(str3) ? 67108864 : 33554432;
        }
        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i14 |= c6994qI.O(str4) ? 536870912 : 268435456;
        }
        int i17 = i14;
        if ((i12 & 6) == 0) {
            i15 = i12 | (c6994qI.O(c2214i6) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i15 |= c6994qI.C(aVar2) ? 256 : 128;
        }
        int i18 = i15;
        if ((306783379 & i17) == 306783378 && (i18 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            boolean zD = Rb.I.d(c6994qI);
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            O0.e.b bVar2 = O0.c.a.f14349k;
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = Y0.a(kVar, bVar2, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar3);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            O0.i.a aVar5 = O0.i.a.f14365a;
            if (z10) {
                c6994qI.P(67734966);
                O0.i iVarS = C2062f1.s(aVar5, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b);
                C2047a1 c2047a1A2 = Y0.a(kVar, O0.c.a.f14348j, c6994qI, 0);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarS, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A2, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar3, c6994qI, c0784a);
                H1.c(iVarC2, dVar2, c6994qI);
                f11 = 1.0f;
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                E1.M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994qI);
                bVar = bVar3;
                dVar = dVar2;
                aVar3 = aVar4;
                R1.c(p411u1.f.b(R.drawable.list_item_favorite_icon, c6994qI, 54), O1.q.s(c6994qI, R.string.favorite_button), null, C1872a.e(c6994qI), c6994qI, 0, 4);
                c6994qI.Y(true);
                c6994qI.Y(false);
            } else {
                bVar = bVar3;
                dVar = dVar2;
                aVar3 = aVar4;
                f11 = 1.0f;
                c6994qI.P(68168780);
                E1.M.c(C2062f1.s(aVar5, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b), c6994qI);
                c6994qI.Y(false);
            }
            float f12 = C2588p.f24027a;
            G1.a(C2062f1.t(C2062f1.f(aVar5, f12), 0.0f, f12, 1), str2, null, f10, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h, false, null, c2558y, null, null, i10, null, c6994qI, ((i17 >> 3) & 112) | 6 | (i17 & 7168) | (29360128 & i17), (i17 >> 18) & 14, 2916);
            C6994q c6994q = c6994qI;
            E1.M.c(C2062f1.s(aVar5, C2588p.f24028b), c6994q);
            if (f11 <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(f11 > Float.MAX_VALUE ? Float.MAX_VALUE : f11, true);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994q, 6);
            int iHashCode3 = Long.hashCode(c6994q.f86140T);
            p506z0.J0 j0T3 = c6994q.T();
            O0.i iVarC3 = O0.h.c(c2100x0, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar3);
            } else {
                c6994q.r();
            }
            H1.c(c2103zA, cVar, c6994q);
            H1.c(j0T3, eVar, c6994q);
            C1366x.f(iHashCode3, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC3, dVar, c6994q);
            c6994q.P(597253245);
            if (str3 == null || Gj.A.Q(str3)) {
                i16 = i17;
            } else {
                i16 = i17;
                S5.b(str3, null, C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).f35689B.d(c6994q), c6994q, (i17 >> 24) & 14, 24960, 110586);
                c6994q = c6994q;
            }
            c6994q.Y(false);
            E1 e10 = Rb.n.f17010e;
            C6994q c6994q2 = c6994q;
            Xb.f.a(null, str, ((p036bc.g) c6994q.y(e10)).f35717u.d(c6994q), 2, 0, C1872a.f(c6994q2), C1872a.e(c6994q2), C1872a.d(c6994q2), false, z11, null, c6994q2, ((i16 << 3) & 112) | 3072 | ((i16 << 12) & 1879048192), 1297);
            c6994qI = c6994q2;
            c6994qI.P(597277611);
            if (str4 != null && !Gj.A.Q(str4)) {
                S5.b(str4, null, C1872a.g(0L, c6994qI, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((p036bc.g) c6994qI.y(e10)).w.d(c6994qI), c6994qI, (i16 >> 27) & 14, 24960, 110586);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.P(597289228);
            if (c2214i5 == null || !zD) {
                c2214i6 = c2214i5;
            } else {
                c2214i6 = c2214i5;
                d(c2214i6.f20216a.p(), aVar, O0.j(aVar5, 0.0f, C2588p.f24030d, 0.0f, 0.0f, 13), c2214i6.f20217b.a(), aVar2, c6994qI, (r17 & 112) | BR.showDescription | ((i18 << 6) & 57344), 0);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            E1.M.c(C2062f1.s(aVar5, C2588p.f24029c), c6994qI);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final C2214i5 c2214i7 = c2214i6;
            s0A0.f85921d = new p308oi.p() { // from class: Vb.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    String str5 = str;
                    p308oi.a aVar6 = aVar;
                    p308oi.a aVar7 = aVar2;
                    C2587o.a(str5, iVar, str2, f10, z10, z11, i10, c2558y, str3, str4, c2214i7, aVar6, aVar7, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void b(final O0.i iVar, boolean z10, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        p308oi.a<Unit> aVar2;
        int i14;
        boolean z12;
        p308oi.a<Unit> aVar3;
        long jF;
        long j10;
        final p308oi.a<Unit> aVar4;
        final boolean z13;
        Object objA;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(2022241718);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= c6994qI.c(z11) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    aVar2 = aVar;
                    if (c6994qI.C(aVar2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i13 != 0) {
                        c6994qI.P(-1775027710);
                        objA = c6994qI.A();
                        if (objA == InterfaceC6988n.a.f86081a) {
                            objA = new Rb.j(2);
                            c6994qI.t(objA);
                        }
                        aVar3 = (p308oi.a) objA;
                        c6994qI.Y(false);
                    } else {
                        aVar3 = aVar2;
                    }
                    jF = C1872a.f(c6994qI);
                    c6994qI.P(-1775025653);
                    if (z12) {
                        j10 = jF;
                    } else {
                        j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
                    }
                    c6994qI.Y(false);
                    O0.i iVarN = C2062f1.n(iVar, C2588p.f24031e);
                    p003a0.g gVar = p003a0.h.f28635a;
                    T0 t9 = p446w0.C.f78010a;
                    long jB = C2558y.b(jF, 0.1f);
                    E1 e10 = Rb.n.f17009d;
                    p308oi.a<Unit> aVar5 = aVar3;
                    long j11 = j10;
                    p446w0.B bA = p446w0.C.a(jB, jF, C2558y.b(((p036bc.a) c6994qI.y(e10)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e10)).f35616C, c6994qI, 0);
                    float f10 = 1;
                    boolean z14 = z12;
                    p446w0.L.a(aVar5, iVarN, z14, gVar, bA, null, null, new T0(f10, f10, f10, f10), null, H0.i.c(-1316677210, true, new a(j11), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
                    c6994qI = c6994qI;
                    aVar4 = aVar5;
                    z13 = z14;
                } else {
                    c6994qI.I();
                    z13 = z11;
                    aVar4 = aVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Vb.n
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            p308oi.a aVar6 = aVar4;
                            C2587o.b(iVar, z13, aVar6, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            aVar2 = aVar;
            if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c6994qI.P(-1775027710);
                    objA = c6994qI.A();
                    if (objA == InterfaceC6988n.a.f86081a) {
                        objA = new Rb.j(2);
                        c6994qI.t(objA);
                    }
                    aVar3 = (p308oi.a) objA;
                    c6994qI.Y(false);
                } else {
                    aVar3 = aVar2;
                }
                jF = C1872a.f(c6994qI);
                c6994qI.P(-1775025653);
                if (z12) {
                    j10 = jF;
                } else {
                    j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
                }
                c6994qI.Y(false);
                O0.i iVarN2 = C2062f1.n(iVar, C2588p.f24031e);
                p003a0.g gVar2 = p003a0.h.f28635a;
                T0 t10 = p446w0.C.f78010a;
                long jB2 = C2558y.b(jF, 0.1f);
                E1 e11 = Rb.n.f17009d;
                p308oi.a<Unit> aVar6 = aVar3;
                long j12 = j10;
                p446w0.B bA2 = p446w0.C.a(jB2, jF, C2558y.b(((p036bc.a) c6994qI.y(e11)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e11)).f35616C, c6994qI, 0);
                float f11 = 1;
                boolean z15 = z12;
                p446w0.L.a(aVar6, iVarN2, z15, gVar2, bA2, null, null, new T0(f11, f11, f11, f11), null, H0.i.c(-1316677210, true, new a(j12), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
                c6994qI = c6994qI;
                aVar4 = aVar6;
                z13 = z15;
            } else {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c6994qI.P(-1775027710);
                    objA = c6994qI.A();
                    if (objA == InterfaceC6988n.a.f86081a) {
                        objA = new Rb.j(2);
                        c6994qI.t(objA);
                    }
                    aVar3 = (p308oi.a) objA;
                    c6994qI.Y(false);
                } else {
                    aVar3 = aVar2;
                }
                jF = C1872a.f(c6994qI);
                c6994qI.P(-1775025653);
                if (z12) {
                    j10 = jF;
                } else {
                    j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
                }
                c6994qI.Y(false);
                O0.i iVarN3 = C2062f1.n(iVar, C2588p.f24031e);
                p003a0.g gVar3 = p003a0.h.f28635a;
                T0 t11 = p446w0.C.f78010a;
                long jB3 = C2558y.b(jF, 0.1f);
                E1 e12 = Rb.n.f17009d;
                p308oi.a<Unit> aVar7 = aVar3;
                long j13 = j10;
                p446w0.B bA3 = p446w0.C.a(jB3, jF, C2558y.b(((p036bc.a) c6994qI.y(e12)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e12)).f35616C, c6994qI, 0);
                float f12 = 1;
                boolean z16 = z12;
                p446w0.L.a(aVar7, iVarN3, z16, gVar3, bA3, null, null, new T0(f12, f12, f12, f12), null, H0.i.c(-1316677210, true, new a(j13), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
                c6994qI = c6994qI;
                aVar4 = aVar7;
                z13 = z16;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Vb.n
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a aVar8 = aVar4;
                        C2587o.b(iVar, z13, aVar8, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        z11 = z10;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                aVar2 = aVar;
                if (c6994qI.C(aVar2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c6994qI.P(-1775027710);
                    objA = c6994qI.A();
                    if (objA == InterfaceC6988n.a.f86081a) {
                        objA = new Rb.j(2);
                        c6994qI.t(objA);
                    }
                    aVar3 = (p308oi.a) objA;
                    c6994qI.Y(false);
                } else {
                    aVar3 = aVar2;
                }
                jF = C1872a.f(c6994qI);
                c6994qI.P(-1775025653);
                if (z12) {
                    j10 = jF;
                } else {
                    j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
                }
                c6994qI.Y(false);
                O0.i iVarN4 = C2062f1.n(iVar, C2588p.f24031e);
                p003a0.g gVar4 = p003a0.h.f28635a;
                T0 t12 = p446w0.C.f78010a;
                long jB4 = C2558y.b(jF, 0.1f);
                E1 e13 = Rb.n.f17009d;
                p308oi.a<Unit> aVar8 = aVar3;
                long j14 = j10;
                p446w0.B bA4 = p446w0.C.a(jB4, jF, C2558y.b(((p036bc.a) c6994qI.y(e13)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e13)).f35616C, c6994qI, 0);
                float f13 = 1;
                boolean z17 = z12;
                p446w0.L.a(aVar8, iVarN4, z17, gVar4, bA4, null, null, new T0(f13, f13, f13, f13), null, H0.i.c(-1316677210, true, new a(j14), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
                c6994qI = c6994qI;
                aVar4 = aVar8;
                z13 = z17;
            } else {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c6994qI.P(-1775027710);
                    objA = c6994qI.A();
                    if (objA == InterfaceC6988n.a.f86081a) {
                        objA = new Rb.j(2);
                        c6994qI.t(objA);
                    }
                    aVar3 = (p308oi.a) objA;
                    c6994qI.Y(false);
                } else {
                    aVar3 = aVar2;
                }
                jF = C1872a.f(c6994qI);
                c6994qI.P(-1775025653);
                if (z12) {
                    j10 = jF;
                } else {
                    j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
                }
                c6994qI.Y(false);
                O0.i iVarN5 = C2062f1.n(iVar, C2588p.f24031e);
                p003a0.g gVar5 = p003a0.h.f28635a;
                T0 t13 = p446w0.C.f78010a;
                long jB5 = C2558y.b(jF, 0.1f);
                E1 e14 = Rb.n.f17009d;
                p308oi.a<Unit> aVar9 = aVar3;
                long j15 = j10;
                p446w0.B bA5 = p446w0.C.a(jB5, jF, C2558y.b(((p036bc.a) c6994qI.y(e14)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e14)).f35616C, c6994qI, 0);
                float f14 = 1;
                boolean z18 = z12;
                p446w0.L.a(aVar9, iVarN5, z18, gVar5, bA5, null, null, new T0(f14, f14, f14, f14), null, H0.i.c(-1316677210, true, new a(j15), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
                c6994qI = c6994qI;
                aVar4 = aVar9;
                z13 = z18;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Vb.n
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a aVar10 = aVar4;
                        C2587o.b(iVar, z13, aVar10, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        aVar2 = aVar;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                c6994qI.P(-1775027710);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new Rb.j(2);
                    c6994qI.t(objA);
                }
                aVar3 = (p308oi.a) objA;
                c6994qI.Y(false);
            } else {
                aVar3 = aVar2;
            }
            jF = C1872a.f(c6994qI);
            c6994qI.P(-1775025653);
            if (z12) {
                j10 = jF;
            } else {
                j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
            }
            c6994qI.Y(false);
            O0.i iVarN6 = C2062f1.n(iVar, C2588p.f24031e);
            p003a0.g gVar6 = p003a0.h.f28635a;
            T0 t14 = p446w0.C.f78010a;
            long jB6 = C2558y.b(jF, 0.1f);
            E1 e15 = Rb.n.f17009d;
            p308oi.a<Unit> aVar10 = aVar3;
            long j16 = j10;
            p446w0.B bA6 = p446w0.C.a(jB6, jF, C2558y.b(((p036bc.a) c6994qI.y(e15)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e15)).f35616C, c6994qI, 0);
            float f15 = 1;
            boolean z19 = z12;
            p446w0.L.a(aVar10, iVarN6, z19, gVar6, bA6, null, null, new T0(f15, f15, f15, f15), null, H0.i.c(-1316677210, true, new a(j16), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
            c6994qI = c6994qI;
            aVar4 = aVar10;
            z13 = z19;
        } else {
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                c6994qI.P(-1775027710);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new Rb.j(2);
                    c6994qI.t(objA);
                }
                aVar3 = (p308oi.a) objA;
                c6994qI.Y(false);
            } else {
                aVar3 = aVar2;
            }
            jF = C1872a.f(c6994qI);
            c6994qI.P(-1775025653);
            if (z12) {
                j10 = jF;
            } else {
                j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
            }
            c6994qI.Y(false);
            O0.i iVarN7 = C2062f1.n(iVar, C2588p.f24031e);
            p003a0.g gVar7 = p003a0.h.f28635a;
            T0 t15 = p446w0.C.f78010a;
            long jB7 = C2558y.b(jF, 0.1f);
            E1 e16 = Rb.n.f17009d;
            p308oi.a<Unit> aVar11 = aVar3;
            long j17 = j10;
            p446w0.B bA7 = p446w0.C.a(jB7, jF, C2558y.b(((p036bc.a) c6994qI.y(e16)).f35616C, 0.1f), ((p036bc.a) c6994qI.y(e16)).f35616C, c6994qI, 0);
            float f16 = 1;
            boolean z110 = z12;
            p446w0.L.a(aVar11, iVarN7, z110, gVar7, bA7, null, null, new T0(f16, f16, f16, f16), null, H0.i.c(-1316677210, true, new a(j17), c6994qI), c6994qI, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), BR.reaction);
            c6994qI = c6994qI;
            aVar4 = aVar11;
            z13 = z110;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Vb.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a aVar12 = aVar4;
                    C2587o.b(iVar, z13, aVar12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final O0.i iVar, final String str, final p308oi.a aVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        InterfaceC6988n.a.C0912a c0912a;
        boolean z10;
        O0.i iVarB;
        C6994q c6994qI = interfaceC6988n.i(-1467297676);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            long jF = C1872a.f(c6994qI);
            c6994qI.P(-789046794);
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            O0.i.a aVar2 = O0.i.a.f14365a;
            if (aVar != null) {
                c6994qI.P(-789043338);
                Object objA = c6994qI.A();
                if (objA == c0912a2) {
                    objA = C1344j.c(c6994qI);
                }
                c6994qI.Y(false);
                z10 = false;
                c0912a = c0912a2;
                iVarB = K.U.b(aVar2, (Q.k) objA, null, false, new C6557l(0), aVar, 12);
            } else {
                c0912a = c0912a2;
                z10 = false;
                iVarB = aVar2;
            }
            c6994qI.Y(z10);
            O0.i iVarD1 = C1565w.b(Kf.f.f(C2062f1.n(iVar, C2588p.f24031e), p003a0.h.f28635a), C2558y.b(jF, 0.1f), V0.a0.f23213a).d1(iVarB);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, z10);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD1, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            O0.i iVarN = C2062f1.n(aVar2, C2588p.f24033g);
            c6994qI.P(-1173249742);
            boolean z11 = (i12 & 112) == 32 ? true : z10;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                objA2 = new Ck.i0(str, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(z10);
            hVar.invoke(p447w1.v.b(iVarN, z10, (p308oi.l) objA2), c6994qI, Integer.valueOf((i12 >> 6) & 112));
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Vb.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    C2587o.c(iVar, str, aVar, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:104:0x020a  */
    /* JADX WARN: Code duplicated, block: B:105:0x020e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0259  */
    /* JADX WARN: Code duplicated, block: B:109:0x025d  */
    /* JADX WARN: Code duplicated, block: B:110:0x029f  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:118:0x02de  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x010f  */
    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0125  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x0145  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x016a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x0189  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ae  */
    public static final void d(final int i10, final p308oi.a<Unit> onClick, O0.i iVar, final float f10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        O0.i iVar2;
        p308oi.a<Unit> aVar2;
        int i14;
        int i15;
        O0.i.a aVar3;
        Object c2594w;
        O0.i iVar3;
        C6994q c6994q;
        O0.i iVar4;
        O0.i iVar5;
        C2594w c2594w2;
        O0.i iVarB;
        o1.E.a aVar4;
        Object objA;
        final O0.i iVar6;
        S0 s0A0;
        S0 s0A1;
        int i16;
        int i17;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1867043083);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.e(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.C(onClick) ? 32 : 16;
        }
        int i18 = i12 & 4;
        if (i18 == 0) {
            if ((i11 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i13 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                if (c6994qI.d(f10)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i13 |= i17;
            }
            if ((i11 & 24576) == 0) {
                aVar2 = aVar;
                if (c6994qI.C(aVar2)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i16;
            } else {
                aVar2 = aVar;
            }
            if ((i13 & 9363) == 9362 || !c6994qI.j()) {
                c6994qI.z0();
                i14 = i11 & 1;
                i15 = i13;
                aVar3 = O0.i.a.f14365a;
                if (i14 == 0 && !c6994qI.g0()) {
                    c6994qI.I();
                } else if (i18 != 0) {
                    iVar2 = aVar3;
                }
                c6994qI.Z();
                if (i10 == 0) {
                    c2594w = r.f24044a;
                } else if (i10 == 1) {
                    c2594w = new C2594w(R.drawable.ic_navbar_platter_download, R.string.download, true);
                } else if (i10 != 2) {
                    if (i10 == 3) {
                        c2594w = new C2594w(R.drawable.ic_navbar_platter_downloaded, R.string.headers_downloaded, true);
                    } else if (i10 == 4) {
                        c2594w = C2593v.f24062a;
                    } else if (i10 == 6) {
                        c2594w = C2591t.f24057a;
                    } else if (i10 == 8) {
                        c2594w = new C2594w(R.drawable.ic_actionitem_queued_download, R.string.starting_download, false);
                    } else if (i10 != 9) {
                        c2594w = C2592u.f24061a;
                    } else {
                        c2594w = new C2594w(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused, false);
                    }
                } else if (f10 >= 0.0f) {
                    c2594w = new C2590s(p425ui.j.g(f10, 0.0f, 1.0f));
                } else {
                    c2594w = C2593v.f24062a;
                }
                if (c2594w instanceof C2592u) {
                    c6994qI.P(515100690);
                    c6994qI.Y(false);
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final O0.i iVar7 = iVar2;
                        final p308oi.a<Unit> aVar5 = aVar2;
                        s0A0.f85921d = new p308oi.p() { // from class: Vb.k
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                p308oi.a aVar6 = aVar5;
                                C2587o.d(i10, onClick, iVar7, f10, aVar6, (InterfaceC6988n) obj, iM, i12);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                iVar3 = iVar2;
                if (c2594w instanceof r) {
                    c6994qI.P(515158505);
                    c6994q = c6994qI;
                    b(iVar3, false, onClick, c6994q, ((i15 >> 6) & 14) | ((i15 << 3) & 896), 2);
                    iVar5 = iVar3;
                    c6994q.Y(false);
                } else {
                    c6994q = c6994qI;
                    if (c2594w instanceof C2591t) {
                        c6994q.P(515286411);
                        b(iVar3, false, null, c6994q, ((i15 >> 6) & 14) | 48, 4);
                        iVar4 = iVar3;
                        c6994q.Y(false);
                    } else {
                        iVar4 = iVar3;
                        if (c2594w instanceof C2594w) {
                            c6994q.P(515448851);
                            long jF = C1872a.f(c6994q);
                            c6994q.P(847913090);
                            c2594w2 = (C2594w) c2594w;
                            if (c2594w2.f24066c) {
                                c6994q.P(847917521);
                                objA = c6994q.A();
                                if (objA == InterfaceC6988n.a.f86081a) {
                                    objA = C1344j.c(c6994q);
                                }
                                c6994q.Y(false);
                                iVarB = K.U.b(aVar3, (Q.k) objA, null, false, new C6557l(0), onClick, 12);
                            } else {
                                iVarB = aVar3;
                            }
                            c6994q.Y(false);
                            O0.i iVarD1 = C1565w.b(Kf.f.f(C2062f1.n(iVar4, C2588p.f24031e), p003a0.h.f28635a), C2558y.b(jF, 0.1f), V0.a0.f23213a).d1(iVarB);
                            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                            int iHashCode = Long.hashCode(c6994q.f86140T);
                            p506z0.J0 j0T = c6994q.T();
                            O0.i iVarC = O0.h.c(iVarD1, c6994q);
                            InterfaceC5563g.f66765I.getClass();
                            aVar4 = InterfaceC5563g.a.f66767b;
                            c6994q.G();
                            if (c6994q.f86139S) {
                                c6994q.H(aVar4);
                            } else {
                                c6994q.r();
                            }
                            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994q);
                            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q);
                            H1.a(c6994q, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                            H1.b(c6994q, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994q);
                            K.A0.a(p411u1.c.a(c2594w2.f24064a, c6994q, 0), O1.q.s(c6994q, c2594w2.f24065b), C2062f1.n(aVar3, C2588p.f24032f), null, InterfaceC5453k.a.f64980b, 0.0f, new V0.r(jF, 5), c6994q, 24968, 40);
                            c6994q.Y(true);
                            c6994q.Y(false);
                        } else if (c2594w instanceof C2590s) {
                            c6994q.P(516707017);
                            int i19 = i15 >> 6;
                            iVar5 = iVar4;
                            c(iVar5, O1.q.r(R.string.percentage_downloaded, new Object[]{Integer.valueOf((int) (((C2590s) c2594w).f24052a * 100))}, c6994q), aVar, H0.i.c(-1780655857, true, new b((C2590s) c2594w), c6994q), c6994q, (i19 & 14) | 3072 | (i19 & 896));
                            c6994q.Y(false);
                        } else {
                            iVar5 = iVar4;
                            if (!(c2594w instanceof C2593v)) {
                                throw J3.A.a(847901112, c6994q, false);
                            }
                            c6994q.P(517541661);
                            int i20 = i15 >> 6;
                            c(iVar5, O1.q.s(c6994q, R.string.starting_download), aVar, C2589q.f24042a, c6994q, (i20 & 14) | 3072 | (i20 & 896));
                            c6994q.Y(false);
                        }
                    }
                    iVar5 = iVar4;
                }
                iVar6 = iVar5;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                iVar6 = iVar2;
            }
            s0A1 = c6994q.a0();
            if (s0A1 != null) {
                s0A1.f85921d = new p308oi.p() { // from class: Vb.l
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        p308oi.a aVar6 = aVar;
                        C2587o.d(i10, onClick, iVar6, f10, aVar6, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= BR.showDescription;
        iVar2 = iVar;
        if ((i11 & 3072) == 0) {
            if (c6994qI.d(f10)) {
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i13 |= i17;
        }
        if ((i11 & 24576) == 0) {
            aVar2 = aVar;
            if (c6994qI.C(aVar2)) {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 |= i16;
        } else {
            aVar2 = aVar;
        }
        if ((i13 & 9363) == 9362) {
            c6994qI.z0();
            i14 = i11 & 1;
            i15 = i13;
            aVar3 = O0.i.a.f14365a;
            if (i14 == 0) {
                if (i18 != 0) {
                    iVar2 = aVar3;
                }
            } else if (i18 != 0) {
                iVar2 = aVar3;
            }
            c6994qI.Z();
            if (i10 == 0) {
                c2594w = r.f24044a;
            } else if (i10 == 1) {
                c2594w = new C2594w(R.drawable.ic_navbar_platter_download, R.string.download, true);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    c2594w = new C2594w(R.drawable.ic_navbar_platter_downloaded, R.string.headers_downloaded, true);
                } else if (i10 == 4) {
                    c2594w = C2593v.f24062a;
                } else if (i10 == 6) {
                    c2594w = C2591t.f24057a;
                } else if (i10 == 8) {
                    c2594w = new C2594w(R.drawable.ic_actionitem_queued_download, R.string.starting_download, false);
                } else if (i10 != 9) {
                    c2594w = C2592u.f24061a;
                } else {
                    c2594w = new C2594w(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused, false);
                }
            } else if (f10 >= 0.0f) {
                c2594w = new C2590s(p425ui.j.g(f10, 0.0f, 1.0f));
            } else {
                c2594w = C2593v.f24062a;
            }
            if (c2594w instanceof C2592u) {
                c6994qI.P(515100690);
                c6994qI.Y(false);
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    final O0.i iVar8 = iVar2;
                    final p308oi.a aVar6 = aVar2;
                    s0A0.f85921d = new p308oi.p() { // from class: Vb.k
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            p308oi.a aVar7 = aVar6;
                            C2587o.d(i10, onClick, iVar8, f10, aVar7, (InterfaceC6988n) obj, iM, i12);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            iVar3 = iVar2;
            if (c2594w instanceof r) {
                c6994qI.P(515158505);
                c6994q = c6994qI;
                b(iVar3, false, onClick, c6994q, ((i15 >> 6) & 14) | ((i15 << 3) & 896), 2);
                iVar5 = iVar3;
                c6994q.Y(false);
            } else {
                c6994q = c6994qI;
                if (c2594w instanceof C2591t) {
                    c6994q.P(515286411);
                    b(iVar3, false, null, c6994q, ((i15 >> 6) & 14) | 48, 4);
                    iVar4 = iVar3;
                    c6994q.Y(false);
                } else {
                    iVar4 = iVar3;
                    if (c2594w instanceof C2594w) {
                        c6994q.P(515448851);
                        long jF2 = C1872a.f(c6994q);
                        c6994q.P(847913090);
                        c2594w2 = (C2594w) c2594w;
                        if (c2594w2.f24066c) {
                            c6994q.P(847917521);
                            objA = c6994q.A();
                            if (objA == InterfaceC6988n.a.f86081a) {
                                objA = C1344j.c(c6994q);
                            }
                            c6994q.Y(false);
                            iVarB = K.U.b(aVar3, (Q.k) objA, null, false, new C6557l(0), onClick, 12);
                        } else {
                            iVarB = aVar3;
                        }
                        c6994q.Y(false);
                        O0.i iVarD2 = C1565w.b(Kf.f.f(C2062f1.n(iVar4, C2588p.f24031e), p003a0.h.f28635a), C2558y.b(jF2, 0.1f), V0.a0.f23213a).d1(iVarB);
                        InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
                        int iHashCode2 = Long.hashCode(c6994q.f86140T);
                        p506z0.J0 j0T2 = c6994q.T();
                        O0.i iVarC2 = O0.h.c(iVarD2, c6994q);
                        InterfaceC5563g.f66765I.getClass();
                        aVar4 = InterfaceC5563g.a.f66767b;
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar4);
                        } else {
                            c6994q.r();
                        }
                        H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994q);
                        H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994q);
                        H1.a(c6994q, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                        H1.b(c6994q, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994q);
                        K.A0.a(p411u1.c.a(c2594w2.f24064a, c6994q, 0), O1.q.s(c6994q, c2594w2.f24065b), C2062f1.n(aVar3, C2588p.f24032f), null, InterfaceC5453k.a.f64980b, 0.0f, new V0.r(jF2, 5), c6994q, 24968, 40);
                        c6994q.Y(true);
                        c6994q.Y(false);
                    } else if (c2594w instanceof C2590s) {
                        c6994q.P(516707017);
                        int i110 = i15 >> 6;
                        iVar5 = iVar4;
                        c(iVar5, O1.q.r(R.string.percentage_downloaded, new Object[]{Integer.valueOf((int) (((C2590s) c2594w).f24052a * 100))}, c6994q), aVar, H0.i.c(-1780655857, true, new b((C2590s) c2594w), c6994q), c6994q, (i110 & 14) | 3072 | (i110 & 896));
                        c6994q.Y(false);
                    } else {
                        iVar5 = iVar4;
                        if (!(c2594w instanceof C2593v)) {
                            throw J3.A.a(847901112, c6994q, false);
                        }
                        c6994q.P(517541661);
                        int i21 = i15 >> 6;
                        c(iVar5, O1.q.s(c6994q, R.string.starting_download), aVar, C2589q.f24042a, c6994q, (i21 & 14) | 3072 | (i21 & 896));
                        c6994q.Y(false);
                    }
                }
                iVar5 = iVar4;
            }
            iVar6 = iVar5;
        } else {
            c6994qI.z0();
            i14 = i11 & 1;
            i15 = i13;
            aVar3 = O0.i.a.f14365a;
            if (i14 == 0) {
                if (i18 != 0) {
                    iVar2 = aVar3;
                }
            } else if (i18 != 0) {
                iVar2 = aVar3;
            }
            c6994qI.Z();
            if (i10 == 0) {
                c2594w = r.f24044a;
            } else if (i10 == 1) {
                c2594w = new C2594w(R.drawable.ic_navbar_platter_download, R.string.download, true);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    c2594w = new C2594w(R.drawable.ic_navbar_platter_downloaded, R.string.headers_downloaded, true);
                } else if (i10 == 4) {
                    c2594w = C2593v.f24062a;
                } else if (i10 == 6) {
                    c2594w = C2591t.f24057a;
                } else if (i10 == 8) {
                    c2594w = new C2594w(R.drawable.ic_actionitem_queued_download, R.string.starting_download, false);
                } else if (i10 != 9) {
                    c2594w = C2592u.f24061a;
                } else {
                    c2594w = new C2594w(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused, false);
                }
            } else if (f10 >= 0.0f) {
                c2594w = new C2590s(p425ui.j.g(f10, 0.0f, 1.0f));
            } else {
                c2594w = C2593v.f24062a;
            }
            if (c2594w instanceof C2592u) {
                c6994qI.P(515100690);
                c6994qI.Y(false);
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    final O0.i iVar9 = iVar2;
                    final p308oi.a aVar7 = aVar2;
                    s0A0.f85921d = new p308oi.p() { // from class: Vb.k
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            p308oi.a aVar8 = aVar7;
                            C2587o.d(i10, onClick, iVar9, f10, aVar8, (InterfaceC6988n) obj, iM, i12);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            iVar3 = iVar2;
            if (c2594w instanceof r) {
                c6994qI.P(515158505);
                c6994q = c6994qI;
                b(iVar3, false, onClick, c6994q, ((i15 >> 6) & 14) | ((i15 << 3) & 896), 2);
                iVar5 = iVar3;
                c6994q.Y(false);
            } else {
                c6994q = c6994qI;
                if (c2594w instanceof C2591t) {
                    c6994q.P(515286411);
                    b(iVar3, false, null, c6994q, ((i15 >> 6) & 14) | 48, 4);
                    iVar4 = iVar3;
                    c6994q.Y(false);
                } else {
                    iVar4 = iVar3;
                    if (c2594w instanceof C2594w) {
                        c6994q.P(515448851);
                        long jF3 = C1872a.f(c6994q);
                        c6994q.P(847913090);
                        c2594w2 = (C2594w) c2594w;
                        if (c2594w2.f24066c) {
                            c6994q.P(847917521);
                            objA = c6994q.A();
                            if (objA == InterfaceC6988n.a.f86081a) {
                                objA = C1344j.c(c6994q);
                            }
                            c6994q.Y(false);
                            iVarB = K.U.b(aVar3, (Q.k) objA, null, false, new C6557l(0), onClick, 12);
                        } else {
                            iVarB = aVar3;
                        }
                        c6994q.Y(false);
                        O0.i iVarD3 = C1565w.b(Kf.f.f(C2062f1.n(iVar4, C2588p.f24031e), p003a0.h.f28635a), C2558y.b(jF3, 0.1f), V0.a0.f23213a).d1(iVarB);
                        InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14343e, false);
                        int iHashCode3 = Long.hashCode(c6994q.f86140T);
                        p506z0.J0 j0T3 = c6994q.T();
                        O0.i iVarC3 = O0.h.c(iVarD3, c6994q);
                        InterfaceC5563g.f66765I.getClass();
                        aVar4 = InterfaceC5563g.a.f66767b;
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar4);
                        } else {
                            c6994q.r();
                        }
                        H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994q);
                        H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994q);
                        H1.a(c6994q, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                        H1.b(c6994q, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994q);
                        K.A0.a(p411u1.c.a(c2594w2.f24064a, c6994q, 0), O1.q.s(c6994q, c2594w2.f24065b), C2062f1.n(aVar3, C2588p.f24032f), null, InterfaceC5453k.a.f64980b, 0.0f, new V0.r(jF3, 5), c6994q, 24968, 40);
                        c6994q.Y(true);
                        c6994q.Y(false);
                    } else if (c2594w instanceof C2590s) {
                        c6994q.P(516707017);
                        int i111 = i15 >> 6;
                        iVar5 = iVar4;
                        c(iVar5, O1.q.r(R.string.percentage_downloaded, new Object[]{Integer.valueOf((int) (((C2590s) c2594w).f24052a * 100))}, c6994q), aVar, H0.i.c(-1780655857, true, new b((C2590s) c2594w), c6994q), c6994q, (i111 & 14) | 3072 | (i111 & 896));
                        c6994q.Y(false);
                    } else {
                        iVar5 = iVar4;
                        if (!(c2594w instanceof C2593v)) {
                            throw J3.A.a(847901112, c6994q, false);
                        }
                        c6994q.P(517541661);
                        int i22 = i15 >> 6;
                        c(iVar5, O1.q.s(c6994q, R.string.starting_download), aVar, C2589q.f24042a, c6994q, (i22 & 14) | 3072 | (i22 & 896));
                        c6994q.Y(false);
                    }
                }
                iVar5 = iVar4;
            }
            iVar6 = iVar5;
        }
        s0A1 = c6994q.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p() { // from class: Vb.l
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    p308oi.a aVar8 = aVar;
                    C2587o.d(i10, onClick, iVar6, f10, aVar8, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }
}
