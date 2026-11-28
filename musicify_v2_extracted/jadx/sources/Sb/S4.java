package Sb;

import J3.C1366x;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S4 {
    public static final void a(O0.i iVar, final String title, String str, final boolean z10, boolean z11, boolean z12, boolean z13, final p308oi.a aVar, H0.h hVar, H0.h hVar2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        final String str2;
        boolean z14;
        H0.h hVar3;
        C6994q c6994q;
        p506z0.E1 e10;
        final H0.h hVar4;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        final O0.i iVar3;
        final H0.h hVar5;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(-1752148485);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = i10 | (c6994qI.O(iVar2) ? 4 : 2);
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(title) ? 32 : 16;
        }
        int i14 = i12;
        int i15 = 4 & i11;
        if (i15 != 0) {
            i14 |= BR.showDescription;
            str2 = str;
        } else if ((i10 & BR.showDescription) == 0) {
            str2 = str;
            i14 |= c6994qI.O(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i10 & 3072) == 0) {
            i14 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i16 = i11 & 32;
        if (i16 != 0) {
            i14 |= 196608;
            z14 = z12;
        } else {
            z14 = z12;
            if ((i10 & 196608) == 0) {
                i14 |= c6994qI.c(z14) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
        }
        if ((i10 & 12582912) == 0) {
            i14 |= c6994qI.C(aVar) ? 8388608 : 4194304;
        }
        int i17 = 256 & i11;
        if (i17 != 0) {
            i14 |= 100663296;
            hVar3 = hVar;
        } else {
            hVar3 = hVar;
            if ((i10 & 100663296) == 0) {
                i14 |= c6994qI.C(hVar3) ? 67108864 : 33554432;
            }
        }
        int i18 = i11 & 512;
        if (i18 != 0) {
            i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        } else if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i14 |= c6994qI.C(hVar2) ? 536870912 : 268435456;
        }
        int i19 = i14;
        if ((i19 & 306250899) == 306250898 && c6994qI.j()) {
            c6994qI.I();
            z15 = z11;
            z17 = z13;
            z16 = z14;
            c6994q = c6994qI;
            hVar5 = hVar3;
            iVar3 = iVar2;
            hVar4 = hVar2;
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVar4 = i13 != 0 ? aVar2 : iVar2;
            String str3 = i15 != 0 ? null : str2;
            boolean z18 = (i11 & 16) != 0 ? false : z11;
            boolean z19 = i16 != 0 ? false : z14;
            boolean z20 = (i11 & 64) != 0 ? false : z13;
            H0.h hVar6 = i17 != 0 ? null : hVar3;
            H0.h hVar7 = i18 != 0 ? null : hVar2;
            O0.i iVarG = S.O0.g(R6.b.d(C2062f1.h(C2062f1.v(C2062f1.e(iVar4, 1.0f), null, 3), E1.M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), z10 ? 1.0f : 0.38f).d1(aVar == null ? aVar2 : K.U.c(aVar2, z10, null, null, aVar, 14)), E1.M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), E1.M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar, c6994qI);
            c6994qI.P(-1397245138);
            if (hVar6 != null) {
                hVar6.invoke(c6994qI, Integer.valueOf((i19 >> 24) & 14));
                E1.M.c(C2062f1.s(aVar2, E1.M.f(c6994qI, R.dimen.default_padding)), c6994qI);
            }
            c6994qI.Y(false);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarD1 = new C2100x0(1.0f, true).d1(new S.r1());
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            H0.h hVar8 = hVar7;
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, cVar, c6994qI);
            p506z0.H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            p506z0.H1.c(iVarC2, dVar, c6994qI);
            p506z0.E1 e11 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) c6994qI.y(e11)).l.d(c6994qI);
            O0.i iVarB = ExtensionsKt.b(aVar2, "basic_preference", c6994qI);
            p506z0.E1 e12 = Rb.n.f17009d;
            O0.i iVar5 = iVar4;
            H0.h hVar9 = hVar6;
            p446w0.S5.b(title, iVarB, ((p036bc.a) c6994qI.y(e12)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, (i19 >> 3) & 14, 0, 131064);
            c6994q = c6994qI;
            c6994q.P(-1131891232);
            if (str3 == null) {
                str2 = str3;
                e10 = e12;
            } else {
                E1.M.c(C2062f1.f(aVar2, E1.M.f(c6994q, R.dimen.smaller_margin_4)), c6994q);
                e10 = e12;
                String str4 = str3;
                p446w0.S5.b(str4, ExtensionsKt.b(aVar2, "preference_summary", c6994q), ((p036bc.a) c6994q.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(e11)).w.d(c6994q), c6994q, 0, 0, 131064);
                str2 = str4;
                Unit unit = Unit.f62964a;
            }
            c6994q.Y(false);
            c6994q.Y(true);
            c6994q.P(-1397209848);
            if (z19) {
                p446w0.R1.c(p411u1.f.b(R.drawable.ic_arrow_outward_28, c6994q, 54), null, null, ((p036bc.a) c6994q.y(e10)).f35623J, c6994q, 48, 4);
            }
            c6994q.Y(false);
            c6994q.P(-1397195534);
            if (hVar8 != null) {
                hVar8.invoke(c6994q, Integer.valueOf((i19 >> 27) & 14));
            }
            c6994q.Y(false);
            c6994q.Y(true);
            hVar4 = hVar8;
            z15 = z18;
            z16 = z19;
            z17 = z20;
            iVar3 = iVar5;
            hVar5 = hVar9;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.R4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar10 = hVar4;
                    S4.a(iVar3, title, str2, z10, z15, z16, z17, aVar, hVar5, hVar10, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
