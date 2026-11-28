package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f1160c = new l0(new k0(0), false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<Integer> f1162b;

    public l0(p308oi.a aVar, boolean z10) {
        this.f1161a = z10;
        this.f1162b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f1161a == l0Var.f1161a && kotlin.jvm.internal.l.c(this.f1162b, l0Var.f1162b);
    }

    public final int hashCode() {
        return this.f1162b.hashCode() + (Boolean.hashCode(this.f1161a) * 31);
    }

    public final String toString() {
        return "FloatingElementColorScheme(isDark=" + this.f1161a + ", calculatedBackgroundColor=" + this.f1162b + ")";
    }
}
