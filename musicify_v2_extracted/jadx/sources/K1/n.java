package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f9887c = new n(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f9888d = new n(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9890b;

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9891a;

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f9891a == ((a) obj).f9891a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f9891a);
        }

        public final String toString() {
            int i10 = this.f9891a;
            if (i10 == 1) {
                return "Linearity.Linear";
            }
            if (i10 == 2) {
                return "Linearity.FontHinting";
            }
            return i10 == 3 ? "Linearity.None" : "Invalid";
        }
    }

    public n(int i10, boolean z10) {
        this.f9889a = i10;
        this.f9890b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f9889a == nVar.f9889a && this.f9890b == nVar.f9890b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9890b) + (Integer.hashCode(this.f9889a) * 31);
    }

    public final String toString() {
        if (equals(f9887c)) {
            return "TextMotion.Static";
        }
        return equals(f9888d) ? "TextMotion.Animated" : "Invalid";
    }
}
