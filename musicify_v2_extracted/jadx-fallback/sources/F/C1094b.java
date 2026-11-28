package F;

/* JADX INFO: renamed from: F.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1094b<E> implements java.util.Collection<E>, java.util.Set<E>, p328pi.b, p328pi.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f3585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3586c;

    /* JADX INFO: renamed from: F.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends F.AbstractC1097e<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F.C1094b<E> f3587d;

        public a(F.C1094b r1) {
                r0 = this;
                r0.f3587d = r1
                int r1 = r1.f3586c
                r0.<init>(r1)
                return
        }

        @Override // F.AbstractC1097e
        public final E a(int r1) {
                r0 = this;
                F.b<E> r0 = r0.f3587d
                java.lang.Object[] r0 = r0.f3585b
                r0 = r0[r1]
                return r0
        }

        @Override // F.AbstractC1097e
        public final void b(int r1) {
                r0 = this;
                F.b<E> r0 = r0.f3587d
                r0.d(r1)
                return
        }
    }

    public C1094b(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = G.a.f4525a
            r0.f3584a = r1
            java.lang.Object[] r1 = G.a.f4527c
            r0.f3585b = r1
            return
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E r11) {
            r10 = this;
            int r0 = r10.f3586c
            r1 = 0
            if (r11 != 0) goto Lc
            r2 = 0
            int r2 = E1.M.k(r10, r2, r1)
            r3 = r1
            goto L17
        Lc:
            int r2 = r11.hashCode()
            int r3 = E1.M.k(r10, r11, r2)
            r9 = r3
            r3 = r2
            r2 = r9
        L17:
            if (r2 < 0) goto L1a
            return r1
        L1a:
            int r2 = ~r2
            int[] r4 = r10.f3584a
            int r5 = r4.length
            if (r0 < r5) goto L4e
            r5 = 8
            if (r0 < r5) goto L28
            int r5 = r0 >> 1
            int r5 = r5 + r0
            goto L2d
        L28:
            r6 = 4
            if (r0 < r6) goto L2c
            goto L2d
        L2c:
            r5 = r6
        L2d:
            java.lang.Object[] r6 = r10.f3585b
            E1.M.d(r10, r5)
            int r5 = r10.f3586c
            if (r0 != r5) goto L48
            int[] r5 = r10.f3584a
            int r7 = r5.length
            if (r7 != 0) goto L3c
            goto L4e
        L3c:
            int r7 = r4.length
            r8 = 6
            p242la.C5335f0.k(r1, r7, r8, r4, r5)
            java.lang.Object[] r4 = r10.f3585b
            int r5 = r6.length
            p242la.C5335f0.l(r1, r5, r8, r6, r4)
            goto L4e
        L48:
            java.util.ConcurrentModificationException r10 = new java.util.ConcurrentModificationException
            r10.<init>()
            throw r10
        L4e:
            if (r2 >= r0) goto L5c
            int[] r1 = r10.f3584a
            int r4 = r2 + 1
            p242la.C5335f0.f(r4, r2, r0, r1, r1)
            java.lang.Object[] r1 = r10.f3585b
            p242la.C5335f0.g(r4, r2, r0, r1, r1)
        L5c:
            int r1 = r10.f3586c
            if (r0 != r1) goto L70
            int[] r0 = r10.f3584a
            int r4 = r0.length
            if (r2 >= r4) goto L70
            r0[r2] = r3
            java.lang.Object[] r0 = r10.f3585b
            r0[r2] = r11
            r11 = 1
            int r1 = r1 + r11
            r10.f3586c = r1
            return r11
        L70:
            java.util.ConcurrentModificationException r10 = new java.util.ConcurrentModificationException
            r10.<init>()
            throw r10
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection<? extends E> r8) {
            r7 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r8, r0)
            int r0 = r7.f3586c
            int r1 = r8.size()
            int r1 = r1 + r0
            int r0 = r7.f3586c
            int[] r2 = r7.f3584a
            int r3 = r2.length
            r4 = 0
            if (r3 >= r1) goto L2a
            java.lang.Object[] r3 = r7.f3585b
            E1.M.d(r7, r1)
            int r1 = r7.f3586c
            if (r1 <= 0) goto L2a
            int[] r5 = r7.f3584a
            r6 = 6
            p242la.C5335f0.k(r4, r1, r6, r2, r5)
            java.lang.Object[] r1 = r7.f3585b
            int r2 = r7.f3586c
            p242la.C5335f0.l(r4, r2, r6, r3, r1)
        L2a:
            int r1 = r7.f3586c
            if (r1 != r0) goto L43
            java.util.Iterator r8 = r8.iterator()
        L32:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r8.next()
            boolean r0 = r7.add(r0)
            r4 = r4 | r0
            goto L32
        L42:
            return r4
        L43:
            java.util.ConcurrentModificationException r7 = new java.util.ConcurrentModificationException
            r7.<init>()
            throw r7
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
            r1 = this;
            int r0 = r1.f3586c
            if (r0 == 0) goto Lf
            int[] r0 = G.a.f4525a
            r1.f3584a = r0
            java.lang.Object[] r0 = G.a.f4527c
            r1.f3585b = r0
            r0 = 0
            r1.f3586c = r0
        Lf:
            int r1 = r1.f3586c
            if (r1 != 0) goto L14
            return
        L14:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L9
            r3 = 0
            int r2 = E1.M.k(r2, r3, r0)
            goto L11
        L9:
            int r1 = r3.hashCode()
            int r2 = E1.M.k(r2, r3, r1)
        L11:
            if (r2 < 0) goto L15
            r2 = 1
            return r2
        L15:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L9
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    public final E d(int r9) {
            r8 = this;
            int r0 = r8.f3586c
            java.lang.Object[] r1 = r8.f3585b
            r2 = r1[r9]
            r3 = 1
            if (r0 > r3) goto Ld
            r8.clear()
            return r2
        Ld:
            int r3 = r0 + (-1)
            int[] r4 = r8.f3584a
            int r5 = r4.length
            r6 = 8
            if (r5 <= r6) goto L41
            int r5 = r4.length
            int r5 = r5 / 3
            if (r0 >= r5) goto L41
            if (r0 <= r6) goto L21
            int r5 = r0 >> 1
            int r6 = r0 + r5
        L21:
            E1.M.d(r8, r6)
            if (r9 <= 0) goto L32
            int[] r5 = r8.f3584a
            r6 = 0
            r7 = 6
            p242la.C5335f0.k(r6, r9, r7, r4, r5)
            java.lang.Object[] r5 = r8.f3585b
            p242la.C5335f0.l(r6, r9, r7, r1, r5)
        L32:
            if (r9 >= r3) goto L52
            int[] r5 = r8.f3584a
            int r6 = r9 + 1
            p242la.C5335f0.f(r9, r6, r0, r4, r5)
            java.lang.Object[] r4 = r8.f3585b
            p242la.C5335f0.g(r9, r6, r0, r1, r4)
            goto L52
        L41:
            if (r9 >= r3) goto L4d
            int r1 = r9 + 1
            p242la.C5335f0.f(r9, r1, r0, r4, r4)
            java.lang.Object[] r4 = r8.f3585b
            p242la.C5335f0.g(r9, r1, r0, r4, r4)
        L4d:
            java.lang.Object[] r9 = r8.f3585b
            r1 = 0
            r9[r3] = r1
        L52:
            int r9 = r8.f3586c
            if (r0 != r9) goto L59
            r8.f3586c = r3
            return r2
        L59:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof java.util.Set
            r2 = 0
            if (r1 == 0) goto L2c
            int r1 = r6.f3586c
            r3 = r7
            java.util.Set r3 = (java.util.Set) r3
            int r3 = r3.size()
            if (r1 == r3) goto L15
            return r2
        L15:
            int r1 = r6.f3586c     // Catch: java.lang.Throwable -> L2c
            r3 = r2
        L18:
            if (r3 >= r1) goto L2b
            java.lang.Object[] r4 = r6.f3585b     // Catch: java.lang.Throwable -> L2c
            r4 = r4[r3]     // Catch: java.lang.Throwable -> L2c
            r5 = r7
            java.util.Set r5 = (java.util.Set) r5     // Catch: java.lang.Throwable -> L2c
            boolean r4 = r5.contains(r4)     // Catch: java.lang.Throwable -> L2c
            if (r4 != 0) goto L28
            return r2
        L28:
            int r3 = r3 + 1
            goto L18
        L2b:
            return r0
        L2c:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
            r4 = this;
            int[] r0 = r4.f3584a
            int r4 = r4.f3586c
            r1 = 0
            r2 = r1
        L6:
            if (r1 >= r4) goto Le
            r3 = r0[r1]
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L6
        Le:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.f3586c
            if (r0 > 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            F.b$a r0 = new F.b$a
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L9
            r3 = 0
            int r3 = E1.M.k(r2, r3, r0)
            goto L11
        L9:
            int r1 = r3.hashCode()
            int r3 = E1.M.k(r2, r3, r1)
        L11:
            if (r3 < 0) goto L18
            r2.d(r3)
            r2 = 1
            return r2
        L18:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.remove(r1)
            r0 = r0 | r1
            goto La
        L1a:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r5.f3586c
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
        La:
            r3 = -1
            if (r3 >= r0) goto L21
            r3 = r6
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object[] r4 = r5.f3585b
            r4 = r4[r0]
            boolean r3 = p042bi.v.T(r3, r4)
            if (r3 != 0) goto L1e
            r5.d(r0)
            r2 = r1
        L1e:
            int r0 = r0 + (-1)
            goto La
        L21:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f3586c
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray() {
            r2 = this;
            java.lang.Object[] r0 = r2.f3585b
            r1 = 0
            int r2 = r2.f3586c
            java.lang.Object[] r2 = p242la.C5335f0.n(r0, r1, r2)
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] r3) {
            r2 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r2.f3586c
            int r1 = r3.length
            if (r1 >= r0) goto L19
            java.lang.Class r3 = r3.getClass()
            java.lang.Class r3 = r3.getComponentType()
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r0)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            goto L1f
        L19:
            int r1 = r3.length
            if (r1 <= r0) goto L1f
            r1 = 0
            r3[r0] = r1
        L1f:
            java.lang.Object[] r0 = r2.f3585b
            int r2 = r2.f3586c
            r1 = 0
            p242la.C5335f0.g(r1, r1, r2, r0, r3)
            return r3
    }

    public final java.lang.String toString() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L9
            java.lang.String r4 = "{}"
            return r4
        L9:
            int r0 = r4.f3586c
            int r0 = r0 * 14
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r4.f3586c
            r2 = 0
        L1a:
            if (r2 >= r0) goto L35
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r1.append(r3)
        L23:
            java.lang.Object[] r3 = r4.f3585b
            r3 = r3[r2]
            if (r3 == r4) goto L2d
            r1.append(r3)
            goto L32
        L2d:
            java.lang.String r3 = "(this Set)"
            r1.append(r3)
        L32:
            int r2 = r2 + 1
            goto L1a
        L35:
            r4 = 125(0x7d, float:1.75E-43)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }
}
