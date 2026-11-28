package p288nj;

import D1.v;
import Dj.d;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.a0;
import Hi.AbstractC1205d;
import Mi.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.x;
import p087dj.f;
import p408tj.c;
import p408tj.i;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f66124d = {G.f62970a.g(new x(g.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1205d f66125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f66126c;

    public g(c storageManager, AbstractC1205d abstractC1205d) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        this.f66125b = abstractC1205d;
        this.f66126c = new c.h(storageManager, new e(this, 0));
    }

    @Override // p288nj.m, p288nj.l
    public final Collection b(f name, Mi.c location) {
        Collection collection;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List list = (List) v.f(this.f66126c, f66124d[0]);
        if (list.isEmpty()) {
            collection = p042bi.x.f36258a;
        } else {
            d dVar = new d();
            for (Object obj : list) {
                if ((obj instanceof U) && kotlin.jvm.internal.l.c(((U) obj).getName(), name)) {
                    dVar.add(obj);
                }
            }
            collection = dVar;
        }
        return collection;
    }

    @Override // p288nj.m, p288nj.o
    public final Collection<InterfaceC1078k> d(d kindFilter, p308oi.l<? super f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        if (!kindFilter.a(d.f66110n.f66117b)) {
            return p042bi.x.f36258a;
        }
        return (List) v.f(this.f66126c, f66124d[0]);
    }

    @Override // p288nj.m, p288nj.l
    public final Collection<a0> f(f name, a location) {
        Collection<a0> collection;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List list = (List) v.f(this.f66126c, f66124d[0]);
        if (list.isEmpty()) {
            collection = p042bi.x.f36258a;
        } else {
            d dVar = new d();
            for (Object obj : list) {
                if ((obj instanceof a0) && kotlin.jvm.internal.l.c(((a0) obj).getName(), name)) {
                    dVar.add(obj);
                }
            }
            collection = dVar;
        }
        return collection;
    }

    public abstract List<InterfaceC1088v> h();
}
