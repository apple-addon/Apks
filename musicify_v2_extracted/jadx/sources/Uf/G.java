package Uf;

import I3.C1283d;
import com.apple.android.music.playback.util.PlayerConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient L<Map.Entry<K, V>> f22676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient L<K> f22677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C<V> f22678c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f22679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22680b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0235a f22681c;

        /* JADX INFO: renamed from: Uf.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0235a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f22682a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Object f22683b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Object f22684c;

            public C0235a(Object obj, Object obj2, Object obj3) {
                this.f22682a = obj;
                this.f22683b = obj2;
                this.f22684c = obj3;
            }

            public final IllegalArgumentException a() {
                Object obj = this.f22682a;
                String strValueOf = String.valueOf(obj);
                String strValueOf2 = String.valueOf(this.f22683b);
                String strValueOf3 = String.valueOf(obj);
                String strValueOf4 = String.valueOf(this.f22684c);
                StringBuilder sb2 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39);
                sb2.append("Multiple entries with same key: ");
                sb2.append(strValueOf);
                sb2.append("=");
                sb2.append(strValueOf2);
                return new IllegalArgumentException(C1283d.e(sb2, " and ", strValueOf3, "=", strValueOf4));
            }
        }

        public a(int i10) {
            this.f22679a = new Object[i10 * 2];
        }

        public final m0 a(boolean z10) {
            C0235a c0235a;
            C0235a c0235a2;
            if (z10 && (c0235a2 = this.f22681c) != null) {
                throw c0235a2.a();
            }
            m0 m0VarJ = m0.j(this.f22680b, this.f22679a, this);
            if (!z10 || (c0235a = this.f22681c) == null) {
                return m0VarJ;
            }
            throw c0235a.a();
        }

        public G<K, V> b() {
            return a(false);
        }

        public G<K, V> c() {
            return a(true);
        }

        public a<K, V> d(K k10, V v9) {
            int i10 = (this.f22680b + 1) * 2;
            Object[] objArr = this.f22679a;
            if (i10 > objArr.length) {
                this.f22679a = Arrays.copyOf(objArr, C.b.b(objArr.length, i10));
            }
            Fi.i.c(k10, v9);
            Object[] objArr2 = this.f22679a;
            int i11 = this.f22680b;
            int i12 = i11 * 2;
            objArr2[i12] = k10;
            objArr2[i12 + 1] = v9;
            this.f22680b = i11 + 1;
            return this;
        }

        public a<K, V> e(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                int size = (((Collection) iterable).size() + this.f22680b) * 2;
                Object[] objArr = this.f22679a;
                if (size > objArr.length) {
                    this.f22679a = Arrays.copyOf(objArr, C.b.b(objArr.length, size));
                }
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                d(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public a<K, V> f(Map<? extends K, ? extends V> map) {
            return e(map.entrySet());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f22685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object[] f22686b;

        public b(G<K, V> g10) {
            Object[] objArr = new Object[g10.size()];
            Object[] objArr2 = new Object[g10.size()];
            m0.a aVarC = g10.f22676a;
            if (aVarC == null) {
                aVarC = g10.c();
                g10.f22676a = aVarC;
            }
            z0<Map.Entry<K, V>> it = aVarC.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i10] = next.getKey();
                objArr2[i10] = next.getValue();
                i10++;
            }
            this.f22685a = objArr;
            this.f22686b = objArr2;
        }

        public a<K, V> a(int i10) {
            return new a<>(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object readResolve() {
            Object[] objArr = this.f22685a;
            boolean z10 = objArr instanceof L;
            Object[] objArr2 = this.f22686b;
            if (!z10) {
                a<K, V> aVarA = a(objArr.length);
                for (int i10 = 0; i10 < objArr.length; i10++) {
                    aVarA.d(objArr[i10], objArr2[i10]);
                }
                return aVarA.c();
            }
            L l = (L) objArr;
            a<K, V> aVarA2 = a(l.size());
            Iterator it = l.iterator();
            z0 it2 = ((C) objArr2).iterator();
            while (it.hasNext()) {
                aVarA2.d(it.next(), it2.next());
            }
            return aVarA2.c();
        }
    }

    public static <K, V> a<K, V> a() {
        return new a<>(4);
    }

    public static <K, V> G<K, V> b(Map<? extends K, ? extends V> map) {
        if ((map instanceof G) && !(map instanceof SortedMap)) {
            G<K, V> g10 = (G) map;
            g10.getClass();
            return g10;
        }
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = map.entrySet();
        a aVar = new a(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        aVar.e(setEntrySet);
        return aVar.a(true);
    }

    public abstract m0.a c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract m0.b d();

    @Override // java.util.Map
    public final Set entrySet() {
        L<Map.Entry<K, V>> l = this.f22676a;
        if (l != null) {
            return l;
        }
        m0.a aVarC = c();
        this.f22676a = aVarC;
        return aVarC;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return Y.a(obj, this);
    }

    public abstract C<V> f();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v9) {
        V v10 = get(obj);
        return v10 != null ? v10 : v9;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final L<K> keySet() {
        L<K> l = this.f22677b;
        if (l != null) {
            return l;
        }
        m0.b bVarD = d();
        this.f22677b = bVarD;
        return bVarD;
    }

    @Override // java.util.Map
    public final int hashCode() {
        m0.a aVarC = this.f22676a;
        if (aVarC == null) {
            aVarC = c();
            this.f22676a = aVarC;
        }
        return v0.c(aVarC);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C<V> values() {
        C<V> c10 = this.f22678c;
        if (c10 != null) {
            return c10;
        }
        C<V> cF = f();
        this.f22678c = cF;
        return cF;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        Fi.i.d(size, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public Object writeReplace() {
        return new b(this);
    }
}
