package p173i1;

import J3.C1366x;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59435a;

    public /* synthetic */ H(int i10) {
        this.f59435a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof H) {
            return this.f59435a == ((H) obj).f59435a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f59435a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("PointerKeyboardModifiers(packedValue="), this.f59435a, ')');
    }
}
