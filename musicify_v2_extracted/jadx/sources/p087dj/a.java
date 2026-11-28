package p087dj;

import Gj.w;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f56891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f56892b;

    static {
        f fVar = h.f56914f;
        c cVar = c.f56896c;
        c.a.a(fVar);
    }

    public a(c packageName, f fVar) {
        l.g(packageName, "packageName");
        this.f56891a = packageName;
        this.f56892b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f56891a, aVar.f56891a) && this.f56892b.equals(aVar.f56892b);
    }

    public final int hashCode() {
        return this.f56892b.hashCode() + ((this.f56891a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return w.C(this.f56891a.f56897a.f56900a, '.', '/') + "/" + this.f56892b;
    }
}
