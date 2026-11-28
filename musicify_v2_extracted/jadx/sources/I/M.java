package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M<T> implements InterfaceC1249l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A<T> f6629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC1242h0 f6630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6631c;

    public M() {
        throw null;
    }

    public M(A a10, EnumC1242h0 enumC1242h0, long j10) {
        this.f6629a = a10;
        this.f6630b = enumC1242h0;
        this.f6631c = j10;
    }

    @Override // I.InterfaceC1249l
    public final <V extends AbstractC1262s> j1<V> a(S0<T, V> s10) {
        return new r1(this.f6629a.a((S0) s10), this.f6630b, this.f6631c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof M) {
            M m10 = (M) obj;
            if (kotlin.jvm.internal.l.c(m10.f6629a, this.f6629a) && m10.f6630b == this.f6630b && m10.f6631c == this.f6631c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6631c) + ((this.f6630b.hashCode() + (this.f6629a.hashCode() * 31)) * 31);
    }
}
