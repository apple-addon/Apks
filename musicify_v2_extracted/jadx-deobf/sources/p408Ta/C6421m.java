package p408Ta;

import p438V0.C7006n;

/* JADX INFO: renamed from: Ta.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6421m {

    /* JADX INFO: renamed from: a */
    public final C7006n f21600a;

    public C6421m(C7006n c7006n) {
        this.f21600a = c7006n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6421m) && this.f21600a.equals(((C6421m) obj).f21600a);
    }

    public final int hashCode() {
        return this.f21600a.hashCode();
    }

    public final String toString() {
        return "GenerationBackgroundParams(blurEffect=" + this.f21600a + ")";
    }
}
