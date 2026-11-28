package Z3;

import C3.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f28122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28123b;

    public u(v vVar, long j10) {
        this.f28122a = vVar;
        this.f28123b = j10;
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f28122a.b();
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        v vVar = this.f28122a;
        vVar.f28134k.getClass();
        v.a aVar = vVar.f28134k;
        long[] jArr = aVar.f28135a;
        int iF = d0.f(jArr, d0.k((((long) vVar.f28128e) * j10) / 1000000, 0L, vVar.f28133j - 1), false);
        long j11 = iF == -1 ? 0L : jArr[iF];
        long[] jArr2 = aVar.f28136b;
        long j12 = iF != -1 ? jArr2[iF] : 0L;
        int i10 = vVar.f28128e;
        long j13 = (j11 * 1000000) / ((long) i10);
        long j14 = this.f28123b;
        G g10 = new G(j13, j12 + j14);
        if (j13 == j10 || iF == jArr.length - 1) {
            return new F.a(g10, g10);
        }
        int i11 = iF + 1;
        return new F.a(g10, new G((jArr[i11] * 1000000) / ((long) i10), j14 + jArr2[i11]));
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return true;
    }
}
