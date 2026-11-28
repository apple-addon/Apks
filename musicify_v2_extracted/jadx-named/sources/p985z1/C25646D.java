package p985z1;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z1.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25646D {

    /* JADX INFO: renamed from: a */
    public final C25645C f88154a;

    /* JADX INFO: renamed from: b */
    public final C25644B f88155b;

    public C25646D(C25645C c25645c, C25644B c25644b) {
        this.f88154a = c25645c;
        this.f88155b = c25644b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25646D)) {
            return false;
        }
        C25646D c25646d = (C25646D) obj;
        return C19981l.m26521c(this.f88155b, c25646d.f88155b) && C19981l.m26521c(this.f88154a, c25646d.f88154a);
    }

    public final int hashCode() {
        C25645C c25645c = this.f88154a;
        int iHashCode = (c25645c != null ? c25645c.hashCode() : 0) * 31;
        C25644B c25644b = this.f88155b;
        return iHashCode + (c25644b != null ? c25644b.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f88154a + ", paragraphSyle=" + this.f88155b + ')';
    }

    public C25646D() {
        this(null, new C25644B(0));
    }
}
