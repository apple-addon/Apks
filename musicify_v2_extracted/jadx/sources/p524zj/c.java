package p524zj;

import Bi.m;
import Ei.g0;
import P0.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.p;
import p042bi.v;
import p170hj.b;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.Y;
import p426uj.d0;
import p426uj.f0;
import p426uj.i0;
import p426uj.k0;
import p426uj.m0;
import p426uj.p0;
import vj.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87584a;

        static {
            int[] iArr = new int[p0.values().length];
            try {
                iArr[p0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87584a = iArr;
        }
    }

    public static final p524zj.a<AbstractC6333z> a(AbstractC6333z type) {
        e eVar;
        p0 p0VarB;
        e eVar2;
        l.g(type, "type");
        if (L0.a.n(type)) {
            p524zj.a<AbstractC6333z> aVarA = a(L0.a.r(type));
            p524zj.a<AbstractC6333z> aVarA2 = a(L0.a.x(type));
            return new p524zj.a<>(o.m(C.a(L0.a.r(aVarA.f87581a), L0.a.x(aVarA2.f87581a)), type), o.m(C.a(L0.a.r(aVarA.f87582b), L0.a.x(aVarA2.f87582b)), type));
        }
        Y yN0 = type.n0();
        if (type.n0() instanceof b) {
            l.e(yN0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            d0 d0VarC = ((b) yN0).c();
            AbstractC6333z type2 = d0VarC.getType();
            l.f(type2, "getType(...)");
            AbstractC6333z abstractC6333zH = m0.h(type2, type.I0());
            l.f(abstractC6333zH, "makeNullableIfNeeded(...)");
            int i10 = a.f87584a[d0VarC.c().ordinal()];
            if (i10 == 2) {
                return new p524zj.a<>(abstractC6333zH, D1.c.m(type).p());
            }
            if (i10 == 3) {
                AbstractC6333z abstractC6333zH2 = m0.h(D1.c.m(type).o(), type.I0());
                l.f(abstractC6333zH2, "makeNullableIfNeeded(...)");
                return new p524zj.a<>(abstractC6333zH2, abstractC6333zH);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + d0VarC);
        }
        if (type.y().isEmpty() || type.y().size() != yN0.getParameters().size()) {
            return new p524zj.a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<d0> listY = type.y();
        List<g0> parameters = yN0.getParameters();
        l.f(parameters, "getParameters(...)");
        Iterator it = v.U0(listY, parameters).iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        eVar = (e) it2.next();
                        eVar.getClass();
                    } while (d.f77903a.d(eVar.f87586b, eVar.f87587c));
                } else {
                    z10 = false;
                    break;
                }
                return new p524zj.a<>(z10 ? D1.c.m(type).o() : b(type, arrayList), b(type, arrayList2));
            }
            Pair pair = (Pair) it.next();
            d0 d0Var = (d0) pair.component1();
            g0 g0Var = (g0) pair.component2();
            l.d(g0Var);
            p0 p0VarB2 = g0Var.B();
            if (p0VarB2 == null) {
                k0.a(35);
                throw null;
            }
            if (d0Var == null) {
                k0.a(36);
                throw null;
            }
            k0 k0Var = k0.f77061b;
            if (d0Var.b()) {
                p0VarB = p0.OUT_VARIANCE;
                if (p0VarB == null) {
                    k0.a(37);
                    throw null;
                }
            } else {
                p0VarB = k0.b(p0VarB2, d0Var.c());
            }
            int i11 = a.f87584a[p0VarB.ordinal()];
            if (i11 == 1) {
                AbstractC6333z type3 = d0Var.getType();
                l.f(type3, "getType(...)");
                AbstractC6333z type4 = d0Var.getType();
                l.f(type4, "getType(...)");
                eVar2 = new e(g0Var, type3, type4);
            } else if (i11 == 2) {
                AbstractC6333z type5 = d0Var.getType();
                l.f(type5, "getType(...)");
                H hP = p232kj.d.e(g0Var).p();
                l.f(hP, "getNullableAnyType(...)");
                eVar2 = new e(g0Var, type5, hP);
            } else {
                if (i11 != 3) {
                    throw new n();
                }
                H hO = p232kj.d.e(g0Var).o();
                AbstractC6333z type6 = d0Var.getType();
                l.f(type6, "getType(...)");
                eVar2 = new e(g0Var, hO, type6);
            }
            if (d0Var.b()) {
                arrayList.add(eVar2);
                arrayList2.add(eVar2);
            } else {
                p524zj.a<AbstractC6333z> aVarA3 = a(eVar2.f87586b);
                AbstractC6333z abstractC6333z = aVarA3.f87581a;
                AbstractC6333z abstractC6333z2 = aVarA3.f87582b;
                p524zj.a<AbstractC6333z> aVarA4 = a(eVar2.f87587c);
                AbstractC6333z abstractC6333z3 = aVarA4.f87581a;
                AbstractC6333z abstractC6333z4 = aVarA4.f87582b;
                g0 g0Var2 = eVar2.f87585a;
                e eVar3 = new e(g0Var2, abstractC6333z2, abstractC6333z3);
                e eVar4 = new e(g0Var2, abstractC6333z, abstractC6333z4);
                arrayList.add(eVar3);
                arrayList2.add(eVar4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    public static final AbstractC6333z b(AbstractC6333z abstractC6333z, ArrayList arrayList) {
        f0 f0Var;
        abstractC6333z.y().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            eVar.getClass();
            vj.o oVar = d.f77903a;
            AbstractC6333z abstractC6333z2 = eVar.f87586b;
            AbstractC6333z abstractC6333z3 = eVar.f87587c;
            oVar.d(abstractC6333z2, abstractC6333z3);
            if (l.c(abstractC6333z2, abstractC6333z3)) {
                f0Var = new f0(abstractC6333z2);
            } else {
                g0 g0Var = eVar.f87585a;
                p0 p0VarB = g0Var.B();
                p0 p0Var = p0.IN_VARIANCE;
                if (p0VarB == p0Var) {
                    f0Var = new f0(abstractC6333z2);
                } else if (m.F(abstractC6333z2) && g0Var.B() != p0Var) {
                    p0 p0Var2 = p0.OUT_VARIANCE;
                    if (p0Var2 == g0Var.B()) {
                        p0Var2 = p0.INVARIANT;
                    }
                    f0Var = new f0(abstractC6333z3, p0Var2);
                } else {
                    if (abstractC6333z3 == null) {
                        m.a(140);
                        throw null;
                    }
                    if (m.y(abstractC6333z3) && abstractC6333z3.I0()) {
                        if (p0Var == g0Var.B()) {
                            p0Var = p0.INVARIANT;
                        }
                        f0Var = new f0(abstractC6333z2, p0Var);
                    } else {
                        p0 p0Var3 = p0.OUT_VARIANCE;
                        if (p0Var3 == g0Var.B()) {
                            p0Var3 = p0.INVARIANT;
                        }
                        f0Var = new f0(abstractC6333z3, p0Var3);
                    }
                }
            }
            arrayList2.add(f0Var);
        }
        return i0.c(abstractC6333z, arrayList2, null, 6);
    }
}
