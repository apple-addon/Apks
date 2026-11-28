package p683i1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: i1.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C19047I {

    /* JADX INFO: renamed from: a */
    public final int f60998a;

    /* JADX INFO: renamed from: a */
    public static String m25261a(int i10) {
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
        if (obj instanceof C19047I) {
            return this.f60998a == ((C19047I) obj).f60998a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60998a);
    }

    public final String toString() {
        return m25261a(this.f60998a);
    }
}
