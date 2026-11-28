package p288nj;

import Dj.d;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1078k;
import Ei.a0;
import Mi.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.p;
import p042bi.v;
import p087dj.f;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends p288nj.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f66151b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static l a(String message, Collection types) {
            l bVar;
            l.g(message, "message");
            l.g(types, "types");
            Collection collection = types;
            ArrayList arrayList = new ArrayList(p.A(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC6333z) it.next()).l());
            }
            d dVarB = Cj.a.b(arrayList);
            int i10 = dVarB.f2978a;
            if (i10 != 0) {
                bVar = i10 != 1 ? new b(message, (l[]) dVarB.toArray(new l[0])) : (l) dVarB.get(0);
            } else {
                bVar = l.b.f66134b;
            }
            return dVarB.f2978a <= 1 ? bVar : new w(bVar);
        }
    }

    public w(l lVar) {
        this.f66151b = lVar;
    }

    @Override // p288nj.a, p288nj.l
    public final Collection b(f name, c location) {
        l.g(name, "name");
        l.g(location, "location");
        return p151gj.p.a(super.b(name, location), u.f66149a);
    }

    @Override // p288nj.a, p288nj.o
    public final Collection<InterfaceC1078k> d(d kindFilter, p308oi.l<? super f, Boolean> lVar) {
        l.g(kindFilter, "kindFilter");
        Collection<InterfaceC1078k> collectionD = super.d(kindFilter, lVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionD) {
            if (((InterfaceC1078k) obj) instanceof InterfaceC1068a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        l.e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return v.u0(list2, p151gj.p.a(list, v.f66150a));
    }

    @Override // p288nj.a, p288nj.l
    public final Collection<a0> f(f name, Mi.a location) {
        l.g(name, "name");
        l.g(location, "location");
        return p151gj.p.a(super.f(name, location), t.f66148a);
    }

    @Override // p288nj.a
    public final l i() {
        return this.f66151b;
    }
}
