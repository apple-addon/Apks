package Vb;

import J3.C1366x;
import Rb.C1872a;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: Vb.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2596y {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final O0.i iVar, final String str, final String str2, final String str3, final C2558y c2558y, final float f10, final p199j7.a aVar, final boolean z10, final boolean z11, final int i10, final boolean z12, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        InterfaceC5563g.a.e eVar;
        C6994q c6994q;
        InterfaceC5563g.a.d dVar;
        ?? r10;
        boolean z13;
        C6994q c6994q2;
        C6994q c6994q3;
        C6994q c6994qI = interfaceC6988n.i(684221978);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(str3) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.O(c2558y) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.d(f10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.O(aVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= c6994qI.c(z10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c6994qI.c(z11) ? 67108864 : 33554432;
        }
        int i13 = i12 | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        int i14 = (c6994qI.e(i10) ? 4 : 2) | (c6994qI.c(z12) ? 32 : 16);
        if ((306783379 & i13) == 306783378 && (i14 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q3 = c6994qI;
        } else {
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar2 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar2, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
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
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            c6994qI.P(-1738636613);
            O0.i.a aVar4 = O0.i.a.f14365a;
            if (z10) {
                E1 e10 = Rb.n.f17008c;
                c6994q = c6994qI;
                eVar = eVar2;
                dVar = dVar2;
                C1.a(O0.j(aVar4, ((p036bc.l) c6994qI.y(e10)).f35817b + C2597z.f24105c + C2597z.f24106d, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 10), E1.M.f(c6994qI, R.dimen.line_divider_stroke), C1872a.c(c6994qI), c6994q, 0, 0);
            } else {
                eVar = eVar2;
                c6994q = c6994qI;
                dVar = dVar2;
            }
            c6994q.Y(false);
            O0.i iVarH = O0.h(C2062f1.h(aVar4, C2597z.f24103a, 0.0f, 2), 0.0f, C2597z.f24104b, 1);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994q, 48);
            int iHashCode2 = Long.hashCode(c6994q.f86140T);
            p506z0.J0 j0T2 = c6994q.T();
            O0.i iVarC2 = O0.h.c(iVarH, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar3);
            } else {
                c6994q.r();
            }
            H1.c(c2047a1A, cVar, c6994q);
            H1.c(j0T2, eVar, c6994q);
            C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC2, dVar, c6994q);
            C6994q c6994q4 = c6994q;
            R1.c(p411u1.f.b(R.drawable.list_item_favorite_icon, c6994q, 54), null, R6.b.d(C2062f1.s(aVar4, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), z12 ? 1.0f : 0.0f), C1872a.e(c6994q4), c6994q4, 48, 0);
            int i15 = i13 >> 6;
            G1.a(C2062f1.n(aVar4, C2597z.f24105c), str3, null, f10, ((p036bc.f) c6994q4.y(Rb.n.f17011f)).f35681f, false, aVar.a(), c2558y, null, null, i10, null, c6994q4, (i15 & 112) | 6 | (i15 & 7168) | ((i13 << 9) & 29360128), i14 & 14, 2852);
            C6994q c6994q5 = c6994q4;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarH2 = O0.h(new C2100x0(1.0f, true), C2597z.f24106d, 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, aVar2, c6994q5, 0);
            int iHashCode3 = Long.hashCode(c6994q5.f86140T);
            p506z0.J0 j0T3 = c6994q5.T();
            O0.i iVarC3 = O0.h.c(iVarH2, c6994q5);
            c6994q5.G();
            if (c6994q5.f86139S) {
                c6994q5.H(aVar3);
            } else {
                c6994q5.r();
            }
            H1.c(c2103zA2, cVar, c6994q5);
            H1.c(j0T3, eVar, c6994q5);
            C1366x.f(iHashCode3, c6994q5, bVar, c6994q5, c0784a);
            H1.c(iVarC3, dVar, c6994q5);
            c6994q5.P(-946749551);
            if (str != null) {
                r10 = 1;
                z13 = false;
                Xb.f.a(null, str, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), 2, 0, C1872a.f(c6994q5), 0L, C1872a.d(c6994q5), false, z11, null, c6994q5, (i13 & 112) | 3072 | ((i13 << 3) & 1879048192), 1361);
                c6994q2 = c6994q5;
            } else {
                r10 = 1;
                z13 = false;
                c6994q2 = c6994q5;
            }
            c6994q2.Y(z13);
            c6994q2.P(-946735463);
            C6994q c6994q6 = c6994q2;
            if (str2 != null) {
                C6994q c6994q7 = c6994q2;
                S5.b(str2, null, C1872a.g(0L, c6994q2, r10), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).w.d(c6994q2), c6994q7, i15 & 14, 24960, 110586);
                c6994q6 = c6994q7;
            }
            c6994q6.Y(z13);
            c6994q6.Y(r10);
            C6994q c6994q8 = c6994q6;
            R1.c(p411u1.f.b(R.drawable.ic_chevron_bold_asset_composable, c6994q6, 54), null, null, C1872a.g(0L, c6994q6, r10), c6994q8, 48, 4);
            C6994q c6994q9 = c6994q8;
            c6994q9.Y(r10);
            c6994q9.Y(r10);
            c6994q3 = c6994q9;
        }
        S0 s0A0 = c6994q3.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Vb.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int i16 = i10;
                    boolean z14 = z12;
                    C2596y.a(iVar, str, str2, str3, c2558y, f10, aVar, z10, z11, i16, z14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
