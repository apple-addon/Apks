package p1002zj;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: zj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25944a<T> {

    /* JADX INFO: renamed from: a */
    public final T f89532a;

    /* JADX INFO: renamed from: b */
    public final T f89533b;

    public C25944a(T t9, T t10) {
        this.f89532a = t9;
        this.f89533b = t10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25944a)) {
            return false;
        }
        C25944a c25944a = (C25944a) obj;
        return C19981l.m26521c(this.f89532a, c25944a.f89532a) && C19981l.m26521c(this.f89533b, c25944a.f89533b);
    }

    public final int hashCode() {
        T t9 = this.f89532a;
        int iHashCode = (t9 == null ? 0 : t9.hashCode()) * 31;
        T t10 = this.f89533b;
        return iHashCode + (t10 != null ? t10.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f89532a + ", upper=" + this.f89533b + ')';
    }
}
