package p920w0;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: w0.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C24230y1 {

    /* JADX INFO: renamed from: a */
    public final int f81813a;

    public final boolean equals(Object obj) {
        if (obj instanceof C24230y1) {
            return this.f81813a == ((C24230y1) obj).f81813a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81813a);
    }

    public final String toString() {
        int i10 = this.f81813a;
        if (i10 == 0) {
            return "Picker";
        }
        return i10 == 1 ? "Input" : "Unknown";
    }
}
