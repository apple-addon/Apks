package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f26749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X5.g f26750c;

    public g(Object obj, m mVar, X5.g gVar) {
        this.f26748a = obj;
        this.f26749b = mVar;
        this.f26750c = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f26749b.b(this.f26748a, gVar.f26748a) && kotlin.jvm.internal.l.c(this.f26750c, gVar.f26750c);
    }

    public final int hashCode() {
        return this.f26750c.hashCode() + (this.f26749b.a(this.f26748a) * 31);
    }
}
