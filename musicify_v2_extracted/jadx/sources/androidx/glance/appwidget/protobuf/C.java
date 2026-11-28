package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends D {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, C> f31223a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f31223a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C value = this.f31223a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof S)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C value = this.f31223a.getValue();
            S s10 = value.f31225a;
            value.f31226b = null;
            value.f31225a = (S) obj;
            return s10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f31224a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f31224a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f31224a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f31224a.next();
            if (!(next.getValue() instanceof C)) {
                return next;
            }
            a aVar = new a();
            aVar.f31223a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f31224a.remove();
        }
    }

    @Override // androidx.glance.appwidget.protobuf.D
    public final boolean equals(Object obj) {
        return a(null).equals(obj);
    }

    @Override // androidx.glance.appwidget.protobuf.D
    public final int hashCode() {
        return a(null).hashCode();
    }

    public final String toString() {
        return a(null).toString();
    }
}
