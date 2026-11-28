package p109ej;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends l {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, k> f57397a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f57397a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            k value = this.f57397a.getValue();
            if (value == null) {
                return null;
            }
            return value.a();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof p)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            k value = this.f57397a.getValue();
            p pVar = value.f57399a;
            value.f57399a = (p) obj;
            return pVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<Map.Entry<K, Object>> f57398a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57398a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f57398a.next();
            if (!(next.getValue() instanceof k)) {
                return next;
            }
            a aVar = new a();
            aVar.f57397a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f57398a.remove();
        }
    }

    public final p a() {
        if (this.f57399a == null) {
            synchronized (this) {
                if (this.f57399a == null) {
                    try {
                        this.f57399a = null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return this.f57399a;
    }

    public final boolean equals(Object obj) {
        return a().equals(obj);
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
