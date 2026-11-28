package p375s4;

import C3.d0;
import Z3.F;
import Z3.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f75215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f75216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f75218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f75219e;

    public g(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.f75215a = jArr;
        this.f75216b = jArr2;
        this.f75217c = j10;
        this.f75218d = j12;
        this.f75219e = i10;
    }

    @Override // p375s4.f
    public final int b() {
        return this.f75219e;
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
        return this.f75218d;
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f75217c;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        long[] jArr = this.f75215a;
        int iF = d0.f(jArr, j10, true);
        long j11 = jArr[iF];
        long[] jArr2 = this.f75216b;
        G g10 = new G(j11, jArr2[iF]);
        if (j11 >= j10 || iF == jArr.length - 1) {
            return new F.a(g10, g10);
        }
        int i10 = iF + 1;
        return new F.a(g10, new G(jArr[i10], jArr2[i10]));
    }

    @Override // p375s4.f
    public final long getTimeUs(long j10) {
        return this.f75215a[d0.f(this.f75216b, j10, true)];
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return true;
    }
}
