package p611e1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: e1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C18224a {

    /* JADX INFO: renamed from: a */
    public final int f58591a;

    public final boolean equals(Object obj) {
        if (obj instanceof C18224a) {
            return this.f58591a == ((C18224a) obj).f58591a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f58591a);
    }

    public final String toString() {
        int i10 = this.f58591a;
        if (i10 == 1) {
            return "Touch";
        }
        return i10 == 2 ? "Keyboard" : "Error";
    }
}
