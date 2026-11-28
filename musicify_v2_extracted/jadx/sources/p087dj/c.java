package p087dj;

import Gj.A;
import Gj.w;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f56896c = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f56897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f56898b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static c a(f shortName) {
            l.g(shortName, "shortName");
            String strE = shortName.e();
            l.f(strE, "asString(...)");
            return new c(new d(strE, c.f56896c.f56897a, shortName));
        }
    }

    public c(String fqName) {
        l.g(fqName, "fqName");
        this.f56897a = new d(this, fqName);
    }

    public final c a(f name) {
        l.g(name, "name");
        return new c(this.f56897a.a(name), this);
    }

    public final c b() {
        c cVar = this.f56898b;
        if (cVar != null) {
            return cVar;
        }
        d dVar = this.f56897a;
        if (dVar.c()) {
            throw new IllegalStateException("root");
        }
        d dVar2 = dVar.f56902c;
        if (dVar2 == null) {
            if (dVar.c()) {
                throw new IllegalStateException("root");
            }
            dVar.b();
            dVar2 = dVar.f56902c;
            l.d(dVar2);
        }
        c cVar2 = new c(dVar2);
        this.f56898b = cVar2;
        return cVar2;
    }

    public final boolean c(f segment) {
        l.g(segment, "segment");
        d dVar = this.f56897a;
        dVar.getClass();
        if (!dVar.c()) {
            String str = dVar.f56900a;
            int iN = A.N(str, '.', 0, 6);
            if (iN == -1) {
                iN = str.length();
            }
            int i10 = iN;
            String strE = segment.e();
            l.f(strE, "asString(...)");
            if (i10 == strE.length() && w.z(0, 0, i10, dVar.f56900a, strE, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return l.c(this.f56897a, ((c) obj).f56897a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f56897a.f56900a.hashCode();
    }

    public final String toString() {
        return this.f56897a.toString();
    }

    public c(d fqName) {
        l.g(fqName, "fqName");
        this.f56897a = fqName;
    }

    public c(d dVar, c cVar) {
        this.f56897a = dVar;
        this.f56898b = cVar;
    }
}
