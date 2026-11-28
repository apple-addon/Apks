package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f18796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t1 f18797b;

    public k1(t1 t1Var, t1 t1Var2) {
        this.f18796a = t1Var;
        this.f18797b = t1Var2;
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        return Math.max(this.f18796a.a(cVar), this.f18797b.a(cVar));
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        return Math.max(this.f18796a.b(cVar, nVar), this.f18797b.b(cVar, nVar));
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        return Math.max(this.f18796a.c(cVar, nVar), this.f18797b.c(cVar, nVar));
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        return Math.max(this.f18796a.d(cVar), this.f18797b.d(cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return kotlin.jvm.internal.l.c(k1Var.f18796a, this.f18796a) && kotlin.jvm.internal.l.c(k1Var.f18797b, this.f18797b);
    }

    public final int hashCode() {
        return (this.f18797b.hashCode() * 31) + this.f18796a.hashCode();
    }

    public final String toString() {
        return "(" + this.f18796a + " ∪ " + this.f18797b + ')';
    }
}
