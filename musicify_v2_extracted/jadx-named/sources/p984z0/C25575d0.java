package p984z0;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z0.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25575d0 {

    /* JADX INFO: renamed from: a */
    public final Comparable f87914a;

    /* JADX INFO: renamed from: b */
    public final Object f87915b;

    public C25575d0(Comparable comparable, Object obj) {
        this.f87914a = comparable;
        this.f87915b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25575d0)) {
            return false;
        }
        C25575d0 c25575d0 = (C25575d0) obj;
        return this.f87914a.equals(c25575d0.f87914a) && C19981l.m26521c(this.f87915b, c25575d0.f87915b);
    }

    public final int hashCode() {
        int iHashCode;
        Comparable comparable = this.f87914a;
        int iOrdinal = (comparable instanceof Enum ? ((Enum) comparable).ordinal() : comparable.hashCode()) * 31;
        Object obj = this.f87915b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iOrdinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f87914a + ", right=" + this.f87915b + ')';
    }
}
