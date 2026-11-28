package p721jk;

import bi.C10083v;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p803oi.InterfaceC21222a;
import p919vk.AbstractC23862c;

/* JADX INFO: renamed from: jk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19586g {

    /* JADX INFO: renamed from: c */
    public static final C19586g f62970c = new C19586g(C10083v.m14433R0(new ArrayList()), null);

    /* JADX INFO: renamed from: a */
    public final Set<a> f62971a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23862c f62972b;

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

    public C19586g(Set<a> set, AbstractC23862c abstractC23862c) {
        this.f62971a = set;
        this.f62972b = abstractC23862c;
    }

    /* JADX INFO: renamed from: a */
    public final void m25999a(String hostname, InterfaceC21222a<? extends List<? extends X509Certificate>> interfaceC21222a) {
        C19981l.m26525g(hostname, "hostname");
        Iterator<T> it = this.f62971a.iterator();
        if (it.hasNext()) {
            ((a) it.next()).getClass();
            C1732w.m2973E(null, "**.", false);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19586g)) {
            return false;
        }
        C19586g c19586g = (C19586g) obj;
        return C19981l.m26521c(c19586g.f62971a, this.f62971a) && C19981l.m26521c(c19586g.f62972b, this.f62972b);
    }

    public final int hashCode() {
        int iHashCode = (this.f62971a.hashCode() + 1517) * 41;
        AbstractC23862c abstractC23862c = this.f62972b;
        return iHashCode + (abstractC23862c != null ? abstractC23862c.hashCode() : 0);
    }
}
