package p112f1;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57475a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f57475a == ((b) obj).f57475a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57475a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("IndirectPointerEventPrimaryDirectionalMotionAxis(value="), this.f57475a, ')');
    }
}
