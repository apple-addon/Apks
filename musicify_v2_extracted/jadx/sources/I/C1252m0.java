package I;

/* JADX INFO: renamed from: I.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1252m0<T> implements InterfaceC1249l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f6797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6798b;

    public C1252m0(E e10, long j10) {
        this.f6797a = e10;
        this.f6798b = j10;
    }

    @Override // I.InterfaceC1249l
    public final <V extends AbstractC1262s> j1<V> a(S0<T, V> s10) {
        return new C1254n0(this.f6797a.a(s10), this.f6798b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1252m0)) {
            return false;
        }
        C1252m0 c1252m0 = (C1252m0) obj;
        return c1252m0.f6798b == this.f6798b && kotlin.jvm.internal.l.c(c1252m0.f6797a, this.f6797a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f6798b) + (this.f6797a.hashCode() * 31);
    }
}
