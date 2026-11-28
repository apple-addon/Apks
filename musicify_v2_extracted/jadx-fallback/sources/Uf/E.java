package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class E<E> extends Uf.C<E> implements java.util.List<E>, java.util.RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uf.E.b f22670b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends Uf.C.a<E> {
        public a() {
                r1 = this;
                r0 = 4
                r1.<init>(r0)
                return
        }

        @Override // Uf.C.b
        public final Uf.C.b a(java.lang.Object r1) {
                r0 = this;
                r0.c(r1)
                return r0
        }

        public final Uf.l0 g() {
                r1 = this;
                r0 = 1
                r1.f22667c = r0
                java.lang.Object[] r0 = r1.f22665a
                int r1 = r1.f22666b
                Uf.l0 r1 = Uf.E.s(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends Uf.AbstractC2475a<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uf.E<E> f22671c;

        public b(Uf.E<E> r2, int r3) {
                r1 = this;
                int r0 = r2.size()
                r1.<init>(r0, r3)
                r1.f22671c = r2
                return
        }

        @Override // Uf.AbstractC2475a
        public final E a(int r1) {
                r0 = this;
                Uf.E<E> r0 = r0.f22671c
                java.lang.Object r0 = r0.get(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object[] f22672a;

        public c(java.lang.Object[] r1) {
                r0 = this;
                r0.<init>()
                r0.f22672a = r1
                return
        }

        public java.lang.Object readResolve() {
                r0 = this;
                java.lang.Object[] r0 = r0.f22672a
                Uf.l0 r0 = Uf.E.A(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends Uf.E<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient int f22673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient int f22674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Uf.E f22675e;

        public d(Uf.E r1, int r2, int r3) {
                r0 = this;
                r0.f22675e = r1
                r0.<init>()
                r0.f22673c = r2
                r0.f22674d = r3
                return
        }

        @Override // Uf.E
        public final Uf.E<E> J(int r2, int r3) {
                r1 = this;
                int r0 = r1.f22674d
                F3.m.w(r2, r3, r0)
                int r0 = r1.f22673c
                int r2 = r2 + r0
                int r3 = r3 + r0
                Uf.E r1 = r1.f22675e
                Uf.E r1 = r1.J(r2, r3)
                return r1
        }

        @Override // Uf.C
        public final java.lang.Object[] f() {
                r0 = this;
                Uf.E r0 = r0.f22675e
                java.lang.Object[] r0 = r0.f()
                return r0
        }

        @Override // Uf.C
        public final int g() {
                r2 = this;
                Uf.E r0 = r2.f22675e
                int r0 = r0.n()
                int r1 = r2.f22673c
                int r0 = r0 + r1
                int r2 = r2.f22674d
                int r0 = r0 + r2
                return r0
        }

        @Override // java.util.List
        public final E get(int r2) {
                r1 = this;
                int r0 = r1.f22674d
                F3.m.s(r2, r0)
                int r0 = r1.f22673c
                int r2 = r2 + r0
                Uf.E r1 = r1.f22675e
                java.lang.Object r1 = r1.get(r2)
                return r1
        }

        @Override // Uf.E, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator iterator() {
                r1 = this;
                r0 = 0
                Uf.E$b r1 = r1.B(r0)
                return r1
        }

        @Override // Uf.E, java.util.List
        public final java.util.ListIterator listIterator() {
                r1 = this;
                r0 = 0
                Uf.E$b r1 = r1.B(r0)
                return r1
        }

        @Override // Uf.E, java.util.List
        public final /* bridge */ /* synthetic */ java.util.ListIterator listIterator(int r1) {
                r0 = this;
                Uf.E$b r0 = r0.B(r1)
                return r0
        }

        @Override // Uf.C
        public final int n() {
                r1 = this;
                Uf.E r0 = r1.f22675e
                int r0 = r0.n()
                int r1 = r1.f22673c
                int r0 = r0 + r1
                return r0
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r0 = this;
                int r0 = r0.f22674d
                return r0
        }

        @Override // Uf.E, java.util.List
        public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
                r0 = this;
                Uf.E r0 = r0.J(r1, r2)
                return r0
        }
    }

    static {
            Uf.E$b r0 = new Uf.E$b
            Uf.l0 r1 = Uf.l0.f22820e
            r2 = 0
            r0.<init>(r1, r2)
            Uf.E.f22670b = r0
            return
    }

    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Uf.l0 A(java.lang.Object[] r1) {
            int r0 = r1.length
            if (r0 != 0) goto L6
            Uf.l0 r1 = Uf.l0.f22820e
            return r1
        L6:
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r0 = r1.length
            com.apple.android.music.library3.librarypin.q.g(r0, r1)
            int r0 = r1.length
            Uf.l0 r1 = s(r0, r1)
            return r1
    }

    public static Uf.l0 D(java.lang.Long r0, java.lang.Long r1, java.lang.Long r2, java.lang.Long r3, java.lang.Long r4) {
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            r1 = 5
            com.apple.android.music.library3.librarypin.q.g(r1, r0)
            Uf.l0 r0 = s(r1, r0)
            return r0
    }

    public static Uf.l0 E(java.lang.Object r1) {
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 1
            com.apple.android.music.library3.librarypin.q.g(r0, r1)
            Uf.l0 r1 = s(r0, r1)
            return r1
    }

    public static Uf.l0 F(java.lang.Object r0, java.lang.Object r1) {
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            r1 = 2
            com.apple.android.music.library3.librarypin.q.g(r1, r0)
            Uf.l0 r0 = s(r1, r0)
            return r0
    }

    @java.lang.SafeVarargs
    public static Uf.l0 H(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Object... r18) {
            r0 = r18
            int r1 = r0.length
            r2 = 2147483635(0x7ffffff3, float:NaN)
            r3 = 1
            r4 = 0
            if (r1 > r2) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r4
        Ld:
            java.lang.String r2 = "the total number of elements must fit in an int"
            F3.m.m(r2, r1)
            int r1 = r0.length
            r2 = 12
            int r1 = r1 + r2
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r5[r4] = r6
            r5[r3] = r7
            r6 = 2
            r5[r6] = r8
            r6 = 3
            r5[r6] = r9
            r6 = 4
            r5[r6] = r10
            r6 = 5
            r5[r6] = r11
            r6 = 6
            r5[r6] = r12
            r6 = 7
            r5[r6] = r13
            r6 = 8
            r5[r6] = r14
            r6 = 9
            r5[r6] = r15
            r6 = 10
            r5[r6] = r16
            r6 = 11
            r5[r6] = r17
            int r6 = r0.length
            java.lang.System.arraycopy(r0, r4, r5, r2, r6)
            com.apple.android.music.library3.librarypin.q.g(r1, r5)
            Uf.l0 r6 = s(r1, r5)
            return r6
    }

    public static Uf.l0 I(java.util.Comparator r1, java.util.Collection r2) {
            r1.getClass()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto Lc
            java.util.Collection r2 = (java.util.Collection) r2
            goto L19
        Lc:
            java.util.Iterator r2 = r2.iterator()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Uf.Q.a(r0, r2)
            r2 = r0
        L19:
            java.lang.Object[] r2 = r2.toArray()
            int r0 = r2.length
            com.apple.android.music.library3.librarypin.q.g(r0, r2)
            java.util.Arrays.sort(r2, r1)
            int r1 = r2.length
            Uf.l0 r1 = s(r1, r2)
            return r1
    }

    private void readObject(java.io.ObjectInputStream r1) throws java.io.InvalidObjectException {
            r0 = this;
            java.io.InvalidObjectException r0 = new java.io.InvalidObjectException
            java.lang.String r1 = "Use SerializedForm"
            r0.<init>(r1)
            throw r0
    }

    public static Uf.l0 s(int r1, java.lang.Object[] r2) {
            if (r1 != 0) goto L5
            Uf.l0 r1 = Uf.l0.f22820e
            return r1
        L5:
            Uf.l0 r0 = new Uf.l0
            r0.<init>(r1, r2)
            return r0
    }

    public static <E> Uf.E.a<E> u(int r1) {
            java.lang.String r0 = "expectedSize"
            Fi.i.d(r1, r0)
            Uf.E$a r0 = new Uf.E$a
            r0.<init>(r1)
            return r0
    }

    public static <E> Uf.E<E> y(java.util.Collection<? extends E> r1) {
            boolean r0 = r1 instanceof Uf.C
            if (r0 == 0) goto L1c
            Uf.C r1 = (Uf.C) r1
            Uf.E r1 = r1.d()
            boolean r0 = r1.q()
            if (r0 == 0) goto L1b
            java.lang.Object[] r0 = Uf.C.f22664a
            java.lang.Object[] r1 = r1.toArray(r0)
            int r0 = r1.length
            Uf.l0 r1 = s(r0, r1)
        L1b:
            return r1
        L1c:
            java.lang.Object[] r1 = r1.toArray()
            int r0 = r1.length
            com.apple.android.music.library3.librarypin.q.g(r0, r1)
            int r0 = r1.length
            Uf.l0 r1 = s(r0, r1)
            return r1
    }

    public final Uf.E.b B(int r2) {
            r1 = this;
            int r0 = r1.size()
            F3.m.v(r2, r0)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L10
            Uf.E$b r1 = Uf.E.f22670b
            return r1
        L10:
            Uf.E$b r0 = new Uf.E$b
            r0.<init>(r1, r2)
            return r0
    }

    public Uf.E<E> J(int r2, int r3) {
            r1 = this;
            int r0 = r1.size()
            F3.m.w(r2, r3, r0)
            int r3 = r3 - r2
            int r0 = r1.size()
            if (r3 != r0) goto Lf
            return r1
        Lf:
            if (r3 != 0) goto L14
            Uf.l0 r1 = Uf.l0.f22820e
            return r1
        L14:
            Uf.E$d r0 = new Uf.E$d
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final void add(int r1, E r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final boolean addAll(int r1, java.util.Collection<? extends E> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public boolean contains(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.indexOf(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // Uf.C
    @java.lang.Deprecated
    public final Uf.E<E> d() {
            r0 = this;
            return r0
    }

    @Override // Uf.C
    public int e(int r5, java.lang.Object[] r6) {
            r4 = this;
            int r0 = r4.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L12
            int r2 = r5 + r1
            java.lang.Object r3 = r4.get(r1)
            r6[r2] = r3
            int r1 = r1 + 1
            goto L5
        L12:
            int r5 = r5 + r0
            return r5
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            goto L30
        L4:
            boolean r1 = r7 instanceof java.util.List
            r2 = 0
            if (r1 != 0) goto La
            goto L54
        La:
            java.util.List r7 = (java.util.List) r7
            int r1 = r6.size()
            int r3 = r7.size()
            if (r1 == r3) goto L17
            goto L54
        L17:
            boolean r3 = r7 instanceof java.util.RandomAccess
            if (r3 == 0) goto L31
            r3 = r2
        L1c:
            if (r3 >= r1) goto L30
            java.lang.Object r4 = r6.get(r3)
            java.lang.Object r5 = r7.get(r3)
            boolean r4 = p242la.C5335f0.r(r4, r5)
            if (r4 != 0) goto L2d
            goto L54
        L2d:
            int r3 = r3 + 1
            goto L1c
        L30:
            return r0
        L31:
            java.util.Iterator r6 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L39:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L55
            boolean r1 = r7.hasNext()
            if (r1 != 0) goto L46
            goto L54
        L46:
            java.lang.Object r1 = r6.next()
            java.lang.Object r3 = r7.next()
            boolean r1 = p242la.C5335f0.r(r1, r3)
            if (r1 != 0) goto L39
        L54:
            return r2
        L55:
            boolean r6 = r7.hasNext()
            r6 = r6 ^ r0
            return r6
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
            r4 = this;
            int r0 = r4.size()
            r1 = 1
            r2 = 0
        L6:
            if (r2 >= r0) goto L18
            int r1 = r1 * 31
            java.lang.Object r3 = r4.get(r2)
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            int r1 = ~r3
            int r1 = ~r1
            int r2 = r2 + 1
            goto L6
        L18:
            return r1
    }

    @Override // java.util.List
    public int indexOf(java.lang.Object r5) {
            r4 = this;
            r0 = -1
            if (r5 != 0) goto L4
            return r0
        L4:
            int r1 = r4.size()
            r2 = 0
        L9:
            if (r2 >= r1) goto L19
            java.lang.Object r3 = r4.get(r2)
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L16
            return r2
        L16:
            int r2 = r2 + 1
            goto L9
        L19:
            return r0
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            Uf.E$b r1 = r1.B(r0)
            return r1
    }

    @Override // java.util.List
    public int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            r0 = -1
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r3.size()
            int r1 = r1 + (-1)
        La:
            if (r1 < 0) goto L1a
            java.lang.Object r2 = r3.get(r1)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L17
            return r1
        L17:
            int r1 = r1 + (-1)
            goto La
        L1a:
            return r0
    }

    @Override // java.util.List
    public java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            Uf.E$b r1 = r1.B(r0)
            return r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ java.util.ListIterator listIterator(int r1) {
            r0 = this;
            Uf.E$b r0 = r0.B(r1)
            return r0
    }

    @Override // Uf.C
    public final Uf.z0<E> r() {
            r1 = this;
            r0 = 0
            Uf.E$b r1 = r1.B(r0)
            return r1
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final E remove(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final E set(int r1, E r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            Uf.E r0 = r0.J(r1, r2)
            return r0
    }

    @Override // Uf.C
    public java.lang.Object writeReplace() {
            r2 = this;
            Uf.E$c r0 = new Uf.E$c
            java.lang.Object[] r1 = Uf.C.f22664a
            java.lang.Object[] r2 = r2.toArray(r1)
            r0.<init>(r2)
            return r0
    }
}
