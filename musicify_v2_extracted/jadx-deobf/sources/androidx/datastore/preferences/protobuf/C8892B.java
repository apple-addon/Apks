package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8892B extends C8893C {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C8892B> f31057a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f31057a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C8892B value = this.f31057a.getValue();
            if (value == null) {
                return null;
            }
            return value.m11722a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC8907Q)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C8892B value = this.f31057a.getValue();
            InterfaceC8907Q interfaceC8907Q = value.f31059a;
            value.f31060b = null;
            value.f31059a = (InterfaceC8907Q) obj;
            return interfaceC8907Q;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, Object>> f31058a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f31058a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f31058a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f31058a.next();
            if (!(next.getValue() instanceof C8892B)) {
                return next;
            }
            a aVar = new a();
            aVar.f31057a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f31058a.remove();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.C8893C
    public final boolean equals(Object obj) {
        return m11722a(null).equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.C8893C
    public final int hashCode() {
        return m11722a(null).hashCode();
    }

    public final String toString() {
        return m11722a(null).toString();
    }
}
