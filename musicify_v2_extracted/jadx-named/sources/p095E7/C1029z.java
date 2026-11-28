package p095E7;

import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0798d;

/* JADX INFO: renamed from: E7.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1029z {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0798d f3264a;

    public C1029z(InterfaceC0798d action) {
        C19981l.m26525g(action, "action");
        this.f3264a = action;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1029z) && C19981l.m26521c(this.f3264a, ((C1029z) obj).f3264a);
    }

    public final int hashCode() {
        return this.f3264a.hashCode();
    }

    public final String toString() {
        return "Mutate(action=" + this.f3264a + ")";
    }
}
