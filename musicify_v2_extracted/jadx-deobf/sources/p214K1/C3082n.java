package p214K1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: K1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3082n {

    /* JADX INFO: renamed from: c */
    public static final C3082n f9999c = new C3082n(2, false);

    /* JADX INFO: renamed from: d */
    public static final C3082n f10000d = new C3082n(1, true);

    /* JADX INFO: renamed from: a */
    public final int f10001a;

    /* JADX INFO: renamed from: b */
    public final boolean f10002b;

    /* JADX INFO: renamed from: K1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f10003a;

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f10003a == ((a) obj).f10003a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f10003a);
        }

        public final String toString() {
            int i10 = this.f10003a;
            if (i10 == 1) {
                return "Linearity.Linear";
            }
            if (i10 == 2) {
                return "Linearity.FontHinting";
            }
            return i10 == 3 ? "Linearity.None" : "Invalid";
        }
    }

    public C3082n(int i10, boolean z10) {
        this.f10001a = i10;
        this.f10002b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3082n)) {
            return false;
        }
        C3082n c3082n = (C3082n) obj;
        return this.f10001a == c3082n.f10001a && this.f10002b == c3082n.f10002b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10002b) + (Integer.hashCode(this.f10001a) * 31);
    }

    public final String toString() {
        if (equals(f9999c)) {
            return "TextMotion.Static";
        }
        return equals(f10000d) ? "TextMotion.Animated" : "Invalid";
    }
}
