package p507z1;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f86239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f86240b;

    public D(C c10, B b10) {
        this.f86239a = c10;
        this.f86240b = b10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return l.c(this.f86240b, d10.f86240b) && l.c(this.f86239a, d10.f86239a);
    }

    public final int hashCode() {
        C c10 = this.f86239a;
        int iHashCode = (c10 != null ? c10.hashCode() : 0) * 31;
        B b10 = this.f86240b;
        return iHashCode + (b10 != null ? b10.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f86239a + ", paragraphSyle=" + this.f86240b + ')';
    }

    public D() {
        this(null, new B(0));
    }
}
