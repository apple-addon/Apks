package p507z1;

import p287ni.b;

/* JADX INFO: renamed from: z1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C7025m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86381a;

    public static String a(int i10) {
        if (i10 == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i10 == 1) {
            return "EmojiSupportMatch.None";
        }
        if (i10 == 2) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7025m) {
            return this.f86381a == ((C7025m) obj).f86381a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86381a);
    }

    public final String toString() {
        return a(this.f86381a);
    }
}
