package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<F, T> extends java.util.AbstractList<T> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<F> f22716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tf.e<? super F, ? extends T> f22717b;

        /* JADX INFO: renamed from: Uf.S$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0236a extends Uf.y0<F, T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Uf.S.a f22718b;

            public C0236a(Uf.S.a r1, java.util.ListIterator r2) {
                    r0 = this;
                    r0.f22718b = r1
                    r0.<init>(r2)
                    return
            }

            @Override // Uf.x0
            public final T a(F r1) {
                    r0 = this;
                    Uf.S$a r0 = r0.f22718b
                    Tf.e<? super F, ? extends T> r0 = r0.f22717b
                    java.lang.Object r0 = r0.apply(r1)
                    return r0
            }
        }

        public a(Tf.e r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r2.getClass()
                java.util.List r2 = (java.util.List) r2
                r0.f22716a = r2
                r0.f22717b = r1
                return
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
                r0 = this;
                java.util.List<F> r0 = r0.f22716a
                r0.clear()
                return
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int r2) {
                r1 = this;
                java.util.List<F> r0 = r1.f22716a
                java.lang.Object r2 = r0.get(r2)
                Tf.e<? super F, ? extends T> r1 = r1.f22717b
                java.lang.Object r1 = r1.apply(r2)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
                r0 = this;
                java.util.List<F> r0 = r0.f22716a
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final java.util.Iterator<T> iterator() {
                r0 = this;
                java.util.ListIterator r0 = r0.listIterator()
                return r0
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.util.ListIterator<T> listIterator(int r3) {
                r2 = this;
                Uf.S$a$a r0 = new Uf.S$a$a
                java.util.List<F> r1 = r2.f22716a
                java.util.ListIterator r3 = r1.listIterator(r3)
                r0.<init>(r2, r3)
                return r0
        }

        @Override // java.util.AbstractList, java.util.List
        public final T remove(int r2) {
                r1 = this;
                java.util.List<F> r0 = r1.f22716a
                java.lang.Object r2 = r0.remove(r2)
                Tf.e<? super F, ? extends T> r1 = r1.f22717b
                java.lang.Object r1 = r1.apply(r2)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r0 = this;
                java.util.List<F> r0 = r0.f22716a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<F, T> extends java.util.AbstractSequentialList<T> implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<F> f22719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tf.e<? super F, ? extends T> f22720b;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Uf.y0<F, T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Uf.S.b f22721b;

            public a(Uf.S.b r1, java.util.ListIterator r2) {
                    r0 = this;
                    r0.f22721b = r1
                    r0.<init>(r2)
                    return
            }

            @Override // Uf.x0
            public final T a(F r1) {
                    r0 = this;
                    Uf.S$b r0 = r0.f22721b
                    Tf.e<? super F, ? extends T> r0 = r0.f22720b
                    java.lang.Object r0 = r0.apply(r1)
                    return r0
            }
        }

        public b(Tf.e r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r2.getClass()
                java.util.List r2 = (java.util.List) r2
                r0.f22719a = r2
                r0.f22720b = r1
                return
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
                r0 = this;
                java.util.List<F> r0 = r0.f22719a
                r0.clear()
                return
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public final java.util.ListIterator<T> listIterator(int r3) {
                r2 = this;
                Uf.S$b$a r0 = new Uf.S$b$a
                java.util.List<F> r1 = r2.f22719a
                java.util.ListIterator r3 = r1.listIterator(r3)
                r0.<init>(r2, r3)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r0 = this;
                java.util.List<F> r0 = r0.f22719a
                int r0 = r0.size()
                return r0
        }
    }

    public static java.util.AbstractList a(Tf.e r1, java.util.List r2) {
            boolean r0 = r2 instanceof java.util.RandomAccess
            if (r0 == 0) goto La
            Uf.S$a r0 = new Uf.S$a
            r0.<init>(r1, r2)
            return r0
        La:
            Uf.S$b r0 = new Uf.S$b
            r0.<init>(r1, r2)
            return r0
    }
}
