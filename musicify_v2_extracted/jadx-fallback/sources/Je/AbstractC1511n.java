package Je;

/* JADX INFO: renamed from: Je.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1511n extends java.util.AbstractCollection implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object[] f9357a = null;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            Je.AbstractC1511n.f9357a = r0
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean addAll(java.util.Collection r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final void clear() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public void d(java.lang.Object[] r4) {
            r3 = this;
            Je.x r3 = r3.g()
            r0 = 0
        L5:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L15
            java.lang.Object r1 = r3.next()
            int r2 = r0 + 1
            r4[r0] = r1
            r0 = r2
            goto L5
        L15:
            return
    }

    public int e() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public int f() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public abstract Je.AbstractC1520x g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Je.x r0 = r0.g()
            return r0
    }

    public java.lang.Object[] n() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean removeAll(java.util.Collection r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean retainAll(java.util.Collection r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Spliterator spliterator() {
            r1 = this;
            r0 = 1296(0x510, float:1.816E-42)
            java.util.Spliterator r1 = java.util.Spliterators.spliterator(r1, r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = Je.AbstractC1511n.f9357a
            java.lang.Object[] r1 = r1.toArray(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r4) {
            r3 = this;
            r4.getClass()
            int r0 = r3.size()
            int r1 = r4.length
            if (r1 >= r0) goto L2d
            java.lang.Object[] r2 = r3.n()
            if (r2 != 0) goto L1c
            if (r1 == 0) goto L17
            r1 = 0
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
        L17:
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            goto L32
        L1c:
            int r0 = r3.f()
            int r3 = r3.e()
            java.lang.Class r4 = r4.getClass()
            java.lang.Object[] r3 = java.util.Arrays.copyOfRange(r2, r0, r3, r4)
            return r3
        L2d:
            if (r1 <= r0) goto L32
            r1 = 0
            r4[r0] = r1
        L32:
            r3.d(r4)
            return r4
    }
}
