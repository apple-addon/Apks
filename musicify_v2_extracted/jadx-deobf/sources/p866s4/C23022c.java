package p866s4;

import android.util.Pair;
import com.google.android.exoplayer2.C16311C;
import p047C3.C0519d0;
import p521Z3.C8177G;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: s4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23022c implements InterfaceC23025f {

    /* JADX INFO: renamed from: a */
    public final long[] f76913a;

    /* JADX INFO: renamed from: b */
    public final long[] f76914b;

    /* JADX INFO: renamed from: c */
    public final long f76915c;

    public C23022c(long j10, long[] jArr, long[] jArr2) {
        this.f76913a = jArr;
        this.f76914b = jArr2;
        this.f76915c = j10 == C16311C.TIME_UNSET ? C0519d0.m969N(jArr2[jArr2.length - 1]) : j10;
    }

    /* JADX INFO: renamed from: c */
    public static Pair<Long, Long> m29352c(long j10, long[] jArr, long[] jArr2) {
        int iM992f = C0519d0.m992f(jArr, j10, true);
        long j11 = jArr[iM992f];
        long j12 = jArr2[iM992f];
        int i10 = iM992f + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // p866s4.InterfaceC23025f
    /* JADX INFO: renamed from: b */
    public final int mo29351b() {
        return -2147483647;
    }

    @Override // p866s4.InterfaceC23025f
    public final long getDataEndPosition() {
        return -1L;
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f76915c;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        Pair<Long, Long> pairM29352c = m29352c(C0519d0.m991e0(C0519d0.m997k(j10, 0L, this.f76915c)), this.f76914b, this.f76913a);
        C8177G c8177g = new C8177G(C0519d0.m969N(((Long) pairM29352c.first).longValue()), ((Long) pairM29352c.second).longValue());
        return new InterfaceC8176F.a(c8177g, c8177g);
    }

    @Override // p866s4.InterfaceC23025f
    public final long getTimeUs(long j10) {
        return C0519d0.m969N(((Long) m29352c(j10, this.f76913a, this.f76914b).second).longValue());
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return true;
    }
}
