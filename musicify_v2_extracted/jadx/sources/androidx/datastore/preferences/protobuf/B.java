package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends C {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, B> f30603a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f30603a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            B value = this.f30603a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof Q)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            B value = this.f30603a.getValue();
            Q q2 = value.f30605a;
            value.f30606b = null;
            value.f30605a = (Q) obj;
            return q2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f30604a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f30604a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f30604a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f30604a.next();
            if (!(next.getValue() instanceof B)) {
                return next;
            }
            a aVar = new a();
            aVar.f30603a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f30604a.remove();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final boolean equals(Object obj) {
        return a(null).equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final int hashCode() {
        return a(null).hashCode();
    }

    public final String toString() {
        return a(null).toString();
    }
}
