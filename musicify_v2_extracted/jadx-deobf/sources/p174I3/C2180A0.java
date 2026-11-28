package p174I3;

import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: I3.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2180A0 {

    /* JADX INFO: renamed from: c */
    public static final C2180A0 f7033c;

    /* JADX INFO: renamed from: d */
    public static final C2180A0 f7034d;

    /* JADX INFO: renamed from: a */
    public final long f7035a;

    /* JADX INFO: renamed from: b */
    public final long f7036b;

    static {
        C2180A0 c2180a0 = new C2180A0(0L, 0L);
        new C2180A0(Long.MAX_VALUE, Long.MAX_VALUE);
        f7033c = new C2180A0(Long.MAX_VALUE, 0L);
        new C2180A0(0L, Long.MAX_VALUE);
        f7034d = c2180a0;
    }

    public C2180A0(long j10, long j11) {
        C1255m.m2200n(j10 >= 0);
        C1255m.m2200n(j11 >= 0);
        this.f7035a = j10;
        this.f7036b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public final long m3555a(long j10, long j11, long j12) {
        long j13 = this.f7035a;
        long j14 = this.f7036b;
        if (j13 == 0 && j14 == 0) {
            return j10;
        }
        int i10 = C0519d0.f1713a;
        long j15 = j10 - j13;
        long j16 = (((j13 ^ j10) > 0L ? 1 : ((j13 ^ j10) == 0L ? 0 : -1)) >= 0) | (((j10 ^ j15) > 0L ? 1 : ((j10 ^ j15) == 0L ? 0 : -1)) >= 0) ? j15 : ((j15 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j16 == Long.MIN_VALUE && j15 != Long.MIN_VALUE) || (j16 == Long.MAX_VALUE && j15 != Long.MAX_VALUE)) {
            j16 = Long.MIN_VALUE;
        }
        long jM982a = C0519d0.m982a(j10, j14);
        boolean z10 = j16 <= j11 && j11 <= jM982a;
        boolean z11 = j16 <= j12 && j12 <= jM982a;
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
        if (obj != null && C2180A0.class == obj.getClass()) {
            C2180A0 c2180a0 = (C2180A0) obj;
            if (this.f7035a == c2180a0.f7035a && this.f7036b == c2180a0.f7036b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f7035a) * 31) + ((int) this.f7036b);
    }
}
