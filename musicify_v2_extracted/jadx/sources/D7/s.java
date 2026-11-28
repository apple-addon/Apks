package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2744c;

    public s(String str, int i10) {
        this.f2742a = str;
        this.f2743b = i10;
        if (i10 != 0) {
            str = str + "#" + i10;
        }
        this.f2744c = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s) && kotlin.jvm.internal.l.c(((s) obj).f2744c, this.f2744c);
    }

    public final int hashCode() {
        return this.f2744c.hashCode();
    }

    public final String toString() {
        return this.f2744c;
    }
}
