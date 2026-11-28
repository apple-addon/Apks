package p446w0;

import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f77945a = C2558y.f23311i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A3) {
            return C2558y.c(this.f77945a, ((A3) obj).f77945a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f77945a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C2558y.i(this.f77945a)) + ", rippleAlpha=null)";
    }
}
