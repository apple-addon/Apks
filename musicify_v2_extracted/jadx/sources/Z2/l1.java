package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0 f27811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E0 f27812b;

    public l1(E0 e10, E0 e11) {
        this.f27811a = e10;
        this.f27812b = e11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return this.f27811a == l1Var.f27811a && this.f27812b == l1Var.f27812b;
    }

    public final int hashCode() {
        return this.f27812b.hashCode() + (this.f27811a.hashCode() * 31);
    }

    public final String toString() {
        return "SizeSelector(width=" + this.f27811a + ", height=" + this.f27812b + ')';
    }
}
