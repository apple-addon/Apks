package E1;

/* JADX INFO: renamed from: E1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C1060t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3158a;

    public static String a(int i10) {
        if (i10 == -1) {
            return "Unspecified";
        }
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Characters";
        }
        if (i10 == 2) {
            return "Words";
        }
        return i10 == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1060t) {
            return this.f3158a == ((C1060t) obj).f3158a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3158a);
    }

    public final String toString() {
        return a(this.f3158a);
    }
}
