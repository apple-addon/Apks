package p288nj;

import Di.m;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.a0;
import Ei.d0;
import Ij.b;
import Mi.a;
import Mi.c;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.l;
import p020ai.t;
import p087dj.f;
import p426uj.g0;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f66144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f66145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f66146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f66147e;

    public s(l workerScope, k0 givenSubstitutor) {
        l.g(workerScope, "workerScope");
        l.g(givenSubstitutor, "givenSubstitutor");
        this.f66144b = workerScope;
        p020ai.l.b(new m(givenSubstitutor, 1));
        g0 g0VarG = givenSubstitutor.g();
        l.f(g0VarG, "getSubstitution(...)");
        this.f66145c = k0.e(b.j(g0VarG));
        this.f66147e = p020ai.l.b(new r(this, 0));
    }

    @Override // p288nj.l
    public final Set<f> a() {
        return this.f66144b.a();
    }

    @Override // p288nj.l
    public final Collection b(f name, c location) {
        l.g(name, "name");
        l.g(location, "location");
        return i(this.f66144b.b(name, location));
    }

    @Override // p288nj.l
    public final Set<f> c() {
        return this.f66144b.c();
    }

    @Override // p288nj.o
    public final Collection<InterfaceC1078k> d(d kindFilter, p308oi.l<? super f, Boolean> lVar) {
        l.g(kindFilter, "kindFilter");
        return (Collection) this.f66147e.getValue();
    }

    @Override // p288nj.l
    public final Set<f> e() {
        return this.f66144b.e();
    }

    @Override // p288nj.l
    public final Collection<? extends a0> f(f name, a location) {
        l.g(name, "name");
        l.g(location, "location");
        return i(this.f66144b.f(name, location));
    }

    @Override // p288nj.o
    public final InterfaceC1075h g(f name, a location) {
        l.g(name, "name");
        l.g(location, "location");
        InterfaceC1075h interfaceC1075hG = this.f66144b.g(name, location);
        if (interfaceC1075hG != null) {
            return (InterfaceC1075h) h(interfaceC1075hG);
        }
        return null;
    }

    public final <D extends InterfaceC1078k> D h(D d10) {
        k0 k0Var = this.f66145c;
        if (k0Var.f77062a.e()) {
            return d10;
        }
        if (this.f66146d == null) {
            this.f66146d = new HashMap();
        }
        HashMap map = this.f66146d;
        l.d(map);
        Object objB = map.get(d10);
        if (objB == null) {
            if (!(d10 instanceof d0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d10).toString());
            }
            objB = ((d0) d10).b(k0Var);
            if (objB == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d10 + " substitution fails");
            }
            map.put(d10, objB);
        }
        return (D) objB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends InterfaceC1078k> Collection<D> i(Collection<? extends D> collection) {
        if (this.f66145c.f77062a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((InterfaceC1078k) it.next()));
        }
        return linkedHashSet;
    }
}
