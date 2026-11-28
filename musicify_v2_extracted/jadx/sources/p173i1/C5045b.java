package p173i1;

import J3.C1366x;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: i1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5045b implements InterfaceC5062t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59477b;

    public C5045b(int i10) {
        this.f59477b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C5045b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f59477b == ((C5045b) obj).f59477b;
    }

    public final int hashCode() {
        return this.f59477b;
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("AndroidPointerIcon(type="), this.f59477b, ')');
    }
}
