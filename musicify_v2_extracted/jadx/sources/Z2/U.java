package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U implements X2.s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27685a;

    public U(boolean z10) {
        this.f27685a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof U) && this.f27685a == ((U) obj).f27685a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27685a);
    }

    public final String toString() {
        return I8.a.a(new StringBuilder("EnabledModifier(enabled="), this.f27685a, ')');
    }
}
