package p108F;

import bi.C10083v;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p129G.C1477b;
import p129G.C1478c;

/* JADX INFO: renamed from: F.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1228w<K, V> {

    /* JADX INFO: renamed from: a */
    public final int f3689a;

    /* JADX INFO: renamed from: b */
    public final C1478c<K, V> f3690b;

    /* JADX INFO: renamed from: c */
    public final C1477b f3691c;

    /* JADX INFO: renamed from: d */
    public int f3692d;

    /* JADX INFO: renamed from: e */
    public int f3693e;

    /* JADX INFO: renamed from: f */
    public int f3694f;

    public C1228w(int i10) {
        this.f3689a = i10;
        if (i10 <= 0) {
            C0911a.m1579l("maxSize <= 0");
            throw null;
        }
        this.f3690b = new C1478c<>();
        this.f3691c = new C1477b();
    }

    /* JADX INFO: renamed from: a */
    public V mo2133a(K key) {
        C19981l.m26525g(key, "key");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void mo2134b(Object key, Object oldValue, Object obj) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(oldValue, "oldValue");
    }

    /* JADX INFO: renamed from: c */
    public final V m2135c(K key) {
        V vPut;
        C19981l.m26525g(key, "key");
        synchronized (this.f3691c) {
            C1478c<K, V> c1478c = this.f3690b;
            c1478c.getClass();
            V v9 = c1478c.f4549a.get(key);
            if (v9 != null) {
                this.f3693e++;
                return v9;
            }
            this.f3694f++;
            V vMo2133a = mo2133a(key);
            if (vMo2133a == null) {
                return null;
            }
            synchronized (this.f3691c) {
                try {
                    C1478c<K, V> c1478c2 = this.f3690b;
                    c1478c2.getClass();
                    vPut = c1478c2.f4549a.put(key, vMo2133a);
                    if (vPut != null) {
                        C1478c<K, V> c1478c3 = this.f3690b;
                        c1478c3.getClass();
                        c1478c3.f4549a.put(key, vPut);
                    } else {
                        this.f3692d += m2138f(key, vMo2133a);
                        Unit unit = Unit.f64582a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (vPut != null) {
                mo2134b(key, vMo2133a, vPut);
                return vPut;
            }
            m2141i(this.f3689a);
            return vMo2133a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final V m2136d(K key, V v9) {
        V vPut;
        C19981l.m26525g(key, "key");
        synchronized (this.f3691c) {
            try {
                this.f3692d += m2138f(key, v9);
                C1478c<K, V> c1478c = this.f3690b;
                c1478c.getClass();
                vPut = c1478c.f4549a.put(key, v9);
                if (vPut != null) {
                    this.f3692d -= m2138f(key, vPut);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (vPut != null) {
            mo2134b(key, vPut, v9);
        }
        m2141i(this.f3689a);
        return vPut;
    }

    /* JADX INFO: renamed from: e */
    public final V m2137e(K key) {
        V vRemove;
        C19981l.m26525g(key, "key");
        synchronized (this.f3691c) {
            try {
                C1478c<K, V> c1478c = this.f3690b;
                c1478c.getClass();
                vRemove = c1478c.f4549a.remove(key);
                if (vRemove != null) {
                    this.f3692d -= m2138f(key, vRemove);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (vRemove != null) {
            mo2134b(key, vRemove, null);
        }
        return vRemove;
    }

    /* JADX INFO: renamed from: f */
    public final int m2138f(K k10, V v9) {
        int iMo2139g = mo2139g(k10, v9);
        if (iMo2139g >= 0) {
            return iMo2139g;
        }
        String message = "Negative size: " + k10 + '=' + v9;
        C19981l.m26525g(message, "message");
        throw new IllegalStateException(message);
    }

    /* JADX INFO: renamed from: g */
    public int mo2139g(K key, V value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final LinkedHashMap m2140h() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f3691c) {
            Set<Map.Entry<K, V>> setEntrySet = this.f3690b.f4549a.entrySet();
            C19981l.m26524f(setEntrySet, "<get-entries>(...)");
            linkedHashMap = new LinkedHashMap(setEntrySet.size());
            Set<Map.Entry<K, V>> setEntrySet2 = this.f3690b.f4549a.entrySet();
            C19981l.m26524f(setEntrySet2, "<get-entries>(...)");
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m2141i(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f3691c) {
                try {
                    if (!(this.f3692d >= 0 && (!this.f3690b.f4549a.isEmpty() || this.f3692d == 0))) {
                        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f3692d > i10 && !this.f3690b.f4549a.isEmpty()) {
                        Set<Map.Entry<K, V>> setEntrySet = this.f3690b.f4549a.entrySet();
                        C19981l.m26524f(setEntrySet, "<get-entries>(...)");
                        Map.Entry entry = (Map.Entry) C10083v.m14447c0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        C1478c<K, V> c1478c = this.f3690b;
                        c1478c.getClass();
                        C19981l.m26525g(key, "key");
                        c1478c.f4549a.remove(key);
                        this.f3692d -= m2138f(key, value);
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            mo2134b(key, value, null);
        }
    }

    public final String toString() {
        String str;
        synchronized (this.f3691c) {
            try {
                int i10 = this.f3693e;
                int i11 = this.f3694f + i10;
                str = "LruCache[maxSize=" + this.f3689a + ",hits=" + this.f3693e + ",misses=" + this.f3694f + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
