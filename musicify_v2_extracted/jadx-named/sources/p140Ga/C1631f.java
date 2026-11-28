package p140Ga;

/* JADX INFO: renamed from: Ga.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1631f {

    /* JADX INFO: renamed from: a */
    public final boolean f5282a;

    /* JADX INFO: renamed from: Ga.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f5283a;
    }

    public C1631f() {
        this(false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1631f) && this.f5282a == ((C1631f) obj).f5282a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5282a);
    }

    public final String toString() {
        return "ViewControllerCmd(isStrictlyLibrary=" + this.f5282a + ")";
    }

    public C1631f(boolean z10) {
        this.f5282a = z10;
    }
}
