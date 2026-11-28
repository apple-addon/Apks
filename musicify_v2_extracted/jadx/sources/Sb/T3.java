package Sb;

import J3.C1366x;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T3 {
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x018f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void a(final O0.i iVar, final String title, final boolean z10, boolean z11, C5525w c5525w, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        boolean z12;
        int i12;
        C5525w c5525w2;
        int i13;
        int i14;
        boolean z13;
        C5525w c5525w3;
        o1.E.a aVar;
        O0.i iVarE;
        p506z0.E1 e10;
        C5525w c5525w4;
        final C5525w c5525w5;
        final boolean z14;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(177276463);
        int i15 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.O(title) ? 32 : 16);
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                z12 = z11;
                i15 |= c6994qI.c(z12) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i12 = i11 & 16;
            if (i12 != 0) {
                i14 = i15 | 24576;
                c5525w2 = c5525w;
            } else {
                c5525w2 = c5525w;
                if (c6994qI.O(c5525w2)) {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i14 = i15 | i13;
            }
            if ((i14 & 9363) == 9362 || !c6994qI.j()) {
                if (i16 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                if (i12 != 0) {
                    c5525w3 = null;
                } else {
                    c5525w3 = c5525w2;
                }
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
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
                InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                p506z0.H1.c(c2103zA, cVar, c6994qI);
                InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                p506z0.H1.c(j0T, eVar, c6994qI);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                p506z0.H1.a(c6994qI, numValueOf, bVar);
                InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                p506z0.H1.b(c6994qI, c0784a);
                InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                p506z0.H1.c(iVarC, dVar, c6994qI);
                c6994qI.P(440027497);
                O0.i.a aVar2 = O0.i.a.f14365a;
                c6994qI.P(1034273980);
                float f10 = E1.M.f(c6994qI, R.dimen.top_level_page_title_top_margin);
                c6994qI.Y(false);
                c6994qI.P(-1091912866);
                float f11 = E1.M.f(c6994qI, R.dimen.top_level_page_title_bottom_margin);
                c6994qI.Y(false);
                iVarE = C2062f1.e(S.O0.j(aVar2, 0.0f, f10, 0.0f, f11, 5), 1.0f);
                if (Rb.I.a(c6994qI)) {
                    iVarE = C2062f1.f(iVarE, k6.f79333a);
                }
                c6994qI.Y(false);
                C2047a1 c2047a1A = S.Y0.a(C2057e.f18737g, O0.c.a.f14349k, c6994qI, 54);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarE, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A, cVar, c6994qI);
                p506z0.H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                p506z0.H1.c(iVarC2, dVar, c6994qI);
                O0.i iVarB = ExtensionsKt.b(aVar2, "new_header", c6994qI);
                p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI);
                e10 = Rb.n.f17009d;
                c5525w4 = c5525w3;
                p446w0.S5.b(title, iVarB, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, (i14 >> 3) & 14, 0, 131064);
                c6994qI = c6994qI;
                c6994qI.P(520506285);
                if (z13) {
                    p506z0.F.a(Rb.n.f17007b.b(c5525w4), C2209i0.f20201a, c6994qI, 56);
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                c6994qI.P(440056281);
                if (z10) {
                    p446w0.C1.a(null, E1.M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(e10)).f35622I, c6994qI, 0, 1);
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                c5525w5 = c5525w4;
                z14 = z13;
            } else {
                c6994qI.I();
                z14 = z12;
                c5525w5 = c5525w2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.S3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        C5525w c5525w6 = c5525w5;
                        T3.a(iVar, title, z10, z14, c5525w6, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= 3072;
        z12 = z11;
        i12 = i11 & 16;
        if (i12 != 0) {
            i14 = i15 | 24576;
            c5525w2 = c5525w;
        } else {
            c5525w2 = c5525w;
            if (c6994qI.O(c5525w2)) {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i14 = i15 | i13;
        }
        if ((i14 & 9363) == 9362) {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i12 != 0) {
                c5525w3 = null;
            } else {
                c5525w3 = c5525w2;
            }
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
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
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(c2103zA2, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T3, eVar2, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf2, bVar2);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC3, dVar2, c6994qI);
            c6994qI.P(440027497);
            O0.i.a aVar3 = O0.i.a.f14365a;
            c6994qI.P(1034273980);
            float f12 = E1.M.f(c6994qI, R.dimen.top_level_page_title_top_margin);
            c6994qI.Y(false);
            c6994qI.P(-1091912866);
            float f13 = E1.M.f(c6994qI, R.dimen.top_level_page_title_bottom_margin);
            c6994qI.Y(false);
            iVarE = C2062f1.e(S.O0.j(aVar3, 0.0f, f12, 0.0f, f13, 5), 1.0f);
            if (Rb.I.a(c6994qI)) {
                iVarE = C2062f1.f(iVarE, k6.f79333a);
            }
            c6994qI.Y(false);
            C2047a1 c2047a1A2 = S.Y0.a(C2057e.f18737g, O0.c.a.f14349k, c6994qI, 54);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarE, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A2, cVar2, c6994qI);
            p506z0.H1.c(j0T4, eVar2, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar2, c6994qI, c0784a2);
            p506z0.H1.c(iVarC4, dVar2, c6994qI);
            O0.i iVarB2 = ExtensionsKt.b(aVar3, "new_header", c6994qI);
            p507z1.X xD2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI);
            e10 = Rb.n.f17009d;
            c5525w4 = c5525w3;
            p446w0.S5.b(title, iVarB2, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, c6994qI, (i14 >> 3) & 14, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.P(520506285);
            if (z13) {
                p506z0.F.a(Rb.n.f17007b.b(c5525w4), C2209i0.f20201a, c6994qI, 56);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c6994qI.P(440056281);
            if (z10) {
                p446w0.C1.a(null, E1.M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(e10)).f35622I, c6994qI, 0, 1);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c5525w5 = c5525w4;
            z14 = z13;
        } else {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i12 != 0) {
                c5525w3 = null;
            } else {
                c5525w3 = c5525w2;
            }
            C2103z c2103zA3 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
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
            InterfaceC5563g.a.c cVar3 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(c2103zA3, cVar3, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T5, eVar3, c6994qI);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf3, bVar3);
            InterfaceC5563g.a.C0784a c0784a3 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a3);
            InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC5, dVar3, c6994qI);
            c6994qI.P(440027497);
            O0.i.a aVar4 = O0.i.a.f14365a;
            c6994qI.P(1034273980);
            float f14 = E1.M.f(c6994qI, R.dimen.top_level_page_title_top_margin);
            c6994qI.Y(false);
            c6994qI.P(-1091912866);
            float f15 = E1.M.f(c6994qI, R.dimen.top_level_page_title_bottom_margin);
            c6994qI.Y(false);
            iVarE = C2062f1.e(S.O0.j(aVar4, 0.0f, f14, 0.0f, f15, 5), 1.0f);
            if (Rb.I.a(c6994qI)) {
                iVarE = C2062f1.f(iVarE, k6.f79333a);
            }
            c6994qI.Y(false);
            C2047a1 c2047a1A3 = S.Y0.a(C2057e.f18737g, O0.c.a.f14349k, c6994qI, 54);
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T6 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVarE, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A3, cVar3, c6994qI);
            p506z0.H1.c(j0T6, eVar3, c6994qI);
            C1366x.f(iHashCode6, c6994qI, bVar3, c6994qI, c0784a3);
            p506z0.H1.c(iVarC6, dVar3, c6994qI);
            O0.i iVarB3 = ExtensionsKt.b(aVar4, "new_header", c6994qI);
            p507z1.X xD3 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI);
            e10 = Rb.n.f17009d;
            c5525w4 = c5525w3;
            p446w0.S5.b(title, iVarB3, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD3, c6994qI, (i14 >> 3) & 14, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.P(520506285);
            if (z13) {
                p506z0.F.a(Rb.n.f17007b.b(c5525w4), C2209i0.f20201a, c6994qI, 56);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c6994qI.P(440056281);
            if (z10) {
                p446w0.C1.a(null, E1.M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(e10)).f35622I, c6994qI, 0, 1);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c5525w5 = c5525w4;
            z14 = z13;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.S3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C5525w c5525w6 = c5525w5;
                    T3.a(iVar, title, z10, z14, c5525w6, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
