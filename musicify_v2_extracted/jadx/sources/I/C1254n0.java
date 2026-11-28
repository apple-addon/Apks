package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1254n0<V extends AbstractC1262s> implements j1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1<V> f6808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6809b;

    public C1254n0(j1<V> j1Var, long j10) {
        this.f6808a = j1Var;
        this.f6809b = j10;
    }

    @Override // I.j1
    public final boolean a() {
        return this.f6808a.a();
    }

    @Override // I.j1
    public final long b(V v9, V v10, V v11) {
        return this.f6808a.b(v9, v10, v11) + this.f6809b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1254n0)) {
            return false;
        }
        C1254n0 c1254n0 = (C1254n0) obj;
        return c1254n0.f6809b == this.f6809b && kotlin.jvm.internal.l.c(c1254n0.f6808a, this.f6808a);
    }

    @Override // I.j1
    public final V h(long j10, V v9, V v10, V v11) {
        long j11 = this.f6809b;
        return j10 < j11 ? v9 : (V) this.f6808a.h(j10 - j11, v9, v10, v11);
    }

    public final int hashCode() {
        return Long.hashCode(this.f6809b) + (this.f6808a.hashCode() * 31);
    }

    @Override // I.j1
    public final V i(long j10, V v9, V v10, V v11) {
        long j11 = this.f6809b;
        return j10 < j11 ? v11 : (V) this.f6808a.i(j10 - j11, v9, v10, v11);
    }
}
