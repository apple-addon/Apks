package p251Lj;

import bi.AbstractC10069h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p211Jj.InterfaceC2940a;
import p232Kj.C3385d;
import p232Kj.C3386e;
import p232Kj.C3400s;
import p272Mj.C3769b;
import p272Mj.C3770c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Lj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3548d<K, V> extends AbstractC10069h<K, V> implements InterfaceC2940a.a<K, V> {

    /* JADX INFO: renamed from: a */
    public C3547c<K, V> f11959a;

    /* JADX INFO: renamed from: b */
    public Object f11960b;

    /* JADX INFO: renamed from: c */
    public Object f11961c;

    /* JADX INFO: renamed from: d */
    public final C3386e<K, C3545a<V>> f11962d;

    /* JADX INFO: renamed from: Lj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f11963a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(a10, "a");
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Lj.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final b f11964a = new b(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(a10, "a");
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Lj.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final c f11965a = new c(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C19981l.m26525g(a10, "a");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, obj2));
        }
    }

    /* JADX INFO: renamed from: Lj.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final d f11966a = new d(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C19981l.m26525g(a10, "a");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, obj2));
        }
    }

    public C3548d(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11959a = map;
        this.f11960b = map.f11952a;
        this.f11961c = map.f11953b;
        C3385d<K, C3545a<V>> c3385d = map.f11954c;
        c3385d.getClass();
        this.f11962d = new C3386e<>(c3385d);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: a */
    public final Set<Map.Entry<K, V>> mo1600a() {
        return new C3549e(this);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: b */
    public final Set<K> mo1601b() {
        return new C3551g(this);
    }

    @Override // p211Jj.InterfaceC2940a.a
    public final InterfaceC2940a<K, V> build() {
        C3547c<K, V> c3547c = this.f11959a;
        C3386e<K, C3545a<V>> c3386e = this.f11962d;
        if (c3547c != null) {
            C3385d<K, C3545a<V>> c3385d = c3386e.f11404a;
            return c3547c;
        }
        C3385d<K, C3545a<V>> c3385d2 = c3386e.f11404a;
        C3547c<K, V> c3547c2 = new C3547c<>(this.f11960b, this.f11961c, c3386e.build());
        this.f11959a = c3547c2;
        return c3547c2;
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: c */
    public final int mo1602c() {
        return this.f11962d.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C3386e<K, C3545a<V>> c3386e = this.f11962d;
        if (!c3386e.isEmpty()) {
            this.f11959a = null;
        }
        c3386e.clear();
        C3769b c3769b = C3769b.f12745a;
        this.f11960b = c3769b;
        this.f11961c = c3769b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11962d.containsKey(obj);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: d */
    public final Collection<V> mo1603d() {
        return new C3554j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        C3386e<K, C3545a<V>> c3386e = this.f11962d;
        Map map = (Map) obj;
        if (c3386e.size() != map.size()) {
            return false;
        }
        if (map instanceof C3547c) {
            C3400s<K, C3545a<V>> c3400s = c3386e.f11406c;
            C3385d<K, C3545a<V>> c3385d = ((C3547c) obj).f11954c;
            return c3400s.m5281g(c3385d.f11398a, a.f11963a);
        }
        if (map instanceof C3548d) {
            return c3386e.f11406c.m5281g(((C3548d) obj).f11962d.f11406c, b.f11964a);
        }
        if (map instanceof C3385d) {
            return c3386e.f11406c.m5281g(((C3385d) obj).f11398a, c.f11965a);
        }
        if (map instanceof C3386e) {
            return c3386e.f11406c.m5281g(((C3386e) obj).f11406c, d.f11966a);
        }
        if (mo1602c() != map.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!C3770c.m5763a(this, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        C3545a<V> c3545a = this.f11962d.get(obj);
        if (c3545a != null) {
            return c3545a.f11947a;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        C3386e<K, C3545a<V>> c3386e = this.f11962d;
        C3545a<V> c3545a = c3386e.get(k10);
        if (c3545a != null) {
            V v10 = c3545a.f11947a;
            if (v10 == v9) {
                return v9;
            }
            this.f11959a = null;
            c3386e.put(k10, new C3545a<>(v9, c3545a.f11948b, c3545a.f11949c));
            return v10;
        }
        this.f11959a = null;
        if (isEmpty()) {
            this.f11960b = k10;
            this.f11961c = k10;
            c3386e.put(k10, new C3545a<>(v9));
            return null;
        }
        Object obj = this.f11961c;
        C3545a<V> c3545a2 = c3386e.get(obj);
        C19981l.m26522d(c3545a2);
        C3545a<V> c3545a3 = c3545a2;
        c3386e.put((K) obj, new C3545a<>(c3545a3.f11947a, c3545a3.f11948b, k10));
        c3386e.put(k10, new C3545a<>(v9, obj));
        this.f11961c = k10;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        C3386e<K, C3545a<V>> c3386e = this.f11962d;
        C3545a<V> c3545aRemove = c3386e.remove(obj);
        if (c3545aRemove == null) {
            return null;
        }
        this.f11959a = null;
        C3769b c3769b = C3769b.f12745a;
        Object obj2 = c3545aRemove.f11949c;
        Object obj3 = c3545aRemove.f11948b;
        if (obj3 != c3769b) {
            C3545a<V> c3545a = c3386e.get(obj3);
            C19981l.m26522d(c3545a);
            C3545a<V> c3545a2 = c3545a;
            c3386e.put((K) obj3, new C3545a<>(c3545a2.f11947a, c3545a2.f11948b, obj2));
        } else {
            this.f11960b = obj2;
        }
        if (obj2 != c3769b) {
            C3545a<V> c3545a3 = c3386e.get(obj2);
            C19981l.m26522d(c3545a3);
            C3545a<V> c3545a4 = c3545a3;
            c3386e.put((K) obj2, new C3545a<>(c3545a4.f11947a, obj3, c3545a4.f11949c));
        } else {
            this.f11961c = obj3;
        }
        return c3545aRemove.f11947a;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        C3545a<V> c3545a = this.f11962d.get(obj);
        if (c3545a == null || !C19981l.m26521c(c3545a.f11947a, obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
