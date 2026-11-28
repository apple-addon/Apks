package p236l3;

import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63409a;

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f63409a == ((c) obj).f63409a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63409a);
    }

    public final String toString() {
        int i10 = this.f63409a;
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
