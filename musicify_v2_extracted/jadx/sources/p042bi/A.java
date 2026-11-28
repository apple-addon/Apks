package p042bi;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f36209b;

    public A(int i10, T t9) {
        this.f36208a = i10;
        this.f36209b = t9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return this.f36208a == a10.f36208a && l.c(this.f36209b, a10.f36209b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f36208a) * 31;
        T t9 = this.f36209b;
        return iHashCode + (t9 == null ? 0 : t9.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f36208a + ", value=" + this.f36209b + ')';
    }
}
