package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2513a;

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f2513a == ((n) obj).f2513a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2513a);
    }

    public final String toString() {
        int i10 = this.f2513a;
        if (i10 == 0) {
            return "Normal";
        }
        return i10 == 1 ? "Italic" : "Invalid";
    }
}
