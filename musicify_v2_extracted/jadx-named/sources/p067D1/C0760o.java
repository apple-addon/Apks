package p067D1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: D1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0760o {

    /* JADX INFO: renamed from: a */
    public final int f2513a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0760o) {
            return this.f2513a == ((C0760o) obj).f2513a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2513a);
    }

    public final String toString() {
        int i10 = this.f2513a;
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Weight";
        }
        if (i10 == 2) {
            return "Style";
        }
        return i10 == 65535 ? "All" : "Invalid";
    }
}
