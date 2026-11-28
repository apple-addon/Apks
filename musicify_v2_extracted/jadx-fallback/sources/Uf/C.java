package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C<E> extends java.util.AbstractCollection<E> implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object[] f22664a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<E> extends Uf.C.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object[] f22665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f22667c;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "initialCapacity"
                Fi.i.d(r2, r0)
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r1.f22665a = r2
                r2 = 0
                r1.f22666b = r2
                return
        }

        public final void c(java.lang.Object r4) {
                r3 = this;
                r4.getClass()
                int r0 = r3.f22666b
                int r0 = r0 + 1
                r3.f(r0)
                java.lang.Object[] r0 = r3.f22665a
                int r1 = r3.f22666b
                int r2 = r1 + 1
                r3.f22666b = r2
                r0[r1] = r4
                return
        }

        public final void d(java.lang.Object... r5) {
                r4 = this;
                int r0 = r5.length
                com.apple.android.music.library3.librarypin.q.g(r0, r5)
                int r1 = r4.f22666b
                int r1 = r1 + r0
                r4.f(r1)
                java.lang.Object[] r1 = r4.f22665a
                int r2 = r4.f22666b
                r3 = 0
                java.lang.System.arraycopy(r5, r3, r1, r2, r0)
                int r5 = r4.f22666b
                int r5 = r5 + r0
                r4.f22666b = r5
                return
        }

        public final void e(java.lang.Iterable r4) {
                r3 = this;
                boolean r0 = r4 instanceof java.util.Collection
                if (r0 == 0) goto L22
                r0 = r4
                java.util.Collection r0 = (java.util.Collection) r0
                int r1 = r3.f22666b
                int r2 = r0.size()
                int r2 = r2 + r1
                r3.f(r2)
                boolean r1 = r0 instanceof Uf.C
                if (r1 == 0) goto L22
                Uf.C r0 = (Uf.C) r0
                java.lang.Object[] r4 = r3.f22665a
                int r1 = r3.f22666b
                int r4 = r0.e(r1, r4)
                r3.f22666b = r4
                return
            L22:
                java.util.Iterator r4 = r4.iterator()
            L26:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L34
                java.lang.Object r0 = r4.next()
                r3.a(r0)
                goto L26
            L34:
                return
        }

        public final void f(int r4) {
                r3 = this;
                java.lang.Object[] r0 = r3.f22665a
                int r1 = r0.length
                r2 = 0
                if (r1 >= r4) goto L14
                int r1 = r0.length
                int r4 = Uf.C.b.b(r1, r4)
                java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
                r3.f22665a = r4
                r3.f22667c = r2
                return
            L14:
                boolean r4 = r3.f22667c
                if (r4 == 0) goto L22
                java.lang.Object r4 = r0.clone()
                java.lang.Object[] r4 = (java.lang.Object[]) r4
                r3.f22665a = r4
                r3.f22667c = r2
            L22:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<E> {
        public static int b(int r1, int r2) {
                if (r2 < 0) goto L17
                int r0 = r1 >> 1
                int r1 = r1 + r0
                int r1 = r1 + 1
                if (r1 >= r2) goto L11
                int r2 = r2 + (-1)
                int r1 = java.lang.Integer.highestOneBit(r2)
                int r1 = r1 << 1
            L11:
                if (r1 >= 0) goto L16
                r1 = 2147483647(0x7fffffff, float:NaN)
            L16:
                return r1
            L17:
                java.lang.AssertionError r1 = new java.lang.AssertionError
                java.lang.String r2 = "cannot store more than MAX_VALUE elements"
                r1.<init>(r2)
                throw r1
        }

        public abstract Uf.C.b<E> a(E r1);
    }

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            Uf.C.f22664a = r0
            return
    }

    public C() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean add(E r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean addAll(java.util.Collection<? extends E> r1) {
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

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(java.lang.Object r1);

    public Uf.E<E> d() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            return r1
        Lb:
            java.lang.Object[] r0 = Uf.C.f22664a
            java.lang.Object[] r1 = r1.toArray(r0)
            Uf.E$b r0 = Uf.E.f22670b
            int r0 = r1.length
            Uf.l0 r1 = Uf.E.s(r0, r1)
            return r1
    }

    public int e(int r3, java.lang.Object[] r4) {
            r2 = this;
            Uf.z0 r2 = r2.r()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L14
            java.lang.Object r0 = r2.next()
            int r1 = r3 + 1
            r4[r3] = r0
            r3 = r1
            goto L4
        L14:
            return r3
    }

    public java.lang.Object[] f() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int g() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Uf.z0 r0 = r0.r()
            return r0
    }

    public int n() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public abstract boolean q();

    public abstract Uf.z0<E> r();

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
    public final boolean removeAll(java.util.Collection<?> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean retainAll(java.util.Collection<?> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = Uf.C.f22664a
            java.lang.Object[] r1 = r1.toArray(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] r3) {
            r2 = this;
            r3.getClass()
            int r0 = r2.size()
            int r1 = r3.length
            if (r1 >= r0) goto L30
            java.lang.Object[] r1 = r2.f()
            if (r1 == 0) goto L21
            int r0 = r2.n()
            int r2 = r2.g()
            java.lang.Class r3 = r3.getClass()
            java.lang.Object[] r2 = java.util.Arrays.copyOfRange(r1, r0, r2, r3)
            return r2
        L21:
            java.lang.Class r3 = r3.getClass()
            java.lang.Class r3 = r3.getComponentType()
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r0)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            goto L36
        L30:
            int r1 = r3.length
            if (r1 <= r0) goto L36
            r1 = 0
            r3[r0] = r1
        L36:
            r0 = 0
            r2.e(r0, r3)
            return r3
    }

    public java.lang.Object writeReplace() {
            r2 = this;
            Uf.E$c r0 = new Uf.E$c
            java.lang.Object[] r1 = Uf.C.f22664a
            java.lang.Object[] r2 = r2.toArray(r1)
            r0.<init>(r2)
            return r0
    }
}
