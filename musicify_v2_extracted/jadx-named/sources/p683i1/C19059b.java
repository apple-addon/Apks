package p683i1;

import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;

/* JADX INFO: renamed from: i1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19059b implements InterfaceC19077t {

    /* JADX INFO: renamed from: b */
    public final int f61039b;

    public C19059b(int i10) {
        this.f61039b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C19059b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f61039b == ((C19059b) obj).f61039b;
    }

    public final int hashCode() {
        return this.f61039b;
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("AndroidPointerIcon(type="), this.f61039b, ')');
    }
}
