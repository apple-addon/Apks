package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends androidx.datastore.preferences.protobuf.C {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements java.util.Map.Entry<K, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Map.Entry<K, androidx.datastore.preferences.protobuf.B> f30603a;

        @Override // java.util.Map.Entry
        public final K getKey() {
                r0 = this;
                java.util.Map$Entry<K, androidx.datastore.preferences.protobuf.B> r0 = r0.f30603a
                java.lang.Object r0 = r0.getKey()
                return r0
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object getValue() {
                r1 = this;
                java.util.Map$Entry<K, androidx.datastore.preferences.protobuf.B> r1 = r1.f30603a
                java.lang.Object r1 = r1.getValue()
                androidx.datastore.preferences.protobuf.B r1 = (androidx.datastore.preferences.protobuf.B) r1
                r0 = 0
                if (r1 != 0) goto Lc
                return r0
            Lc:
                androidx.datastore.preferences.protobuf.Q r1 = r1.a(r0)
                return r1
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object setValue(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.datastore.preferences.protobuf.Q
                if (r0 == 0) goto L16
                java.util.Map$Entry<K, androidx.datastore.preferences.protobuf.B> r2 = r2.f30603a
                java.lang.Object r2 = r2.getValue()
                androidx.datastore.preferences.protobuf.B r2 = (androidx.datastore.preferences.protobuf.B) r2
                androidx.datastore.preferences.protobuf.Q r3 = (androidx.datastore.preferences.protobuf.Q) r3
                androidx.datastore.preferences.protobuf.Q r0 = r2.f30605a
                r1 = 0
                r2.f30606b = r1
                r2.f30605a = r3
                return r0
            L16:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> f30604a;

        public b(java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> r1) {
                r0 = this;
                r0.<init>()
                r0.f30604a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f30604a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r1 = r1.f30604a
                java.lang.Object r1 = r1.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r0 = r1.getValue()
                boolean r0 = r0 instanceof androidx.datastore.preferences.protobuf.B
                if (r0 == 0) goto L18
                androidx.datastore.preferences.protobuf.B$a r0 = new androidx.datastore.preferences.protobuf.B$a
                r0.<init>()
                r0.f30603a = r1
                return r0
            L18:
                return r1
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f30604a
                r0.remove()
                return
        }
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            androidx.datastore.preferences.protobuf.Q r1 = r1.a(r0)
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final int hashCode() {
            r1 = this;
            r0 = 0
            androidx.datastore.preferences.protobuf.Q r1 = r1.a(r0)
            int r1 = r1.hashCode()
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            r0 = 0
            androidx.datastore.preferences.protobuf.Q r1 = r1.a(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
