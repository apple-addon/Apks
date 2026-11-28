package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O2.e.a<T> f19221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f19222b;

    public N(O2.e.a key, Boolean bool) {
        kotlin.jvm.internal.l.g(key, "key");
        this.f19221a = key;
        this.f19222b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n10 = (N) obj;
        return kotlin.jvm.internal.l.c(this.f19221a, n10.f19221a) && this.f19222b.equals(n10.f19222b);
    }

    public final int hashCode() {
        return this.f19222b.hashCode() + (this.f19221a.f14422a.hashCode() * 31);
    }

    public final String toString() {
        return "PreferenceValue(key=" + this.f19221a + ", defaultValue=" + this.f19222b + ")";
    }
}
