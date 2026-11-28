package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9860a;

    public static String a(int i10) {
        if (i10 == 1) {
            return "Hyphens.None";
        }
        if (i10 == 2) {
            return "Hyphens.Auto";
        }
        return i10 == 0 ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f9860a == ((d) obj).f9860a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9860a);
    }

    public final String toString() {
        return a(this.f9860a);
    }
}
