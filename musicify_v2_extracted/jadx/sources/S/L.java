package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18610a;

    public L(int i10) {
        this.f18610a = i10;
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        return 0;
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        return 0;
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        return 0;
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        return this.f18610a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        l.getClass();
        return this.f18610a == l.f18610a;
    }

    public final int hashCode() {
        return this.f18610a * 961;
    }

    public final String toString() {
        return G8.m.b(this.f18610a, ", right=0, bottom=0)", new StringBuilder("Insets(left=0, top="));
    }
}
