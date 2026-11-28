package p524zj;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f87581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f87582b;

    public a(T t9, T t10) {
        this.f87581a = t9;
        this.f87582b = t10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f87581a, aVar.f87581a) && l.c(this.f87582b, aVar.f87582b);
    }

    public final int hashCode() {
        T t9 = this.f87581a;
        int iHashCode = (t9 == null ? 0 : t9.hashCode()) * 31;
        T t10 = this.f87582b;
        return iHashCode + (t10 != null ? t10.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f87581a + ", upper=" + this.f87582b + ')';
    }
}
