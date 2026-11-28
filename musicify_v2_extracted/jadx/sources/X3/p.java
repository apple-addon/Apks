package X3;

import android.util.Range;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f25743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Range<Double> f25744d;

    public p() {
        Range<Double> range = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) 1.0f)));
        this.f25744d = range;
        this.f25743c = ((Double) range.getUpper()).doubleValue();
        this.f25741a = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25742b = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public final void a(long j10, long j11) {
        double dDoubleValue;
        F3.m.n(j10 != com.google.android.exoplayer2.C.TIME_UNSET);
        F3.m.n(j11 != com.google.android.exoplayer2.C.TIME_UNSET);
        long j12 = this.f25741a;
        if (j12 != com.google.android.exoplayer2.C.TIME_UNSET) {
            long j13 = this.f25742b;
            if (j13 == com.google.android.exoplayer2.C.TIME_UNSET || j10 == j12) {
                dDoubleValue = ((Double) this.f25744d.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j11 - j13) / (j10 - j12);
            }
        } else {
            dDoubleValue = ((Double) this.f25744d.getUpper()).doubleValue();
        }
        this.f25743c = (((Double) this.f25744d.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d) + (this.f25743c * 0.800000011920929d);
        this.f25741a = j10;
        this.f25742b = j11;
    }

    public final void b() {
        this.f25743c = ((Double) this.f25744d.getUpper()).doubleValue();
        this.f25741a = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25742b = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final void c(float f10) {
        F3.m.n(f10 > 0.0f);
        this.f25744d = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        b();
    }
}
