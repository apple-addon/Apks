package p370s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements java.lang.Iterable<java.util.Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s.b.c<K, V> f75153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s.b.c<K, V> f75154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.WeakHashMap<s.b.f<K, V>, java.lang.Boolean> f75155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75156d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends s.b.e<K, V> {
        @Override // s.b.e
        public final s.b.c<K, V> b(s.b.c<K, V> r1) {
                r0 = this;
                s.b$c<K, V> r0 = r1.f75160d
                return r0
        }

        @Override // s.b.e
        public final s.b.c<K, V> c(s.b.c<K, V> r1) {
                r0 = this;
                s.b$c<K, V> r0 = r1.f75159c
                return r0
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0821b<K, V> extends s.b.e<K, V> {
        @Override // s.b.e
        public final s.b.c<K, V> b(s.b.c<K, V> r1) {
                r0 = this;
                s.b$c<K, V> r0 = r1.f75159c
                return r0
        }

        @Override // s.b.e
        public final s.b.c<K, V> c(s.b.c<K, V> r1) {
                r0 = this;
                s.b$c<K, V> r0 = r1.f75160d
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<K, V> implements java.util.Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f75157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f75158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s.b.c<K, V> f75159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public s.b.c<K, V> f75160d;

        public c(K r1, V r2) {
                r0 = this;
                r0.<init>()
                r0.f75157a = r1
                r0.f75158b = r2
                return
        }

        @Override // java.util.Map.Entry
        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof s.b.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                s.b$c r5 = (s.b.c) r5
                K r1 = r5.f75157a
                K r3 = r4.f75157a
                boolean r1 = r3.equals(r1)
                if (r1 == 0) goto L21
                V r4 = r4.f75158b
                V r5 = r5.f75158b
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L21
                return r0
            L21:
                return r2
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
                r0 = this;
                K r0 = r0.f75157a
                return r0
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
                r0 = this;
                V r0 = r0.f75158b
                return r0
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
                r1 = this;
                K r0 = r1.f75157a
                int r0 = r0.hashCode()
                V r1 = r1.f75158b
                int r1 = r1.hashCode()
                r1 = r1 ^ r0
                return r1
        }

        @Override // java.util.Map.Entry
        public final V setValue(V r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "An entry modification is not supported"
                r0.<init>(r1)
                throw r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                K r1 = r2.f75157a
                r0.append(r1)
                java.lang.String r1 = "="
                r0.append(r1)
                V r2 = r2.f75158b
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends s.b.f<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s.b.c<K, V> f75161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p370s.b f75163c;

        public d(p370s.b r1) {
                r0 = this;
                r0.f75163c = r1
                r0.<init>()
                r1 = 1
                r0.f75162b = r1
                return
        }

        @Override // s.b.f
        public final void a(s.b.c<K, V> r2) {
                r1 = this;
                s.b$c<K, V> r0 = r1.f75161a
                if (r2 != r0) goto Lf
                s.b$c<K, V> r2 = r0.f75160d
                r1.f75161a = r2
                if (r2 != 0) goto Lc
                r2 = 1
                goto Ld
            Lc:
                r2 = 0
            Ld:
                r1.f75162b = r2
            Lf:
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r3 = this;
                boolean r0 = r3.f75162b
                r1 = 0
                r2 = 1
                if (r0 == 0) goto Le
                s.b r3 = r3.f75163c
                s.b$c<K, V> r3 = r3.f75153a
                if (r3 == 0) goto Ld
                return r2
            Ld:
                return r1
            Le:
                s.b$c<K, V> r3 = r3.f75161a
                if (r3 == 0) goto L17
                s.b$c<K, V> r3 = r3.f75159c
                if (r3 == 0) goto L17
                return r2
            L17:
                return r1
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r1 = this;
                boolean r0 = r1.f75162b
                if (r0 == 0) goto Le
                r0 = 0
                r1.f75162b = r0
                s.b r0 = r1.f75163c
                s.b$c<K, V> r0 = r0.f75153a
                r1.f75161a = r0
                goto L18
            Le:
                s.b$c<K, V> r0 = r1.f75161a
                if (r0 == 0) goto L15
                s.b$c<K, V> r0 = r0.f75159c
                goto L16
            L15:
                r0 = 0
            L16:
                r1.f75161a = r0
            L18:
                s.b$c<K, V> r1 = r1.f75161a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<K, V> extends s.b.f<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s.b.c<K, V> f75164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public s.b.c<K, V> f75165b;

        public e(s.b.c<K, V> r1, s.b.c<K, V> r2) {
                r0 = this;
                r0.<init>()
                r0.f75164a = r2
                r0.f75165b = r1
                return
        }

        @Override // s.b.f
        public final void a(s.b.c<K, V> r3) {
                r2 = this;
                s.b$c<K, V> r0 = r2.f75164a
                r1 = 0
                if (r0 != r3) goto Ld
                s.b$c<K, V> r0 = r2.f75165b
                if (r3 != r0) goto Ld
                r2.f75165b = r1
                r2.f75164a = r1
            Ld:
                s.b$c<K, V> r0 = r2.f75164a
                if (r0 != r3) goto L17
                s.b$c r0 = r2.b(r0)
                r2.f75164a = r0
            L17:
                s.b$c<K, V> r0 = r2.f75165b
                if (r0 != r3) goto L28
                s.b$c<K, V> r3 = r2.f75164a
                if (r0 == r3) goto L26
                if (r3 != 0) goto L22
                goto L26
            L22:
                s.b$c r1 = r2.c(r0)
            L26:
                r2.f75165b = r1
            L28:
                return
        }

        public abstract s.b.c<K, V> b(s.b.c<K, V> r1);

        public abstract s.b.c<K, V> c(s.b.c<K, V> r1);

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                s.b$c<K, V> r0 = r0.f75165b
                if (r0 == 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r2 = this;
                s.b$c<K, V> r0 = r2.f75165b
                s.b$c<K, V> r1 = r2.f75164a
                if (r0 == r1) goto Le
                if (r1 != 0) goto L9
                goto Le
            L9:
                s.b$c r1 = r2.c(r0)
                goto Lf
            Le:
                r1 = 0
            Lf:
                r2.f75165b = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f<K, V> {
        public f() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a(s.b.c<K, V> r1);
    }

    public b() {
            r1 = this;
            r1.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.f75155c = r0
            r0 = 0
            r1.f75156d = r0
            return
    }

    public s.b.c<K, V> d(K r2) {
            r1 = this;
            s.b$c<K, V> r1 = r1.f75153a
        L2:
            if (r1 == 0) goto L10
            K r0 = r1.f75157a
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto Ld
            goto L10
        Ld:
            s.b$c<K, V> r1 = r1.f75159c
            goto L2
        L10:
            return r1
    }

    public V e(K r2, V r3) {
            r1 = this;
            s.b$c r0 = r1.d(r2)
            if (r0 == 0) goto L9
            V r1 = r0.f75158b
            return r1
        L9:
            s.b$c r0 = new s.b$c
            r0.<init>(r2, r3)
            int r2 = r1.f75156d
            int r2 = r2 + 1
            r1.f75156d = r2
            s.b$c<K, V> r2 = r1.f75154b
            if (r2 != 0) goto L1d
            r1.f75153a = r0
            r1.f75154b = r0
            goto L23
        L1d:
            r2.f75159c = r0
            r0.f75160d = r2
            r1.f75154b = r0
        L23:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p370s.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            s.b r6 = (p370s.b) r6
            int r1 = r5.f75156d
            int r3 = r6.f75156d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            r1 = r5
            s.b$e r1 = (s.b.e) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            r3 = r6
            s.b$e r3 = (s.b.e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r3.next()
            if (r1 != 0) goto L3b
            if (r3 != 0) goto L43
        L3b:
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L53
            s.b$e r6 = (s.b.e) r6
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L53
            return r0
        L53:
            return r2
    }

    public V f(K r4) {
            r3 = this;
            s.b$c r4 = r3.d(r4)
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            int r1 = r3.f75156d
            int r1 = r1 + (-1)
            r3.f75156d = r1
            java.util.WeakHashMap<s.b$f<K, V>, java.lang.Boolean> r1 = r3.f75155c
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2e
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.next()
            s.b$f r2 = (s.b.f) r2
            r2.a(r4)
            goto L1e
        L2e:
            s.b$c<K, V> r1 = r4.f75160d
            if (r1 == 0) goto L37
            s.b$c<K, V> r2 = r4.f75159c
            r1.f75159c = r2
            goto L3b
        L37:
            s.b$c<K, V> r2 = r4.f75159c
            r3.f75153a = r2
        L3b:
            s.b$c<K, V> r2 = r4.f75159c
            if (r2 == 0) goto L42
            r2.f75160d = r1
            goto L44
        L42:
            r3.f75154b = r1
        L44:
            r4.f75159c = r0
            r4.f75160d = r0
            V r3 = r4.f75158b
            return r3
    }

    public final int hashCode() {
            r3 = this;
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L5:
            r1 = r3
            s.b$e r1 = (s.b.e) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            goto L5
        L1a:
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r3 = this;
            s.b$a r0 = new s.b$a
            s.b$c<K, V> r1 = r3.f75153a
            s.b$c<K, V> r2 = r3.f75154b
            r0.<init>(r1, r2)
            java.util.WeakHashMap<s.b$f<K, V>, java.lang.Boolean> r3 = r3.f75155c
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r3.put(r0, r1)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        Lb:
            r1 = r3
            s.b$e r1 = (s.b.e) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            boolean r1 = r1.hasNext()
            if (r1 == 0) goto Lb
            java.lang.String r1 = ", "
            r0.append(r1)
            goto Lb
        L2d:
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
