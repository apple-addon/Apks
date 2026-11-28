package p438V0;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: V0.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C6970P {

    /* JADX INFO: renamed from: a */
    public final int f23498a;

    public final boolean equals(Object obj) {
        if (obj instanceof C6970P) {
            return this.f23498a == ((C6970P) obj).f23498a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23498a);
    }

    public final String toString() {
        int i10 = this.f23498a;
        if (i10 == 0) {
            return "Argb8888";
        }
        if (i10 == 1) {
            return "Alpha8";
        }
        if (i10 == 2) {
            return "Rgb565";
        }
        if (i10 == 3) {
            return "F16";
        }
        return i10 == 4 ? "Gpu" : "Unknown";
    }
}
