package p506z0;

import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<T> implements I1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<D, T> f85895a;

    /* JADX WARN: Multi-variable type inference failed */
    public K(l<? super D, ? extends T> lVar) {
        this.f85895a = lVar;
    }

    @Override // p506z0.I1
    public final T a(J0 j10) {
        return this.f85895a.invoke(j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K) && kotlin.jvm.internal.l.c(this.f85895a, ((K) obj).f85895a);
    }

    public final int hashCode() {
        return this.f85895a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f85895a + ')';
    }
}
