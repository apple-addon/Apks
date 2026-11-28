package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends O2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f14414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G5.m f14415b;

    /* JADX INFO: renamed from: O2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0146a extends kotlin.jvm.internal.n implements p308oi.l<java.util.Map.Entry<O2.e.a<?>, java.lang.Object>, java.lang.CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O2.a.C0146a f14416a = null;

        static {
                O2.a$a r0 = new O2.a$a
                r1 = 1
                r0.<init>(r1)
                O2.a.C0146a.f14416a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.CharSequence invoke(java.util.Map.Entry<O2.e.a<?>, java.lang.Object> r4) {
                r3 = this;
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.String r3 = "entry"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.Object r3 = r4.getValue()
                boolean r0 = r3 instanceof byte[]
                if (r0 == 0) goto L1b
                byte[] r3 = (byte[]) r3
                java.lang.String r0 = ", "
                r1 = 56
                r2 = 0
                java.lang.String r3 = p042bi.n.a0(r3, r0, r2, r1)
                goto L23
            L1b:
                java.lang.Object r3 = r4.getValue()
                java.lang.String r3 = java.lang.String.valueOf(r3)
            L23:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "  "
                r0.<init>(r1)
                java.lang.Object r4 = r4.getKey()
                O2.e$a r4 = (O2.e.a) r4
                java.lang.String r4 = r4.f14422a
                java.lang.String r1 = " = "
                java.lang.String r3 = F9.k.c(r0, r4, r1, r3)
                return r3
        }
    }

    public a() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r1)
            return
    }

    public a(java.util.LinkedHashMap r2, boolean r3) {
            r1 = this;
            r1.<init>()
            r1.f14414a = r2
            G5.m r2 = new G5.m
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r3)
            r2.f5051a = r0
            r1.f14415b = r2
            return
    }

    public /* synthetic */ a(boolean r2, int r3) {
            r1 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 1
        La:
            r1.<init>(r0, r2)
            return
    }

    @Override // O2.e
    public final java.util.Map<O2.e.a<?>, java.lang.Object> a() {
            r5 = this;
            java.util.LinkedHashMap r5 = r5.f14414a
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            int r0 = p042bi.G.n(r0)
            r1 = 16
            if (r0 >= r1) goto L17
            r0 = r1
        L17:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L20:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getValue()
            boolean r3 = r2 instanceof byte[]
            if (r3 == 0) goto L4a
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Object r0 = r0.getKey()
            byte[] r2 = (byte[]) r2
            int r4 = r2.length
            byte[] r2 = java.util.Arrays.copyOf(r2, r4)
            java.lang.String r4 = "copyOf(this, size)"
            kotlin.jvm.internal.l.f(r2, r4)
            r3.<init>(r0, r2)
            goto L57
        L4a:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r3.<init>(r2, r0)
        L57:
            java.lang.Object r0 = r3.getFirst()
            java.lang.Object r2 = r3.getSecond()
            r1.put(r0, r2)
            goto L20
        L63:
            java.util.Map r5 = java.util.Collections.unmodifiableMap(r1)
            java.lang.String r0 = "unmodifiableMap(map)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }

    @Override // O2.e
    public final <T> boolean b(O2.e.a<T> r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f14414a
            boolean r1 = r1.containsKey(r2)
            return r1
    }

    @Override // O2.e
    public final <T> T c(O2.e.a<T> r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f14414a
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof byte[]
            if (r2 == 0) goto L1b
            byte[] r1 = (byte[]) r1
            int r2 = r1.length
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(this, size)"
            kotlin.jvm.internal.l.f(r1, r2)
        L1b:
            return r1
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof O2.a
            r1 = 0
            if (r0 != 0) goto L6
            goto L62
        L6:
            O2.a r6 = (O2.a) r6
            java.util.LinkedHashMap r0 = r6.f14414a
            java.util.LinkedHashMap r5 = r5.f14414a
            r2 = 1
            if (r0 != r5) goto L10
            goto L63
        L10:
            int r0 = r0.size()
            int r3 = r5.size()
            if (r0 == r3) goto L1b
            goto L62
        L1b:
            java.util.LinkedHashMap r6 = r6.f14414a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L24
            goto L63
        L24:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2c:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.Object r3 = r5.get(r3)
            if (r3 == 0) goto L5f
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L5a
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L5f
            byte[] r0 = (byte[]) r0
            byte[] r3 = (byte[]) r3
            boolean r0 = java.util.Arrays.equals(r0, r3)
            if (r0 == 0) goto L5f
            r0 = r2
            goto L60
        L5a:
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            goto L60
        L5f:
            r0 = r1
        L60:
            if (r0 != 0) goto L2c
        L62:
            return r1
        L63:
            return r2
    }

    public final void f() {
            r1 = this;
            G5.m r1 = r1.f14415b
            java.lang.Object r1 = r1.f5051a
            java.util.concurrent.atomic.AtomicBoolean r1 = (java.util.concurrent.atomic.AtomicBoolean) r1
            boolean r1 = r1.get()
            if (r1 != 0) goto Ld
            return
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Do mutate preferences once returned to DataStore."
            r1.<init>(r0)
            throw r1
    }

    public final void g(O2.e.a r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f()
            java.util.LinkedHashMap r1 = r1.f14414a
            r1.remove(r2)
            return
    }

    public final <T> void h(O2.e.a<T> r2, T r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.i(r2, r3)
            return
    }

    public final int hashCode() {
            r3 = this;
            java.util.LinkedHashMap r3 = r3.f14414a
            java.util.Set r3 = r3.entrySet()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        Ld:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            boolean r2 = r1 instanceof byte[]
            if (r2 == 0) goto L28
            byte[] r1 = (byte[]) r1
            int r1 = java.util.Arrays.hashCode(r1)
            goto L2c
        L28:
            int r1 = r1.hashCode()
        L2c:
            int r0 = r0 + r1
            goto Ld
        L2e:
            return r0
    }

    public final void i(O2.e.a<?> r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f()
            if (r3 != 0) goto Le
            r1.g(r2)
            return
        Le:
            boolean r0 = r3 instanceof java.util.Set
            java.util.LinkedHashMap r1 = r1.f14414a
            if (r0 == 0) goto L29
            java.util.Set r3 = (java.util.Set) r3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r3 = p042bi.v.R0(r3)
            java.util.Set r3 = java.util.Collections.unmodifiableSet(r3)
            java.lang.String r0 = "unmodifiableSet(set.toSet())"
            kotlin.jvm.internal.l.f(r3, r0)
            r1.put(r2, r3)
            return
        L29:
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L3d
            byte[] r3 = (byte[]) r3
            int r0 = r3.length
            byte[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r0 = "copyOf(this, size)"
            kotlin.jvm.internal.l.f(r3, r0)
            r1.put(r2, r3)
            return
        L3d:
            r1.put(r2, r3)
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.LinkedHashMap r6 = r6.f14414a
            java.util.Set r6 = r6.entrySet()
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r3 = "\n}"
            O2.a$a r4 = O2.a.C0146a.f14416a
            java.lang.String r1 = ",\n"
            java.lang.String r2 = "{\n"
            r5 = 24
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
