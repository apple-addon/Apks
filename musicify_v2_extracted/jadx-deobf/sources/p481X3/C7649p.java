package p481X3;

import android.util.Range;
import com.google.android.exoplayer2.C16311C;
import p112F3.C1255m;

/* JADX INFO: renamed from: X3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7649p {

    /* JADX INFO: renamed from: a */
    public long f26088a;

    /* JADX INFO: renamed from: b */
    public long f26089b;

    /* JADX INFO: renamed from: c */
    public double f26090c;

    /* JADX INFO: renamed from: d */
    public Range<Double> f26091d;

    public C7649p() {
        Range<Double> range = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) 1.0f)));
        this.f26091d = range;
        this.f26090c = ((Double) range.getUpper()).doubleValue();
        this.f26088a = C16311C.TIME_UNSET;
        this.f26089b = C16311C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX INFO: renamed from: a */
    public final void m10180a(long j10, long j11) {
        double dDoubleValue;
        C1255m.m2200n(j10 != C16311C.TIME_UNSET);
        C1255m.m2200n(j11 != C16311C.TIME_UNSET);
        long j12 = this.f26088a;
        if (j12 != C16311C.TIME_UNSET) {
            long j13 = this.f26089b;
            if (j13 == C16311C.TIME_UNSET || j10 == j12) {
                dDoubleValue = ((Double) this.f26091d.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j11 - j13) / (j10 - j12);
            }
        } else {
            dDoubleValue = ((Double) this.f26091d.getUpper()).doubleValue();
        }
        this.f26090c = (((Double) this.f26091d.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d) + (this.f26090c * 0.800000011920929d);
        this.f26088a = j10;
        this.f26089b = j11;
    }

    /* JADX INFO: renamed from: b */
    public final void m10181b() {
        this.f26090c = ((Double) this.f26091d.getUpper()).doubleValue();
        this.f26088a = C16311C.TIME_UNSET;
        this.f26089b = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: c */
    public final void m10182c(float f10) {
        C1255m.m2200n(f10 > 0.0f);
        this.f26091d = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        m10181b();
    }
}
