package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f18581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t1 f18582b;

    public H(t1 t1Var, t1 t1Var2) {
        this.f18581a = t1Var;
        this.f18582b = t1Var2;
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        int iA = this.f18581a.a(cVar) - this.f18582b.a(cVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        int iB = this.f18581a.b(cVar, nVar) - this.f18582b.b(cVar, nVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        int iC = this.f18581a.c(cVar, nVar) - this.f18582b.c(cVar, nVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        int iD = this.f18581a.d(cVar) - this.f18582b.d(cVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return kotlin.jvm.internal.l.c(h3.f18581a, this.f18581a) && kotlin.jvm.internal.l.c(h3.f18582b, this.f18582b);
    }

    public final int hashCode() {
        return this.f18582b.hashCode() + (this.f18581a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f18581a + " - " + this.f18582b + ')';
    }
}
