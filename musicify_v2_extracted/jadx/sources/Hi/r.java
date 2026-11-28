package Hi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Ei.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Ei.J> f6532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6533b;

    /* JADX WARN: Multi-variable type inference failed */
    public r(List<? extends Ei.J> list, String debugName) {
        kotlin.jvm.internal.l.g(debugName, "debugName");
        this.f6532a = list;
        this.f6533b = debugName;
        list.size();
        p042bi.v.R0(list).size();
    }

    @Override // Ei.O
    public final boolean a(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        List<Ei.J> list = this.f6532a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!Ei.N.e((Ei.J) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // Ei.J
    @InterfaceC2824d
    public final List<Ei.I> b(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<Ei.J> it = this.f6532a.iterator();
        while (it.hasNext()) {
            Ei.N.c(it.next(), fqName, arrayList);
        }
        return p042bi.v.M0(arrayList);
    }

    @Override // Ei.O
    public final void c(p087dj.c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Iterator<Ei.J> it = this.f6532a.iterator();
        while (it.hasNext()) {
            Ei.N.c(it.next(), fqName, arrayList);
        }
    }

    @Override // Ei.J
    public final Collection<p087dj.c> s(p087dj.c fqName, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        HashSet hashSet = new HashSet();
        Iterator<Ei.J> it = this.f6532a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().s(fqName, lVar));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f6533b;
    }
}
