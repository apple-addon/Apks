package p042bi;

/* JADX INFO: renamed from: bi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3139c<E> extends p042bi.AbstractC3137a<E> implements java.util.List<E> {

    /* JADX INFO: renamed from: bi.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(int r4, int r5, int r6) {
                java.lang.String r0 = "startIndex: "
                if (r4 < 0) goto L15
                if (r5 > r6) goto L15
                if (r4 > r5) goto L9
                return
            L9:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r1 = " > endIndex: "
                java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
                r6.<init>(r4)
                throw r6
            L15:
                java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
                java.lang.String r2 = ", endIndex: "
                java.lang.String r3 = ", size: "
                java.lang.StringBuilder r4 = A.e.d(r0, r4, r2, r5, r3)
                r4.append(r6)
                java.lang.String r4 = r4.toString()
                r1.<init>(r4)
                throw r1
        }

        public static void b(int r4, int r5, int r6) {
                java.lang.String r0 = "fromIndex: "
                if (r4 < 0) goto L15
                if (r5 > r6) goto L15
                if (r4 > r5) goto L9
                return
            L9:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r1 = " > toIndex: "
                java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
                r6.<init>(r4)
                throw r6
            L15:
                java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
                java.lang.String r2 = ", toIndex: "
                java.lang.String r3 = ", size: "
                java.lang.StringBuilder r4 = A.e.d(r0, r4, r2, r5, r3)
                r4.append(r6)
                java.lang.String r4 = r4.toString()
                r1.<init>(r4)
                throw r1
        }
    }

    /* JADX INFO: renamed from: bi.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.util.Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p042bi.AbstractC3139c<E> f36238b;

        public b(p042bi.AbstractC3139c r1) {
                r0 = this;
                r0.<init>()
                r0.f36238b = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f36237a
                bi.c<E> r1 = r1.f36238b
                int r1 = r1.d()
                if (r0 >= r1) goto Lc
                r1 = 1
                return r1
            Lc:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final E next() {
                r2 = this;
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L13
                int r0 = r2.f36237a
                int r1 = r0 + 1
                r2.f36237a = r1
                bi.c<E> r2 = r2.f36238b
                java.lang.Object r2 = r2.get(r0)
                return r2
            L13:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: bi.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0433c extends p042bi.AbstractC3139c<E>.b implements java.util.ListIterator<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p042bi.AbstractC3139c<E> f36239c;

        public C0433c(p042bi.AbstractC3139c r3, int r4) {
                r2 = this;
                r2.f36239c = r3
                r2.<init>(r3)
                int r3 = r3.d()
                if (r4 < 0) goto L10
                if (r4 > r3) goto L10
                r2.f36237a = r4
                return
            L10:
                java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
                java.lang.String r0 = "index: "
                java.lang.String r1 = ", size: "
                java.lang.String r3 = J3.r.d(r4, r3, r0, r1)
                r2.<init>(r3)
                throw r2
        }

        @Override // java.util.ListIterator
        public final void add(E r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                int r0 = r0.f36237a
                if (r0 <= 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                int r0 = r0.f36237a
                return r0
        }

        @Override // java.util.ListIterator
        public final E previous() {
                r1 = this;
                boolean r0 = r1.hasPrevious()
                if (r0 == 0) goto L13
                int r0 = r1.f36237a
                int r0 = r0 + (-1)
                r1.f36237a = r0
                bi.c<E> r1 = r1.f36239c
                java.lang.Object r1 = r1.get(r0)
                return r1
            L13:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                int r0 = r0.f36237a
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator
        public final void set(E r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: bi.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<E> extends p042bi.AbstractC3139c<E> implements java.util.RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p042bi.AbstractC3139c<E> f36240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36242c;

        public d(p042bi.AbstractC3139c<? extends E> r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f36240a = r1
                r0.f36241b = r2
                int r1 = r1.d()
                p042bi.AbstractC3139c.a.b(r2, r3, r1)
                int r3 = r3 - r2
                r0.f36242c = r3
                return
        }

        @Override // p042bi.AbstractC3137a
        public final int d() {
                r0 = this;
                int r0 = r0.f36242c
                return r0
        }

        @Override // java.util.List
        public final E get(int r4) {
                r3 = this;
                int r0 = r3.f36242c
                if (r4 < 0) goto L10
                if (r4 >= r0) goto L10
                int r0 = r3.f36241b
                int r0 = r0 + r4
                bi.c<E> r3 = r3.f36240a
                java.lang.Object r3 = r3.get(r0)
                return r3
            L10:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                java.lang.String r1 = "index: "
                java.lang.String r2 = ", size: "
                java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
                r3.<init>(r4)
                throw r3
        }
    }

    public AbstractC3139c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.List
    public final void add(int r1, E r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final boolean addAll(int r1, java.util.Collection<? extends E> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof java.util.List
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.String r1 = "other"
            kotlin.jvm.internal.l.g(r5, r1)
            int r1 = r4.size()
            int r3 = r5.size()
            if (r1 == r3) goto L1c
            goto L38
        L1c:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r4 = r4.iterator()
        L24:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r4.next()
            java.lang.Object r3 = r5.next()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L24
        L38:
            return r2
        L39:
            return r0
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
            r2 = this;
            java.util.Iterator r2 = r2.iterator()
            r0 = 1
        L5:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r2.next()
            int r0 = r0 * 31
            if (r1 == 0) goto L18
            int r1 = r1.hashCode()
            goto L19
        L18:
            r1 = 0
        L19:
            int r0 = r0 + r1
            goto L5
        L1b:
            return r0
    }

    public int indexOf(java.lang.Object r3) {
            r2 = this;
            java.util.Iterator r2 = r2.iterator()
            r0 = 0
        L5:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r2.next()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L16
            return r0
        L16:
            int r0 = r0 + 1
            goto L5
        L19:
            r2 = -1
            return r2
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator<E> iterator() {
            r1 = this;
            bi.c$b r0 = new bi.c$b
            r0.<init>(r1)
            return r0
    }

    public int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r0)
        L8:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.previous()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L8
            int r1 = r1.nextIndex()
            return r1
        L1d:
            r1 = -1
            return r1
    }

    public java.util.ListIterator<E> listIterator() {
            r2 = this;
            bi.c$c r0 = new bi.c$c
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public java.util.ListIterator<E> listIterator(int r2) {
            r1 = this;
            bi.c$c r0 = new bi.c$c
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    public final E remove(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final E set(int r1, E r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public java.util.List<E> subList(int r2, int r3) {
            r1 = this;
            bi.c$d r0 = new bi.c$d
            r0.<init>(r1, r2, r3)
            return r0
    }
}
