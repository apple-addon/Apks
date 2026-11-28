package p293O;

import p419U0.C6543c;

/* JADX INFO: renamed from: O.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4265x1 {

    /* JADX INFO: renamed from: a */
    public EnumC4150D0 f14494a;

    /* JADX INFO: renamed from: b */
    public long f14495b;

    public C4265x1(long j10, EnumC4150D0 enumC4150D0) {
        this.f14494a = enumC4150D0;
        this.f14495b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final long m6426a(long j10, long j11, float f10) {
        long jM8816f = C6543c.m8816f(this.f14495b, C6543c.m8815e(j10, j11));
        this.f14495b = jM8816f;
        if ((this.f14494a == null ? C6543c.m8813c(jM8816f) : Math.abs(m6427b(jM8816f))) < f10) {
            return 9205357640488583168L;
        }
        if (this.f14494a == null) {
            long j12 = this.f14495b;
            float fM8813c = C6543c.m8813c(j12);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32)) / fM8813c;
            return C6543c.m8815e(this.f14495b, C6543c.m8817g((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & 4294967295L)) / fM8813c)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), f10));
        }
        float fM6427b = m6427b(this.f14495b) - (Math.signum(m6427b(this.f14495b)) * f10);
        long j13 = this.f14495b;
        EnumC4150D0 enumC4150D0 = this.f14494a;
        EnumC4150D0 enumC4150D1 = EnumC4150D0.Horizontal;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (enumC4150D0 == enumC4150D1 ? j13 & 4294967295L : j13 >> 32));
        if (this.f14494a == enumC4150D1) {
            return (((long) Float.floatToRawIntBits(fM6427b)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        }
        return (((long) Float.floatToRawIntBits(fM6427b)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
    }

    /* JADX INFO: renamed from: b */
    public final float m6427b(long j10) {
        return Float.intBitsToFloat((int) (this.f14494a == EnumC4150D0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public /* synthetic */ C4265x1(EnumC4150D0 enumC4150D0) {
        this(0L, enumC4150D0);
    }
}
