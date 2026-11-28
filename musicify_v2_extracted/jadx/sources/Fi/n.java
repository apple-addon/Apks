package Fi;

import Fj.s;
import Fj.t;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<g> f4460a;

    /* JADX WARN: Multi-variable type inference failed */
    public n(List<? extends g> list) {
        this.f4460a = list;
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Iterator it = v.Q(this.f4460a).f36256b.iterator();
        while (it.hasNext()) {
            if (((g) it.next()).c0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // Fi.g
    public final boolean isEmpty() {
        List<g> list = this.f4460a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<b> iterator() {
        return new Fj.f.a(new Fj.f(v.Q(this.f4460a), m.f4459a, s.f4504a));
    }

    @Override // Fi.g
    public final b x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return (b) t.E(t.I(v.Q(this.f4460a), new l(fqName, 0)));
    }

    public n(g... gVarArr) {
        this.f4460a = p042bi.n.m0(gVarArr);
    }
}
