package T0;

/* JADX INFO: renamed from: T0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C2339g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20717a;

    public static String a(int i10) {
        if (i10 == 1) {
            return "Next";
        }
        if (i10 == 2) {
            return "Previous";
        }
        if (i10 == 3) {
            return "Left";
        }
        if (i10 == 4) {
            return "Right";
        }
        if (i10 == 5) {
            return "Up";
        }
        if (i10 == 6) {
            return "Down";
        }
        if (i10 == 7) {
            return "Enter";
        }
        return i10 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2339g) {
            return this.f20717a == ((C2339g) obj).f20717a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20717a);
    }

    public final String toString() {
        return a(this.f20717a);
    }
}
