package p506z0;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z0.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6963d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f86005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f86006b;

    public C6963d0(Comparable comparable, Object obj) {
        this.f86005a = comparable;
        this.f86006b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6963d0)) {
            return false;
        }
        C6963d0 c6963d0 = (C6963d0) obj;
        return this.f86005a.equals(c6963d0.f86005a) && l.c(this.f86006b, c6963d0.f86006b);
    }

    public final int hashCode() {
        int iHashCode;
        Comparable comparable = this.f86005a;
        int iOrdinal = (comparable instanceof Enum ? ((Enum) comparable).ordinal() : comparable.hashCode()) * 31;
        Object obj = this.f86006b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iOrdinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f86005a + ", right=" + this.f86006b + ')';
    }
}
