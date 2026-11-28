package Ri;

import Ei.a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f18428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2042v f18429b;

    public r(a0 a0Var, C2042v c2042v) {
        this.f18428a = a0Var;
        this.f18429b = c2042v;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p087dj.f accessorName = (p087dj.f) obj;
        kotlin.jvm.internal.l.g(accessorName, "accessorName");
        a0 a0Var = this.f18428a;
        if (kotlin.jvm.internal.l.c(a0Var.getName(), accessorName)) {
            return Bd.c.l(a0Var);
        }
        C2042v c2042v = this.f18429b;
        return p042bi.v.u0(c2042v.O(accessorName), c2042v.N(accessorName));
    }
}
