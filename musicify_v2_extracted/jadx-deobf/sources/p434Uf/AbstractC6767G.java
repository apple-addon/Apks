package p434Uf;

import com.apple.android.music.playback.util.PlayerConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import p127Fi.C1443i;
import p174I3.C2212d;

/* JADX INFO: renamed from: Uf.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6767G<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: a */
    public transient AbstractC6772L<Map.Entry<K, V>> f22968a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC6772L<K> f22969b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC6763C<V> f22970c;

    /* JADX INFO: renamed from: Uf.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public Object[] f22971a;

        /* JADX INFO: renamed from: b */
        public int f22972b = 0;

        /* JADX INFO: renamed from: c */
        public C26041a f22973c;

        /* JADX INFO: renamed from: Uf.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26041a {

            /* JADX INFO: renamed from: a */
            public final Object f22974a;

            /* JADX INFO: renamed from: b */
            public final Object f22975b;

            /* JADX INFO: renamed from: c */
            public final Object f22976c;

            public C26041a(Object obj, Object obj2, Object obj3) {
                this.f22974a = obj;
                this.f22975b = obj2;
                this.f22976c = obj3;
            }

            /* JADX INFO: renamed from: a */
            public final IllegalArgumentException m9137a() {
                Object obj = this.f22974a;
                String strValueOf = String.valueOf(obj);
                String strValueOf2 = String.valueOf(this.f22975b);
                String strValueOf3 = String.valueOf(obj);
                String strValueOf4 = String.valueOf(this.f22976c);
                StringBuilder sb2 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39);
                sb2.append("Multiple entries with same key: ");
                sb2.append(strValueOf);
                sb2.append("=");
                sb2.append(strValueOf2);
                return new IllegalArgumentException(C2212d.m3578e(sb2, " and ", strValueOf3, "=", strValueOf4));
            }
        }

        public a(int i10) {
            this.f22971a = new Object[i10 * 2];
        }

        /* JADX INFO: renamed from: a */
        public final C6811m0 m9136a(boolean z10) {
            C26041a c26041a;
            C26041a c26041a2;
            if (z10 && (c26041a2 = this.f22973c) != null) {
                throw c26041a2.m9137a();
            }
            C6811m0 c6811m0M9199j = C6811m0.m9199j(this.f22972b, this.f22971a, this);
            if (!z10 || (c26041a = this.f22973c) == null) {
                return c6811m0M9199j;
            }
            throw c26041a.m9137a();
        }

        /* JADX INFO: renamed from: b */
        public AbstractC6767G<K, V> mo9096b() {
            return m9136a(false);
        }

        /* JADX INFO: renamed from: c */
        public AbstractC6767G<K, V> mo9097c() {
            return m9136a(true);
        }

        /* JADX INFO: renamed from: d */
        public a<K, V> mo9098d(K k10, V v9) {
            int i10 = (this.f22972b + 1) * 2;
            Object[] objArr = this.f22971a;
            if (i10 > objArr.length) {
                this.f22971a = Arrays.copyOf(objArr, AbstractC6763C.b.m9115b(objArr.length, i10));
            }
            C1443i.m2483c(k10, v9);
            Object[] objArr2 = this.f22971a;
            int i11 = this.f22972b;
            int i12 = i11 * 2;
            objArr2[i12] = k10;
            objArr2[i12 + 1] = v9;
            this.f22972b = i11 + 1;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a<K, V> mo9099e(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                int size = (((Collection) iterable).size() + this.f22972b) * 2;
                Object[] objArr = this.f22971a;
                if (size > objArr.length) {
                    this.f22971a = Arrays.copyOf(objArr, AbstractC6763C.b.m9115b(objArr.length, size));
                }
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                mo9098d(entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a<K, V> mo9100f(Map<? extends K, ? extends V> map) {
            return mo9099e(map.entrySet());
        }
    }

    /* JADX INFO: renamed from: Uf.G$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final Object[] f22977a;

        /* JADX INFO: renamed from: b */
        public final Object[] f22978b;

        public b(AbstractC6767G<K, V> abstractC6767G) {
            Object[] objArr = new Object[abstractC6767G.size()];
            Object[] objArr2 = new Object[abstractC6767G.size()];
            C6811m0.a aVarMo9133c = abstractC6767G.f22968a;
            if (aVarMo9133c == null) {
                aVarMo9133c = abstractC6767G.mo9133c();
                abstractC6767G.f22968a = aVarMo9133c;
            }
            AbstractC6837z0<Map.Entry<K, V>> it = aVarMo9133c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i10] = next.getKey();
                objArr2[i10] = next.getValue();
                i10++;
            }
            this.f22977a = objArr;
            this.f22978b = objArr2;
        }

        /* JADX INFO: renamed from: a */
        public a<K, V> mo9103a(int i10) {
            return new a<>(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object readResolve() {
            Object[] objArr = this.f22977a;
            boolean z10 = objArr instanceof AbstractC6772L;
            Object[] objArr2 = this.f22978b;
            if (!z10) {
                a<K, V> aVarMo9103a = mo9103a(objArr.length);
                for (int i10 = 0; i10 < objArr.length; i10++) {
                    aVarMo9103a.mo9098d(objArr[i10], objArr2[i10]);
                }
                return aVarMo9103a.mo9097c();
            }
            AbstractC6772L abstractC6772L = (AbstractC6772L) objArr;
            a<K, V> aVarMo9103a2 = mo9103a(abstractC6772L.size());
            Iterator it = abstractC6772L.iterator();
            AbstractC6837z0 it2 = ((AbstractC6763C) objArr2).iterator();
            while (it.hasNext()) {
                aVarMo9103a2.mo9098d(it.next(), it2.next());
            }
            return aVarMo9103a2.mo9097c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> a<K, V> m9131a() {
        return new a<>(4);
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> AbstractC6767G<K, V> m9132b(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC6767G) && !(map instanceof SortedMap)) {
            AbstractC6767G<K, V> abstractC6767G = (AbstractC6767G) map;
            abstractC6767G.getClass();
            return abstractC6767G;
        }
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = map.entrySet();
        a aVar = new a(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        aVar.mo9099e(setEntrySet);
        return aVar.m9136a(true);
    }

    /* JADX INFO: renamed from: c */
    public abstract C6811m0.a mo9133c();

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

    /* JADX INFO: renamed from: d */
    public abstract C6811m0.b mo9134d();

    @Override // java.util.Map
    public final Set entrySet() {
        AbstractC6772L<Map.Entry<K, V>> abstractC6772L = this.f22968a;
        if (abstractC6772L != null) {
            return abstractC6772L;
        }
        C6811m0.a aVarMo9133c = mo9133c();
        this.f22968a = aVarMo9133c;
        return aVarMo9133c;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return C6784Y.m9162a(obj, this);
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC6763C<V> mo9093f();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v9) {
        V v10 = get(obj);
        return v10 != null ? v10 : v9;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final AbstractC6772L<K> keySet() {
        AbstractC6772L<K> abstractC6772L = this.f22969b;
        if (abstractC6772L != null) {
            return abstractC6772L;
        }
        C6811m0.b bVarMo9134d = mo9134d();
        this.f22969b = bVarMo9134d;
        return bVarMo9134d;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C6811m0.a aVarMo9133c = this.f22968a;
        if (aVarMo9133c == null) {
            aVarMo9133c = mo9133c();
            this.f22968a = aVarMo9133c;
        }
        return C6829v0.m9234c(aVarMo9133c);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC6763C<V> values() {
        AbstractC6763C<V> abstractC6763C = this.f22970c;
        if (abstractC6763C != null) {
            return abstractC6763C;
        }
        AbstractC6763C<V> abstractC6763CMo9093f = mo9093f();
        this.f22970c = abstractC6763CMo9093f;
        return abstractC6763CMo9093f;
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
        C1443i.m2484d(size, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);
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
