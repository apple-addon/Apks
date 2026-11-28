package p232Kj;

import bi.AbstractC10066e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p211Jj.InterfaceC2940a;
import p251Lj.C3545a;
import p251Lj.C3547c;
import p251Lj.C3548d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Kj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3385d<K, V> extends AbstractC10066e<K, V> implements InterfaceC2940a<K, V> {

    /* JADX INFO: renamed from: c */
    public static final C3385d f11397c = new C3385d(C3400s.f11425e, 0);

    /* JADX INFO: renamed from: a */
    public final C3400s<K, V> f11398a;

    /* JADX INFO: renamed from: b */
    public final int f11399b;

    /* JADX INFO: renamed from: Kj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f11400a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(obj, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Kj.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final b f11401a = new b(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(obj, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Kj.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final c f11402a = new c(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C19981l.m26521c(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: Kj.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final d f11403a = new d(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C19981l.m26521c(obj, obj2));
        }
    }

    public C3385d(C3400s<K, V> node, int i10) {
        C19981l.m26525g(node, "node");
        this.f11398a = node;
        this.f11399b = i10;
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: b */
    public final Set<Map.Entry<K, V>> mo1591b() {
        return new C3394m(this);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: c */
    public final Set mo1592c() {
        return new C3396o(this);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11398a.m5278d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: d */
    public final int mo1593d() {
        return this.f11399b;
    }

    @Override // bi.AbstractC10066e, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (mo1593d() != map.size()) {
            return false;
        }
        boolean z10 = map instanceof C3547c;
        C3400s<K, V> c3400s = this.f11398a;
        if (z10) {
            return c3400s.m5281g(((C3547c) obj).f11954c.f11398a, a.f11400a);
        }
        if (map instanceof C3548d) {
            return c3400s.m5281g(((C3548d) obj).f11962d.f11406c, b.f11401a);
        }
        if (map instanceof C3385d) {
            return c3400s.m5281g(((C3385d) obj).f11398a, c.f11402a);
        }
        return map instanceof C3386e ? c3400s.m5281g(((C3386e) obj).f11406c, d.f11403a) : super.equals(obj);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: f */
    public final Collection mo1594f() {
        return new C3398q(this);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return (V) this.f11398a.m5282h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // p211Jj.InterfaceC2940a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final C3385d<K, V> mo4776S(K k10, V v9) {
        C3400s.a aVarM5295v = this.f11398a.m5295v(k10 != null ? k10.hashCode() : 0, 0, k10, v9);
        if (aVarM5295v == null) {
            return this;
        }
        return new C3385d<>(aVarM5295v.f11430a, this.f11399b + aVarM5295v.f11431b);
    }

    @Override // p211Jj.InterfaceC2940a
    /* JADX INFO: renamed from: r */
    public final InterfaceC2940a.a mo4777r() {
        return new C3386e(this);
    }
}
