package D3;

import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2546a;

    public c(int i10) {
        this.f2546a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f2546a == ((c) obj).f2546a;
    }

    public final int hashCode() {
        return this.f2546a;
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.f2546a;
    }
}
