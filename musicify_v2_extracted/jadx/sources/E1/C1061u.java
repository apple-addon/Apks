package E1;

/* JADX INFO: renamed from: E1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C1061u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3159a;

    public static String a(int i10) {
        if (i10 == 0) {
            return "Unspecified";
        }
        if (i10 == 1) {
            return "Text";
        }
        if (i10 == 2) {
            return "Ascii";
        }
        if (i10 == 3) {
            return "Number";
        }
        if (i10 == 4) {
            return "Phone";
        }
        if (i10 == 5) {
            return "Uri";
        }
        if (i10 == 6) {
            return "Email";
        }
        if (i10 == 7) {
            return "Password";
        }
        if (i10 == 8) {
            return "NumberPassword";
        }
        return i10 == 9 ? "Decimal" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1061u) {
            return this.f3159a == ((C1061u) obj).f3159a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3159a);
    }

    public final String toString() {
        return a(this.f3159a);
    }
}
