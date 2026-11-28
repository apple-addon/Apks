package p173i1;

import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59436a;

    public static String a(int i10) {
        if (i10 == 1) {
            return "Touch";
        }
        if (i10 == 2) {
            return "Mouse";
        }
        if (i10 != 3) {
            return i10 != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            return this.f59436a == ((I) obj).f59436a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f59436a);
    }

    public final String toString() {
        return a(this.f59436a);
    }
}
