package Sb;

import J3.C1366x;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z0 {
    public static final void a(O0.i iVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(542588216);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(null) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Y0(iVar, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x017a  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void b(final int i10, final int i11, O0.i iVar, final String message, String str, InterfaceC6988n interfaceC6988n) {
        O0.i iVar2;
        int i12;
        String str2;
        int i13;
        int i14;
        int i15;
        O0.i.a aVar;
        O0.i iVar3;
        String str3;
        o1.E.a aVar2;
        O0.i iVar4;
        C6994q c6994q;
        String str4;
        int i16;
        O0.i iVar5;
        boolean z10;
        C6994q c6994q2;
        final String str5;
        final O0.i iVar6;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(message, "message");
        C6994q c6994qI = interfaceC6988n.i(-1589194373);
        int i17 = i10 | (c6994qI.O(message) ? 4 : 2);
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i17 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i12 = i11 & 4;
            if (i12 != 0) {
                i14 = i17 | BR.showDescription;
                str2 = str;
            } else {
                str2 = str;
                if (c6994qI.O(str2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i14 = i17 | i13;
            }
            i15 = i14 | 3072;
            if ((i15 & 1171) == 1170 || !c6994qI.j()) {
                aVar = O0.i.a.f14365a;
                if (i18 != 0) {
                    iVar3 = aVar;
                } else {
                    iVar3 = iVar2;
                }
                if (i12 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(aVar, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                p506z0.H1.c(interfaceC5434a0D, cVar, c6994qI);
                InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                p506z0.H1.c(j0T, eVar, c6994qI);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                p506z0.H1.a(c6994qI, numValueOf, bVar);
                InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                p506z0.H1.b(c6994qI, c0784a);
                InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                p506z0.H1.c(iVarC, dVar, c6994qI);
                O0.i iVarF = S.O0.f(C2062f1.t(iVar3, 0.0f, C2154a1.f20023b, 1), C2154a1.f20024c);
                C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
                iVar4 = iVar3;
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarF, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA, cVar, c6994qI);
                p506z0.H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                p506z0.H1.c(iVarC2, dVar, c6994qI);
                c6994qI.P(-725829861);
                if (str3 != null) {
                    O0.i iVarJ = S.O0.j(aVar, 0.0f, 0.0f, 0.0f, E1.M.f(c6994qI, R.dimen.smaller_margin_3), 7);
                    p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI);
                    int i19 = (i15 >> 6) & 14;
                    String str6 = str3;
                    iVar5 = iVar4;
                    i16 = i15;
                    z10 = false;
                    p446w0.S5.b(str6, iVarJ, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, c6994qI, i19, 0, 130040);
                    str4 = str6;
                    c6994q = c6994qI;
                } else {
                    c6994q = c6994qI;
                    str4 = str3;
                    i16 = i15;
                    iVar5 = iVar4;
                    z10 = false;
                }
                c6994q.Y(z10);
                C6994q c6994q3 = c6994q;
                p446w0.S5.b(message, null, ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).f35716t.d(c6994q), c6994q3, i16 & 14, 0, 130042);
                c6994q2 = c6994q3;
                a(S.O0.j(aVar, 0.0f, C2154a1.f20022a, 0.0f, 0.0f, 13), c6994q2, 54);
                c6994q2.Y(true);
                c6994q2.Y(true);
                str5 = str4;
                iVar6 = iVar5;
            } else {
                c6994qI.I();
                c6994q2 = c6994qI;
                iVar6 = iVar2;
                str5 = str2;
            }
            s0A0 = c6994q2.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.X0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        String str7 = str5;
                        int i20 = i11;
                        String str8 = message;
                        Z0.b(iM, i20, iVar6, str8, str7, (InterfaceC6988n) obj);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i17 |= 48;
        iVar2 = iVar;
        i12 = i11 & 4;
        if (i12 != 0) {
            i14 = i17 | BR.showDescription;
            str2 = str;
        } else {
            str2 = str;
            if (c6994qI.O(str2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i14 = i17 | i13;
        }
        i15 = i14 | 3072;
        if ((i15 & 1171) == 1170) {
            aVar = O0.i.a.f14365a;
            if (i18 != 0) {
                iVar3 = aVar;
            } else {
                iVar3 = iVar2;
            }
            if (i12 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D2, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T3, eVar2, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf2, bVar2);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC3, dVar2, c6994qI);
            O0.i iVarF2 = S.O0.f(C2062f1.t(iVar3, 0.0f, C2154a1.f20023b, 1), C2154a1.f20024c);
            C2103z c2103zA2 = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
            iVar4 = iVar3;
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarF2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA2, cVar2, c6994qI);
            p506z0.H1.c(j0T4, eVar2, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar2, c6994qI, c0784a2);
            p506z0.H1.c(iVarC4, dVar2, c6994qI);
            c6994qI.P(-725829861);
            if (str3 != null) {
                O0.i iVarJ2 = S.O0.j(aVar, 0.0f, 0.0f, 0.0f, E1.M.f(c6994qI, R.dimen.smaller_margin_3), 7);
                p507z1.X xD2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI);
                int i110 = (i15 >> 6) & 14;
                String str7 = str3;
                iVar5 = iVar4;
                i16 = i15;
                z10 = false;
                p446w0.S5.b(str7, iVarJ2, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD2, c6994qI, i110, 0, 130040);
                str4 = str7;
                c6994q = c6994qI;
            } else {
                c6994q = c6994qI;
                str4 = str3;
                i16 = i15;
                iVar5 = iVar4;
                z10 = false;
            }
            c6994q.Y(z10);
            C6994q c6994q4 = c6994q;
            p446w0.S5.b(message, null, ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).f35716t.d(c6994q), c6994q4, i16 & 14, 0, 130042);
            c6994q2 = c6994q4;
            a(S.O0.j(aVar, 0.0f, C2154a1.f20022a, 0.0f, 0.0f, 13), c6994q2, 54);
            c6994q2.Y(true);
            c6994q2.Y(true);
            str5 = str4;
            iVar6 = iVar5;
        } else {
            aVar = O0.i.a.f14365a;
            if (i18 != 0) {
                iVar3 = aVar;
            } else {
                iVar3 = iVar2;
            }
            if (i12 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode5 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T5 = c6994qI.T();
            O0.i iVarC5 = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar3 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D3, cVar3, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T5, eVar3, c6994qI);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf3, bVar3);
            InterfaceC5563g.a.C0784a c0784a3 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a3);
            InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC5, dVar3, c6994qI);
            O0.i iVarF3 = S.O0.f(C2062f1.t(iVar3, 0.0f, C2154a1.f20023b, 1), C2154a1.f20024c);
            C2103z c2103zA3 = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
            iVar4 = iVar3;
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T6 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVarF3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA3, cVar3, c6994qI);
            p506z0.H1.c(j0T6, eVar3, c6994qI);
            C1366x.f(iHashCode6, c6994qI, bVar3, c6994qI, c0784a3);
            p506z0.H1.c(iVarC6, dVar3, c6994qI);
            c6994qI.P(-725829861);
            if (str3 != null) {
                O0.i iVarJ3 = S.O0.j(aVar, 0.0f, 0.0f, 0.0f, E1.M.f(c6994qI, R.dimen.smaller_margin_3), 7);
                p507z1.X xD3 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI);
                int i111 = (i15 >> 6) & 14;
                String str8 = str3;
                iVar5 = iVar4;
                i16 = i15;
                z10 = false;
                p446w0.S5.b(str8, iVarJ3, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD3, c6994qI, i111, 0, 130040);
                str4 = str8;
                c6994q = c6994qI;
            } else {
                c6994q = c6994qI;
                str4 = str3;
                i16 = i15;
                iVar5 = iVar4;
                z10 = false;
            }
            c6994q.Y(z10);
            C6994q c6994q5 = c6994q;
            p446w0.S5.b(message, null, ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).f35716t.d(c6994q), c6994q5, i16 & 14, 0, 130042);
            c6994q2 = c6994q5;
            a(S.O0.j(aVar, 0.0f, C2154a1.f20022a, 0.0f, 0.0f, 13), c6994q2, 54);
            c6994q2.Y(true);
            c6994q2.Y(true);
            str5 = str4;
            iVar6 = iVar5;
        }
        s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.X0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    String str9 = str5;
                    int i20 = i11;
                    String str10 = message;
                    Z0.b(iM, i20, iVar6, str10, str9, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
