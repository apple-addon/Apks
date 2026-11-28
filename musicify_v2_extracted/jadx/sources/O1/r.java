package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14412a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static String b(long j10) {
        if (a(j10, 0L)) {
            return "Unspecified";
        }
        if (a(j10, 4294967296L)) {
            return "Sp";
        }
        return a(j10, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f14412a == ((r) obj).f14412a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14412a);
    }

    public final String toString() {
        return b(this.f14412a);
    }
}
