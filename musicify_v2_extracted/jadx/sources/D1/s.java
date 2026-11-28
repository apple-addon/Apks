package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E8.d f2525f;

    public s(E8.d dVar) {
        this.f2525f = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f2525f.equals(((s) obj).f2525f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2525f.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.f2525f + ')';
    }
}
