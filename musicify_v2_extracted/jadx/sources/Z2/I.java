package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements X2.s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m3.b.a f27648a;

    public I(m3.b.a aVar) {
        this.f27648a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I) && this.f27648a.equals(((I) obj).f27648a);
    }

    public final int hashCode() {
        return this.f27648a.hashCode();
    }

    public final String toString() {
        return "CornerRadiusModifier(radius=" + this.f27648a + ')';
    }
}
