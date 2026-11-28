package com.google.crypto.tink.shaded.protobuf;

import java.lang.Comparable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i0<K extends java.lang.Comparable<K>, V> extends java.util.AbstractMap<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f55458h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>.d> f55460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Map<K, V> f55461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.google.crypto.tink.shaded.protobuf.i0<K, V>.f f55463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.Map<K, V> f55464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile com.google.crypto.tink.shaded.protobuf.i0<K, V>.b f55465g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Iterator<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Iterator<java.util.Map.Entry<K, V>> f55467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.crypto.tink.shaded.protobuf.i0 f55468c;

        public a(com.google.crypto.tink.shaded.protobuf.i0 r1) {
                r0 = this;
                r0.<init>()
                r0.f55468c = r1
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r1.f55460b
                int r1 = r1.size()
                r0.f55466a = r1
                return
        }

        public final java.util.Iterator<java.util.Map.Entry<K, V>> a() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> r0 = r1.f55467b
                if (r0 != 0) goto L12
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r1.f55468c
                java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r0.f55464f
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
                r1.f55467b = r0
            L12:
                java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> r1 = r1.f55467b
                return r1
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                int r0 = r2.f55466a
                if (r0 <= 0) goto Le
                com.google.crypto.tink.shaded.protobuf.i0 r1 = r2.f55468c
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r1.f55460b
                int r1 = r1.size()
                if (r0 <= r1) goto L18
            Le:
                java.util.Iterator r2 = r2.a()
                boolean r2 = r2.hasNext()
                if (r2 == 0) goto L1a
            L18:
                r2 = 1
                return r2
            L1a:
                r2 = 0
                return r2
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r2 = this;
                java.util.Iterator r0 = r2.a()
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto L15
                java.util.Iterator r2 = r2.a()
                java.lang.Object r2 = r2.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                return r2
            L15:
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r2.f55468c
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r0.f55460b
                int r1 = r2.f55466a
                int r1 = r1 + (-1)
                r2.f55466a = r1
                java.lang.Object r2 = r0.get(r1)
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                return r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends com.google.crypto.tink.shaded.protobuf.i0<K, V>.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.crypto.tink.shaded.protobuf.i0 f55469b;

        public b(com.google.crypto.tink.shaded.protobuf.i0 r1) {
                r0 = this;
                r0.f55469b = r1
                r0.<init>(r1)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                r1 = this;
                com.google.crypto.tink.shaded.protobuf.i0$a r0 = new com.google.crypto.tink.shaded.protobuf.i0$a
                com.google.crypto.tink.shaded.protobuf.i0 r1 = r1.f55469b
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.google.crypto.tink.shaded.protobuf.i0.c.a f55470a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final com.google.crypto.tink.shaded.protobuf.i0.c.b f55471b = null;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.util.Iterator<java.lang.Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            @Override // java.util.Iterator
            public final java.lang.Object next() {
                    r0 = this;
                    java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                    r0.<init>()
                    throw r0
            }

            @Override // java.util.Iterator
            public final void remove() {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    r0.<init>()
                    throw r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements java.lang.Iterable<java.lang.Object> {
            @Override // java.lang.Iterable
            public final java.util.Iterator<java.lang.Object> iterator() {
                    r0 = this;
                    com.google.crypto.tink.shaded.protobuf.i0$c$a r0 = com.google.crypto.tink.shaded.protobuf.i0.c.f55470a
                    return r0
            }
        }

        static {
                com.google.crypto.tink.shaded.protobuf.i0$c$a r0 = new com.google.crypto.tink.shaded.protobuf.i0$c$a
                r0.<init>()
                com.google.crypto.tink.shaded.protobuf.i0.c.f55470a = r0
                com.google.crypto.tink.shaded.protobuf.i0$c$b r0 = new com.google.crypto.tink.shaded.protobuf.i0$c$b
                r0.<init>()
                com.google.crypto.tink.shaded.protobuf.i0.c.f55471b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements java.util.Map.Entry<K, V>, java.lang.Comparable<com.google.crypto.tink.shaded.protobuf.i0<K, V>.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f55472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f55473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.crypto.tink.shaded.protobuf.i0 f55474c;

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public d(com.google.crypto.tink.shaded.protobuf.i0 r1, K r2, V r3) {
                r0 = this;
                r0.<init>()
                r0.f55474c = r1
                r0.f55472a = r2
                r0.f55473b = r3
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Object r1) {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.i0$d r1 = (com.google.crypto.tink.shaded.protobuf.i0.d) r1
                K extends java.lang.Comparable<K> r1 = r1.f55472a
                K extends java.lang.Comparable<K> r0 = r0.f55472a
                int r0 = r0.compareTo(r1)
                return r0
        }

        @Override // java.util.Map.Entry
        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                goto L34
            L4:
                boolean r1 = r5 instanceof java.util.Map.Entry
                r2 = 0
                if (r1 != 0) goto La
                goto L35
            La:
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r1 = r5.getKey()
                K extends java.lang.Comparable<K> r3 = r4.f55472a
                if (r3 != 0) goto L1a
                if (r1 != 0) goto L18
                r1 = r0
                goto L1e
            L18:
                r1 = r2
                goto L1e
            L1a:
                boolean r1 = r3.equals(r1)
            L1e:
                if (r1 == 0) goto L35
                V r4 = r4.f55473b
                java.lang.Object r5 = r5.getValue()
                if (r4 != 0) goto L2e
                if (r5 != 0) goto L2c
                r4 = r0
                goto L32
            L2c:
                r4 = r2
                goto L32
            L2e:
                boolean r4 = r4.equals(r5)
            L32:
                if (r4 == 0) goto L35
            L34:
                return r0
            L35:
                return r2
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object getKey() {
                r0 = this;
                K extends java.lang.Comparable<K> r0 = r0.f55472a
                return r0
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
                r0 = this;
                V r0 = r0.f55473b
                return r0
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
                r2 = this;
                r0 = 0
                K extends java.lang.Comparable<K> r1 = r2.f55472a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                V r2 = r2.f55473b
                if (r2 != 0) goto L10
                goto L14
            L10:
                int r0 = r2.hashCode()
            L14:
                r2 = r1 ^ r0
                return r2
        }

        @Override // java.util.Map.Entry
        public final V setValue(V r2) {
                r1 = this;
                int r0 = com.google.crypto.tink.shaded.protobuf.i0.f55458h
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r1.f55474c
                r0.b()
                V r0 = r1.f55473b
                r1.f55473b = r2
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                K extends java.lang.Comparable<K> r1 = r2.f55472a
                r0.append(r1)
                java.lang.String r1 = "="
                r0.append(r1)
                V r2 = r2.f55473b
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements java.util.Iterator<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.Iterator<java.util.Map.Entry<K, V>> f55477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.crypto.tink.shaded.protobuf.i0 f55478d;

        public e(com.google.crypto.tink.shaded.protobuf.i0 r1) {
                r0 = this;
                r0.<init>()
                r0.f55478d = r1
                r1 = -1
                r0.f55475a = r1
                return
        }

        public final java.util.Iterator<java.util.Map.Entry<K, V>> a() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> r0 = r1.f55477c
                if (r0 != 0) goto L12
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r1.f55478d
                java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r0.f55461c
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
                r1.f55477c = r0
            L12:
                java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> r1 = r1.f55477c
                return r1
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r4 = this;
                int r0 = r4.f55475a
                r1 = 1
                int r0 = r0 + r1
                com.google.crypto.tink.shaded.protobuf.i0 r2 = r4.f55478d
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r3 = r2.f55460b
                int r3 = r3.size()
                if (r0 < r3) goto L23
                java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r2.f55461c
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L21
                java.util.Iterator r4 = r4.a()
                boolean r4 = r4.hasNext()
                if (r4 == 0) goto L21
                goto L23
            L21:
                r4 = 0
                return r4
            L23:
                return r1
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r3 = this;
                r0 = 1
                r3.f55476b = r0
                int r1 = r3.f55475a
                int r1 = r1 + r0
                r3.f55475a = r1
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r3.f55478d
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r2 = r0.f55460b
                int r2 = r2.size()
                if (r1 >= r2) goto L1d
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r0.f55460b
                int r3 = r3.f55475a
                java.lang.Object r3 = r0.get(r3)
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                return r3
            L1d:
                java.util.Iterator r3 = r3.a()
                java.lang.Object r3 = r3.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                return r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r3 = this;
                boolean r0 = r3.f55476b
                if (r0 == 0) goto L2a
                r0 = 0
                r3.f55476b = r0
                int r0 = com.google.crypto.tink.shaded.protobuf.i0.f55458h
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r3.f55478d
                r0.b()
                int r1 = r3.f55475a
                java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r2 = r0.f55460b
                int r2 = r2.size()
                if (r1 >= r2) goto L22
                int r1 = r3.f55475a
                int r2 = r1 + (-1)
                r3.f55475a = r2
                r0.j(r1)
                return
            L22:
                java.util.Iterator r3 = r3.a()
                r3.remove()
                return
            L2a:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "remove() was called before next()"
                r3.<init>(r0)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.crypto.tink.shaded.protobuf.i0 f55479a;

        public f(com.google.crypto.tink.shaded.protobuf.i0 r1) {
                r0 = this;
                r0.f55479a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(java.lang.Object r2) {
                r1 = this;
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                boolean r0 = r1.contains(r2)
                if (r0 != 0) goto L19
                java.lang.Object r0 = r2.getKey()
                java.lang.Comparable r0 = (java.lang.Comparable) r0
                java.lang.Object r2 = r2.getValue()
                com.google.crypto.tink.shaded.protobuf.i0 r1 = r1.f55479a
                r1.i(r0, r2)
                r1 = 1
                return r1
            L19:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r0.f55479a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r2) {
                r1 = this;
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r0 = r2.getKey()
                com.google.crypto.tink.shaded.protobuf.i0 r1 = r1.f55479a
                java.lang.Object r1 = r1.get(r0)
                java.lang.Object r2 = r2.getValue()
                if (r1 == r2) goto L1d
                if (r1 == 0) goto L1b
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L1b
                goto L1d
            L1b:
                r1 = 0
                return r1
            L1d:
                r1 = 1
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                r1 = this;
                com.google.crypto.tink.shaded.protobuf.i0$e r0 = new com.google.crypto.tink.shaded.protobuf.i0$e
                com.google.crypto.tink.shaded.protobuf.i0 r1 = r1.f55479a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r2) {
                r1 = this;
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                boolean r0 = r1.contains(r2)
                if (r0 == 0) goto L13
                com.google.crypto.tink.shaded.protobuf.i0 r1 = r1.f55479a
                java.lang.Object r2 = r2.getKey()
                r1.remove(r2)
                r1 = 1
                return r1
            L13:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.i0 r0 = r0.f55479a
                int r0 = r0.size()
                return r0
        }
    }

    public i0(int r1) {
            r0 = this;
            r0.<init>()
            r0.f55459a = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f55460b = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f55461c = r1
            r0.f55464f = r1
            return
    }

    public final int a(K r5) {
            r4 = this;
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r4.f55460b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L21
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r2 = r4.f55460b
            java.lang.Object r2 = r2.get(r1)
            com.google.crypto.tink.shaded.protobuf.i0$d r2 = (com.google.crypto.tink.shaded.protobuf.i0.d) r2
            K extends java.lang.Comparable<K> r2 = r2.f55472a
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L1e
            int r0 = r0 + 1
        L1c:
            int r4 = -r0
            return r4
        L1e:
            if (r2 != 0) goto L21
            return r1
        L21:
            r0 = 0
        L22:
            if (r0 > r1) goto L43
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r3 = r4.f55460b
            java.lang.Object r3 = r3.get(r2)
            com.google.crypto.tink.shaded.protobuf.i0$d r3 = (com.google.crypto.tink.shaded.protobuf.i0.d) r3
            K extends java.lang.Comparable<K> r3 = r3.f55472a
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L3c
            int r2 = r2 + (-1)
            r1 = r2
            goto L22
        L3c:
            if (r3 <= 0) goto L42
            int r2 = r2 + 1
            r0 = r2
            goto L22
        L42:
            return r2
        L43:
            int r0 = r0 + 1
            goto L1c
    }

    public final void b() {
            r0 = this;
            boolean r0 = r0.f55462d
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.util.Map.Entry<K, V> c(int r1) {
            r0 = this;
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r0.f55460b
            java.lang.Object r0 = r0.get(r1)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r1 = this;
            r1.b()
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r1.f55460b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L10
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r1.f55460b
            r0.clear()
        L10:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1d
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            r1.clear()
        L1d:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 >= 0) goto L13
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final java.lang.Iterable<java.util.Map.Entry<K, V>> d() {
            r1 = this;
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            com.google.crypto.tink.shaded.protobuf.i0$c$b r1 = com.google.crypto.tink.shaded.protobuf.i0.c.f55471b
            return r1
        Lb:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            java.util.Set r1 = r1.entrySet()
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.i0<K, V>$f r0 = r1.f55463e
            if (r0 != 0) goto Lb
            com.google.crypto.tink.shaded.protobuf.i0$f r0 = new com.google.crypto.tink.shaded.protobuf.i0$f
            r0.<init>(r1)
            r1.f55463e = r0
        Lb:
            com.google.crypto.tink.shaded.protobuf.i0<K, V>$f r1 = r1.f55463e
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L57
        L3:
            boolean r0 = r7 instanceof com.google.crypto.tink.shaded.protobuf.i0
            if (r0 != 0) goto Lc
            boolean r6 = super.equals(r7)
            return r6
        Lc:
            com.google.crypto.tink.shaded.protobuf.i0 r7 = (com.google.crypto.tink.shaded.protobuf.i0) r7
            int r0 = r6.size()
            int r1 = r7.size()
            r2 = 0
            if (r0 == r1) goto L1a
            goto L48
        L1a:
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r6.f55460b
            int r1 = r1.size()
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r3 = r7.f55460b
            int r3 = r3.size()
            if (r1 == r3) goto L37
            java.util.Set r6 = r6.entrySet()
            java.util.Set r7 = r7.entrySet()
            java.util.AbstractSet r6 = (java.util.AbstractSet) r6
            boolean r6 = r6.equals(r7)
            return r6
        L37:
            r3 = r2
        L38:
            if (r3 >= r1) goto L4c
            java.util.Map$Entry r4 = r6.c(r3)
            java.util.Map$Entry r5 = r7.c(r3)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L49
        L48:
            return r2
        L49:
            int r3 = r3 + 1
            goto L38
        L4c:
            if (r1 == r0) goto L57
            java.util.Map<K extends java.lang.Comparable<K>, V> r6 = r6.f55461c
            java.util.Map<K extends java.lang.Comparable<K>, V> r7 = r7.f55461c
            boolean r6 = r6.equals(r7)
            return r6
        L57:
            r6 = 1
            return r6
    }

    public final java.util.SortedMap<K, V> f() {
            r1 = this;
            r1.b()
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            boolean r0 = r0 instanceof java.util.TreeMap
            if (r0 != 0) goto L1e
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f55461c = r0
            java.util.NavigableMap r0 = r0.descendingMap()
            r1.f55464f = r0
        L1e:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            java.util.SortedMap r1 = (java.util.SortedMap) r1
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 < 0) goto L13
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r1.f55460b
            java.lang.Object r1 = r1.get(r0)
            com.google.crypto.tink.shaded.protobuf.i0$d r1 = (com.google.crypto.tink.shaded.protobuf.i0.d) r1
            V r1 = r1.f55473b
            return r1
        L13:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    public void h() {
            r1 = this;
            boolean r0 = r1.f55462d
            if (r0 != 0) goto L2d
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L15
        Lf:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
        L15:
            r1.f55461c = r0
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55464f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L28
        L22:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55464f
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
        L28:
            r1.f55464f = r0
            r0 = 1
            r1.f55462d = r0
        L2d:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r4 = this;
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r4.f55460b
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L8:
            if (r1 >= r0) goto L1a
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r3 = r4.f55460b
            java.lang.Object r3 = r3.get(r1)
            com.google.crypto.tink.shaded.protobuf.i0$d r3 = (com.google.crypto.tink.shaded.protobuf.i0.d) r3
            int r3 = r3.hashCode()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L8
        L1a:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r4.f55461c
            int r0 = r0.size()
            if (r0 <= 0) goto L2a
            java.util.Map<K extends java.lang.Comparable<K>, V> r4 = r4.f55461c
            int r4 = r4.hashCode()
            int r4 = r4 + r2
            return r4
        L2a:
            return r2
    }

    public final V i(K r5, V r6) {
            r4 = this;
            r4.b()
            int r0 = r4.a(r5)
            if (r0 < 0) goto L16
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r4 = r4.f55460b
            java.lang.Object r4 = r4.get(r0)
            com.google.crypto.tink.shaded.protobuf.i0$d r4 = (com.google.crypto.tink.shaded.protobuf.i0.d) r4
            java.lang.Object r4 = r4.setValue(r6)
            return r4
        L16:
            r4.b()
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r4.f55460b
            boolean r1 = r1.isEmpty()
            int r2 = r4.f55459a
            if (r1 == 0) goto L30
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r4.f55460b
            boolean r1 = r1 instanceof java.util.ArrayList
            if (r1 != 0) goto L30
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r2)
            r4.f55460b = r1
        L30:
            int r0 = r0 + 1
            int r0 = -r0
            if (r0 < r2) goto L3e
            java.util.SortedMap r4 = r4.f()
            java.lang.Object r4 = r4.put(r5, r6)
            return r4
        L3e:
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r4.f55460b
            int r1 = r1.size()
            if (r1 != r2) goto L5b
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r4.f55460b
            int r2 = r2 + (-1)
            java.lang.Object r1 = r1.remove(r2)
            com.google.crypto.tink.shaded.protobuf.i0$d r1 = (com.google.crypto.tink.shaded.protobuf.i0.d) r1
            java.util.SortedMap r2 = r4.f()
            K extends java.lang.Comparable<K> r3 = r1.f55472a
            V r1 = r1.f55473b
            r2.put(r3, r1)
        L5b:
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r4.f55460b
            com.google.crypto.tink.shaded.protobuf.i0$d r2 = new com.google.crypto.tink.shaded.protobuf.i0$d
            r2.<init>(r4, r5, r6)
            r1.add(r0, r2)
            r4 = 0
            return r4
    }

    public final V j(int r6) {
            r5 = this;
            r5.b()
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r5.f55460b
            java.lang.Object r6 = r0.remove(r6)
            com.google.crypto.tink.shaded.protobuf.i0$d r6 = (com.google.crypto.tink.shaded.protobuf.i0.d) r6
            V r6 = r6.f55473b
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r5.f55461c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3e
            java.util.SortedMap r0 = r5.f()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r5.f55460b
            com.google.crypto.tink.shaded.protobuf.i0$d r2 = new com.google.crypto.tink.shaded.protobuf.i0$d
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            java.lang.Object r3 = r3.getValue()
            r2.<init>(r5, r4, r3)
            r1.add(r2)
            r0.remove()
        L3e:
            return r6
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Object r0 = r0.i(r1, r2)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r2) {
            r1 = this;
            r1.b()
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 < 0) goto L10
            java.lang.Object r1 = r1.j(r0)
            return r1
        L10:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f55461c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            r1 = 0
            return r1
        L1a:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            java.lang.Object r1 = r1.remove(r2)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r0 = r1.f55460b
            int r0 = r0.size()
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f55461c
            int r1 = r1.size()
            int r1 = r1 + r0
            return r1
    }
}
