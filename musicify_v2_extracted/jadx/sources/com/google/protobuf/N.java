package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends O {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, N> f55789a;

        public a() {
            throw null;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f55789a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            N value = this.f55789a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC4889g0)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            N value = this.f55789a.getValue();
            InterfaceC4889g0 interfaceC4889g0 = value.f55799c;
            value.f55797a = null;
            value.f55800d = null;
            value.f55799c = (InterfaceC4889g0) obj;
            return interfaceC4889g0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f55790a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f55790a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f55790a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f55790a.next();
            if (!(next.getValue() instanceof N)) {
                return next;
            }
            a aVar = new a();
            aVar.f55789a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f55790a.remove();
        }
    }

    public N(AbstractC4890h abstractC4890h, C4919x c4919x) {
        if (c4919x == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (abstractC4890h == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.f55798b = c4919x;
        this.f55797a = abstractC4890h;
    }

    @Override // com.google.protobuf.O
    public final boolean equals(Object obj) {
        return a(null).equals(obj);
    }

    @Override // com.google.protobuf.O
    public final int hashCode() {
        return a(null).hashCode();
    }

    public final String toString() {
        return a(null).toString();
    }
}
