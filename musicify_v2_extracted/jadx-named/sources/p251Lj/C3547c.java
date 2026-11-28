package p251Lj;

import bi.AbstractC10066e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0815u;
import p211Jj.InterfaceC2940a;
import p232Kj.C3385d;
import p232Kj.C3386e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Lj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3547c<K, V> extends AbstractC10066e<K, V> implements InterfaceC2940a<K, V> {

    /* JADX INFO: renamed from: a */
    public final Object f11952a;

    /* JADX INFO: renamed from: b */
    public final Object f11953b;

    /* JADX INFO: renamed from: c */
    public final C3385d<K, C3545a<V>> f11954c;

    /* JADX INFO: renamed from: Lj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f11955a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(a10, "a");
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Lj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final b f11956a = new b(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(a10, "a");
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Lj.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final c f11957a = new c(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C19981l.m26525g(a10, "a");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, obj2));
        }
    }

    /* JADX INFO: renamed from: Lj.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21237p<C3545a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final d f11958a = new d(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a a10 = (C3545a) obj;
            C19981l.m26525g(a10, "a");
            return Boolean.valueOf(C19981l.m26521c(a10.f11947a, obj2));
        }
    }

    static {
        C19981l.m26523e(C3385d.f11397c, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
    }

    public C3547c(Object obj, Object obj2, C3385d<K, C3545a<V>> c3385d) {
        this.f11952a = obj;
        this.f11953b = obj2;
        this.f11954c = c3385d;
    }

    @Override // p211Jj.InterfaceC2940a
    /* JADX INFO: renamed from: S */
    public final InterfaceC2940a mo4776S(String str, InterfaceC0815u.a aVar) {
        boolean zIsEmpty = isEmpty();
        C3385d<K, C3545a<V>> c3385d = this.f11954c;
        if (zIsEmpty) {
            return new C3547c(str, str, c3385d.mo4776S((K) str, new C3545a<>(aVar)));
        }
        C3545a<V> c3545a = c3385d.get(str);
        Object obj = this.f11953b;
        Object obj2 = this.f11952a;
        if (c3545a != null) {
            return c3545a.f11947a == aVar ? this : new C3547c(obj2, obj, c3385d.mo4776S((K) str, new C3545a<>(aVar, c3545a.f11948b, c3545a.f11949c)));
        }
        C3545a<V> c3545a2 = c3385d.get(obj);
        C19981l.m26522d(c3545a2);
        C3545a<V> c3545a3 = c3545a2;
        return new C3547c(obj2, str, c3385d.mo4776S((K) obj, new C3545a<>(c3545a3.f11947a, c3545a3.f11948b, str)).mo4776S(str, new C3545a<>(aVar, obj)));
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: b */
    public final Set<Map.Entry<K, V>> mo1591b() {
        return new C3556l(this);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: c */
    public final Set mo1592c() {
        return new C3558n(this);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11954c.containsKey(obj);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: d */
    public final int mo1593d() {
        return this.f11954c.size();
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
        C3385d<K, C3545a<V>> c3385d = this.f11954c;
        if (z10) {
            return c3385d.f11398a.m5281g(((C3547c) obj).f11954c.f11398a, a.f11955a);
        }
        if (map instanceof C3548d) {
            return c3385d.f11398a.m5281g(((C3548d) obj).f11962d.f11406c, b.f11956a);
        }
        if (map instanceof C3385d) {
            return c3385d.f11398a.m5281g(((C3385d) obj).f11398a, c.f11957a);
        }
        return map instanceof C3386e ? c3385d.f11398a.m5281g(((C3386e) obj).f11406c, d.f11958a) : super.equals(obj);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: f */
    public final Collection mo1594f() {
        return new C3561q(this);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        C3545a<V> c3545a = this.f11954c.get(obj);
        if (c3545a != null) {
            return c3545a.f11947a;
        }
        return null;
    }

    @Override // p211Jj.InterfaceC2940a
    /* JADX INFO: renamed from: r */
    public final InterfaceC2940a.a<K, V> mo4777r() {
        return new C3548d(this);
    }
}
