package U5;

/* JADX INFO: renamed from: U5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2433g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f22139b;

    public C2433g(String str, Long l) {
        this.f22138a = str;
        this.f22139b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2433g)) {
            return false;
        }
        C2433g c2433g = (C2433g) obj;
        return kotlin.jvm.internal.l.c(this.f22138a, c2433g.f22138a) && kotlin.jvm.internal.l.c(this.f22139b, c2433g.f22139b);
    }

    public final int hashCode() {
        int iHashCode = this.f22138a.hashCode() * 31;
        Long l = this.f22139b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f22138a + ", value=" + this.f22139b + ')';
    }
}
