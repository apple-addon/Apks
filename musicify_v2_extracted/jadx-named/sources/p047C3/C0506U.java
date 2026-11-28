package p047C3;

import com.google.android.exoplayer2.C16311C;
import java.math.RoundingMode;
import java.util.concurrent.TimeoutException;
import p112F3.C1255m;

/* JADX INFO: renamed from: C3.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0506U {

    /* JADX INFO: renamed from: a */
    public long f1687a;

    /* JADX INFO: renamed from: b */
    public long f1688b;

    /* JADX INFO: renamed from: c */
    public long f1689c;

    /* JADX INFO: renamed from: d */
    public final ThreadLocal<Long> f1690d = new ThreadLocal<>();

    public C0506U(long j10) {
        m934f(j10);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m929a(long j10) {
        if (j10 == C16311C.TIME_UNSET) {
            return C16311C.TIME_UNSET;
        }
        try {
            if (!m933e()) {
                long jLongValue = this.f1687a;
                if (jLongValue == 9223372036854775806L) {
                    Long l = this.f1690d.get();
                    l.getClass();
                    jLongValue = l.longValue();
                }
                this.f1688b = jLongValue - j10;
                notifyAll();
            }
            this.f1689c = j10;
            return j10 + this.f1688b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m930b(long j10) {
        if (j10 == C16311C.TIME_UNSET) {
            return C16311C.TIME_UNSET;
        }
        try {
            long j11 = this.f1689c;
            if (j11 != C16311C.TIME_UNSET) {
                int i10 = C0519d0.f1713a;
                long jM977V = C0519d0.m977V(j11, 90000L, 1000000L, RoundingMode.DOWN);
                long j12 = (4294967296L + jM977V) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                long j14 = (j12 * 8589934592L) + j10;
                j10 = Math.abs(j13 - jM977V) < Math.abs(j14 - jM977V) ? j13 : j14;
            }
            long j15 = j10;
            int i11 = C0519d0.f1713a;
            return m929a(C0519d0.m977V(j15, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized long m931c(long j10) {
        if (j10 == C16311C.TIME_UNSET) {
            return C16311C.TIME_UNSET;
        }
        try {
            long j11 = this.f1689c;
            if (j11 != C16311C.TIME_UNSET) {
                int i10 = C0519d0.f1713a;
                long jM977V = C0519d0.m977V(j11, 90000L, 1000000L, RoundingMode.DOWN);
                long j12 = jM977V / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 = j13 >= jM977V ? j13 : ((j12 + 1) * 8589934592L) + j10;
            }
            long j14 = j10;
            int i11 = C0519d0.f1713a;
            return m929a(C0519d0.m977V(j14, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized long m932d() {
        long j10;
        j10 = this.f1687a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = C16311C.TIME_UNSET;
        }
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m933e() {
        return this.f1688b != C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m934f(long j10) {
        this.f1687a = j10;
        this.f1688b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f1689c = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m935g(long j10, boolean z10) throws InterruptedException, TimeoutException {
        try {
            C1255m.m2211y(this.f1687a == 9223372036854775806L);
            if (m933e()) {
                return;
            }
            if (z10) {
                this.f1690d.set(Long.valueOf(j10));
            } else {
                while (!m933e()) {
                    wait();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
