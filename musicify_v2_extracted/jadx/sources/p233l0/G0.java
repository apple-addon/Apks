package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p1 f63046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p1 f63047b;

    public G0(p1 p1Var, p1 p1Var2) {
        this.f63046a = p1Var;
        this.f63047b = p1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return false;
        }
        G0 g10 = (G0) obj;
        return this.f63046a == g10.f63046a && this.f63047b == g10.f63047b;
    }

    public final int hashCode() {
        return this.f63047b.hashCode() + (this.f63046a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.f63046a + ", endAffinity=" + this.f63047b + ')';
    }
}
