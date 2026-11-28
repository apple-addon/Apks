package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14399a;

    public static long a(float f10, float f11, int i10, long j10) {
        if ((i10 & 1) != 0) {
            f10 = c(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = b(j10);
        }
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public static final float b(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final float c(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static String d(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) f.g(c(j10))) + " x " + ((Object) f.g(b(j10)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f14399a == ((h) obj).f14399a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14399a);
    }

    public final String toString() {
        return d(this.f14399a);
    }
}
