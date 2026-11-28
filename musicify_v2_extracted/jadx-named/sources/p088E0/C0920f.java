package p088E0;

import bi.AbstractC10069h;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p130G0.C1479a;

/* JADX INFO: renamed from: E0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0920f<K, V> extends AbstractC10069h<K, V> {

    /* JADX INFO: renamed from: a */
    public C0918d<K, V> f3022a;

    /* JADX INFO: renamed from: b */
    public C0404b f3023b;

    /* JADX INFO: renamed from: c */
    public C0934t<K, V> f3024c;

    /* JADX INFO: renamed from: d */
    public V f3025d;

    /* JADX INFO: renamed from: e */
    public int f3026e;

    /* JADX INFO: renamed from: f */
    public int f3027f;

    public C0920f() {
        throw null;
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: a */
    public final Set<Map.Entry<K, V>> mo1600a() {
        return new C0922h(this);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: b */
    public final Set<K> mo1601b() {
        return new C0924j(this);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: c */
    public final int mo1602c() {
        return this.f3027f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f3024c = C0934t.f3039e;
        m1605h(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f3024c.m1612d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: d */
    public final Collection<V> mo1603d() {
        return new C0926l(this);
    }

    /* JADX INFO: renamed from: f */
    public C0918d<K, V> mo1604f() {
        C0934t<K, V> c0934t = this.f3024c;
        C0918d<K, V> c0918d = this.f3022a;
        if (c0934t != c0918d.f3016a) {
            this.f3023b = new C0404b(1);
            c0918d = new C0918d<>(this.f3024c, mo1602c());
        }
        this.f3022a = c0918d;
        return c0918d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        return (V) this.f3024c.m1615g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* JADX INFO: renamed from: h */
    public final void m1605h(int i10) {
        this.f3027f = i10;
        this.f3026e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        this.f3025d = null;
        this.f3024c = this.f3024c.m1619l(k10 != null ? k10.hashCode() : 0, k10, v9, 0, this);
        return this.f3025d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        C0918d<K, V> c0918dMo1604f = null;
        C0918d<K, V> c0918d = map instanceof C0918d ? (C0918d) map : null;
        if (c0918d == null) {
            C0920f c0920f = map instanceof C0920f ? (C0920f) map : null;
            if (c0920f != null) {
                c0918dMo1604f = c0920f.mo1604f();
            }
        } else {
            c0918dMo1604f = c0918d;
        }
        if (c0918dMo1604f == null) {
            super.putAll(map);
            return;
        }
        C1479a c1479a = new C1479a(0);
        int i10 = this.f3027f;
        C0934t<K, V> c0934t = this.f3024c;
        C0934t<K, V> c0934t2 = c0918dMo1604f.f3016a;
        C19981l.m26523e(c0934t2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f3024c = c0934t.m1620m(c0934t2, 0, c1479a, this);
        int i11 = (c0918dMo1604f.f3017b + i10) - c1479a.f4550a;
        if (i10 != i11) {
            m1605h(i11);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iMo1602c = mo1602c();
        C0934t<K, V> c0934tM1622o = this.f3024c.m1622o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c0934tM1622o == null) {
            c0934tM1622o = C0934t.f3039e;
        }
        this.f3024c = c0934tM1622o;
        return iMo1602c != mo1602c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        this.f3025d = null;
        C0934t<K, V> c0934tM1621n = this.f3024c.m1621n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c0934tM1621n == null) {
            c0934tM1621n = C0934t.f3039e;
        }
        this.f3024c = c0934tM1621n;
        return this.f3025d;
    }
}
