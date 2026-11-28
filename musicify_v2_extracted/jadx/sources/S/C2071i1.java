package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/i1;", "Lo1/Y;", "LS/j1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2071i1 extends p291o1.Y<j1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<w1, t1> f18786a;

    public C2071i1(p308oi.l lVar, p1.G0.a aVar) {
        this.f18786a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        j1 j1Var = new j1(x1.f18891a);
        j1Var.f18790T = this.f18786a;
        return j1Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        j1 j1Var = (j1) cVar;
        p308oi.l<? super w1, ? extends t1> lVar = j1Var.f18790T;
        p308oi.l<w1, t1> lVar2 = this.f18786a;
        if (lVar != lVar2) {
            j1Var.f18790T = lVar2;
            w1 w1Var = j1Var.f18791U;
            if (w1Var != null) {
                t1 t1VarInvoke = lVar2.invoke(w1Var);
                if (kotlin.jvm.internal.l.c(t1VarInvoke, j1Var.f18803Q)) {
                    return;
                }
                j1Var.f18803Q = t1VarInvoke;
                j1Var.s2();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2071i1) {
            return this.f18786a == ((C2071i1) obj).f18786a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18786a.hashCode();
    }
}
