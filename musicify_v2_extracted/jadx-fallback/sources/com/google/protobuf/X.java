package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f55829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.protobuf.X.c f55830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.protobuf.X.b<K, V> f55831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList f55832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.protobuf.X.a f55833e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.V<K, V> f55834a;

        public a(com.google.protobuf.V<K, V> r1) {
                r0 = this;
                r0.<init>()
                r0.f55834a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> implements java.util.Map<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.X f55835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.LinkedHashMap f55836b;

        /* JADX INFO: compiled from: MusicApp */
        public static class a<E> implements java.util.Collection<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.google.protobuf.X f55837a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.Collection<E> f55838b;

            public a(com.google.protobuf.X r1, java.util.Collection r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f55837a = r1
                    r0.f55838b = r2
                    return
            }

            @Override // java.util.Collection
            public final boolean add(E r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    r0.<init>()
                    throw r0
            }

            @Override // java.util.Collection
            public final boolean addAll(java.util.Collection<? extends E> r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    r0.<init>()
                    throw r0
            }

            @Override // java.util.Collection
            public final void clear() {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55837a
                    r0.c()
                    java.util.Collection<E> r1 = r1.f55838b
                    r1.clear()
                    return
            }

            @Override // java.util.Collection
            public final boolean contains(java.lang.Object r1) {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    boolean r0 = r0.contains(r1)
                    return r0
            }

            @Override // java.util.Collection
            public final boolean containsAll(java.util.Collection<?> r1) {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    boolean r0 = r0.containsAll(r1)
                    return r0
            }

            @Override // java.util.Collection
            public final boolean equals(java.lang.Object r1) {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    boolean r0 = r0.equals(r1)
                    return r0
            }

            @Override // java.util.Collection
            public final int hashCode() {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    int r0 = r0.hashCode()
                    return r0
            }

            @Override // java.util.Collection
            public final boolean isEmpty() {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    boolean r0 = r0.isEmpty()
                    return r0
            }

            @Override // java.util.Collection, java.lang.Iterable
            public final java.util.Iterator<E> iterator() {
                    r2 = this;
                    com.google.protobuf.X$b$b r0 = new com.google.protobuf.X$b$b
                    java.util.Collection<E> r1 = r2.f55838b
                    java.util.Iterator r1 = r1.iterator()
                    com.google.protobuf.X r2 = r2.f55837a
                    r0.<init>(r2, r1)
                    return r0
            }

            @Override // java.util.Collection
            public final boolean remove(java.lang.Object r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55837a
                    r0.c()
                    java.util.Collection<E> r1 = r1.f55838b
                    boolean r1 = r1.remove(r2)
                    return r1
            }

            @Override // java.util.Collection
            public final boolean removeAll(java.util.Collection<?> r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55837a
                    r0.c()
                    java.util.Collection<E> r1 = r1.f55838b
                    boolean r1 = r1.removeAll(r2)
                    return r1
            }

            @Override // java.util.Collection
            public final boolean retainAll(java.util.Collection<?> r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55837a
                    r0.c()
                    java.util.Collection<E> r1 = r1.f55838b
                    boolean r1 = r1.retainAll(r2)
                    return r1
            }

            @Override // java.util.Collection
            public final int size() {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    int r0 = r0.size()
                    return r0
            }

            @Override // java.util.Collection
            public final java.lang.Object[] toArray() {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    java.lang.Object[] r0 = r0.toArray()
                    return r0
            }

            @Override // java.util.Collection
            public final <T> T[] toArray(T[] r1) {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    java.lang.Object[] r0 = r0.toArray(r1)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.util.Collection<E> r0 = r0.f55838b
                    java.lang.String r0 = r0.toString()
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.X$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0644b<E> implements java.util.Iterator<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.google.protobuf.X f55839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.Iterator<E> f55840b;

            public C0644b(com.google.protobuf.X r1, java.util.Iterator r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f55839a = r1
                    r0.f55840b = r2
                    return
            }

            public final boolean equals(java.lang.Object r1) {
                    r0 = this;
                    java.util.Iterator<E> r0 = r0.f55840b
                    boolean r0 = r0.equals(r1)
                    return r0
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                    r0 = this;
                    java.util.Iterator<E> r0 = r0.f55840b
                    boolean r0 = r0.hasNext()
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    java.util.Iterator<E> r0 = r0.f55840b
                    int r0 = r0.hashCode()
                    return r0
            }

            @Override // java.util.Iterator
            public final E next() {
                    r0 = this;
                    java.util.Iterator<E> r0 = r0.f55840b
                    java.lang.Object r0 = r0.next()
                    return r0
            }

            @Override // java.util.Iterator
            public final void remove() {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55839a
                    r0.c()
                    java.util.Iterator<E> r1 = r1.f55840b
                    r1.remove()
                    return
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.util.Iterator<E> r0 = r0.f55840b
                    java.lang.String r0 = r0.toString()
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c<E> implements java.util.Set<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.google.protobuf.X f55841a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.Set<E> f55842b;

            public c(com.google.protobuf.X r1, java.util.Set r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f55841a = r1
                    r0.f55842b = r2
                    return
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean add(E r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55841a
                    r0.c()
                    java.util.Set<E> r1 = r1.f55842b
                    boolean r1 = r1.add(r2)
                    return r1
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean addAll(java.util.Collection<? extends E> r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55841a
                    r0.c()
                    java.util.Set<E> r1 = r1.f55842b
                    boolean r1 = r1.addAll(r2)
                    return r1
            }

            @Override // java.util.Set, java.util.Collection
            public final void clear() {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55841a
                    r0.c()
                    java.util.Set<E> r1 = r1.f55842b
                    r1.clear()
                    return
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(java.lang.Object r1) {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    boolean r0 = r0.contains(r1)
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean containsAll(java.util.Collection<?> r1) {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    boolean r0 = r0.containsAll(r1)
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean equals(java.lang.Object r1) {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    boolean r0 = r0.equals(r1)
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final int hashCode() {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    int r0 = r0.hashCode()
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean isEmpty() {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    boolean r0 = r0.isEmpty()
                    return r0
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public final java.util.Iterator<E> iterator() {
                    r2 = this;
                    com.google.protobuf.X$b$b r0 = new com.google.protobuf.X$b$b
                    java.util.Set<E> r1 = r2.f55842b
                    java.util.Iterator r1 = r1.iterator()
                    com.google.protobuf.X r2 = r2.f55841a
                    r0.<init>(r2, r1)
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean remove(java.lang.Object r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55841a
                    r0.c()
                    java.util.Set<E> r1 = r1.f55842b
                    boolean r1 = r1.remove(r2)
                    return r1
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean removeAll(java.util.Collection<?> r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55841a
                    r0.c()
                    java.util.Set<E> r1 = r1.f55842b
                    boolean r1 = r1.removeAll(r2)
                    return r1
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean retainAll(java.util.Collection<?> r2) {
                    r1 = this;
                    com.google.protobuf.X r0 = r1.f55841a
                    r0.c()
                    java.util.Set<E> r1 = r1.f55842b
                    boolean r1 = r1.retainAll(r2)
                    return r1
            }

            @Override // java.util.Set, java.util.Collection
            public final int size() {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    int r0 = r0.size()
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final java.lang.Object[] toArray() {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    java.lang.Object[] r0 = r0.toArray()
                    return r0
            }

            @Override // java.util.Set, java.util.Collection
            public final <T> T[] toArray(T[] r1) {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    java.lang.Object[] r0 = r0.toArray(r1)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.util.Set<E> r0 = r0.f55842b
                    java.lang.String r0 = r0.toString()
                    return r0
            }
        }

        public b(com.google.protobuf.X r1, java.util.LinkedHashMap r2) {
                r0 = this;
                r0.<init>()
                r0.f55835a = r1
                r0.f55836b = r2
                return
        }

        @Override // java.util.Map
        public final void clear() {
                r1 = this;
                com.google.protobuf.X r0 = r1.f55835a
                r0.c()
                java.util.LinkedHashMap r1 = r1.f55836b
                r1.clear()
                return
        }

        @Override // java.util.Map
        public final boolean containsKey(java.lang.Object r1) {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                boolean r0 = r0.containsKey(r1)
                return r0
        }

        @Override // java.util.Map
        public final boolean containsValue(java.lang.Object r1) {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                boolean r0 = r0.containsValue(r1)
                return r0
        }

        @Override // java.util.Map
        public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
                r2 = this;
                com.google.protobuf.X$b$c r0 = new com.google.protobuf.X$b$c
                java.util.LinkedHashMap r1 = r2.f55836b
                java.util.Set r1 = r1.entrySet()
                com.google.protobuf.X r2 = r2.f55835a
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.Map
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                boolean r0 = r0.equals(r1)
                return r0
        }

        @Override // java.util.Map
        public final V get(java.lang.Object r1) {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // java.util.Map
        public final int hashCode() {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                int r0 = r0.hashCode()
                return r0
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.Map
        public final java.util.Set<K> keySet() {
                r2 = this;
                com.google.protobuf.X$b$c r0 = new com.google.protobuf.X$b$c
                java.util.LinkedHashMap r1 = r2.f55836b
                java.util.Set r1 = r1.keySet()
                com.google.protobuf.X r2 = r2.f55835a
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.Map
        public final V put(K r2, V r3) {
                r1 = this;
                com.google.protobuf.X r0 = r1.f55835a
                r0.c()
                java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
                r2.getClass()
                r3.getClass()
                java.util.LinkedHashMap r1 = r1.f55836b
                java.lang.Object r1 = r1.put(r2, r3)
                return r1
        }

        @Override // java.util.Map
        public final void putAll(java.util.Map<? extends K, ? extends V> r4) {
                r3 = this;
                com.google.protobuf.X r0 = r3.f55835a
                r0.c()
                java.util.Set r0 = r4.keySet()
                java.util.Iterator r0 = r0.iterator()
            Ld:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L24
                java.lang.Object r1 = r0.next()
                java.nio.charset.Charset r2 = com.google.protobuf.K.f55772a
                r1.getClass()
                java.lang.Object r1 = r4.get(r1)
                r1.getClass()
                goto Ld
            L24:
                java.util.LinkedHashMap r3 = r3.f55836b
                r3.putAll(r4)
                return
        }

        @Override // java.util.Map
        public final V remove(java.lang.Object r2) {
                r1 = this;
                com.google.protobuf.X r0 = r1.f55835a
                r0.c()
                java.util.LinkedHashMap r1 = r1.f55836b
                java.lang.Object r1 = r1.remove(r2)
                return r1
        }

        @Override // java.util.Map
        public final int size() {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                int r0 = r0.size()
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.util.LinkedHashMap r0 = r0.f55836b
                java.lang.String r0 = r0.toString()
                return r0
        }

        @Override // java.util.Map
        public final java.util.Collection<V> values() {
                r2 = this;
                com.google.protobuf.X$b$a r0 = new com.google.protobuf.X$b$a
                java.util.LinkedHashMap r1 = r2.f55836b
                java.util.Collection r1 = r1.values()
                com.google.protobuf.X r2 = r2.f55835a
                r0.<init>(r2, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.google.protobuf.X.c> {
        private static final /* synthetic */ com.google.protobuf.X.c[] $VALUES = null;
        public static final com.google.protobuf.X.c BOTH = null;
        public static final com.google.protobuf.X.c LIST = null;
        public static final com.google.protobuf.X.c MAP = null;

        static {
                com.google.protobuf.X$c r0 = new com.google.protobuf.X$c
                java.lang.String r1 = "MAP"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.protobuf.X.c.MAP = r0
                com.google.protobuf.X$c r1 = new com.google.protobuf.X$c
                java.lang.String r2 = "LIST"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.protobuf.X.c.LIST = r1
                com.google.protobuf.X$c r2 = new com.google.protobuf.X$c
                java.lang.String r3 = "BOTH"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.protobuf.X.c.BOTH = r2
                com.google.protobuf.X$c[] r0 = new com.google.protobuf.X.c[]{r0, r1, r2}
                com.google.protobuf.X.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.google.protobuf.X.c valueOf(java.lang.String r1) {
                java.lang.Class<com.google.protobuf.X$c> r0 = com.google.protobuf.X.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.protobuf.X$c r1 = (com.google.protobuf.X.c) r1
                return r1
        }

        public static com.google.protobuf.X.c[] values() {
                com.google.protobuf.X$c[] r0 = com.google.protobuf.X.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.protobuf.X$c[] r0 = (com.google.protobuf.X.c[]) r0
                return r0
        }
    }

    public X() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public X(com.google.protobuf.X.a r1, com.google.protobuf.X.c r2, java.util.LinkedHashMap r3) {
            r0 = this;
            r0.<init>()
            r0.f55833e = r1
            r1 = 1
            r0.f55829a = r1
            r0.f55830b = r2
            com.google.protobuf.X$b r1 = new com.google.protobuf.X$b
            r1.<init>(r0, r3)
            r0.f55831c = r1
            r1 = 0
            r0.f55832d = r1
            return
    }

    public final com.google.protobuf.X.b a(java.util.ArrayList r4) {
            r3 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r4.next()
            com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
            com.google.protobuf.X$a r2 = r3.f55833e
            r2.getClass()
            com.google.protobuf.V r1 = (com.google.protobuf.V) r1
            r1.getClass()
            r1 = 0
            r0.put(r1, r1)
            goto L9
        L24:
            com.google.protobuf.X$b r4 = new com.google.protobuf.X$b
            r4.<init>(r3, r0)
            return r4
    }

    public final java.util.ArrayList b(com.google.protobuf.X.b r3) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r3 = r3.entrySet()
            com.google.protobuf.X$b$c r3 = (com.google.protobuf.X.b.c) r3
            java.util.Iterator r3 = r3.iterator()
            com.google.protobuf.X$b$b r3 = (com.google.protobuf.X.b.C0644b) r3
            java.util.Iterator<E> r3 = r3.f55840b
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L1a
            return r0
        L1a:
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            r3.getKey()
            r3.getValue()
            com.google.protobuf.X$a r2 = r2.f55833e
            com.google.protobuf.V<K, V> r2 = r2.f55834a
            r2.getClass()
            r2 = 0
            throw r2
    }

    public final void c() {
            r0 = this;
            boolean r0 = r0.f55829a
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.util.List<com.google.protobuf.InterfaceC4883d0> d() {
            r2 = this;
            com.google.protobuf.X$c r0 = r2.f55830b
            com.google.protobuf.X$c r1 = com.google.protobuf.X.c.MAP
            if (r0 != r1) goto L1e
            monitor-enter(r2)
            com.google.protobuf.X$c r0 = r2.f55830b     // Catch: java.lang.Throwable -> L18
            if (r0 != r1) goto L1a
            com.google.protobuf.X$b<K, V> r0 = r2.f55831c     // Catch: java.lang.Throwable -> L18
            java.util.ArrayList r0 = r2.b(r0)     // Catch: java.lang.Throwable -> L18
            r2.f55832d = r0     // Catch: java.lang.Throwable -> L18
            com.google.protobuf.X$c r0 = com.google.protobuf.X.c.BOTH     // Catch: java.lang.Throwable -> L18
            r2.f55830b = r0     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r0 = move-exception
            goto L1c
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            goto L1e
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
        L1e:
            java.util.ArrayList r2 = r2.f55832d
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            return r2
    }

    public final java.util.Map<K, V> e() {
            r2 = this;
            com.google.protobuf.X$c r0 = r2.f55830b
            com.google.protobuf.X$c r1 = com.google.protobuf.X.c.LIST
            if (r0 != r1) goto L1e
            monitor-enter(r2)
            com.google.protobuf.X$c r0 = r2.f55830b     // Catch: java.lang.Throwable -> L18
            if (r0 != r1) goto L1a
            java.util.ArrayList r0 = r2.f55832d     // Catch: java.lang.Throwable -> L18
            com.google.protobuf.X$b r0 = r2.a(r0)     // Catch: java.lang.Throwable -> L18
            r2.f55831c = r0     // Catch: java.lang.Throwable -> L18
            com.google.protobuf.X$c r0 = com.google.protobuf.X.c.BOTH     // Catch: java.lang.Throwable -> L18
            r2.f55830b = r0     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r0 = move-exception
            goto L1c
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            goto L1e
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
        L1e:
            com.google.protobuf.X$b<K, V> r2 = r2.f55831c
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r2)
            return r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.protobuf.X
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.google.protobuf.X r2 = (com.google.protobuf.X) r2
            java.util.Map r1 = r1.e()
            java.util.Map r2 = r2.e()
            boolean r1 = com.google.protobuf.Y.h(r1, r2)
            return r1
    }

    public final java.util.List<com.google.protobuf.InterfaceC4883d0> f() {
            r3 = this;
            com.google.protobuf.X$c r0 = r3.f55830b
            com.google.protobuf.X$c r1 = com.google.protobuf.X.c.LIST
            if (r0 == r1) goto L19
            com.google.protobuf.X$c r0 = r3.f55830b
            com.google.protobuf.X$c r2 = com.google.protobuf.X.c.MAP
            if (r0 != r2) goto L14
            com.google.protobuf.X$b<K, V> r0 = r3.f55831c
            java.util.ArrayList r0 = r3.b(r0)
            r3.f55832d = r0
        L14:
            r0 = 0
            r3.f55831c = r0
            r3.f55830b = r1
        L19:
            java.util.ArrayList r3 = r3.f55832d
            return r3
    }

    public final com.google.protobuf.X.b g() {
            r3 = this;
            com.google.protobuf.X$c r0 = r3.f55830b
            com.google.protobuf.X$c r1 = com.google.protobuf.X.c.MAP
            if (r0 == r1) goto L19
            com.google.protobuf.X$c r0 = r3.f55830b
            com.google.protobuf.X$c r2 = com.google.protobuf.X.c.LIST
            if (r0 != r2) goto L14
            java.util.ArrayList r0 = r3.f55832d
            com.google.protobuf.X$b r0 = r3.a(r0)
            r3.f55831c = r0
        L14:
            r0 = 0
            r3.f55832d = r0
            r3.f55830b = r1
        L19:
            com.google.protobuf.X$b<K, V> r3 = r3.f55831c
            return r3
    }

    public final int hashCode() {
            r0 = this;
            java.util.Map r0 = r0.e()
            int r0 = com.google.protobuf.Y.a(r0)
            return r0
    }
}
