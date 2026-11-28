package Aj;

import Ei.C1087u;
import Ei.InterfaceC1072e;
import Ei.g0;
import Ei.n0;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.O;
import p426uj.W;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f524a = new m();

    @Override // Aj.f
    public final String a(Pi.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // Aj.f
    public final boolean b(Pi.e eVar) {
        H hB;
        n0 n0Var = eVar.g().get(1);
        Bi.r.b bVar = Bi.r.f1472d;
        kotlin.jvm.internal.l.d(n0Var);
        Ei.D dJ = p232kj.d.j(n0Var);
        bVar.getClass();
        InterfaceC1072e interfaceC1072eA = C1087u.a(dJ, Bi.s.a.f1510R);
        if (interfaceC1072eA == null) {
            hB = null;
        } else {
            W.f77019b.getClass();
            W w = W.f77020c;
            List<g0> parameters = interfaceC1072eA.i().getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            Object objZ0 = p042bi.v.z0(parameters);
            kotlin.jvm.internal.l.f(objZ0, "single(...)");
            hB = p426uj.C.b(w, interfaceC1072eA, Bd.c.l(new O((g0) objZ0)));
        }
        if (hB == null) {
            return false;
        }
        AbstractC6333z type = n0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return D1.c.r(hB, m0.g(type, false));
    }

    @Override // Aj.f
    public final String getDescription() {
        return "second parameter must be of type KProperty<*> or its supertype";
    }
}
