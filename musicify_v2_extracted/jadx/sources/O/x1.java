package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D0 f14313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14314b;

    public x1(long j10, D0 d10) {
        this.f14313a = d10;
        this.f14314b = j10;
    }

    public final long a(long j10, long j11, float f10) {
        long jF = U0.c.f(this.f14314b, U0.c.e(j10, j11));
        this.f14314b = jF;
        if ((this.f14313a == null ? U0.c.c(jF) : Math.abs(b(jF))) < f10) {
            return 9205357640488583168L;
        }
        if (this.f14313a == null) {
            long j12 = this.f14314b;
            float fC = U0.c.c(j12);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32)) / fC;
            return U0.c.e(this.f14314b, U0.c.g((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & 4294967295L)) / fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), f10));
        }
        float fB = b(this.f14314b) - (Math.signum(b(this.f14314b)) * f10);
        long j13 = this.f14314b;
        D0 d10 = this.f14313a;
        D0 d11 = D0.Horizontal;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (d10 == d11 ? j13 & 4294967295L : j13 >> 32));
        if (this.f14313a == d11) {
            return (((long) Float.floatToRawIntBits(fB)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        }
        return (((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
    }

    public final float b(long j10) {
        return Float.intBitsToFloat((int) (this.f14313a == D0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public /* synthetic */ x1(D0 d10) {
        this(0L, d10);
    }
}
