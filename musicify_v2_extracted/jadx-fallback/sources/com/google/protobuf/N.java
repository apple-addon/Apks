package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends com.google.protobuf.O {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements java.util.Map.Entry<K, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Map.Entry<K, com.google.protobuf.N> f55789a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
                r0 = this;
                java.util.Map$Entry<K, com.google.protobuf.N> r0 = r0.f55789a
                java.lang.Object r0 = r0.getKey()
                return r0
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object getValue() {
                r1 = this;
                java.util.Map$Entry<K, com.google.protobuf.N> r1 = r1.f55789a
                java.lang.Object r1 = r1.getValue()
                com.google.protobuf.N r1 = (com.google.protobuf.N) r1
                r0 = 0
                if (r1 != 0) goto Lc
                return r0
            Lc:
                com.google.protobuf.g0 r1 = r1.a(r0)
                return r1
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object setValue(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof com.google.protobuf.InterfaceC4889g0
                if (r0 == 0) goto L18
                java.util.Map$Entry<K, com.google.protobuf.N> r2 = r2.f55789a
                java.lang.Object r2 = r2.getValue()
                com.google.protobuf.N r2 = (com.google.protobuf.N) r2
                com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
                com.google.protobuf.g0 r0 = r2.f55799c
                r1 = 0
                r2.f55797a = r1
                r2.f55800d = r1
                r2.f55799c = r3
                return r0
            L18:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> f55790a;

        public b(java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> r1) {
                r0 = this;
                r0.<init>()
                r0.f55790a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f55790a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r1 = r1.f55790a
                java.lang.Object r1 = r1.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r0 = r1.getValue()
                boolean r0 = r0 instanceof com.google.protobuf.N
                if (r0 == 0) goto L18
                com.google.protobuf.N$a r0 = new com.google.protobuf.N$a
                r0.<init>()
                r0.f55789a = r1
                return r0
            L18:
                return r1
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f55790a
                r0.remove()
                return
        }
    }

    public N(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) {
            r0 = this;
            r0.<init>()
            if (r2 == 0) goto L14
            if (r1 == 0) goto Lc
            r0.f55798b = r2
            r0.f55797a = r1
            return
        Lc:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "found null ByteString"
            r0.<init>(r1)
            throw r0
        L14:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "found null ExtensionRegistry"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.protobuf.O
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            com.google.protobuf.g0 r1 = r1.a(r0)
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.google.protobuf.O
    public final int hashCode() {
            r1 = this;
            r0 = 0
            com.google.protobuf.g0 r1 = r1.a(r0)
            int r1 = r1.hashCode()
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            r0 = 0
            com.google.protobuf.g0 r1 = r1.a(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
