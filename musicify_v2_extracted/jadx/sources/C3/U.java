package C3;

import java.math.RoundingMode;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal<Long> f1697d = new ThreadLocal<>();

    public U(long j10) {
        f(j10);
    }

    public final synchronized long a(long j10) {
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        try {
            if (!e()) {
                long jLongValue = this.f1694a;
                if (jLongValue == 9223372036854775806L) {
                    Long l = this.f1697d.get();
                    l.getClass();
                    jLongValue = l.longValue();
                }
                this.f1695b = jLongValue - j10;
                notifyAll();
            }
            this.f1696c = j10;
            return j10 + this.f1695b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long b(long j10) {
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        try {
            long j11 = this.f1696c;
            if (j11 != com.google.android.exoplayer2.C.TIME_UNSET) {
                int i10 = d0.f1720a;
                long jV = d0.V(j11, 90000L, 1000000L, RoundingMode.DOWN);
                long j12 = (4294967296L + jV) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                long j14 = (j12 * 8589934592L) + j10;
                j10 = Math.abs(j13 - jV) < Math.abs(j14 - jV) ? j13 : j14;
            }
            long j15 = j10;
            int i11 = d0.f1720a;
            return a(d0.V(j15, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long c(long j10) {
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        try {
            long j11 = this.f1696c;
            if (j11 != com.google.android.exoplayer2.C.TIME_UNSET) {
                int i10 = d0.f1720a;
                long jV = d0.V(j11, 90000L, 1000000L, RoundingMode.DOWN);
                long j12 = jV / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 = j13 >= jV ? j13 : ((j12 + 1) * 8589934592L) + j10;
            }
            long j14 = j10;
            int i11 = d0.f1720a;
            return a(d0.V(j14, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long d() {
        long j10;
        j10 = this.f1694a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = com.google.android.exoplayer2.C.TIME_UNSET;
        }
        return j10;
    }

    public final synchronized boolean e() {
        return this.f1695b != com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final synchronized void f(long j10) {
        this.f1694a = j10;
        this.f1695b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f1696c = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final synchronized void g(long j10, boolean z10) throws InterruptedException, TimeoutException {
        try {
            F3.m.y(this.f1694a == 9223372036854775806L);
            if (e()) {
                return;
            }
            if (z10) {
                this.f1697d.set(Long.valueOf(j10));
            } else {
                while (!e()) {
                    wait();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
