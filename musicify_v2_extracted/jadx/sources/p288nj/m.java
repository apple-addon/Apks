package p288nj;

import Dj.b;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.a0;
import Mi.a;
import Mi.c;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.x;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m implements l {
    @Override // p288nj.l
    public Set<f> a() {
        Collection<InterfaceC1078k> collectionD = d(d.f66112p, b.f2976a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionD) {
            if (obj instanceof a0) {
                f name = ((a0) obj).getName();
                l.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p288nj.l
    public Collection b(f name, c location) {
        l.g(name, "name");
        l.g(location, "location");
        return x.f36258a;
    }

    @Override // p288nj.l
    public Set<f> c() {
        Collection<InterfaceC1078k> collectionD = d(d.f66113q, b.f2976a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionD) {
            if (obj instanceof a0) {
                f name = ((a0) obj).getName();
                l.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p288nj.o
    public Collection<InterfaceC1078k> d(d kindFilter, p308oi.l<? super f, Boolean> lVar) {
        l.g(kindFilter, "kindFilter");
        return x.f36258a;
    }

    @Override // p288nj.l
    public Set<f> e() {
        return null;
    }

    @Override // p288nj.l
    public Collection<? extends a0> f(f name, a location) {
        l.g(name, "name");
        l.g(location, "location");
        return x.f36258a;
    }

    @Override // p288nj.o
    public InterfaceC1075h g(f name, a location) {
        l.g(name, "name");
        l.g(location, "location");
        return null;
    }
}
