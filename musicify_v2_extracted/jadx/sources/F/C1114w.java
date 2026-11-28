package F;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: renamed from: F.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1114w<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G.c<K, V> f3680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G.b f3681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3684f;

    public C1114w(int i10) {
        this.f3679a = i10;
        if (i10 <= 0) {
            E.a.l("maxSize <= 0");
            throw null;
        }
        this.f3680b = new G.c<>();
        this.f3681c = new G.b();
    }

    public V a(K key) {
        kotlin.jvm.internal.l.g(key, "key");
        return null;
    }

    public void b(Object key, Object oldValue, Object obj) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(oldValue, "oldValue");
    }

    public final V c(K key) {
        V vPut;
        kotlin.jvm.internal.l.g(key, "key");
        synchronized (this.f3681c) {
            G.c<K, V> cVar = this.f3680b;
            cVar.getClass();
            V v9 = cVar.f4529a.get(key);
            if (v9 != null) {
                this.f3683e++;
                return v9;
            }
            this.f3684f++;
            V vA = a(key);
            if (vA == null) {
                return null;
            }
            synchronized (this.f3681c) {
                try {
                    G.c<K, V> cVar2 = this.f3680b;
                    cVar2.getClass();
                    vPut = cVar2.f4529a.put(key, vA);
                    if (vPut != null) {
                        G.c<K, V> cVar3 = this.f3680b;
                        cVar3.getClass();
                        cVar3.f4529a.put(key, vPut);
                    } else {
                        this.f3682d += f(key, vA);
                        Unit unit = Unit.f62964a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (vPut != null) {
                b(key, vA, vPut);
                return vPut;
            }
            i(this.f3679a);
            return vA;
        }
    }

    public final V d(K key, V v9) {
        V vPut;
        kotlin.jvm.internal.l.g(key, "key");
        synchronized (this.f3681c) {
            try {
                this.f3682d += f(key, v9);
                G.c<K, V> cVar = this.f3680b;
                cVar.getClass();
                vPut = cVar.f4529a.put(key, v9);
                if (vPut != null) {
                    this.f3682d -= f(key, vPut);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (vPut != null) {
            b(key, vPut, v9);
        }
        i(this.f3679a);
        return vPut;
    }

    public final V e(K key) {
        V vRemove;
        kotlin.jvm.internal.l.g(key, "key");
        synchronized (this.f3681c) {
            try {
                G.c<K, V> cVar = this.f3680b;
                cVar.getClass();
                vRemove = cVar.f4529a.remove(key);
                if (vRemove != null) {
                    this.f3682d -= f(key, vRemove);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (vRemove != null) {
            b(key, vRemove, null);
        }
        return vRemove;
    }

    public final int f(K k10, V v9) {
        int iG = g(k10, v9);
        if (iG >= 0) {
            return iG;
        }
        String message = "Negative size: " + k10 + '=' + v9;
        kotlin.jvm.internal.l.g(message, "message");
        throw new IllegalStateException(message);
    }

    public int g(K key, V value) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(value, "value");
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinkedHashMap h() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f3681c) {
            Set<Map.Entry<K, V>> setEntrySet = this.f3680b.f4529a.entrySet();
            kotlin.jvm.internal.l.f(setEntrySet, "<get-entries>(...)");
            linkedHashMap = new LinkedHashMap(setEntrySet.size());
            Set<Map.Entry<K, V>> setEntrySet2 = this.f3680b.f4529a.entrySet();
            kotlin.jvm.internal.l.f(setEntrySet2, "<get-entries>(...)");
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f3681c) {
                try {
                    if (!(this.f3682d >= 0 && (!this.f3680b.f4529a.isEmpty() || this.f3682d == 0))) {
                        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f3682d > i10 && !this.f3680b.f4529a.isEmpty()) {
                        Set<Map.Entry<K, V>> setEntrySet = this.f3680b.f4529a.entrySet();
                        kotlin.jvm.internal.l.f(setEntrySet, "<get-entries>(...)");
                        Map.Entry entry = (Map.Entry) p042bi.v.c0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        G.c<K, V> cVar = this.f3680b;
                        cVar.getClass();
                        kotlin.jvm.internal.l.g(key, "key");
                        cVar.f4529a.remove(key);
                        this.f3682d -= f(key, value);
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b(key, value, null);
        }
    }

    public final String toString() {
        String str;
        synchronized (this.f3681c) {
            try {
                int i10 = this.f3683e;
                int i11 = this.f3684f + i10;
                str = "LruCache[maxSize=" + this.f3679a + ",hits=" + this.f3683e + ",misses=" + this.f3684f + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
