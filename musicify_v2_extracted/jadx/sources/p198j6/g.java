package p198j6;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f60224c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f60225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f60226b;

    static {
        a.b bVar = a.b.f60220a;
        f60224c = new g(bVar, bVar);
    }

    public g(a aVar, a aVar2) {
        this.f60225a = aVar;
        this.f60226b = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.c(this.f60225a, gVar.f60225a) && l.c(this.f60226b, gVar.f60226b);
    }

    public final int hashCode() {
        return this.f60226b.hashCode() + (this.f60225a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f60225a + ", height=" + this.f60226b + ')';
    }
}
