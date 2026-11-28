package p506z0;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F1<T> implements I1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f85870a;

    public F1(T t9) {
        this.f85870a = t9;
    }

    @Override // p506z0.I1
    public final T a(J0 j10) {
        return this.f85870a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F1) && l.c(this.f85870a, ((F1) obj).f85870a);
    }

    public final int hashCode() {
        T t9 = this.f85870a;
        if (t9 == null) {
            return 0;
        }
        return t9.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f85870a + ')';
    }
}
