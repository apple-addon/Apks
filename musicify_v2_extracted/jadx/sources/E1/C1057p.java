package E1;

/* JADX INFO: renamed from: E1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C1057p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3146a;

    public static String a(int i10) {
        if (i10 == -1) {
            return "Unspecified";
        }
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Default";
        }
        if (i10 == 2) {
            return "Go";
        }
        if (i10 == 3) {
            return "Search";
        }
        if (i10 == 4) {
            return "Send";
        }
        if (i10 == 5) {
            return "Previous";
        }
        if (i10 == 6) {
            return "Next";
        }
        return i10 == 7 ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1057p) {
            return this.f3146a == ((C1057p) obj).f3146a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3146a);
    }

    public final String toString() {
        return a(this.f3146a);
    }
}
