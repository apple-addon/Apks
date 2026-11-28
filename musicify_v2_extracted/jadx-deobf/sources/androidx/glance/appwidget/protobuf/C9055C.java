package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9055C extends C9056D {

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C9055C> f31686a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f31686a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C9055C value = this.f31686a.getValue();
            if (value == null) {
                return null;
            }
            return value.m12383a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC9070S)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C9055C value = this.f31686a.getValue();
            InterfaceC9070S interfaceC9070S = value.f31688a;
            value.f31689b = null;
            value.f31688a = (InterfaceC9070S) obj;
            return interfaceC9070S;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, Object>> f31687a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f31687a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f31687a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f31687a.next();
            if (!(next.getValue() instanceof C9055C)) {
                return next;
            }
            a aVar = new a();
            aVar.f31686a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f31687a.remove();
        }
    }

    @Override // androidx.glance.appwidget.protobuf.C9056D
    public final boolean equals(Object obj) {
        return m12383a(null).equals(obj);
    }

    @Override // androidx.glance.appwidget.protobuf.C9056D
    public final int hashCode() {
        return m12383a(null).hashCode();
    }

    public final String toString() {
        return m12383a(null).toString();
    }
}
