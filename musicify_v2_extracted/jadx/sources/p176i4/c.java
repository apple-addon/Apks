package p176i4;

import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59561a;

    public c(long j10) {
        this.f59561a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && c.class == obj.getClass() && this.f59561a == ((c) obj).f59561a;
    }

    public final int hashCode() {
        return Yf.c.b(this.f59561a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.f59561a;
    }
}
