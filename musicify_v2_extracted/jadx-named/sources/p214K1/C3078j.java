package p214K1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: K1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C3078j {

    /* JADX INFO: renamed from: a */
    public final int f9991a;

    /* JADX INFO: renamed from: a */
    public static String m4896a(int i10) {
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
        if (obj instanceof C3078j) {
            return this.f9991a == ((C3078j) obj).f9991a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9991a);
    }

    public final String toString() {
        return m4896a(this.f9991a);
    }
}
