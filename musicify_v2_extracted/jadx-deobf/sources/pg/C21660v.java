package pg;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p269Mg.InterfaceC3745c;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;

/* JADX INFO: renamed from: pg.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21660v implements InterfaceC21640b {

    /* JADX INFO: renamed from: a */
    public final Set<C21659u<?>> f70296a;

    /* JADX INFO: renamed from: b */
    public final Set<C21659u<?>> f70297b;

    /* JADX INFO: renamed from: c */
    public final Set<C21659u<?>> f70298c;

    /* JADX INFO: renamed from: d */
    public final Set<C21659u<?>> f70299d;

    /* JADX INFO: renamed from: e */
    public final Set<C21659u<?>> f70300e;

    /* JADX INFO: renamed from: f */
    public final Set<Class<?>> f70301f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21640b f70302g;

    /* JADX INFO: renamed from: pg.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC3745c {

        /* JADX INFO: renamed from: a */
        public final Set<Class<?>> f70303a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC3745c f70304b;

        public a(Set<Class<?>> set, InterfaceC3745c interfaceC3745c) {
            this.f70303a = set;
            this.f70304b = interfaceC3745c;
        }
    }

    public C21660v(C21639a<?> c21639a, InterfaceC21640b interfaceC21640b) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C21649k c21649k : c21639a.f70248c) {
            int i10 = c21649k.f70281c;
            boolean z10 = i10 == 0;
            int i11 = c21649k.f70280b;
            C21659u<?> c21659u = c21649k.f70279a;
            if (z10) {
                if (i11 == 2) {
                    hashSet4.add(c21659u);
                } else {
                    hashSet.add(c21659u);
                }
            } else if (i10 == 2) {
                hashSet3.add(c21659u);
            } else if (i11 == 2) {
                hashSet5.add(c21659u);
            } else {
                hashSet2.add(c21659u);
            }
        }
        Set<Class<?>> set = c21639a.f70252g;
        if (!set.isEmpty()) {
            hashSet.add(C21659u.m28317a(InterfaceC3745c.class));
        }
        this.f70296a = Collections.unmodifiableSet(hashSet);
        this.f70297b = Collections.unmodifiableSet(hashSet2);
        this.f70298c = Collections.unmodifiableSet(hashSet3);
        this.f70299d = Collections.unmodifiableSet(hashSet4);
        this.f70300e = Collections.unmodifiableSet(hashSet5);
        this.f70301f = set;
        this.f70302g = interfaceC21640b;
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: a */
    public final <T> T mo28302a(Class<T> cls) {
        if (this.f70296a.contains(C21659u.m28317a(cls))) {
            T t9 = (T) this.f70302g.mo28302a(cls);
            return !cls.equals(InterfaceC3745c.class) ? t9 : (T) new a(this.f70301f, (InterfaceC3745c) t9);
        }
        throw new C21651m("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: b */
    public final <T> InterfaceC4662b<Set<T>> mo28303b(C21659u<T> c21659u) {
        if (this.f70300e.contains(c21659u)) {
            return this.f70302g.mo28303b(c21659u);
        }
        throw new C21651m("Attempting to request an undeclared dependency Provider<Set<" + c21659u + ">>.");
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: c */
    public final <T> Set<T> mo28304c(C21659u<T> c21659u) {
        if (this.f70299d.contains(c21659u)) {
            return this.f70302g.mo28304c(c21659u);
        }
        throw new C21651m("Attempting to request an undeclared dependency Set<" + c21659u + ">.");
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: d */
    public final <T> InterfaceC4662b<T> mo28305d(C21659u<T> c21659u) {
        if (this.f70297b.contains(c21659u)) {
            return this.f70302g.mo28305d(c21659u);
        }
        throw new C21651m("Attempting to request an undeclared dependency Provider<" + c21659u + ">.");
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: e */
    public final <T> T mo28306e(C21659u<T> c21659u) {
        if (this.f70296a.contains(c21659u)) {
            return (T) this.f70302g.mo28306e(c21659u);
        }
        throw new C21651m("Attempting to request an undeclared dependency " + c21659u + ".");
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: f */
    public final <T> InterfaceC4662b<T> mo28307f(Class<T> cls) {
        return mo28305d(C21659u.m28317a(cls));
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: g */
    public final <T> InterfaceC4661a<T> mo28308g(C21659u<T> c21659u) {
        if (this.f70298c.contains(c21659u)) {
            return this.f70302g.mo28308g(c21659u);
        }
        throw new C21651m("Attempting to request an undeclared dependency Deferred<" + c21659u + ">.");
    }

    /* JADX INFO: renamed from: h */
    public final <T> InterfaceC4661a<T> m28318h(Class<T> cls) {
        return mo28308g(C21659u.m28317a(cls));
    }
}
