package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9879a;

    public static String a(int i10) {
        if (i10 == 1) {
            return "Ltr";
        }
        if (i10 == 2) {
            return "Rtl";
        }
        if (i10 == 3) {
            return "Content";
        }
        if (i10 == 4) {
            return "ContentOrLtr";
        }
        if (i10 == 5) {
            return "ContentOrRtl";
        }
        return i10 == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f9879a == ((j) obj).f9879a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9879a);
    }

    public final String toString() {
        return a(this.f9879a);
    }
}
