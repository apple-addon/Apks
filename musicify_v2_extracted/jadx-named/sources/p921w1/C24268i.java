package p921w1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: w1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C24268i {

    /* JADX INFO: renamed from: a */
    public final int f81964a;

    public final boolean equals(Object obj) {
        if (obj instanceof C24268i) {
            return this.f81964a == ((C24268i) obj).f81964a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81964a);
    }

    public final String toString() {
        int i10 = this.f81964a;
        if (i10 == 0) {
            return "Polite";
        }
        return i10 == 1 ? "Assertive" : "Unknown";
    }
}
