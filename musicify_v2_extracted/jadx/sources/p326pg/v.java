package p326pg;

import Mg.c;
import Pg.b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<u<?>> f68605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<u<?>> f68606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<u<?>> f68607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<u<?>> f68608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<u<?>> f68609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<Class<?>> f68610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f68611g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<Class<?>> f68612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f68613b;

        public a(Set<Class<?>> set, c cVar) {
            this.f68612a = set;
            this.f68613b = cVar;
        }
    }

    public v(p326pg.a<?> aVar, b bVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (k kVar : aVar.f68557c) {
            int i10 = kVar.f68590c;
            boolean z10 = i10 == 0;
            int i11 = kVar.f68589b;
            u<?> uVar = kVar.f68588a;
            if (z10) {
                if (i11 == 2) {
                    hashSet4.add(uVar);
                } else {
                    hashSet.add(uVar);
                }
            } else if (i10 == 2) {
                hashSet3.add(uVar);
            } else if (i11 == 2) {
                hashSet5.add(uVar);
            } else {
                hashSet2.add(uVar);
            }
        }
        Set<Class<?>> set = aVar.f68561g;
        if (!set.isEmpty()) {
            hashSet.add(u.a(c.class));
        }
        this.f68605a = Collections.unmodifiableSet(hashSet);
        this.f68606b = Collections.unmodifiableSet(hashSet2);
        this.f68607c = Collections.unmodifiableSet(hashSet3);
        this.f68608d = Collections.unmodifiableSet(hashSet4);
        this.f68609e = Collections.unmodifiableSet(hashSet5);
        this.f68610f = set;
        this.f68611g = bVar;
    }

    @Override // p326pg.b
    public final <T> T a(Class<T> cls) {
        if (this.f68605a.contains(u.a(cls))) {
            T t9 = (T) this.f68611g.a(cls);
            return !cls.equals(c.class) ? t9 : (T) new a(this.f68610f, (c) t9);
        }
        throw new m("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // p326pg.b
    public final <T> b<Set<T>> b(u<T> uVar) {
        if (this.f68609e.contains(uVar)) {
            return this.f68611g.b(uVar);
        }
        throw new m("Attempting to request an undeclared dependency Provider<Set<" + uVar + ">>.");
    }

    @Override // p326pg.b
    public final <T> Set<T> c(u<T> uVar) {
        if (this.f68608d.contains(uVar)) {
            return this.f68611g.c(uVar);
        }
        throw new m("Attempting to request an undeclared dependency Set<" + uVar + ">.");
    }

    @Override // p326pg.b
    public final <T> b<T> d(u<T> uVar) {
        if (this.f68606b.contains(uVar)) {
            return this.f68611g.d(uVar);
        }
        throw new m("Attempting to request an undeclared dependency Provider<" + uVar + ">.");
    }

    @Override // p326pg.b
    public final <T> T e(u<T> uVar) {
        if (this.f68605a.contains(uVar)) {
            return (T) this.f68611g.e(uVar);
        }
        throw new m("Attempting to request an undeclared dependency " + uVar + ".");
    }

    @Override // p326pg.b
    public final <T> b<T> f(Class<T> cls) {
        return d(u.a(cls));
    }

    @Override // p326pg.b
    public final <T> Pg.a<T> g(u<T> uVar) {
        if (this.f68607c.contains(uVar)) {
            return this.f68611g.g(uVar);
        }
        throw new m("Attempting to request an undeclared dependency Deferred<" + uVar + ">.");
    }

    public final <T> Pg.a<T> h(Class<T> cls) {
        return g(u.a(cls));
    }
}
