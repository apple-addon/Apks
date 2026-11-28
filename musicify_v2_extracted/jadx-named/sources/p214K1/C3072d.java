package p214K1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: K1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C3072d {

    /* JADX INFO: renamed from: a */
    public final int f9972a;

    /* JADX INFO: renamed from: a */
    public static String m4891a(int i10) {
        if (i10 == 1) {
            return "Hyphens.None";
        }
        if (i10 == 2) {
            return "Hyphens.Auto";
        }
        return i10 == 0 ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3072d) {
            return this.f9972a == ((C3072d) obj).f9972a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9972a);
    }

    public final String toString() {
        return m4891a(this.f9972a);
    }
}
