package Sb;

import J3.C1366x;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C6529x3;
import p446w0.C6543z3;
import p447w1.C6557l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2315x2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v9 */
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
    public static final void a(List<Sa.Q> list, Serializable serializable, p308oi.l<? super Serializable, Unit> lVar, InterfaceC6988n interfaceC6988n, int i10) {
        ?? r10;
        float f10;
        C6994q c6994q;
        List<Sa.Q> selections = list;
        Object selected = serializable;
        Object onSelect = lVar;
        int i11 = 2;
        kotlin.jvm.internal.l.g(selections, "selections");
        kotlin.jvm.internal.l.g(selected, "selected");
        kotlin.jvm.internal.l.g(onSelect, "onSelect");
        C6994q c6994qI = interfaceC6988n.i(-1148154018);
        int i12 = i10 | (c6994qI.C(selections) ? 4 : 2) | (c6994qI.C(selected) ? 32 : 16) | (c6994qI.C(onSelect) ? 256 : 128);
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            float f11 = 0.0f;
            O0.i iVarG = Bh.b.g(S.O0.h(aVar, E1.M.f(c6994qI, R.dimen.default_padding), 0.0f, 2));
            C2057e.l lVar2 = C2057e.f18733c;
            O0.e.a aVar2 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar2, aVar2, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            boolean z10 = true;
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-1722430437);
            Iterator it = selections.iterator();
            int i13 = 0;
            C6994q c6994q2 = c6994qI;
            while (it.hasNext()) {
                Object next = it.next();
                int i14 = i13 + 1;
                if (i13 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                Sa.Q q2 = (Sa.Q) next;
                boolean zEquals = selected.equals(q2.f19232a);
                boolean z11 = i13 == 0 ? z10 : false;
                boolean z12 = i13 == selections.size() + (-1) ? z10 : false;
                O0.i iVarH = C2062f1.h(C2062f1.e(aVar, 1.0f), E1.M.f(c6994q2, R.dimen.preference_view_height), f11, i11);
                C6557l c6557l = new C6557l(3);
                c6994q2.P(-7472479);
                boolean zC = ((i12 & 896) == 256 ? z10 : false) | c6994q2.C(q2);
                Object objA = c6994q2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Ck.E(onSelect, i11, q2);
                    c6994q2.t(objA);
                }
                c6994q2.Y(false);
                O0.i iVarB = Z.c.b(iVarH, zEquals, false, c6557l, (p308oi.a) objA, 10);
                C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994q2, 48);
                int iHashCode2 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T2 = c6994q2.T();
                O0.i iVarC2 = O0.h.c(iVarB, c6994q2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                p506z0.H1.c(c2047a1A, cVar, c6994q2);
                InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                p506z0.H1.c(j0T2, eVar, c6994q2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                p506z0.H1.a(c6994q2, numValueOf, bVar);
                InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                p506z0.H1.b(c6994q2, c0784a);
                InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                p506z0.H1.c(iVarC2, dVar, c6994q2);
                int i15 = i12;
                O0.i.a aVar5 = aVar;
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C2100x0 c2100x0 = new C2100x0(1.0f, z10);
                C2103z c2103zA2 = C2099x.a(C2057e.f18733c, aVar2, c6994q2, 0);
                int iHashCode3 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T3 = c6994q2.T();
                O0.i iVarC3 = O0.h.c(c2100x0, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                p506z0.H1.c(c2103zA2, cVar, c6994q2);
                p506z0.H1.c(j0T3, eVar, c6994q2);
                C1366x.f(iHashCode3, c6994q2, bVar, c6994q2, c0784a);
                p506z0.H1.c(iVarC3, dVar, c6994q2);
                p506z0.E1 e10 = Rb.n.f17009d;
                long j10 = ((p036bc.a) c6994q2.y(e10)).f35667z;
                p506z0.E1 e11 = Rb.n.f17010e;
                C6994q c6994q3 = c6994q2;
                O0.e.a aVar6 = aVar2;
                Iterator it2 = it;
                p446w0.S5.b(q2.f19233b, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(e11)).l.d(c6994q2), c6994q3, 0, 0, 131066);
                C6994q c6994q4 = c6994q3;
                c6994q4.P(-215258267);
                String str = q2.f19234c;
                C6994q c6994q5 = c6994q4;
                if (str != null) {
                    p446w0.S5.b(str, null, ((p036bc.a) c6994q4.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q4.y(e11)).f35713q.d(c6994q4), c6994q4, 0, 0, 131066);
                    c6994q5 = c6994q4;
                    Unit unit = Unit.f62964a;
                }
                c6994q5.Y(false);
                c6994q5.Y(true);
                O0.i iVarJ = S.O0.j(aVar5, E1.M.f(c6994q5, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode4 = Long.hashCode(c6994q5.f86140T);
                p506z0.J0 j0T4 = c6994q5.T();
                O0.i iVarC4 = O0.h.c(iVarJ, c6994q5);
                c6994q5.G();
                if (c6994q5.f86139S) {
                    c6994q5.H(aVar4);
                } else {
                    c6994q5.r();
                }
                p506z0.H1.c(interfaceC5434a0D, cVar, c6994q5);
                p506z0.H1.c(j0T4, eVar, c6994q5);
                C1366x.f(iHashCode4, c6994q5, bVar, c6994q5, c0784a);
                p506z0.H1.c(iVarC4, dVar, c6994q5);
                C6529x3 c6529x3 = new C6529x3(((p036bc.a) c6994q5.y(e10)).f35623J, ((p036bc.a) c6994q5.y(e10)).w, ((p036bc.a) c6994q5.y(e10)).w, ((p036bc.a) c6994q5.y(e10)).w);
                c6994q5.P(-215222170);
                if (z11) {
                    r10 = 0;
                    f10 = 0;
                } else {
                    r10 = 0;
                    f10 = E1.M.f(c6994q5, R.dimen.padding_8);
                }
                float f12 = f10;
                c6994q5.Y(r10);
                c6994q5.P(-215211195);
                float f13 = z12 ? (float) r10 : E1.M.f(c6994q5, R.dimen.padding_8);
                c6994q5.Y(r10);
                C6543z3.a(zEquals, S.O0.j(aVar5, 0.0f, f12, 0.0f, f13, 5), false, c6529x3, c6994q5, 48, 40);
                c6994q5.Y(true);
                c6994q5.Y(true);
                selections = list;
                selected = serializable;
                onSelect = lVar;
                z10 = true;
                i13 = i14;
                i12 = i15;
                it = it2;
                aVar2 = aVar6;
                f11 = 0.0f;
                aVar = aVar5;
                i11 = 2;
                c6994q2 = c6994q5;
            }
            c6994q2.Y(false);
            c6994q2.Y(z10);
            c6994q = c6994q2;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2308w2(list, serializable, lVar, i10);
        }
    }
}
