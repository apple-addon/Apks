package jk;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: jk.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5168g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C5168g f61377c = new C5168g(p042bi.v.R0(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<a> f61378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vk.c f61379b;

    /* JADX INFO: renamed from: jk.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            aVar.getClass();
            aVar.getClass();
            aVar.getClass();
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public C5168g(Set<a> set, vk.c cVar) {
        this.f61378a = set;
        this.f61379b = cVar;
    }

    public final void a(String hostname, p308oi.a<? extends List<? extends X509Certificate>> aVar) {
        kotlin.jvm.internal.l.g(hostname, "hostname");
        Iterator<T> it = this.f61378a.iterator();
        if (it.hasNext()) {
            ((a) it.next()).getClass();
            Gj.w.E(null, "**.", false);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5168g)) {
            return false;
        }
        C5168g c5168g = (C5168g) obj;
        return kotlin.jvm.internal.l.c(c5168g.f61378a, this.f61378a) && kotlin.jvm.internal.l.c(c5168g.f61379b, this.f61379b);
    }

    public final int hashCode() {
        int iHashCode = (this.f61378a.hashCode() + 1517) * 41;
        vk.c cVar = this.f61379b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }
}
