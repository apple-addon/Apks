package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f23288b = C2551q.a(0.5f, 0.5f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f23289c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23290a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static final float b(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final float c(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static String d(long j10) {
        return "TransformOrigin(packedValue=" + j10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l0) {
            return this.f23290a == ((l0) obj).f23290a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23290a);
    }

    public final String toString() {
        return d(this.f23290a);
    }
}
