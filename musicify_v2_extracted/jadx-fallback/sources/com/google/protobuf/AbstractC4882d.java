package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4882d<E> extends java.util.AbstractList<E> implements com.google.protobuf.K.j<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f55848a;

    public AbstractC4882d() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f55848a = r0
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r1) {
            r0 = this;
            r0.d()
            boolean r0 = super.add(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r1, java.util.Collection<? extends E> r2) {
            r0 = this;
            r0.d()
            boolean r0 = super.addAll(r1, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends E> r1) {
            r0 = this;
            r0.d()
            boolean r0 = super.addAll(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
            r0 = this;
            r0.d()
            super.clear()
            return
    }

    public final void d() {
            r0 = this;
            boolean r0 = r0.f55848a
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof java.util.List
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r7 instanceof java.util.RandomAccess
            if (r1 != 0) goto L13
            boolean r6 = super.equals(r7)
            return r6
        L13:
            java.util.List r7 = (java.util.List) r7
            int r1 = r6.size()
            int r3 = r7.size()
            if (r1 == r3) goto L20
            return r2
        L20:
            r3 = r2
        L21:
            if (r3 >= r1) goto L35
            java.lang.Object r4 = r6.get(r3)
            java.lang.Object r5 = r7.get(r3)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L32
            return r2
        L32:
            int r3 = r3 + 1
            goto L21
        L35:
            return r0
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
            r4 = this;
            int r0 = r4.size()
            r1 = 1
            r2 = 0
        L6:
            if (r2 >= r0) goto L16
            int r1 = r1 * 31
            java.lang.Object r3 = r4.get(r2)
            int r3 = r3.hashCode()
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L6
        L16:
            return r1
    }

    @Override // com.google.protobuf.K.j
    public final void i() {
            r1 = this;
            r0 = 0
            r1.f55848a = r0
            return
    }

    @Override // com.google.protobuf.K.j
    public final boolean j() {
            r0 = this;
            boolean r0 = r0.f55848a
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract E remove(int r1);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            r1.d()
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 != r0) goto Lc
            r1 = 0
            return r1
        Lc:
            r1.remove(r2)
            r1 = 1
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection<?> r1) {
            r0 = this;
            r0.d()
            boolean r0 = super.removeAll(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection<?> r1) {
            r0 = this;
            r0.d()
            boolean r0 = super.retainAll(r1)
            return r0
    }
}
