package xk;

import H.C1151a;
import java.io.IOException;
import wk.C6716f;
import wk.I;
import wk.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f84148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f84150d;

    public e(I i10, long j10, boolean z10) {
        super(i10);
        this.f84148b = j10;
        this.f84149c = z10;
    }

    @Override // wk.n, wk.I
    public final long m0(C6716f sink, long j10) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        long j11 = this.f84150d;
        long j12 = this.f84148b;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f84149c) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long jM0 = super.m0(sink, j10);
        if (jM0 != -1) {
            this.f84150d += jM0;
        }
        long j14 = this.f84150d;
        if ((j14 >= j12 || jM0 != -1) && j14 <= j12) {
            return jM0;
        }
        if (jM0 > 0 && j14 > j12) {
            long j15 = sink.f82414b - (j14 - j12);
            C6716f c6716f = new C6716f();
            c6716f.f0(sink);
            sink.a0(c6716f, j15);
            c6716f.a();
        }
        StringBuilder sbG = C1151a.g(j12, "expected ", " bytes but got ");
        sbG.append(this.f84150d);
        throw new IOException(sbG.toString());
    }
}
