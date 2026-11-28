package p089E1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: E1.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0985t {

    /* JADX INFO: renamed from: a */
    public final int f3163a;

    /* JADX INFO: renamed from: a */
    public static String m1706a(int i10) {
        if (i10 == -1) {
            return "Unspecified";
        }
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Characters";
        }
        if (i10 == 2) {
            return "Words";
        }
        return i10 == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0985t) {
            return this.f3163a == ((C0985t) obj).f3163a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3163a);
    }

    public final String toString() {
        return m1706a(this.f3163a);
    }
}
