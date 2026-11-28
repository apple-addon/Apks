package Z3;

import C3.C1006y;
import C3.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1006y f27957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1006y f27958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27959c;

    public C(long j10, long[] jArr, long[] jArr2) {
        F3.m.n(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f27957a = new C1006y(length);
            this.f27958b = new C1006y(length);
        } else {
            int i10 = length + 1;
            C1006y c1006y = new C1006y(i10);
            this.f27957a = c1006y;
            C1006y c1006y2 = new C1006y(i10);
            this.f27958b = c1006y2;
            c1006y.a(0L);
            c1006y2.a(0L);
        }
        this.f27957a.b(jArr);
        this.f27958b.b(jArr2);
        this.f27959c = j10;
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f27959c;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        C1006y c1006y = this.f27958b;
        if (c1006y.f1833a == 0) {
            G g10 = G.f27979c;
            return new F.a(g10, g10);
        }
        int iC = d0.c(c1006y, j10);
        long jC = c1006y.c(iC);
        C1006y c1006y2 = this.f27957a;
        G g11 = new G(jC, c1006y2.c(iC));
        if (jC == j10 || iC == c1006y.f1833a - 1) {
            return new F.a(g11, g11);
        }
        int i10 = iC + 1;
        return new F.a(g11, new G(c1006y.c(i10), c1006y2.c(i10)));
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return this.f27958b.f1833a > 0;
    }
}
