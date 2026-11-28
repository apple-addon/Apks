package Ta;

import V0.C2548n;

/* JADX INFO: renamed from: Ta.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2388m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2548n f21335a;

    public C2388m(C2548n c2548n) {
        this.f21335a = c2548n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2388m) && this.f21335a.equals(((C2388m) obj).f21335a);
    }

    public final int hashCode() {
        return this.f21335a.hashCode();
    }

    public final String toString() {
        return "GenerationBackgroundParams(blurEffect=" + this.f21335a + ")";
    }
}
