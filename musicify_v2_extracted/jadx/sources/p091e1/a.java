package p091e1;

import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57078a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f57078a == ((a) obj).f57078a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57078a);
    }

    public final String toString() {
        int i10 = this.f57078a;
        if (i10 == 1) {
            return "Touch";
        }
        return i10 == 2 ? "Keyboard" : "Error";
    }
}
