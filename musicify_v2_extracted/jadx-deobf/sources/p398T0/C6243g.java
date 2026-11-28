package p398T0;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: T0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C6243g {

    /* JADX INFO: renamed from: a */
    public final int f20979a;

    /* JADX INFO: renamed from: a */
    public static String m8548a(int i10) {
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
        if (obj instanceof C6243g) {
            return this.f20979a == ((C6243g) obj).f20979a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20979a);
    }

    public final String toString() {
        return m8548a(this.f20979a);
    }
}
