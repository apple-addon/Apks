package p089E1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: E1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0981p {

    /* JADX INFO: renamed from: a */
    public final int f3151a;

    /* JADX INFO: renamed from: a */
    public static String m1698a(int i10) {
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
        if (obj instanceof C0981p) {
            return this.f3151a == ((C0981p) obj).f3151a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3151a);
    }

    public final String toString() {
        return m1698a(this.f3151a);
    }
}
