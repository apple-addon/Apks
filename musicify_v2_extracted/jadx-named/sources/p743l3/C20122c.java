package p743l3;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: l3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C20122c {

    /* JADX INFO: renamed from: a */
    public final int f65033a;

    public final boolean equals(Object obj) {
        if (obj instanceof C20122c) {
            return this.f65033a == ((C20122c) obj).f65033a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65033a);
    }

    public final String toString() {
        int i10 = this.f65033a;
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
            return "Start";
        }
        return i10 == 5 ? "End" : "Invalid";
    }
}
