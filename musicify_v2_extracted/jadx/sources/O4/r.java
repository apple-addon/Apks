package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N<Object> f14716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14719d;

    public r(N n10, boolean z10, Object obj, boolean z11) {
        if (!n10.f14687a && z10) {
            throw new IllegalArgumentException(n10.b().concat(" does not allow nullable values").toString());
        }
        if (!z10 && z11 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + n10.b() + " has null value but is not nullable.").toString());
        }
        this.f14716a = n10;
        this.f14717b = z10;
        this.f14719d = obj;
        this.f14718c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f14717b != rVar.f14717b || this.f14718c != rVar.f14718c || !kotlin.jvm.internal.l.c(this.f14716a, rVar.f14716a)) {
                return false;
            }
            Object obj2 = rVar.f14719d;
            Object obj3 = this.f14719d;
            if (obj3 != null) {
                return kotlin.jvm.internal.l.c(obj3, obj2);
            }
            if (obj2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f14716a.hashCode() * 31) + (this.f14717b ? 1 : 0)) * 31) + (this.f14718c ? 1 : 0)) * 31;
        Object obj = this.f14719d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(kotlin.jvm.internal.G.f62970a.b(r.class).i());
        sb2.append(" Type: " + this.f14716a);
        sb2.append(" Nullable: " + this.f14717b);
        if (this.f14718c) {
            sb2.append(" DefaultValue: " + this.f14719d);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
