package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14398a;

    public static String a(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) f.g(Float.intBitsToFloat((int) (j10 >> 32)))) + ", " + ((Object) f.g(Float.intBitsToFloat((int) (j10 & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f14398a == ((g) obj).f14398a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14398a);
    }

    public final String toString() {
        return a(this.f14398a);
    }
}
