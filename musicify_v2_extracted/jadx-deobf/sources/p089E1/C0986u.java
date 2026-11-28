package p089E1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: E1.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0986u {

    /* JADX INFO: renamed from: a */
    public final int f3164a;

    /* JADX INFO: renamed from: a */
    public static String m1707a(int i10) {
        if (i10 == 0) {
            return "Unspecified";
        }
        if (i10 == 1) {
            return "Text";
        }
        if (i10 == 2) {
            return "Ascii";
        }
        if (i10 == 3) {
            return "Number";
        }
        if (i10 == 4) {
            return "Phone";
        }
        if (i10 == 5) {
            return "Uri";
        }
        if (i10 == 6) {
            return "Email";
        }
        if (i10 == 7) {
            return "Password";
        }
        if (i10 == 8) {
            return "NumberPassword";
        }
        return i10 == 9 ? "Decimal" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0986u) {
            return this.f3164a == ((C0986u) obj).f3164a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3164a);
    }

    public final String toString() {
        return m1707a(this.f3164a);
    }
}
