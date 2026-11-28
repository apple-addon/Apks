package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p109ej.l {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements java.util.Map.Entry<K, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Map.Entry<K, p109ej.k> f57397a;

        @Override // java.util.Map.Entry
        public final K getKey() {
                r0 = this;
                java.util.Map$Entry<K, ej.k> r0 = r0.f57397a
                java.lang.Object r0 = r0.getKey()
                return r0
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object getValue() {
                r0 = this;
                java.util.Map$Entry<K, ej.k> r0 = r0.f57397a
                java.lang.Object r0 = r0.getValue()
                ej.k r0 = (p109ej.k) r0
                if (r0 != 0) goto Lc
                r0 = 0
                return r0
            Lc:
                ej.p r0 = r0.a()
                return r0
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object setValue(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p109ej.p
                if (r0 == 0) goto L13
                java.util.Map$Entry<K, ej.k> r1 = r1.f57397a
                java.lang.Object r1 = r1.getValue()
                ej.k r1 = (p109ej.k) r1
                ej.p r2 = (p109ej.p) r2
                ej.p r0 = r1.f57399a
                r1.f57399a = r2
                return r0
            L13:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> f57398a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f57398a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r1 = r1.f57398a
                java.lang.Object r1 = r1.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r0 = r1.getValue()
                boolean r0 = r0 instanceof p109ej.k
                if (r0 == 0) goto L18
                ej.k$a r0 = new ej.k$a
                r0.<init>()
                r0.f57397a = r1
                return r0
            L18:
                return r1
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f57398a
                r0.remove()
                return
        }
    }

    public final p109ej.p a() {
            r1 = this;
            ej.p r0 = r1.f57399a
            if (r0 == 0) goto L5
            goto L12
        L5:
            monitor-enter(r1)
            ej.p r0 = r1.f57399a     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            goto L12
        Lc:
            r0 = move-exception
            goto L15
        Le:
            r0 = 0
            r1.f57399a = r0     // Catch: java.lang.Throwable -> Lc java.io.IOException -> L11
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
        L12:
            ej.p r1 = r1.f57399a
            return r1
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            ej.p r0 = r0.a()
            boolean r0 = r0.equals(r1)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            ej.p r0 = r0.a()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            ej.p r0 = r0.a()
            java.lang.String r0 = r0.toString()
            return r0
    }
}
