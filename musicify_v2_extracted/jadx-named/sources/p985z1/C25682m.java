package p985z1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: z1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C25682m {

    /* JADX INFO: renamed from: a */
    public final int f88299a;

    /* JADX INFO: renamed from: a */
    public static String m32030a(int i10) {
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
        if (obj instanceof C25682m) {
            return this.f88299a == ((C25682m) obj).f88299a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f88299a);
    }

    public final String toString() {
        return m32030a(this.f88299a);
    }
}
