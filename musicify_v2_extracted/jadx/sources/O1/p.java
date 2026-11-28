package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r[] f14408b = {new r(0), new r(4294967296L), new r(8589934592L)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f14409c = q.p(0, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14410a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static final long b(long j10) {
        return f14408b[(int) ((j10 & 1095216660480L) >>> 32)].f14412a;
    }

    public static final float c(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final boolean d(long j10) {
        return (j10 & 1095216660480L) == 4294967296L;
    }

    public static String e(long j10) {
        long jB = b(j10);
        if (r.a(jB, 0L)) {
            return "Unspecified";
        }
        if (r.a(jB, 4294967296L)) {
            return c(j10) + ".sp";
        }
        if (!r.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j10) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f14410a == ((p) obj).f14410a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14410a);
    }

    public final String toString() {
        return e(this.f14410a);
    }
}
