package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G0 f27750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27752c;

    public e1(G0 g10, boolean z10, boolean z11) {
        this.f27750a = g10;
        this.f27751b = z10;
        this.f27752c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f27750a == e1Var.f27750a && this.f27751b == e1Var.f27751b && this.f27752c == e1Var.f27752c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27752c) + F9.j.b(this.f27750a.hashCode() * 31, 31, this.f27751b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RowColumnChildSelector(type=");
        sb2.append(this.f27750a);
        sb2.append(", expandWidth=");
        sb2.append(this.f27751b);
        sb2.append(", expandHeight=");
        return I8.a.a(sb2, this.f27752c, ')');
    }
}
