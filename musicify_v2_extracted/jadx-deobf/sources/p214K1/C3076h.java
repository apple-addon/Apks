package p214K1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: K1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C3076h {

    /* JADX INFO: renamed from: a */
    public final int f9986a;

    /* JADX INFO: renamed from: a */
    public static String m4895a(int i10) {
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
        if (obj instanceof C3076h) {
            return this.f9986a == ((C3076h) obj).f9986a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9986a);
    }

    public final String toString() {
        return m4895a(this.f9986a);
    }
}
