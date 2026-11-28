package p447w1;

import p287ni.b;

/* JADX INFO: renamed from: w1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C6554i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80139a;

    public final boolean equals(Object obj) {
        if (obj instanceof C6554i) {
            return this.f80139a == ((C6554i) obj).f80139a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f80139a);
    }

    public final String toString() {
        int i10 = this.f80139a;
        if (i10 == 0) {
            return "Polite";
        }
        return i10 == 1 ? "Assertive" : "Unknown";
    }
}
