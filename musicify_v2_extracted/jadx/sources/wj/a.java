package wj;

import Ei.B;
import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1079l;
import Ei.b0;
import Hi.C1216o;
import Hi.C1218q;
import java.util.List;
import p042bi.x;
import p426uj.g0;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends C1218q {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(p087dj.f fVar) {
        l lVar = l.f82361a;
        e eVar = l.f82362b;
        B b10 = B.OPEN;
        EnumC1073f enumC1073f = EnumC1073f.CLASS;
        List list = x.f36258a;
        b0.a aVar = b0.f3431a;
        super(eVar, fVar, b10, enumC1073f, list, p408tj.c.f76299e);
        C1216o c1216o = new C1216o(this, null, Fi.g.a.f4448a, true, InterfaceC1069b.a.DECLARATION, aVar);
        c1216o.Y0(list, C1084q.f3455d);
        g gVarB = l.b(h.SCOPE_FOR_ERROR_CLASS, c1216o.getName().f56905a, "");
        k kVar = k.ERROR_CLASS;
        c1216o.f6354g = new i(l.d(kVar, new String[0]), gVarB, kVar, list, false, new String[0]);
        U(gVarB, G.b.m(c1216o), c1216o);
    }

    @Override // Hi.AbstractC1205d, Ei.d0
    public final InterfaceC1079l b(k0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        return this;
    }

    @Override // Hi.AbstractC1205d, Hi.J
    public final p288nj.l o(g0 g0Var, vj.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return l.b(h.SCOPE_FOR_ERROR_CLASS, getName().f56905a, g0Var.toString());
    }

    @Override // Hi.C1218q
    public final String toString() {
        String strE = getName().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        return strE;
    }

    @Override // Hi.AbstractC1205d
    /* JADX INFO: renamed from: y */
    public final InterfaceC1072e b(k0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        return this;
    }
}
