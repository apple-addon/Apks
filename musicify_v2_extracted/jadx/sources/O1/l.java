package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14406a;

    public static boolean a(long j10, Object obj) {
        return (obj instanceof l) && j10 == ((l) obj).f14406a;
    }

    public static final boolean b(long j10, long j11) {
        return j10 == j11;
    }

    public static String c(long j10) {
        return ((int) (j10 >> 32)) + " x " + ((int) (j10 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        return a(this.f14406a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f14406a);
    }

    public final String toString() {
        return c(this.f14406a);
    }
}
