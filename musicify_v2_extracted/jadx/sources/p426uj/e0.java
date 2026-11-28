package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e0 implements d0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return b() == d0Var.b() && c() == d0Var.c() && getType().equals(d0Var.getType());
    }

    public final int hashCode() {
        int iHashCode = c().hashCode();
        if (m0.m(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (b() ? 17 : getType().hashCode());
    }

    public final String toString() {
        if (b()) {
            return "*";
        }
        if (c() == p0.INVARIANT) {
            return getType().toString();
        }
        return c() + " " + getType();
    }
}
