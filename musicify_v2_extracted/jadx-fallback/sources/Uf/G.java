package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G<K, V> implements java.util.Map<K, V>, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Uf.L<java.util.Map.Entry<K, V>> f22676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Uf.L<K> f22677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Uf.C<V> f22678c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object[] f22679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uf.G.a.C0235a f22681c;

        /* JADX INFO: renamed from: Uf.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0235a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Object f22682a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.Object f22683b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.Object f22684c;

            public C0235a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f22682a = r1
                    r0.f22683b = r2
                    r0.f22684c = r3
                    return
            }

            public final java.lang.IllegalArgumentException a() {
                    r6 = this;
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.Object r1 = r6.f22682a
                    java.lang.String r2 = java.lang.String.valueOf(r1)
                    java.lang.Object r3 = r6.f22683b
                    java.lang.String r3 = java.lang.String.valueOf(r3)
                    java.lang.String r1 = java.lang.String.valueOf(r1)
                    java.lang.Object r6 = r6.f22684c
                    java.lang.String r6 = java.lang.String.valueOf(r6)
                    int r4 = r2.length()
                    int r4 = r4 + 39
                    int r5 = r3.length()
                    int r5 = r5 + r4
                    int r4 = r1.length()
                    int r4 = r4 + r5
                    int r5 = r6.length()
                    int r5 = r5 + r4
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>(r5)
                    java.lang.String r5 = "Multiple entries with same key: "
                    r4.append(r5)
                    r4.append(r2)
                    java.lang.String r2 = "="
                    r4.append(r2)
                    r4.append(r3)
                    java.lang.String r3 = " and "
                    java.lang.String r6 = I3.C1283d.e(r4, r3, r1, r2, r6)
                    r0.<init>(r6)
                    return r0
            }
        }

        public a(int r1) {
                r0 = this;
                r0.<init>()
                int r1 = r1 * 2
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r0.f22679a = r1
                r1 = 0
                r0.f22680b = r1
                return
        }

        public final Uf.m0 a(boolean r3) {
                r2 = this;
                if (r3 == 0) goto Lc
                Uf.G$a$a r0 = r2.f22681c
                if (r0 != 0) goto L7
                goto Lc
            L7:
                java.lang.IllegalArgumentException r2 = r0.a()
                throw r2
            Lc:
                int r0 = r2.f22680b
                java.lang.Object[] r1 = r2.f22679a
                Uf.m0 r0 = Uf.m0.j(r0, r1, r2)
                if (r3 == 0) goto L20
                Uf.G$a$a r2 = r2.f22681c
                if (r2 != 0) goto L1b
                goto L20
            L1b:
                java.lang.IllegalArgumentException r2 = r2.a()
                throw r2
            L20:
                return r0
        }

        public Uf.G<K, V> b() {
                r1 = this;
                r0 = 0
                Uf.m0 r1 = r1.a(r0)
                return r1
        }

        public Uf.G<K, V> c() {
                r1 = this;
                r0 = 1
                Uf.m0 r1 = r1.a(r0)
                return r1
        }

        public Uf.G.a<K, V> d(K r4, V r5) {
                r3 = this;
                int r0 = r3.f22680b
                int r0 = r0 + 1
                int r0 = r0 * 2
                java.lang.Object[] r1 = r3.f22679a
                int r2 = r1.length
                if (r0 <= r2) goto L16
                int r2 = r1.length
                int r0 = Uf.C.b.b(r2, r0)
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
                r3.f22679a = r0
            L16:
                Fi.i.c(r4, r5)
                java.lang.Object[] r0 = r3.f22679a
                int r1 = r3.f22680b
                int r2 = r1 * 2
                r0[r2] = r4
                int r2 = r2 + 1
                r0[r2] = r5
                int r1 = r1 + 1
                r3.f22680b = r1
                return r3
        }

        public Uf.G.a<K, V> e(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> r4) {
                r3 = this;
                boolean r0 = r4 instanceof java.util.Collection
                if (r0 == 0) goto L20
                int r0 = r3.f22680b
                r1 = r4
                java.util.Collection r1 = (java.util.Collection) r1
                int r1 = r1.size()
                int r1 = r1 + r0
                int r1 = r1 * 2
                java.lang.Object[] r0 = r3.f22679a
                int r2 = r0.length
                if (r1 <= r2) goto L20
                int r2 = r0.length
                int r1 = Uf.C.b.b(r2, r1)
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
                r3.f22679a = r0
            L20:
                java.util.Iterator r4 = r4.iterator()
            L24:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L3c
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.Object r0 = r0.getValue()
                r3.d(r1, r0)
                goto L24
            L3c:
                return r3
        }

        public Uf.G.a<K, V> f(java.util.Map<? extends K, ? extends V> r1) {
                r0 = this;
                java.util.Set r1 = r1.entrySet()
                Uf.G$a r0 = r0.e(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object[] f22685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object[] f22686b;

        public b(Uf.G<K, V> r6) {
                r5 = this;
                r5.<init>()
                int r0 = r6.size()
                java.lang.Object[] r0 = new java.lang.Object[r0]
                int r1 = r6.size()
                java.lang.Object[] r1 = new java.lang.Object[r1]
                Uf.L<java.util.Map$Entry<K, V>> r2 = r6.f22676a
                if (r2 != 0) goto L19
                Uf.m0$a r2 = r6.c()
                r6.f22676a = r2
            L19:
                Uf.z0 r6 = r2.r()
                r2 = 0
            L1e:
                boolean r3 = r6.hasNext()
                if (r3 == 0) goto L39
                java.lang.Object r3 = r6.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r4 = r3.getKey()
                r0[r2] = r4
                java.lang.Object r3 = r3.getValue()
                r1[r2] = r3
                int r2 = r2 + 1
                goto L1e
            L39:
                r5.f22685a = r0
                r5.f22686b = r1
                return
        }

        public Uf.G.a<K, V> a(int r1) {
                r0 = this;
                Uf.G$a r0 = new Uf.G$a
                r0.<init>(r1)
                return r0
        }

        public final java.lang.Object readResolve() {
                r5 = this;
                java.lang.Object[] r0 = r5.f22685a
                boolean r1 = r0 instanceof Uf.L
                java.lang.Object[] r2 = r5.f22686b
                if (r1 != 0) goto L20
                int r1 = r0.length
                Uf.G$a r5 = r5.a(r1)
                r1 = 0
            Le:
                int r3 = r0.length
                if (r1 >= r3) goto L1b
                r3 = r0[r1]
                r4 = r2[r1]
                r5.d(r3, r4)
                int r1 = r1 + 1
                goto Le
            L1b:
                Uf.G r5 = r5.c()
                return r5
            L20:
                Uf.L r0 = (Uf.L) r0
                Uf.C r2 = (Uf.C) r2
                int r1 = r0.size()
                Uf.G$a r5 = r5.a(r1)
                Uf.z0 r0 = r0.r()
                Uf.z0 r1 = r2.r()
            L34:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L46
                java.lang.Object r2 = r0.next()
                java.lang.Object r3 = r1.next()
                r5.d(r2, r3)
                goto L34
            L46:
                Uf.G r5 = r5.c()
                return r5
        }
    }

    public G() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <K, V> Uf.G.a<K, V> a() {
            Uf.G$a r0 = new Uf.G$a
            r1 = 4
            r0.<init>(r1)
            return r0
    }

    public static <K, V> Uf.G<K, V> b(java.util.Map<? extends K, ? extends V> r2) {
            boolean r0 = r2 instanceof Uf.G
            if (r0 == 0) goto Le
            boolean r0 = r2 instanceof java.util.SortedMap
            if (r0 != 0) goto Le
            Uf.G r2 = (Uf.G) r2
            r2.getClass()
            return r2
        Le:
            java.util.Set r2 = r2.entrySet()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L20
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            goto L21
        L20:
            r0 = 4
        L21:
            Uf.G$a r1 = new Uf.G$a
            r1.<init>(r0)
            r1.e(r2)
            r2 = 1
            Uf.m0 r2 = r1.a(r2)
            return r2
    }

    public abstract Uf.m0.a c();

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void clear() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r1) {
            r0 = this;
            Uf.C r0 = r0.i()
            boolean r0 = r0.contains(r1)
            return r0
    }

    public abstract Uf.m0.b d();

    @Override // java.util.Map
    public final java.util.Set entrySet() {
            r1 = this;
            Uf.L<java.util.Map$Entry<K, V>> r0 = r1.f22676a
            if (r0 != 0) goto La
            Uf.m0$a r0 = r1.c()
            r1.f22676a = r0
        La:
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = Uf.Y.a(r1, r0)
            return r0
    }

    public abstract Uf.C<V> f();

    @Override // java.util.Map
    public abstract V get(java.lang.Object r1);

    @Override // java.util.Map
    public final V getOrDefault(java.lang.Object r1, V r2) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L7
            return r0
        L7:
            return r2
    }

    public final Uf.L<K> h() {
            r1 = this;
            Uf.L<K> r0 = r1.f22677b
            if (r0 != 0) goto La
            Uf.m0$b r0 = r1.d()
            r1.f22677b = r0
        La:
            return r0
    }

    @Override // java.util.Map
    public final int hashCode() {
            r1 = this;
            Uf.L<java.util.Map$Entry<K, V>> r0 = r1.f22676a
            if (r0 != 0) goto La
            Uf.m0$a r0 = r1.c()
            r1.f22676a = r0
        La:
            int r1 = Uf.v0.c(r0)
            return r1
    }

    public Uf.C<V> i() {
            r1 = this;
            Uf.C<V> r0 = r1.f22678c
            if (r0 != 0) goto La
            Uf.C r0 = r1.f()
            r1.f22678c = r0
        La:
            return r0
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.size()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ java.util.Set keySet() {
            r0 = this;
            Uf.L r0 = r0.h()
            return r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final V put(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void putAll(java.util.Map<? extends K, ? extends V> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final V remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.lang.String toString() {
            r6 = this;
            int r0 = r6.size()
            java.lang.String r1 = "size"
            Fi.i.d(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            long r2 = (long) r0
            r4 = 8
            long r2 = r2 * r4
            r4 = 1073741824(0x40000000, double:5.304989477E-315)
            long r2 = java.lang.Math.min(r2, r4)
            int r0 = (int) r2
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
            r0 = 1
        L28:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L50
            java.lang.Object r2 = r6.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r0 != 0) goto L3b
            java.lang.String r0 = ", "
            r1.append(r0)
        L3b:
            java.lang.Object r0 = r2.getKey()
            r1.append(r0)
            r0 = 61
            r1.append(r0)
            java.lang.Object r0 = r2.getValue()
            r1.append(r0)
            r0 = 0
            goto L28
        L50:
            r6 = 125(0x7d, float:1.75E-43)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ java.util.Collection values() {
            r0 = this;
            Uf.C r0 = r0.i()
            return r0
    }

    public java.lang.Object writeReplace() {
            r1 = this;
            Uf.G$b r0 = new Uf.G$b
            r0.<init>(r1)
            return r0
    }
}
