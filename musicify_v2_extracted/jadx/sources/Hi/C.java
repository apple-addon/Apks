package Hi;

import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6334b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f6333a = i10;
        this.f6334b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f6333a) {
            case 0:
                return (List) this.f6334b;
            default:
                p288nj.d kindFilter = p288nj.d.f66109m;
                p288nj.l.f66132a.getClass();
                p288nj.k kVar = p288nj.k.f66131a;
                Ri.L l = (Ri.L) this.f6334b;
                l.getClass();
                kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
                Mi.c cVar = Mi.c.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (kindFilter.a(p288nj.d.l)) {
                    for (p087dj.f fVar : l.h(kindFilter, kVar)) {
                        kVar.invoke(fVar);
                        B3.h.e(linkedHashSet, l.g(fVar, cVar));
                    }
                }
                boolean zA = kindFilter.a(p288nj.d.f66106i);
                List<p288nj.c> list = kindFilter.f66116a;
                if (zA && !list.contains(nj.c.a.f66097a)) {
                    for (p087dj.f fVar2 : l.i(kindFilter, kVar)) {
                        kVar.invoke(fVar2);
                        linkedHashSet.addAll(l.f(fVar2, cVar));
                    }
                }
                if (kindFilter.a(p288nj.d.f66107j) && !list.contains(nj.c.a.f66097a)) {
                    for (p087dj.f fVar3 : l.o(kindFilter)) {
                        kVar.invoke(fVar3);
                        linkedHashSet.addAll(l.b(fVar3, cVar));
                    }
                }
                return p042bi.v.M0(linkedHashSet);
        }
    }
}
