package Vi;

import Ei.InterfaceC1069b;
import Ei.g0;
import Ei.n0;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import p426uj.AbstractC6333z;
import p426uj.k0;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24278b;

    public /* synthetic */ U(Object obj, int i10) {
        this.f24277a = i10;
        this.f24278b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p426uj.d0 d0VarD;
        Object obj2 = this.f24278b;
        switch (this.f24277a) {
            case 0:
                InterfaceC1069b it = (InterfaceC1069b) obj;
                kotlin.jvm.internal.l.g(it, "it");
                AbstractC6333z type = it.g().get(((n0) obj2).getIndex()).getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                return type;
            default:
                uj.c0.a aVar = (uj.c0.a) obj;
                g0 typeParameter = aVar.f77041a;
                p426uj.c0 c0Var = (p426uj.c0) obj2;
                c0Var.getClass();
                Si.a aVar2 = aVar.f77042b;
                Set<g0> setB = aVar2.b();
                if (setB != null && setB.contains(typeParameter.a())) {
                    return c0Var.a(aVar2);
                }
                p426uj.H hM = typeParameter.m();
                kotlin.jvm.internal.l.f(hM, "getDefaultType(...)");
                LinkedHashSet<g0> linkedHashSet = new LinkedHashSet();
                D1.c.l(hM, hM, linkedHashSet, setB);
                int iN = p042bi.G.n(p042bi.p.A(linkedHashSet, 10));
                if (iN < 16) {
                    iN = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                for (g0 g0Var : linkedHashSet) {
                    if (setB == null || !setB.contains(g0Var)) {
                        aVar2.getClass();
                        kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
                        Set<g0> set = aVar2.f20659f;
                        d0VarD = c0Var.f77038a.d(g0Var, aVar2, c0Var, c0Var.b(g0Var, Si.a.a(aVar2, null, false, set != null ? p042bi.L.v(set, typeParameter) : G.b.m(typeParameter), null, 47)));
                    } else {
                        d0VarD = m0.k(g0Var, aVar2);
                    }
                    Pair pair = new Pair(g0Var.i(), d0VarD);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                uj.a0.a aVar3 = p426uj.a0.f77035b;
                k0 k0VarE = k0.e(new p426uj.Z(linkedHashMap));
                List<AbstractC6333z> upperBounds = typeParameter.getUpperBounds();
                kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
                p064ci.i iVarC = c0Var.c(k0VarE, upperBounds, aVar2);
                if (iVarC.f37345a.isEmpty()) {
                    return c0Var.a(aVar2);
                }
                if (iVarC.f37345a.f37327j == 1) {
                    return (AbstractC6333z) p042bi.v.y0(iVarC);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
    }
}
