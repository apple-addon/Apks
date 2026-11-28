package p375s4;

import C3.d0;
import Z3.F;
import Z3.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f75224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f75225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f75226g;

    public h(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f75220a = j10;
        this.f75221b = i10;
        this.f75222c = j11;
        this.f75223d = i11;
        this.f75224e = j12;
        this.f75226g = jArr;
        this.f75225f = j12 != -1 ? j10 + j12 : -1L;
    }

    @Override // p375s4.f
    public final int b() {
        return this.f75223d;
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
        return this.f75225f;
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f75222c;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        double d10;
        double d11;
        boolean zIsSeekable = isSeekable();
        int i10 = this.f75221b;
        long j11 = this.f75220a;
        if (!zIsSeekable) {
            G g10 = new G(0L, j11 + ((long) i10));
            return new F.a(g10, g10);
        }
        long jK = d0.k(j10, 0L, this.f75222c);
        double d12 = (jK * 100.0d) / this.f75222c;
        double d13 = 0.0d;
        if (d12 <= 0.0d) {
            d10 = 256.0d;
        } else if (d12 >= 100.0d) {
            d10 = 256.0d;
            d13 = 256.0d;
        } else {
            int i11 = (int) d12;
            long[] jArr = this.f75226g;
            jArr.getClass();
            double d14 = jArr[i11];
            if (i11 == 99) {
                d10 = 256.0d;
                d11 = 256.0d;
            } else {
                d10 = 256.0d;
                d11 = jArr[i11 + 1];
            }
            d13 = ((d11 - d14) * (d12 - ((double) i11))) + d14;
        }
        long j12 = this.f75224e;
        G g11 = new G(jK, j11 + d0.k(Math.round((d13 / d10) * j12), i10, j12 - 1));
        return new F.a(g11, g11);
    }

    @Override // p375s4.f
    public final long getTimeUs(long j10) {
        long j11 = j10 - this.f75220a;
        if (!isSeekable() || j11 <= this.f75221b) {
            return 0L;
        }
        long[] jArr = this.f75226g;
        jArr.getClass();
        double d10 = (j11 * 256.0d) / this.f75224e;
        int iF = d0.f(jArr, (long) d10, true);
        long j12 = this.f75222c;
        long j13 = (((long) iF) * j12) / 100;
        long j14 = jArr[iF];
        int i10 = iF + 1;
        long j15 = (j12 * ((long) i10)) / 100;
        long j16 = iF == 99 ? 256L : jArr[i10];
        return Math.round((j14 == j16 ? 0.0d : (d10 - j14) / (j16 - j14)) * (j15 - j13)) + j13;
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return this.f75226g != null;
    }
}
