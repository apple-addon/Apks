package H4;

import C3.d0;
import Z3.F;
import Z3.G;
import java.math.RoundingMode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6129e;

    public f(d dVar, int i10, long j10, long j11) {
        this.f6125a = dVar;
        this.f6126b = i10;
        this.f6127c = j10;
        long j12 = (j11 - j10) / ((long) dVar.f6118c);
        this.f6128d = j12;
        this.f6129e = c(j12);
    }

    public final long c(long j10) {
        long j11 = j10 * ((long) this.f6126b);
        long j12 = this.f6125a.f6117b;
        int i10 = d0.f1720a;
        return d0.V(j11, 1000000L, j12, RoundingMode.DOWN);
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f6129e;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        d dVar = this.f6125a;
        long j11 = (((long) dVar.f6117b) * j10) / (((long) this.f6126b) * 1000000);
        long j12 = this.f6128d;
        long jK = d0.k(j11, 0L, j12 - 1);
        long j13 = ((long) dVar.f6118c) * jK;
        long j14 = this.f6127c;
        long jC = c(jK);
        G g10 = new G(jC, j13 + j14);
        if (jC >= j10 || jK == j12 - 1) {
            return new F.a(g10, g10);
        }
        long j15 = jK + 1;
        return new F.a(g10, new G(c(j15), (((long) dVar.f6118c) * j15) + j14));
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return true;
    }
}
