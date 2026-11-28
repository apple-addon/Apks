package Si;

import Bi.m;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ri.F;
import com.apple.android.music.library3.X0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.p;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.W;
import p426uj.Y;
import p426uj.c0;
import p426uj.d0;
import p426uj.f0;
import p426uj.g0;
import p426uj.l0;
import p426uj.p0;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f20672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f20673e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f20674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f20675c;

    static {
        l0 l0Var = l0.COMMON;
        f20672d = X0.h(l0Var, false, null, 5).c(b.FLEXIBLE_LOWER_BOUND);
        f20673e = X0.h(l0Var, false, null, 5).c(b.FLEXIBLE_UPPER_BOUND);
    }

    public g() {
        f fVar = new f();
        this.f20674b = fVar;
        this.f20675c = new c0(fVar);
    }

    @Override // p426uj.g0
    public final d0 d(AbstractC6333z abstractC6333z) {
        return new f0(h(abstractC6333z, new a(l0.COMMON, false, false, null, 62)));
    }

    public final Pair<H, Boolean> g(H h3, InterfaceC1072e interfaceC1072e, a aVar) {
        if (h3.n0().getParameters().isEmpty()) {
            return new Pair<>(h3, Boolean.FALSE);
        }
        if (m.z(h3)) {
            d0 d0Var = h3.y().get(0);
            p0 p0VarC = d0Var.c();
            AbstractC6333z type = d0Var.getType();
            l.f(type, "getType(...)");
            return new Pair<>(C.c(h3.U(), h3.n0(), Bd.c.l(new f0(h(type, aVar), p0VarC)), h3.I0(), null), Boolean.FALSE);
        }
        if (p133g1.c.l(h3)) {
            return new Pair<>(wj.l.c(k.ERROR_RAW_TYPE, h3.n0().toString()), Boolean.FALSE);
        }
        p288nj.l lVarK = interfaceC1072e.K(this);
        l.f(lVarK, "getMemberScope(...)");
        W wU = h3.U();
        Y yI = interfaceC1072e.i();
        l.f(yI, "getTypeConstructor(...)");
        List<Ei.g0> parameters = interfaceC1072e.i().getParameters();
        l.f(parameters, "getParameters(...)");
        List<Ei.g0> list = parameters;
        ArrayList arrayList = new ArrayList(p.A(list, 10));
        for (Ei.g0 g0Var : list) {
            l.d(g0Var);
            c0 c0Var = this.f20675c;
            arrayList.add(this.f20674b.d(g0Var, aVar, c0Var, c0Var.b(g0Var, aVar)));
        }
        return new Pair<>(C.e(wU, yI, arrayList, h3.I0(), lVarK, new F(interfaceC1072e, this, h3, aVar)), Boolean.TRUE);
    }

    public final AbstractC6333z h(AbstractC6333z abstractC6333z, a aVar) {
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD instanceof Ei.g0) {
            aVar.getClass();
            return h(this.f20675c.b((Ei.g0) interfaceC1075hD, a.a(aVar, null, true, null, null, 59)), aVar);
        }
        if (!(interfaceC1075hD instanceof InterfaceC1072e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC1075hD).toString());
        }
        InterfaceC1075h interfaceC1075hD2 = L0.a.x(abstractC6333z).n0().d();
        if (interfaceC1075hD2 instanceof InterfaceC1072e) {
            Pair<H, Boolean> pairG = g(L0.a.r(abstractC6333z), (InterfaceC1072e) interfaceC1075hD, f20672d);
            H hComponent1 = pairG.component1();
            boolean zBooleanValue = pairG.component2().booleanValue();
            Pair<H, Boolean> pairG2 = g(L0.a.x(abstractC6333z), (InterfaceC1072e) interfaceC1075hD2, f20673e);
            H hComponent2 = pairG2.component1();
            return (zBooleanValue || pairG2.component2().booleanValue()) ? new i(hComponent1, hComponent2) : C.a(hComponent1, hComponent2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC1075hD2 + "\" while for lower it's \"" + interfaceC1075hD + '\"').toString());
    }
}
