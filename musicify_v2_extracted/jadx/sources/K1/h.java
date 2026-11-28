package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9874a;

    public static String a(int i10) {
        if (i10 == 1) {
            return "Left";
        }
        if (i10 == 2) {
            return "Right";
        }
        if (i10 == 3) {
            return "Center";
        }
        if (i10 == 4) {
            return "Justify";
        }
        if (i10 == 5) {
            return "Start";
        }
        if (i10 == 6) {
            return "End";
        }
        return i10 == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f9874a == ((h) obj).f9874a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9874a);
    }

    public final String toString() {
        return a(this.f9874a);
    }
}
