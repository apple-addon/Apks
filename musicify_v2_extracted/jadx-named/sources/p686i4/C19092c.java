package p686i4;

import p512Yf.C7993c;
import p987z3.C25747z;

/* JADX INFO: renamed from: i4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19092c implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final long f61124a;

    public C19092c(long j10) {
        this.f61124a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C19092c.class == obj.getClass() && this.f61124a == ((C19092c) obj).f61124a;
    }

    public final int hashCode() {
        return C7993c.m10457b(this.f61124a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.f61124a;
    }
}
