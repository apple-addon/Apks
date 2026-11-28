package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class L<E> extends Uf.C<E> implements java.util.Set<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f22705c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Uf.E<E> f22706b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<E> extends Uf.C.a<E> {
        @Override // Uf.C.b
        public /* bridge */ /* synthetic */ Uf.C.b a(java.lang.Object r1) {
                r0 = this;
                r0.g(r1)
                return r0
        }

        public Uf.L.a<E> g(E r1) {
                r0 = this;
                r1.getClass()
                r0.c(r1)
                return r0
        }

        public Uf.L<E> h() {
                r3 = this;
                int r0 = r3.f22666b
                if (r0 == 0) goto L26
                r1 = 1
                if (r0 == r1) goto L16
                java.lang.Object[] r2 = r3.f22665a
                Uf.L r0 = Uf.L.u(r0, r2)
                int r2 = r0.size()
                r3.f22666b = r2
                r3.f22667c = r1
                return r0
            L16:
                java.lang.Object[] r3 = r3.f22665a
                r0 = 0
                r3 = r3[r0]
                java.util.Objects.requireNonNull(r3)
                int r0 = Uf.L.f22705c
                Uf.w0 r0 = new Uf.w0
                r0.<init>(r3)
                return r0
            L26:
                int r3 = Uf.L.f22705c
                Uf.o0<java.lang.Object> r3 = Uf.o0.f22849k
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object[] f22707a;

        public b(java.lang.Object[] r1) {
                r0 = this;
                r0.<init>()
                r0.f22707a = r1
                return
        }

        public java.lang.Object readResolve() {
                r2 = this;
                int r0 = Uf.L.f22705c
                java.lang.Object[] r2 = r2.f22707a
                int r0 = r2.length
                if (r0 == 0) goto L1f
                r1 = 1
                if (r0 == r1) goto L16
                int r0 = r2.length
                java.lang.Object r2 = r2.clone()
                java.lang.Object[] r2 = (java.lang.Object[]) r2
                Uf.L r2 = Uf.L.u(r0, r2)
                return r2
            L16:
                r0 = 0
                r2 = r2[r0]
                Uf.w0 r0 = new Uf.w0
                r0.<init>(r2)
                return r0
            L1f:
                Uf.o0<java.lang.Object> r2 = Uf.o0.f22849k
                return r2
        }
    }

    public L() {
            r0 = this;
            r0.<init>()
            return
    }

    @java.lang.SafeVarargs
    public static <E> Uf.L<E> B(E r5, E r6, E r7, E r8, E r9, E r10, E... r11) {
            int r0 = r11.length
            r1 = 2147483641(0x7ffffff9, float:NaN)
            r2 = 1
            r3 = 0
            if (r0 > r1) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r3
        Lb:
            java.lang.String r1 = "the total number of elements must fit in an int"
            F3.m.m(r1, r0)
            int r0 = r11.length
            r1 = 6
            int r0 = r0 + r1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r3] = r5
            r4[r2] = r6
            r5 = 2
            r4[r5] = r7
            r5 = 3
            r4[r5] = r8
            r5 = 4
            r4[r5] = r9
            r5 = 5
            r4[r5] = r10
            int r5 = r11.length
            java.lang.System.arraycopy(r11, r3, r4, r1, r5)
            Uf.L r5 = u(r0, r4)
            return r5
    }

    public static int s(int r5) {
            r0 = 2
            int r5 = java.lang.Math.max(r5, r0)
            r0 = 751619276(0x2ccccccc, float:5.8207657E-12)
            r1 = 1
            if (r5 >= r0) goto L22
            int r0 = r5 + (-1)
            int r0 = java.lang.Integer.highestOneBit(r0)
            int r0 = r0 << r1
        L12:
            double r1 = (double) r0
            r3 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            double r1 = r1 * r3
            double r3 = (double) r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L21
            int r0 = r0 << 1
            goto L12
        L21:
            return r0
        L22:
            r0 = 1073741824(0x40000000, float:2.0)
            if (r5 >= r0) goto L27
            goto L28
        L27:
            r1 = 0
        L28:
            java.lang.String r5 = "collection too large"
            F3.m.m(r5, r1)
            return r0
    }

    public static <E> Uf.L<E> u(int r13, java.lang.Object... r14) {
            if (r13 == 0) goto L84
            r0 = 1
            r1 = 0
            if (r13 == r0) goto L79
            int r2 = s(r13)
            java.lang.Object[] r8 = new java.lang.Object[r2]
            int r5 = r2 + (-1)
            r3 = r1
            r4 = r3
            r6 = r4
        L11:
            if (r3 >= r13) goto L48
            r7 = r14[r3]
            if (r7 == 0) goto L3a
            int r9 = r7.hashCode()
            int r10 = Bd.c.n(r9)
        L1f:
            r11 = r10 & r5
            r12 = r8[r11]
            if (r12 != 0) goto L2e
            int r10 = r6 + 1
            r14[r6] = r7
            r8[r11] = r7
            int r4 = r4 + r9
            r6 = r10
            goto L34
        L2e:
            boolean r11 = r12.equals(r7)
            if (r11 == 0) goto L37
        L34:
            int r3 = r3 + 1
            goto L11
        L37:
            int r10 = r10 + 1
            goto L1f
        L3a:
            java.lang.NullPointerException r13 = new java.lang.NullPointerException
            r14 = 20
            java.lang.String r0 = "at index "
            java.lang.String r14 = J3.C1358q.b(r14, r3, r0)
            r13.<init>(r14)
            throw r13
        L48:
            r3 = 0
            java.util.Arrays.fill(r14, r6, r13, r3)
            if (r6 != r0) goto L59
            r13 = r14[r1]
            java.util.Objects.requireNonNull(r13)
            Uf.w0 r14 = new Uf.w0
            r14.<init>(r13)
            return r14
        L59:
            int r13 = s(r6)
            int r2 = r2 / 2
            if (r13 >= r2) goto L66
            Uf.L r13 = u(r6, r14)
            return r13
        L66:
            int r13 = r14.length
            int r0 = r13 >> 1
            int r13 = r13 >> 2
            int r0 = r0 + r13
            if (r6 >= r0) goto L72
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r6)
        L72:
            r7 = r14
            Uf.o0 r3 = new Uf.o0
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L79:
            r13 = r14[r1]
            java.util.Objects.requireNonNull(r13)
            Uf.w0 r14 = new Uf.w0
            r14.<init>(r13)
            return r14
        L84:
            Uf.o0<java.lang.Object> r13 = Uf.o0.f22849k
            return r13
    }

    public static <E> Uf.L<E> y(java.util.Collection<? extends E> r2) {
            boolean r0 = r2 instanceof Uf.L
            if (r0 == 0) goto L12
            boolean r0 = r2 instanceof java.util.SortedSet
            if (r0 != 0) goto L12
            r0 = r2
            Uf.L r0 = (Uf.L) r0
            boolean r1 = r0.q()
            if (r1 != 0) goto L12
            return r0
        L12:
            java.lang.Object[] r2 = r2.toArray()
            int r0 = r2.length
            Uf.L r2 = u(r0, r2)
            return r2
    }

    public Uf.E<E> A() {
            r1 = this;
            java.lang.Object[] r0 = Uf.C.f22664a
            java.lang.Object[] r1 = r1.toArray(r0)
            Uf.E$b r0 = Uf.E.f22670b
            int r0 = r1.length
            Uf.l0 r1 = Uf.E.s(r0, r1)
            return r1
    }

    @Override // Uf.C
    public Uf.E<E> d() {
            r1 = this;
            Uf.E<E> r0 = r1.f22706b
            if (r0 != 0) goto La
            Uf.E r0 = r1.A()
            r1.f22706b = r0
        La:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof Uf.L
            if (r0 == 0) goto L22
            boolean r0 = r2 instanceof Uf.o0
            if (r0 == 0) goto L22
            r0 = r3
            Uf.L r0 = (Uf.L) r0
            r0.getClass()
            boolean r0 = r0 instanceof Uf.o0
            if (r0 == 0) goto L22
            int r0 = r2.hashCode()
            int r1 = r3.hashCode()
            if (r0 == r1) goto L22
            r2 = 0
            return r2
        L22:
            boolean r2 = Uf.v0.a(r2, r3)
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
            r0 = this;
            int r0 = Uf.v0.c(r0)
            return r0
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Uf.z0 r0 = r0.r()
            return r0
    }

    @Override // Uf.C
    public java.lang.Object writeReplace() {
            r2 = this;
            Uf.L$b r0 = new Uf.L$b
            java.lang.Object[] r1 = Uf.C.f22664a
            java.lang.Object[] r2 = r2.toArray(r1)
            r0.<init>(r2)
            return r0
    }
}
