package Vb;

import S.C2062f1;
import S.C2076l;
import S.C2086q;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: renamed from: Vb.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2571e0 {
    /* JADX WARN: Code duplicated, block: B:101:0x0224  */
    /* JADX WARN: Code duplicated, block: B:105:0x0234  */
    /* JADX WARN: Code duplicated, block: B:109:0x0277  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x014b  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:92:0x017f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fb  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x00fd, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final O0.i iVar, final String str, final String str2, String str3, Integer num, final String str4, final C2558y c2558y, boolean z10, int i10, boolean z11, boolean z12, final p199j7.a aVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12, final int i13) {
        int i14;
        final Integer num2;
        int i15;
        int i16;
        int i17;
        String str5;
        boolean z13;
        boolean z14;
        o1.E.a aVar2;
        C2086q c2086q;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC7000t0 interfaceC7000t0;
        Object objA2;
        boolean z15;
        C6994q c6994q;
        final int i18;
        final boolean z16;
        final boolean z17;
        final boolean z18;
        final String str6;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(547832536);
        int i19 = i11 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128);
        int i20 = i13 & 8;
        if (i20 != 0) {
            i14 = i19 | 3072;
        } else {
            i14 = i19 | (c6994qI.O(str3) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i21 = i13 & 16;
        if (i21 != 0) {
            i15 = i14 | 24576;
            num2 = num;
        } else {
            num2 = num;
            i15 = i14 | (c6994qI.O(num2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        }
        int i22 = i15 | (c6994qI.O(str4) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(c2558y) ? 1048576 : 524288);
        int i23 = i13 & 512;
        if (i23 != 0) {
            i22 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        } else if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i22 |= c6994qI.c(z11) ? 536870912 : 268435456;
        }
        int i24 = 1024 & i13;
        if (i24 == 0) {
            if ((i12 & 6) == 0) {
                i16 = i12 | (c6994qI.c(z12) ? 4 : 2);
            } else {
                i16 = i12;
            }
            if (c6994qI.O(aVar)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            int i25 = i16 | i17;
            if ((i22 & 306783379) != 306783378 && (i25 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
                c6994qI.I();
                str6 = str3;
                z16 = z10;
                i18 = i10;
                z17 = z11;
                z18 = z12;
                c6994q = c6994qI;
            } else {
                if (i20 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                Integer num3 = i21 == 0 ? num2 : null;
                if (i23 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if (i24 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                E1 e10 = Rb.n.f17011f;
                O0.i iVarF = Kf.f.f(iVar, ((p036bc.f) c6994qI.y(e10)).f35683h);
                Integer num4 = num3;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarF, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                String str7 = str5;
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
                c2086q = C2086q.f18836a;
                c6994qI.P(-2067586829);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA;
                c6994qI.Y(false);
                String strA = aVar.a();
                float f10 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35826k;
                p003a0.g gVar = ((p036bc.f) c6994qI.y(e10)).f35683h;
                c6994qI.P(-2067575246);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    z15 = false;
                    objA2 = new C2565b0(interfaceC7000t0, 0);
                    c6994qI.t(objA2);
                } else {
                    z15 = false;
                }
                c6994qI.Y(z15);
                G1.a(null, str4, null, f10, gVar, false, strA, c2558y, null, null, 0, (p308oi.l) objA2, c6994qI, ((i22 >> 12) & 112) | ((i22 << 3) & 29360128), 48, 1829);
                c6994q = c6994qI;
                c6994q.P(-2067572645);
                if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                    i18 = i10;
                    K.A0.a(p411u1.c.a(i18, c6994q, 6), null, c2086q.a(C2062f1.n(O0.i.a.f14365a, C2573f0.f23910c), O0.c.a.f14343e), null, null, 0.0f, null, c6994q, 56, 120);
                } else {
                    i18 = i10;
                }
                c6994q.Y(false);
                c6994q.P(-2067562123);
                if (hVar != null) {
                    hVar.invoke(c2086q.b(), c6994q, 48);
                    Unit unit = Unit.f62964a;
                }
                c6994q.Y(false);
                boolean z19 = z13;
                boolean z20 = z14;
                z16 = z10;
                p036bc.e.b(z16, H0.i.c(235192256, true, new C2569d0(num4, z19, str, str2, z20, str7), c6994q), c6994q, 54, 0);
                c6994q.Y(true);
                num2 = num4;
                z17 = z19;
                z18 = z20;
                str6 = str7;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Vb.c0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        H0.h hVar2 = hVar;
                        int i26 = i13;
                        C2571e0.a(iVar, str, str2, str6, num2, str4, c2558y, z16, i18, z17, z18, aVar, hVar2, (InterfaceC6988n) obj, iM, iM2, i26);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 = BR.showMoreOptionsButton;
        if (c6994qI.O(aVar)) {
            i17 = 32;
        } else {
            i17 = 16;
        }
        int i26 = i16 | i17;
        if ((i22 & 306783379) != 306783378) {
            if (i20 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i21 == 0) {
            }
            if (i23 != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            E1 e11 = Rb.n.f17011f;
            O0.i iVarF2 = Kf.f.f(iVar, ((p036bc.f) c6994qI.y(e11)).f35683h);
            Integer num5 = num3;
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarF2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            String str8 = str5;
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c2086q = C2086q.f18836a;
            c6994qI.P(-2067586829);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            String strA2 = aVar.a();
            float f11 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35826k;
            p003a0.g gVar2 = ((p036bc.f) c6994qI.y(e11)).f35683h;
            c6994qI.P(-2067575246);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                z15 = false;
                objA2 = new C2565b0(interfaceC7000t0, 0);
                c6994qI.t(objA2);
            } else {
                z15 = false;
            }
            c6994qI.Y(z15);
            G1.a(null, str4, null, f11, gVar2, false, strA2, c2558y, null, null, 0, (p308oi.l) objA2, c6994qI, ((i22 >> 12) & 112) | ((i22 << 3) & 29360128), 48, 1829);
            c6994q = c6994qI;
            c6994q.P(-2067572645);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                i18 = i10;
                K.A0.a(p411u1.c.a(i18, c6994q, 6), null, c2086q.a(C2062f1.n(O0.i.a.f14365a, C2573f0.f23910c), O0.c.a.f14343e), null, null, 0.0f, null, c6994q, 56, 120);
            } else {
                i18 = i10;
            }
            c6994q.Y(false);
            c6994q.P(-2067562123);
            if (hVar != null) {
                hVar.invoke(c2086q.b(), c6994q, 48);
                Unit unit2 = Unit.f62964a;
            }
            c6994q.Y(false);
            boolean z110 = z13;
            boolean z21 = z14;
            z16 = z10;
            p036bc.e.b(z16, H0.i.c(235192256, true, new C2569d0(num5, z110, str, str2, z21, str8), c6994q), c6994q, 54, 0);
            c6994q.Y(true);
            num2 = num5;
            z17 = z110;
            z18 = z21;
            str6 = str8;
        } else {
            if (i20 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i21 == 0) {
            }
            if (i23 != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            E1 e12 = Rb.n.f17011f;
            O0.i iVarF3 = Kf.f.f(iVar, ((p036bc.f) c6994qI.y(e12)).f35683h);
            Integer num6 = num3;
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarF3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            String str9 = str5;
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            c2086q = C2086q.f18836a;
            c6994qI.P(-2067586829);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            String strA3 = aVar.a();
            float f12 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35826k;
            p003a0.g gVar3 = ((p036bc.f) c6994qI.y(e12)).f35683h;
            c6994qI.P(-2067575246);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                z15 = false;
                objA2 = new C2565b0(interfaceC7000t0, 0);
                c6994qI.t(objA2);
            } else {
                z15 = false;
            }
            c6994qI.Y(z15);
            G1.a(null, str4, null, f12, gVar3, false, strA3, c2558y, null, null, 0, (p308oi.l) objA2, c6994qI, ((i22 >> 12) & 112) | ((i22 << 3) & 29360128), 48, 1829);
            c6994q = c6994qI;
            c6994q.P(-2067572645);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                i18 = i10;
                K.A0.a(p411u1.c.a(i18, c6994q, 6), null, c2086q.a(C2062f1.n(O0.i.a.f14365a, C2573f0.f23910c), O0.c.a.f14343e), null, null, 0.0f, null, c6994q, 56, 120);
            } else {
                i18 = i10;
            }
            c6994q.Y(false);
            c6994q.P(-2067562123);
            if (hVar != null) {
                hVar.invoke(c2086q.b(), c6994q, 48);
                Unit unit3 = Unit.f62964a;
            }
            c6994q.Y(false);
            boolean z111 = z13;
            boolean z22 = z14;
            z16 = z10;
            p036bc.e.b(z16, H0.i.c(235192256, true, new C2569d0(num6, z111, str, str2, z22, str9), c6994q), c6994q, 54, 0);
            c6994q.Y(true);
            num2 = num6;
            z17 = z111;
            z18 = z22;
            str6 = str9;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Vb.c0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    H0.h hVar2 = hVar;
                    int i27 = i13;
                    C2571e0.a(iVar, str, str2, str6, num2, str4, c2558y, z16, i18, z17, z18, aVar, hVar2, (InterfaceC6988n) obj, iM, iM2, i27);
                    return Unit.f62964a;
                }
            };
        }
    }
}
