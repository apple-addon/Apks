package p683i1;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: i1.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C19046H {

    /* JADX INFO: renamed from: a */
    public final int f60997a;

    public /* synthetic */ C19046H(int i10) {
        this.f60997a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C19046H) {
            return this.f60997a == ((C19046H) obj).f60997a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60997a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("PointerKeyboardModifiers(packedValue="), this.f60997a, ')');
    }
}
