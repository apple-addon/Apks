package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25208a;

    public O(int i10) {
        this.f25208a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O) {
            if (this.f25208a == ((O) obj).f25208a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25208a);
    }
}
