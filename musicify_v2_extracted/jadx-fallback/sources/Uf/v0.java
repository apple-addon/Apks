package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<E> extends Uf.C2489o<E> implements java.util.Set<E> {
        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                boolean r0 = Uf.v0.a(r0, r1)
                return r0
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
                r0 = this;
                int r0 = Uf.v0.c(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends Uf.v0.a<E> implements java.util.SortedSet<E> {
        @Override // java.util.SortedSet
        public final java.util.Comparator<? super E> comparator() {
                r0 = this;
                java.util.Set r0 = r0.f22846a
                java.util.SortedSet r0 = (java.util.SortedSet) r0
                java.util.Comparator r0 = r0.comparator()
                return r0
        }

        @Override // java.util.SortedSet
        public final E first() {
                r3 = this;
                java.util.Set r0 = r3.f22846a
                java.util.Iterator r0 = r0.iterator()
                r0.getClass()
                Tf.j<? super E> r3 = r3.f22847b
                r3.getClass()
            Le:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                boolean r2 = r3.apply(r1)
                if (r2 == 0) goto Le
                return r1
            L1f:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }

        @Override // java.util.SortedSet
        public final java.util.SortedSet<E> headSet(E r3) {
                r2 = this;
                Uf.v0$b r0 = new Uf.v0$b
                java.util.Set r1 = r2.f22846a
                java.util.SortedSet r1 = (java.util.SortedSet) r1
                java.util.SortedSet r3 = r1.headSet(r3)
                Tf.j<? super E> r2 = r2.f22847b
                r0.<init>(r3, r2)
                return r0
        }

        @Override // java.util.SortedSet
        public final E last() {
                r3 = this;
                java.util.Set r0 = r3.f22846a
                java.util.SortedSet r0 = (java.util.SortedSet) r0
            L4:
                java.lang.Object r1 = r0.last()
                Tf.j<? super E> r2 = r3.f22847b
                boolean r2 = r2.apply(r1)
                if (r2 == 0) goto L11
                return r1
            L11:
                java.util.SortedSet r0 = r0.headSet(r1)
                goto L4
        }

        @Override // java.util.SortedSet
        public final java.util.SortedSet<E> subSet(E r3, E r4) {
                r2 = this;
                Uf.v0$b r0 = new Uf.v0$b
                java.util.Set r1 = r2.f22846a
                java.util.SortedSet r1 = (java.util.SortedSet) r1
                java.util.SortedSet r3 = r1.subSet(r3, r4)
                Tf.j<? super E> r2 = r2.f22847b
                r0.<init>(r3, r2)
                return r0
        }

        @Override // java.util.SortedSet
        public final java.util.SortedSet<E> tailSet(E r3) {
                r2 = this;
                Uf.v0$b r0 = new Uf.v0$b
                java.util.Set r1 = r2.f22846a
                java.util.SortedSet r1 = (java.util.SortedSet) r1
                java.util.SortedSet r3 = r1.tailSet(r3)
                Tf.j<? super E> r2 = r2.f22847b
                r0.<init>(r3, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> extends java.util.AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(java.util.Collection<?> r1) {
                r0 = this;
                boolean r0 = Uf.v0.e(r0, r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(java.util.Collection<?> r1) {
                r0 = this;
                r1.getClass()
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r0 = super.retainAll(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<E> extends java.util.AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean add(E r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean addAll(java.util.Collection<? extends E> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final void clear() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean removeAll(java.util.Collection<?> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean retainAll(java.util.Collection<?> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    public static boolean a(java.util.Set<?> r2, java.lang.Object r3) {
            if (r2 != r3) goto L3
            goto L19
        L3:
            boolean r0 = r3 instanceof java.util.Set
            if (r0 == 0) goto L1b
            java.util.Set r3 = (java.util.Set) r3
            int r0 = r2.size()     // Catch: java.lang.Throwable -> L1b
            int r1 = r3.size()     // Catch: java.lang.Throwable -> L1b
            if (r0 != r1) goto L1b
            boolean r2 = r2.containsAll(r3)     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L1b
        L19:
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public static Uf.v0.a b(java.util.Set r5, Tf.j r6) {
            r0 = 1
            r1 = 0
            r2 = 2
            boolean r3 = r5 instanceof java.util.SortedSet
            if (r3 == 0) goto L36
            java.util.SortedSet r5 = (java.util.SortedSet) r5
            boolean r3 = r5 instanceof Uf.v0.a
            if (r3 == 0) goto L2d
            Uf.v0$a r5 = (Uf.v0.a) r5
            Tf.j<? super E> r3 = r5.f22847b
            Tf.k r4 = new Tf.k
            r3.getClass()
            Tf.j[] r2 = new Tf.j[r2]
            r2[r1] = r3
            r2[r0] = r6
            java.util.List r6 = java.util.Arrays.asList(r2)
            r4.<init>(r6)
            Uf.v0$b r6 = new Uf.v0$b
            java.util.Set r5 = r5.f22846a
            java.util.SortedSet r5 = (java.util.SortedSet) r5
            r6.<init>(r5, r4)
            return r6
        L2d:
            Uf.v0$b r0 = new Uf.v0$b
            r5.getClass()
            r0.<init>(r5, r6)
            return r0
        L36:
            boolean r3 = r5 instanceof Uf.v0.a
            if (r3 == 0) goto L5c
            Uf.v0$a r5 = (Uf.v0.a) r5
            Tf.j<? super E> r3 = r5.f22847b
            Tf.k r4 = new Tf.k
            r3.getClass()
            Tf.j[] r2 = new Tf.j[r2]
            r2[r1] = r3
            r2[r0] = r6
            java.util.List r6 = java.util.Arrays.asList(r2)
            r4.<init>(r6)
            Uf.v0$a r6 = new Uf.v0$a
            java.util.Set r5 = r5.f22846a
            java.util.Set r5 = (java.util.Set) r5
            java.util.Set r5 = (java.util.Set) r5
            r6.<init>(r5, r4)
            return r6
        L5c:
            Uf.v0$a r0 = new Uf.v0$a
            r5.getClass()
            java.util.Set r5 = (java.util.Set) r5
            java.util.Set r5 = (java.util.Set) r5
            r0.<init>(r5, r6)
            return r0
    }

    public static int c(java.util.Set<?> r3) {
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
            r1 = r0
        L6:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r3.next()
            if (r2 == 0) goto L17
            int r2 = r2.hashCode()
            goto L18
        L17:
            r2 = r0
        L18:
            int r1 = r1 + r2
            int r1 = ~r1
            int r1 = ~r1
            goto L6
        L1c:
            return r1
    }

    public static Uf.u0 d(Uf.L r1, Uf.L r2) {
            java.lang.String r0 = "set1"
            F3.m.u(r1, r0)
            java.lang.String r0 = "set2"
            F3.m.u(r2, r0)
            Uf.u0 r0 = new Uf.u0
            r0.<init>(r1, r2)
            return r0
    }

    public static boolean e(java.util.Set<?> r3, java.util.Collection<?> r4) {
            r4.getClass()
            boolean r0 = r4 instanceof Uf.f0
            if (r0 == 0) goto Ld
            Uf.f0 r4 = (Uf.f0) r4
            java.util.Set r4 = r4.e0()
        Ld:
            boolean r0 = r4 instanceof java.util.Set
            r1 = 0
            if (r0 == 0) goto L39
            int r0 = r4.size()
            int r2 = r3.size()
            if (r0 <= r2) goto L39
            java.util.Iterator r3 = r3.iterator()
            r4.getClass()
        L23:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.next()
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L23
            r3.remove()
            r1 = 1
            goto L23
        L38:
            return r1
        L39:
            java.util.Iterator r4 = r4.iterator()
        L3d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r4.next()
            boolean r0 = r3.remove(r0)
            r1 = r1 | r0
            goto L3d
        L4d:
            return r1
    }
}
