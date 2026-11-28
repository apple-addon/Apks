package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends C {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, B> f55376a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f55376a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            B value = this.f55376a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof P)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            B value = this.f55376a.getValue();
            P p8 = value.f55378a;
            value.f55379b = null;
            value.f55378a = (P) obj;
            return p8;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f55377a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f55377a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f55377a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f55377a.next();
            if (!(next.getValue() instanceof B)) {
                return next;
            }
            a aVar = new a();
            aVar.f55376a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f55377a.remove();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C
    public final boolean equals(Object obj) {
        return a(null).equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C
    public final int hashCode() {
        return a(null).hashCode();
    }

    public final String toString() {
        return a(null).toString();
    }
}
