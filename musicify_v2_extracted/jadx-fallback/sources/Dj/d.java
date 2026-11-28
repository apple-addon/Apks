package Dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<E> extends java.util.AbstractList<E> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f2979b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> implements java.util.Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Dj.d.a f2980a = null;

        static {
                Dj.d$a r0 = new Dj.d$a
                r0.<init>()
                Dj.d.a.f2980a = r0
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final T next() {
                r0 = this;
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Dj.d.c<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Dj.d f2982c;

        public b(Dj.d r1) {
                r0 = this;
                r0.<init>()
                r0.f2982c = r1
                int r1 = Dj.d.e(r1)
                r0.f2981b = r1
                return
        }

        @Override // Dj.d.c
        public final void a() {
                r4 = this;
                Dj.d r0 = r4.f2982c
                int r1 = Dj.d.f(r0)
                int r4 = r4.f2981b
                if (r1 != r4) goto Lb
                return
            Lb:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "ModCount: "
                r2.<init>(r3)
                int r0 = Dj.d.g(r0)
                r2.append(r0)
                java.lang.String r0 = "; expected: "
                r2.append(r0)
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                r1.<init>(r4)
                throw r1
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                r0.a()
                Dj.d r0 = r0.f2982c
                r0.clear()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> implements java.util.Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2983a;

        public abstract void a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                boolean r0 = r0.f2983a
                r0 = r0 ^ 1
                return r0
        }

        @Override // java.util.Iterator
        public final T next() {
                r1 = this;
                boolean r0 = r1.f2983a
                if (r0 != 0) goto L11
                r0 = 1
                r1.f2983a = r0
                r1.a()
                Dj.d$b r1 = (Dj.d.b) r1
                Dj.d r1 = r1.f2982c
                java.lang.Object r1 = r1.f2979b
                return r1
            L11:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void d(int r10) {
            r0 = 7
            r1 = 6
            r2 = 5
            r3 = 3
            r4 = 2
            if (r10 == r4) goto L12
            if (r10 == r3) goto L12
            if (r10 == r2) goto L12
            if (r10 == r1) goto L12
            if (r10 == r0) goto L12
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L14
        L12:
            java.lang.String r5 = "@NotNull method %s.%s must not return null"
        L14:
            if (r10 == r4) goto L20
            if (r10 == r3) goto L20
            if (r10 == r2) goto L20
            if (r10 == r1) goto L20
            if (r10 == r0) goto L20
            r6 = r3
            goto L21
        L20:
            r6 = r4
        L21:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/utils/SmartList"
            r8 = 0
            switch(r10) {
                case 2: goto L33;
                case 3: goto L33;
                case 4: goto L2e;
                case 5: goto L33;
                case 6: goto L33;
                case 7: goto L33;
                default: goto L29;
            }
        L29:
            java.lang.String r9 = "elements"
            r6[r8] = r9
            goto L35
        L2e:
            java.lang.String r9 = "a"
            r6[r8] = r9
            goto L35
        L33:
            r6[r8] = r7
        L35:
            java.lang.String r8 = "toArray"
            r9 = 1
            if (r10 == r4) goto L48
            if (r10 == r3) goto L48
            if (r10 == r2) goto L45
            if (r10 == r1) goto L45
            if (r10 == r0) goto L45
            r6[r9] = r7
            goto L4c
        L45:
            r6[r9] = r8
            goto L4c
        L48:
            java.lang.String r7 = "iterator"
            r6[r9] = r7
        L4c:
            switch(r10) {
                case 2: goto L56;
                case 3: goto L56;
                case 4: goto L54;
                case 5: goto L56;
                case 6: goto L56;
                case 7: goto L56;
                default: goto L4f;
            }
        L4f:
            java.lang.String r7 = "<init>"
            r6[r4] = r7
            goto L56
        L54:
            r6[r4] = r8
        L56:
            java.lang.String r5 = java.lang.String.format(r5, r6)
            if (r10 == r4) goto L6a
            if (r10 == r3) goto L6a
            if (r10 == r2) goto L6a
            if (r10 == r1) goto L6a
            if (r10 == r0) goto L6a
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r5)
            goto L6f
        L6a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r5)
        L6f:
            throw r10
    }

    public static /* synthetic */ int e(Dj.d r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int f(Dj.d r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int g(Dj.d r0) {
            int r0 = r0.modCount
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, E r7) {
            r5 = this;
            if (r6 < 0) goto L43
            int r0 = r5.f2978a
            if (r6 > r0) goto L43
            r1 = 1
            if (r0 != 0) goto Lc
            r5.f2979b = r7
            goto L38
        Lc:
            if (r0 != r1) goto L19
            if (r6 != 0) goto L19
            java.lang.Object r6 = r5.f2979b
            java.lang.Object[] r6 = new java.lang.Object[]{r7, r6}
            r5.f2979b = r6
            goto L38
        L19:
            int r2 = r0 + 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            if (r0 != r1) goto L25
            java.lang.Object r0 = r5.f2979b
            r2[r3] = r0
            goto L34
        L25:
            java.lang.Object r0 = r5.f2979b
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.System.arraycopy(r0, r3, r2, r3, r6)
            int r3 = r6 + 1
            int r4 = r5.f2978a
            int r4 = r4 - r6
            java.lang.System.arraycopy(r0, r6, r2, r3, r4)
        L34:
            r2[r6] = r7
            r5.f2979b = r2
        L38:
            int r6 = r5.f2978a
            int r6 = r6 + r1
            r5.f2978a = r6
            int r6 = r5.modCount
            int r6 = r6 + r1
            r5.modCount = r6
            return
        L43:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index: "
            java.lang.String r1 = ", Size: "
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            int r5 = r5.f2978a
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7.<init>(r5)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r7) {
            r6 = this;
            int r0 = r6.f2978a
            r1 = 1
            if (r0 != 0) goto L8
            r6.f2979b = r7
            goto L31
        L8:
            if (r0 != r1) goto L13
            java.lang.Object r0 = r6.f2979b
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r7}
            r6.f2979b = r7
            goto L31
        L13:
            java.lang.Object r2 = r6.f2979b
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r3 = r2.length
            if (r0 < r3) goto L2d
            r4 = 3
            r5 = 2
            int r4 = J3.F.a(r3, r4, r5, r1)
            int r0 = r0 + r1
            if (r4 >= r0) goto L24
            r4 = r0
        L24:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r6.f2979b = r0
            r4 = 0
            java.lang.System.arraycopy(r2, r4, r0, r4, r3)
            r2 = r0
        L2d:
            int r0 = r6.f2978a
            r2[r0] = r7
        L31:
            int r7 = r6.f2978a
            int r7 = r7 + r1
            r6.f2978a = r7
            int r7 = r6.modCount
            int r7 = r7 + r1
            r6.modCount = r7
            return r1
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r1 = this;
            r0 = 0
            r1.f2979b = r0
            r0 = 0
            r1.f2978a = r0
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r4) {
            r3 = this;
            if (r4 < 0) goto L13
            int r0 = r3.f2978a
            if (r4 >= r0) goto L13
            r1 = 1
            if (r0 != r1) goto Lc
            java.lang.Object r3 = r3.f2979b
            return r3
        Lc:
            java.lang.Object r3 = r3.f2979b
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r3 = r3[r4]
            return r3
        L13:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index: "
            java.lang.String r2 = ", Size: "
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f2978a
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<E> iterator() {
            r2 = this;
            int r0 = r2.f2978a
            if (r0 != 0) goto L7
            Dj.d$a r2 = Dj.d.a.f2980a
            return r2
        L7:
            r1 = 1
            if (r0 != r1) goto L10
            Dj.d$b r0 = new Dj.d$b
            r0.<init>(r2)
            return r0
        L10:
            java.util.Iterator r2 = super.iterator()
            if (r2 == 0) goto L17
            return r2
        L17:
            r2 = 3
            d(r2)
            r2 = 0
            throw r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int r7) {
            r6 = this;
            if (r7 < 0) goto L39
            int r0 = r6.f2978a
            if (r7 >= r0) goto L39
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Lf
            java.lang.Object r7 = r6.f2979b
            r6.f2979b = r1
            goto L2e
        Lf:
            java.lang.Object r3 = r6.f2979b
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r4 = r3[r7]
            r5 = 2
            if (r0 != r5) goto L1f
            int r7 = 1 - r7
            r7 = r3[r7]
            r6.f2979b = r7
            goto L2d
        L1f:
            int r0 = r0 - r7
            int r0 = r0 - r2
            if (r0 <= 0) goto L28
            int r5 = r7 + 1
            java.lang.System.arraycopy(r3, r5, r3, r7, r0)
        L28:
            int r7 = r6.f2978a
            int r7 = r7 - r2
            r3[r7] = r1
        L2d:
            r7 = r4
        L2e:
            int r0 = r6.f2978a
            int r0 = r0 - r2
            r6.f2978a = r0
            int r0 = r6.modCount
            int r0 = r0 + r2
            r6.modCount = r0
            return r7
        L39:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index: "
            java.lang.String r2 = ", Size: "
            java.lang.StringBuilder r7 = J3.C1334e.c(r7, r1, r2)
            int r6 = r6.f2978a
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r0.<init>(r6)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int r3, E r4) {
            r2 = this;
            if (r3 < 0) goto L17
            int r0 = r2.f2978a
            if (r3 >= r0) goto L17
            r1 = 1
            if (r0 != r1) goto Le
            java.lang.Object r3 = r2.f2979b
            r2.f2979b = r4
            return r3
        Le:
            java.lang.Object r2 = r2.f2979b
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r0 = r2[r3]
            r2[r3] = r4
            return r0
        L17:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index: "
            java.lang.String r1 = ", Size: "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            int r2 = r2.f2978a
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r4.<init>(r2)
            throw r4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f2978a
            return r0
    }

    @Override // java.util.List
    public final void sort(java.util.Comparator<? super E> r3) {
            r2 = this;
            int r0 = r2.f2978a
            r1 = 2
            if (r0 < r1) goto Ld
            java.lang.Object r2 = r2.f2979b
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1 = 0
            java.util.Arrays.sort(r2, r1, r0, r3)
        Ld:
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L48
            int r1 = r6.length
            int r2 = r5.f2978a
            r3 = 1
            r4 = 0
            if (r2 != r3) goto L24
            if (r1 == 0) goto L11
            java.lang.Object r2 = r5.f2979b
            r6[r4] = r2
            goto L41
        L11:
            java.lang.Class r6 = r6.getClass()
            java.lang.Class r6 = r6.getComponentType()
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r3)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            java.lang.Object r5 = r5.f2979b
            r6[r4] = r5
            return r6
        L24:
            if (r1 >= r2) goto L3a
            java.lang.Object r5 = r5.f2979b
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Class r6 = r6.getClass()
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r2, r6)
            if (r5 == 0) goto L35
            return r5
        L35:
            r5 = 6
            d(r5)
            throw r0
        L3a:
            if (r2 == 0) goto L41
            java.lang.Object r3 = r5.f2979b
            java.lang.System.arraycopy(r3, r4, r6, r4, r2)
        L41:
            int r5 = r5.f2978a
            if (r1 <= r5) goto L47
            r6[r5] = r0
        L47:
            return r6
        L48:
            r5 = 4
            d(r5)
            throw r0
    }
}
