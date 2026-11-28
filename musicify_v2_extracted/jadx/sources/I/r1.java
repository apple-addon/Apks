package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r1<V extends AbstractC1262s> implements j1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1<V> f6850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC1242h0 f6851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6853d;

    public r1(n1 n1Var, EnumC1242h0 enumC1242h0, long j10) {
        this.f6850a = n1Var;
        this.f6851b = enumC1242h0;
        this.f6852c = ((long) (n1Var.g() + n1Var.e())) * 1000000;
        this.f6853d = j10 * 1000000;
    }

    @Override // I.j1
    public final boolean a() {
        return true;
    }

    @Override // I.j1
    public final long b(V v9, V v10, V v11) {
        return Long.MAX_VALUE;
    }

    public final long c(long j10) {
        long j11 = this.f6853d;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long j13 = this.f6852c;
        long j14 = j12 / j13;
        return (this.f6851b == EnumC1242h0.Restart || j14 % ((long) 2) == 0) ? j12 - (j14 * j13) : ((j14 + 1) * j13) - j12;
    }

    public final V f(long j10, V v9, V v10, V v11) {
        long j11 = this.f6853d;
        long j12 = j10 + j11;
        long j13 = this.f6852c;
        return j12 > j13 ? this.f6850a.i(j13 - j11, v9, v11, v10) : v10;
    }

    @Override // I.j1
    public final V h(long j10, V v9, V v10, V v11) {
        return this.f6850a.h(c(j10), v9, v10, f(j10, v9, v11, v10));
    }

    @Override // I.j1
    public final V i(long j10, V v9, V v10, V v11) {
        return this.f6850a.i(c(j10), v9, v10, f(j10, v9, v11, v10));
    }
}
