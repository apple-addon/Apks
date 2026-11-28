package p221k8;

import E1.M;
import J3.C1344j;
import J3.C1366x;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import Q.k;
import Rb.C1872a;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.D0;
import S.Y0;
import Sb.G1;
import Sb.U;
import Sb.V;
import Sb.c6;
import Sb.d6;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p199j7.a;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p411u1.f;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v8, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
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
    public static final void a(final i iVar, final String str, final String str2, final String str3, final LocalDateTime localDateTime, final String str4, final C2558y c2558y, final float f10, final g artworkShape, final boolean z10, a aVar, final int i10, p308oi.a onMoreIconClicked, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        InterfaceC5563g.a.d dVar;
        InterfaceC5563g.a.e eVar;
        int i13;
        float f11;
        boolean z11;
        C6994q c6994q;
        ?? r10;
        ?? r13;
        p308oi.a aVar2;
        final a aVar3;
        ?? r14;
        l.g(artworkShape, "artworkShape");
        l.g(onMoreIconClicked, "onMoreIconClicked");
        C6994q c6994qI = interfaceC6988n.i(-664305240);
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
            i12 |= c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(localDateTime) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 196608) == 0) {
            i12 |= c6994qI.O(str4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= c6994qI.O(c2558y) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= c6994qI.d(f10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c6994qI.O(artworkShape) ? 67108864 : 33554432;
        }
        if ((i11 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.c(z10) ? 536870912 : 268435456;
        }
        int i14 = i12;
        int i15 = (c6994qI.e(i10) ? 32 : 16) | 6 | (c6994qI.C(onMoreIconClicked) ? 256 : 128);
        if ((i14 & 306783379) == 306783378 && (i15 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            aVar2 = onMoreIconClicked;
            r14 = c6994qI;
        } else {
            a aVar4 = a.SPECIFIC_RECTANGLE;
            i iVarB = ExtensionsKt.b(C2062f1.e(iVar, 1.0f), "concert_hub_list_lockup", c6994qI);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar5 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar5, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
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
            c6994qI.P(1327267535);
            i.a aVar7 = i.a.f14365a;
            if (z10) {
                dVar = dVar2;
                eVar = eVar2;
                i13 = 2;
                f11 = 1.0f;
                C1.a(S.O0.j(aVar7, P0.f62122b + P0.f62123c + P0.f62124d, 0.0f, 0.0f, 0.0f, 14), M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(n.f17009d)).f35622I, c6994qI, 6, 0);
            } else {
                dVar = dVar2;
                eVar = eVar2;
                i13 = 2;
                f11 = 1.0f;
            }
            c6994qI.Y(false);
            i iVarH = C2062f1.h(C2062f1.e(aVar7, f11), P0.f62121a, 0.0f, i13);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar3 = eVar;
            H1.c(j0T2, eVar3, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            InterfaceC5563g.a.d dVar3 = dVar;
            H1.c(iVarC2, dVar3, c6994qI);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(aVar7, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T3, eVar3, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar3, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            int i16 = i14 >> 12;
            G1.a(C2062f1.n(aVar7, P0.f62122b), str4, null, f10, artworkShape, false, aVar4.a(), c2558y, null, null, i10, null, c6994qI, (i16 & 7168) | (i16 & 112) | 6 | (i16 & 57344) | ((i14 << 3) & 29360128), (i15 >> 3) & 14, 2852);
            i iVarA = c2086q.a(aVar7, c.a.f14347i);
            float f12 = P0.f62123c;
            int i17 = i14 >> 9;
            U.a(D0.b(iVarA, f12, f12), localDateTime, new V.a(40, new p140g8.a(q.k(9), R.font.semibold, 20, q.k(10)), new p140g8.a(q.k(25), R.font.medium, 20, q.k(25)), 6, 3, 2), false, c6994qI, i17 & 112, 8);
            C6994q c6994q2 = c6994qI;
            c6994q2.Y(true);
            i iVarJ = S.O0.j(aVar7, P0.f62124d + f12, 0.0f, 0.0f, 0.0f, 14);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarD1 = iVarJ.d1(new C2100x0(1.0f, true));
            C2103z c2103zA2 = C2099x.a(lVar, aVar5, c6994q2, 0);
            int iHashCode4 = Long.hashCode(c6994q2.f86140T);
            J0 j0T4 = c6994q2.T();
            i iVarC4 = h.c(iVarD1, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar6);
            } else {
                c6994q2.r();
            }
            H1.c(c2103zA2, cVar, c6994q2);
            H1.c(j0T4, eVar3, c6994q2);
            C1366x.f(iHashCode4, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC4, dVar3, c6994q2);
            c6994q2.P(980754423);
            if (str != null) {
                z11 = false;
                S5.b(str, null, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(n.f17010e)).f35716t.d(c6994q2), c6994q2, (i14 >> 3) & 14, 24576, 114682);
                c6994q = c6994q2;
            } else {
                z11 = false;
                c6994q = c6994q2;
            }
            c6994q.Y(z11);
            c6994q.P(980764457);
            C6994q c6994q3 = c6994q;
            if (str2 != null) {
                C6994q c6994q4 = c6994q;
                S5.b(str2, null, C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q.y(n.f17010e)).w.d(c6994q), c6994q4, (i14 >> 6) & 14, 24576, 114682);
                c6994q3 = c6994q4;
            }
            c6994q3.Y(z11);
            c6994q3.P(980775049);
            if (str3 != null) {
                int i18 = i17 & 14;
                C6994q c6994q5 = c6994q3;
                r10 = 1;
                S5.b(str3, null, C1872a.g(0L, c6994q3, 1), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q3.y(n.f17010e)).w.d(c6994q3), c6994q5, i18, 24576, 114682);
                r13 = c6994q5;
            } else {
                r10 = 1;
                r13 = c6994q3;
            }
            r13.Y(z11);
            r13.Y(r10);
            String strS = q.s(r13, R.string.more_options);
            r13.P(287351224);
            Object objA = r13.A();
            Object obj = InterfaceC6988n.a.f86081a;
            if (objA == obj) {
                objA = C1344j.c(r13);
            }
            k kVar = (k) objA;
            r13.Y(z11);
            r13.P(287354619);
            ?? r11 = (i15 & 896) == 256 ? r10 : z11;
            Object objA2 = r13.A();
            if (r11 != 0 || objA2 == obj) {
                aVar2 = onMoreIconClicked;
                objA2 = new c6(1, aVar2);
                r13.t(objA2);
            } else {
                aVar2 = onMoreIconClicked;
            }
            r13.Y(z11);
            i iVarB2 = K.U.b(aVar7, kVar, null, false, null, (p308oi.a) objA2, 28);
            r13.P(287358067);
            boolean zO = r13.O(strS);
            Object objA3 = r13.A();
            if (zO || objA3 == obj) {
                objA3 = new d6(strS, 2);
                r13.t(objA3);
            }
            r13.Y(z11);
            R1.c(f.b(R.drawable.ic_actionitem_more, r13, 54), null, v.b(iVarB2, z11, (p308oi.l) objA3), C1872a.g(0L, r13, r10), r13, 48, 0);
            r13.Y(r10);
            r13.Y(r10);
            aVar3 = aVar4;
            r14 = r13;
        }
        S0 s0A0 = r14.a0();
        if (s0A0 != null) {
            final p308oi.a aVar8 = aVar2;
            s0A0.f85921d = new p() { // from class: k8.N0
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i11 | 1);
                    LocalDateTime localDateTime2 = localDateTime;
                    int i19 = i10;
                    p308oi.a aVar9 = aVar8;
                    O0.a(iVar, str, str2, str3, localDateTime2, str4, c2558y, f10, artworkShape, z10, aVar3, i19, aVar9, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
