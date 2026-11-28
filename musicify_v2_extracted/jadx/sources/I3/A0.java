package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A0 f6965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A0 f6966d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6968b;

    static {
        A0 a10 = new A0(0L, 0L);
        new A0(Long.MAX_VALUE, Long.MAX_VALUE);
        f6965c = new A0(Long.MAX_VALUE, 0L);
        new A0(0L, Long.MAX_VALUE);
        f6966d = a10;
    }

    public A0(long j10, long j11) {
        F3.m.n(j10 >= 0);
        F3.m.n(j11 >= 0);
        this.f6967a = j10;
        this.f6968b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[RETURN] */
    public final long a(long j10, long j11, long j12) {
        long j13 = this.f6967a;
        long j14 = this.f6968b;
        if (j13 == 0 && j14 == 0) {
            return j10;
        }
        int i10 = C3.d0.f1720a;
        long j15 = j10 - j13;
        long j16 = (((j13 ^ j10) > 0L ? 1 : ((j13 ^ j10) == 0L ? 0 : -1)) >= 0) | (((j10 ^ j15) > 0L ? 1 : ((j10 ^ j15) == 0L ? 0 : -1)) >= 0) ? j15 : ((j15 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j16 == Long.MIN_VALUE && j15 != Long.MIN_VALUE) || (j16 == Long.MAX_VALUE && j15 != Long.MAX_VALUE)) {
            j16 = Long.MIN_VALUE;
        }
        long jA = C3.d0.a(j10, j14);
        boolean z10 = j16 <= j11 && j11 <= jA;
        boolean z11 = j16 <= j12 && j12 <= jA;
        if (z10 && z11) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (!z10) {
            if (z11) {
                return j12;
            }
            return j16;
        }
        return j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && A0.class == obj.getClass()) {
            A0 a10 = (A0) obj;
            if (this.f6967a == a10.f6967a && this.f6968b == a10.f6968b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f6967a) * 31) + ((int) this.f6968b);
    }
}
