package p506z0;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U<T> implements I1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC7000t0<T> f85926a;

    public U(InterfaceC7000t0<T> interfaceC7000t0) {
        this.f85926a = interfaceC7000t0;
    }

    @Override // p506z0.I1
    public final T a(J0 j10) {
        return this.f85926a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof U) && l.c(this.f85926a, ((U) obj).f85926a);
    }

    public final int hashCode() {
        return this.f85926a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f85926a + ')';
    }
}
