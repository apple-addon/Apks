package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23198a;

    public final boolean equals(Object obj) {
        if (obj instanceof P) {
            return this.f23198a == ((P) obj).f23198a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23198a);
    }

    public final String toString() {
        int i10 = this.f23198a;
        if (i10 == 0) {
            return "Argb8888";
        }
        if (i10 == 1) {
            return "Alpha8";
        }
        if (i10 == 2) {
            return "Rgb565";
        }
        if (i10 == 3) {
            return "F16";
        }
        return i10 == 4 ? "Gpu" : "Unknown";
    }
}
