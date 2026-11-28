package Uf;

/* JADX INFO: renamed from: Uf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2489o<E> extends java.util.AbstractCollection<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set f22846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Tf.j<? super E> f22847b;

    public C2489o(java.util.Set r1, Tf.j r2) {
            r0 = this;
            r0.<init>()
            java.util.Set r1 = (java.util.Set) r1
            r0.f22846a = r1
            r0.f22847b = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E r2) {
            r1 = this;
            Tf.j<? super E> r0 = r1.f22847b
            boolean r0 = r0.apply(r2)
            F3.m.n(r0)
            java.util.Set r1 = r1.f22846a
            boolean r1 = r1.add(r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends E> r4) {
            r3 = this;
            java.util.Iterator r0 = r4.iterator()
        L4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            Tf.j<? super E> r2 = r3.f22847b
            boolean r1 = r2.apply(r1)
            F3.m.n(r1)
            goto L4
        L18:
            java.util.Set r3 = r3.f22846a
            boolean r3 = r3.addAll(r4)
            return r3
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r5 = this;
            java.util.Set r0 = r5.f22846a
            boolean r1 = r0 instanceof java.util.RandomAccess
            Tf.j<? super E> r5 = r5.f22847b
            if (r1 == 0) goto L42
            boolean r1 = r0 instanceof java.util.List
            if (r1 == 0) goto L42
            java.util.List r0 = (java.util.List) r0
            r5.getClass()
            r1 = 0
            r2 = r1
        L13:
            int r3 = r0.size()
            if (r1 >= r3) goto L36
            java.lang.Object r3 = r0.get(r1)
            boolean r4 = r5.apply(r3)
            if (r4 != 0) goto L33
            if (r1 <= r2) goto L31
            r0.set(r2, r3)     // Catch: java.lang.IllegalArgumentException -> L29 java.lang.UnsupportedOperationException -> L2d
            goto L31
        L29:
            Re.M.h(r0, r5, r2, r1)
            goto L5d
        L2d:
            Re.M.h(r0, r5, r2, r1)
            goto L5d
        L31:
            int r2 = r2 + 1
        L33:
            int r1 = r1 + 1
            goto L13
        L36:
            int r5 = r0.size()
            java.util.List r5 = r0.subList(r2, r5)
            r5.clear()
            return
        L42:
            java.util.Iterator r0 = r0.iterator()
            r5.getClass()
        L49:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5d
            java.lang.Object r1 = r0.next()
            boolean r1 = r5.apply(r1)
            if (r1 == 0) goto L49
            r0.remove()
            goto L49
        L5d:
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            java.util.Set r0 = r2.f22846a
            java.util.Set r0 = (java.util.Set) r0
            r0.getClass()
            r1 = 0
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Throwable -> Ld
            goto Le
        Ld:
            r0 = r1
        Le:
            if (r0 == 0) goto L17
            Tf.j<? super E> r2 = r2.f22847b
            boolean r2 = r2.apply(r3)
            return r2
        L17:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r2) {
            r1 = this;
            java.util.Iterator r2 = r2.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L4
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
            r5 = this;
            java.util.Set r0 = r5.f22846a
            java.util.Iterator r0 = r0.iterator()
            Tf.j<? super E> r5 = r5.f22847b
            java.lang.String r1 = "predicate"
            F3.m.u(r5, r1)
            r1 = 0
            r2 = r1
        Lf:
            boolean r3 = r0.hasNext()
            r4 = -1
            if (r3 == 0) goto L24
            java.lang.Object r3 = r0.next()
            boolean r3 = r5.apply(r3)
            if (r3 == 0) goto L21
            goto L25
        L21:
            int r2 = r2 + 1
            goto Lf
        L24:
            r2 = r4
        L25:
            r5 = 1
            if (r2 == r4) goto L29
            r1 = r5
        L29:
            r5 = r5 ^ r1
            return r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<E> iterator() {
            r2 = this;
            java.util.Set r0 = r2.f22846a
            java.util.Iterator r0 = r0.iterator()
            r0.getClass()
            Tf.j<? super E> r2 = r2.f22847b
            r2.getClass()
            Uf.N r1 = new Uf.N
            r1.<init>(r0, r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L10
            java.util.Set r1 = r1.f22846a
            boolean r1 = r1.remove(r2)
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(java.util.Collection<?> r5) {
            r4 = this;
            java.util.Set r0 = r4.f22846a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r0.next()
            Tf.j<? super E> r3 = r4.f22847b
            boolean r3 = r3.apply(r2)
            if (r3 == 0) goto L7
            boolean r2 = r5.contains(r2)
            if (r2 == 0) goto L7
            r0.remove()
            r1 = 1
            goto L7
        L24:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r5) {
            r4 = this;
            java.util.Set r0 = r4.f22846a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r0.next()
            Tf.j<? super E> r3 = r4.f22847b
            boolean r3 = r3.apply(r2)
            if (r3 == 0) goto L7
            boolean r2 = r5.contains(r2)
            if (r2 != 0) goto L7
            r0.remove()
            r1 = 1
            goto L7
        L24:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
            r4 = this;
            java.util.Set r0 = r4.f22846a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r0.next()
            Tf.j<? super E> r3 = r4.f22847b
            boolean r2 = r3.apply(r2)
            if (r2 == 0) goto L7
            int r1 = r1 + 1
            goto L7
        L1c:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Uf.Q.a(r0, r1)
            java.lang.Object[] r1 = r0.toArray()
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Uf.Q.a(r0, r1)
            java.lang.Object[] r1 = r0.toArray(r2)
            return r1
    }
}
