package p135g3;

import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58571a;

    public static String a(int i10) {
        return "ContentScale(value=" + i10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f58571a == ((m) obj).f58571a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f58571a);
    }

    public final String toString() {
        return a(this.f58571a);
    }
}
