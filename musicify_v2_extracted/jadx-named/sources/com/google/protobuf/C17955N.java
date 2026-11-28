package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17955N extends C17957O {

    /* JADX INFO: renamed from: com.google.protobuf.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C17955N> f57267a;

        public a() {
            throw null;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f57267a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C17955N value = this.f57267a.getValue();
            if (value == null) {
                return null;
            }
            return value.m23333a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC17988g0)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C17955N value = this.f57267a.getValue();
            InterfaceC17988g0 interfaceC17988g0 = value.f57277c;
            value.f57275a = null;
            value.f57278d = null;
            value.f57277c = (InterfaceC17988g0) obj;
            return interfaceC17988g0;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.N$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, Object>> f57268a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f57268a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57268a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f57268a.next();
            if (!(next.getValue() instanceof C17955N)) {
                return next;
            }
            a aVar = new a();
            aVar.f57267a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f57268a.remove();
        }
    }

    public C17955N(AbstractC17989h abstractC17989h, C18021x c18021x) {
        if (c18021x == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (abstractC17989h == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.f57276b = c18021x;
        this.f57275a = abstractC17989h;
    }

    @Override // com.google.protobuf.C17957O
    public final boolean equals(Object obj) {
        return m23333a(null).equals(obj);
    }

    @Override // com.google.protobuf.C17957O
    public final int hashCode() {
        return m23333a(null).hashCode();
    }

    public final String toString() {
        return m23333a(null).toString();
    }
}
