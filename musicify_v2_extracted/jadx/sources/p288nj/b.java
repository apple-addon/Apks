package p288nj;

import Dj.d;
import Ei.A;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1078k;
import Ei.a0;
import Mi.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.s;
import p042bi.x;
import p042bi.z;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f66095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l[] f66096c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static l a(String debugName, Iterable iterable) {
            l.g(debugName, "debugName");
            d dVar = new d();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                if (lVar != l.b.f66134b) {
                    if (lVar instanceof b) {
                        s.E(dVar, ((b) lVar).f66096c);
                    } else {
                        dVar.add(lVar);
                    }
                }
            }
            int i10 = dVar.f2978a;
            if (i10 != 0) {
                return i10 != 1 ? new b(debugName, (l[]) dVar.toArray(new l[0])) : (l) dVar.get(0);
            }
            return l.b.f66134b;
        }
    }

    public b(String str, l[] lVarArr) {
        this.f66095b = str;
        this.f66096c = lVarArr;
    }

    @Override // p288nj.l
    public final Set<f> a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (l lVar : this.f66096c) {
            s.D(lVar.a(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p288nj.l
    public final Collection b(f name, c location) {
        l.g(name, "name");
        l.g(location, "location");
        l[] lVarArr = this.f66096c;
        int length = lVarArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return lVarArr[0].b(name, location);
        }
        Collection collectionA = null;
        for (l lVar : lVarArr) {
            collectionA = Cj.a.a(collectionA, lVar.b(name, location));
        }
        return collectionA == null ? z.f36260a : collectionA;
    }

    @Override // p288nj.l
    public final Set<f> c() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (l lVar : this.f66096c) {
            s.D(lVar.c(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p288nj.o
    public final Collection<InterfaceC1078k> d(d kindFilter, p308oi.l<? super f, Boolean> lVar) {
        l.g(kindFilter, "kindFilter");
        l[] lVarArr = this.f66096c;
        int length = lVarArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return lVarArr[0].d(kindFilter, lVar);
        }
        Collection<InterfaceC1078k> collectionA = null;
        for (l lVar2 : lVarArr) {
            collectionA = Cj.a.a(collectionA, lVar2.d(kindFilter, lVar));
        }
        return collectionA == null ? z.f36260a : collectionA;
    }

    @Override // p288nj.l
    public final Set<f> e() {
        return n.a(n.K(this.f66096c));
    }

    @Override // p288nj.l
    public final Collection<a0> f(f name, Mi.a location) {
        l.g(name, "name");
        l.g(location, "location");
        l[] lVarArr = this.f66096c;
        int length = lVarArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return lVarArr[0].f(name, location);
        }
        Collection<a0> collectionA = null;
        for (l lVar : lVarArr) {
            collectionA = Cj.a.a(collectionA, lVar.f(name, location));
        }
        return collectionA == null ? z.f36260a : collectionA;
    }

    @Override // p288nj.o
    public final InterfaceC1075h g(f name, Mi.a location) {
        l.g(name, "name");
        l.g(location, "location");
        InterfaceC1075h interfaceC1075h = null;
        for (l lVar : this.f66096c) {
            InterfaceC1075h interfaceC1075hG = lVar.g(name, location);
            if (interfaceC1075hG != null) {
                if (!(interfaceC1075hG instanceof InterfaceC1076i) || !((A) interfaceC1075hG).h0()) {
                    return interfaceC1075hG;
                }
                if (interfaceC1075h == null) {
                    interfaceC1075h = interfaceC1075hG;
                }
            }
        }
        return interfaceC1075h;
    }

    public final String toString() {
        return this.f66095b;
    }
}
