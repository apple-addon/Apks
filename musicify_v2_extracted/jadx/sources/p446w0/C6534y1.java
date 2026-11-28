package p446w0;

import p287ni.b;

/* JADX INFO: renamed from: w0.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C6534y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79991a;

    public final boolean equals(Object obj) {
        if (obj instanceof C6534y1) {
            return this.f79991a == ((C6534y1) obj).f79991a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f79991a);
    }

    public final String toString() {
        int i10 = this.f79991a;
        if (i10 == 0) {
            return "Picker";
        }
        return i10 == 1 ? "Input" : "Unknown";
    }
}
