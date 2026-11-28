package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17708B extends C17709C {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C17708B> f56849a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f56849a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C17708B value = this.f56849a.getValue();
            if (value == null) {
                return null;
            }
            return value.m22599a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC17722P)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C17708B value = this.f56849a.getValue();
            InterfaceC17722P interfaceC17722P = value.f56851a;
            value.f56852b = null;
            value.f56851a = (InterfaceC17722P) obj;
            return interfaceC17722P;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, Object>> f56850a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f56850a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f56850a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f56850a.next();
            if (!(next.getValue() instanceof C17708B)) {
                return next;
            }
            a aVar = new a();
            aVar.f56849a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f56850a.remove();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17709C
    public final boolean equals(Object obj) {
        return m22599a(null).equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17709C
    public final int hashCode() {
        return m22599a(null).hashCode();
    }

    public final String toString() {
        return m22599a(null).toString();
    }
}
