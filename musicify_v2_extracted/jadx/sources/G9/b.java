package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K6.a f5148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5149b;

    public b(K6.a errorType, String str) {
        kotlin.jvm.internal.l.g(errorType, "errorType");
        this.f5148a = errorType;
        this.f5149b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5148a == bVar.f5148a && kotlin.jvm.internal.l.c(this.f5149b, bVar.f5149b);
    }

    public final int hashCode() {
        int iHashCode = this.f5148a.hashCode() * 31;
        String str = this.f5149b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AnthemError(errorType=" + this.f5148a + ", errorDescription=" + this.f5149b + ")";
    }
}
