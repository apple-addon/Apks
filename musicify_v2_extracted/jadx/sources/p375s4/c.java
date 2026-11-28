package p375s4;

import C3.d0;
import Z3.F;
import Z3.G;
import android.util.Pair;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f75186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f75187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75188c;

    public c(long j10, long[] jArr, long[] jArr2) {
        this.f75186a = jArr;
        this.f75187b = jArr2;
        this.f75188c = j10 == C.TIME_UNSET ? d0.N(jArr2[jArr2.length - 1]) : j10;
    }

    public static Pair<Long, Long> c(long j10, long[] jArr, long[] jArr2) {
        int iF = d0.f(jArr, j10, true);
        long j11 = jArr[iF];
        long j12 = jArr2[iF];
        int i10 = iF + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // p375s4.f
    public final int b() {
        return -2147483647;
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
        return -1L;
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f75188c;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        Pair<Long, Long> pairC = c(d0.e0(d0.k(j10, 0L, this.f75188c)), this.f75187b, this.f75186a);
        G g10 = new G(d0.N(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue());
        return new F.a(g10, g10);
    }

    @Override // p375s4.f
    public final long getTimeUs(long j10) {
        return d0.N(((Long) c(j10, this.f75186a, this.f75187b).second).longValue());
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return true;
    }
}
