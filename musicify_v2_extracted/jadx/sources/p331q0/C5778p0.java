package p331q0;

import V0.C2558y;

/* JADX INFO: renamed from: q0.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5778p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69254a = C2558y.f23311i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5778p0) {
            return C2558y.c(this.f69254a, ((C5778p0) obj).f69254a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f69254a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C2558y.i(this.f69254a)) + ", rippleAlpha=null)";
    }
}
