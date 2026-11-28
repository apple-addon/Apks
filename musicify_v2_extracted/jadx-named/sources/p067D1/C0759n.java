package p067D1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: D1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0759n {

    /* JADX INFO: renamed from: a */
    public final int f2512a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0759n) {
            return this.f2512a == ((C0759n) obj).f2512a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2512a);
    }

    public final String toString() {
        int i10 = this.f2512a;
        if (i10 == 0) {
            return "Normal";
        }
        return i10 == 1 ? "Italic" : "Invalid";
    }
}
