package p630f1;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C18355b {

    /* JADX INFO: renamed from: a */
    public final int f58996a;

    public final boolean equals(Object obj) {
        if (obj instanceof C18355b) {
            return this.f58996a == ((C18355b) obj).f58996a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f58996a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("IndirectPointerEventPrimaryDirectionalMotionAxis(value="), this.f58996a, ')');
    }
}
