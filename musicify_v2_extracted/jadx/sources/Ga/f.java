package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5244a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5245a;
    }

    public f() {
        this(false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f5244a == ((f) obj).f5244a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5244a);
    }

    public final String toString() {
        return "ViewControllerCmd(isStrictlyLibrary=" + this.f5244a + ")";
    }

    public f(boolean z10) {
        this.f5244a = z10;
    }
}
