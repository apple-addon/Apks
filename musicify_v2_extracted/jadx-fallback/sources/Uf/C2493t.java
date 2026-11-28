package Uf;

/* JADX INFO: renamed from: Uf.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2493t<E> extends java.util.AbstractSet<E> implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient java.lang.Object f22881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f22882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient java.lang.Object[] f22883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f22884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f22885e;

    /* JADX INFO: renamed from: Uf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.C2493t f22889d;

        public a(Uf.C2493t r2) {
                r1 = this;
                r1.<init>()
                r1.f22889d = r2
                int r0 = r2.f22884d
                r1.f22886a = r0
                boolean r2 = r2.isEmpty()
                r0 = -1
                if (r2 == 0) goto L12
                r2 = r0
                goto L13
            L12:
                r2 = 0
            L13:
                r1.f22887b = r2
                r1.f22888c = r0
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                int r0 = r0.f22887b
                if (r0 < 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final E next() {
                r3 = this;
                Uf.t r0 = r3.f22889d
                int r1 = r0.f22884d
                int r2 = r3.f22886a
                if (r1 != r2) goto L2b
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L25
                int r1 = r3.f22887b
                r3.f22888c = r1
                java.lang.Object[] r2 = r0.n()
                r1 = r2[r1]
                int r2 = r3.f22887b
                int r2 = r2 + 1
                int r0 = r0.f22885e
                if (r2 >= r0) goto L21
                goto L22
            L21:
                r2 = -1
            L22:
                r3.f22887b = r2
                return r1
            L25:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
            L2b:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r4 = this;
                Uf.t r0 = r4.f22889d
                int r1 = r0.f22884d
                int r2 = r4.f22886a
                if (r1 != r2) goto L2f
                int r1 = r4.f22888c
                r2 = 1
                if (r1 < 0) goto Lf
                r1 = r2
                goto L10
            Lf:
                r1 = 0
            L10:
                java.lang.String r3 = "no calls to next() since the last call to remove()"
                F3.m.x(r3, r1)
                int r1 = r4.f22886a
                int r1 = r1 + 32
                r4.f22886a = r1
                int r1 = r4.f22888c
                java.lang.Object[] r3 = r0.n()
                r1 = r3[r1]
                r0.remove(r1)
                int r0 = r4.f22887b
                int r0 = r0 - r2
                r4.f22887b = r0
                r0 = -1
                r4.f22888c = r0
                return
            L2f:
                java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
                r4.<init>()
                throw r4
        }
    }

    public static <E> Uf.C2493t<E> d(int r1) {
            Uf.t r0 = new Uf.t
            r0.<init>()
            r0.f(r1)
            return r0
    }

    private void readObject(java.io.ObjectInputStream r4) throws java.io.IOException, java.lang.ClassNotFoundException {
            r3 = this;
            r4.defaultReadObject()
            int r0 = r4.readInt()
            if (r0 < 0) goto L1a
            r3.f(r0)
            r1 = 0
        Ld:
            if (r1 >= r0) goto L19
            java.lang.Object r2 = r4.readObject()
            r3.add(r2)
            int r1 = r1 + 1
            goto Ld
        L19:
            return
        L1a:
            java.io.InvalidObjectException r3 = new java.io.InvalidObjectException
            r4 = 25
            java.lang.String r1 = "Invalid size: "
            java.lang.String r4 = J3.C1358q.b(r4, r0, r1)
            r3.<init>(r4)
            throw r3
    }

    private void writeObject(java.io.ObjectOutputStream r2) throws java.io.IOException {
            r1 = this;
            r2.defaultWriteObject()
            int r0 = r1.size()
            r2.writeInt(r0)
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            r2.writeObject(r0)
            goto Le
        L1c:
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r0.g()
            r3 = 31
            r4 = 1
            if (r2 == 0) goto L53
            boolean r2 = r0.g()
            java.lang.String r5 = "Arrays already allocated"
            F3.m.x(r5, r2)
            int r2 = r0.f22884d
            int r5 = r2 + 1
            r6 = 2
            int r5 = java.lang.Math.max(r5, r6)
            int r6 = java.lang.Integer.highestOneBit(r5)
            double r7 = (double) r6
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r9 = r9 * r7
            int r7 = (int) r9
            if (r5 <= r7) goto L31
            int r6 = r6 << 1
            if (r6 <= 0) goto L2f
            goto L31
        L2f:
            r6 = 1073741824(0x40000000, float:2.0)
        L31:
            r5 = 4
            int r5 = java.lang.Math.max(r5, r6)
            java.lang.Object r6 = F3.m.B(r5)
            r0.f22881a = r6
            int r5 = r5 - r4
            int r5 = java.lang.Integer.numberOfLeadingZeros(r5)
            int r5 = 32 - r5
            int r6 = r0.f22884d
            int r5 = F3.m.E(r6, r5, r3)
            r0.f22884d = r5
            int[] r5 = new int[r2]
            r0.f22882b = r5
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.f22883c = r2
        L53:
            java.util.Set r2 = r0.e()
            if (r2 == 0) goto L5e
            boolean r0 = r2.add(r1)
            return r0
        L5e:
            int[] r2 = r0.q()
            java.lang.Object[] r5 = r0.n()
            int r6 = r0.f22885e
            int r7 = r6 + 1
            int r8 = Bd.c.o(r1)
            int r9 = r0.f22884d
            r9 = r9 & r3
            int r9 = r4 << r9
            int r9 = r9 - r4
            r10 = r8 & r9
            java.lang.Object r11 = r0.f22881a
            java.util.Objects.requireNonNull(r11)
            int r11 = F3.m.J(r10, r11)
            r12 = 0
            if (r11 != 0) goto L97
            if (r7 <= r9) goto L8e
            int r2 = F3.m.F(r9)
            int r9 = r0.r(r9, r2, r8, r6)
            goto L100
        L8e:
            java.lang.Object r2 = r0.f22881a
            java.util.Objects.requireNonNull(r2)
            F3.m.K(r10, r7, r2)
            goto L100
        L97:
            int r10 = ~r9
            r13 = r8 & r10
            r14 = r12
        L9b:
            int r11 = r11 - r4
            r15 = r2[r11]
            r16 = r3
            r3 = r15 & r10
            if (r3 != r13) goto Lad
            r3 = r5[r11]
            boolean r3 = p242la.C5335f0.r(r1, r3)
            if (r3 == 0) goto Lad
            return r12
        Lad:
            r3 = r15 & r9
            int r14 = r14 + r4
            if (r3 != 0) goto L145
            r3 = 9
            if (r14 < r3) goto Lef
            int r2 = r0.f22884d
            r2 = r2 & 31
            int r2 = r4 << r2
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r2, r4)
            boolean r2 = r0.isEmpty()
            r4 = -1
            if (r2 == 0) goto Lcb
        Lca:
            r12 = r4
        Lcb:
            if (r12 < 0) goto Ldd
            java.lang.Object[] r2 = r0.n()
            r2 = r2[r12]
            r3.add(r2)
            int r12 = r12 + 1
            int r2 = r0.f22885e
            if (r12 >= r2) goto Lca
            goto Lcb
        Ldd:
            r0.f22881a = r3
            r2 = 0
            r0.f22882b = r2
            r0.f22883c = r2
            int r2 = r0.f22884d
            int r2 = r2 + 32
            r0.f22884d = r2
            boolean r0 = r3.add(r1)
            return r0
        Lef:
            if (r7 <= r9) goto Lfa
            int r2 = F3.m.F(r9)
            int r9 = r0.r(r9, r2, r8, r6)
            goto L100
        Lfa:
            int r3 = F3.m.E(r15, r7, r9)
            r2[r11] = r3
        L100:
            int[] r2 = r0.q()
            int r2 = r2.length
            if (r7 <= r2) goto L12c
            int r3 = r2 >>> 1
            int r3 = java.lang.Math.max(r4, r3)
            int r3 = r3 + r2
            r3 = r3 | r4
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            int r3 = java.lang.Math.min(r5, r3)
            if (r3 == r2) goto L12c
            int[] r2 = r0.q()
            int[] r2 = java.util.Arrays.copyOf(r2, r3)
            r0.f22882b = r2
            java.lang.Object[] r2 = r0.n()
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            r0.f22883c = r2
        L12c:
            int r2 = F3.m.E(r8, r12, r9)
            int[] r3 = r0.q()
            r3[r6] = r2
            java.lang.Object[] r2 = r0.n()
            r2[r6] = r1
            r0.f22885e = r7
            int r1 = r0.f22884d
            int r1 = r1 + 32
            r0.f22884d = r1
            return r4
        L145:
            r11 = r3
            r3 = r16
            goto L9b
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r5 = this;
            boolean r0 = r5.g()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r5.f22884d
            int r0 = r0 + 32
            r5.f22884d = r0
            java.util.Set r0 = r5.e()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L28
            int r3 = r5.size()
            r4 = 3
            int r3 = Yf.b.j1(r3, r4)
            r5.f22884d = r3
            r0.clear()
            r5.f22881a = r2
            r5.f22885e = r1
            return
        L28:
            java.lang.Object[] r0 = r5.n()
            int r3 = r5.f22885e
            java.util.Arrays.fill(r0, r1, r3, r2)
            java.lang.Object r0 = r5.f22881a
            java.util.Objects.requireNonNull(r0)
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L40
            byte[] r0 = (byte[]) r0
            java.util.Arrays.fill(r0, r1)
            goto L4f
        L40:
            boolean r2 = r0 instanceof short[]
            if (r2 == 0) goto L4a
            short[] r0 = (short[]) r0
            java.util.Arrays.fill(r0, r1)
            goto L4f
        L4a:
            int[] r0 = (int[]) r0
            java.util.Arrays.fill(r0, r1)
        L4f:
            int[] r0 = r5.q()
            int r2 = r5.f22885e
            java.util.Arrays.fill(r0, r1, r2, r1)
            r5.f22885e = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r7.g()
            if (r0 == 0) goto L7
            goto L4a
        L7:
            java.util.Set r0 = r7.e()
            if (r0 == 0) goto L12
            boolean r7 = r0.contains(r8)
            return r7
        L12:
            int r0 = Bd.c.o(r8)
            int r1 = r7.f22884d
            r1 = r1 & 31
            r2 = 1
            int r1 = r2 << r1
            int r1 = r1 - r2
            java.lang.Object r3 = r7.f22881a
            java.util.Objects.requireNonNull(r3)
            r4 = r0 & r1
            int r3 = F3.m.J(r4, r3)
            if (r3 != 0) goto L2c
            goto L4a
        L2c:
            int r4 = ~r1
            r0 = r0 & r4
        L2e:
            int r3 = r3 - r2
            int[] r5 = r7.q()
            r5 = r5[r3]
            r6 = r5 & r4
            if (r6 != r0) goto L46
            java.lang.Object[] r6 = r7.n()
            r3 = r6[r3]
            boolean r3 = p242la.C5335f0.r(r8, r3)
            if (r3 == 0) goto L46
            return r2
        L46:
            r3 = r5 & r1
            if (r3 != 0) goto L2e
        L4a:
            r7 = 0
            return r7
    }

    public final java.util.Set<E> e() {
            r1 = this;
            java.lang.Object r1 = r1.f22881a
            boolean r0 = r1 instanceof java.util.Set
            if (r0 == 0) goto L9
            java.util.Set r1 = (java.util.Set) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final void f(int r4) {
            r3 = this;
            r0 = 1
            if (r4 < 0) goto L5
            r1 = r0
            goto L6
        L5:
            r1 = 0
        L6:
            java.lang.String r2 = "Expected size must be >= 0"
            F3.m.m(r2, r1)
            int r4 = Yf.b.j1(r4, r0)
            r3.f22884d = r4
            return
    }

    public final boolean g() {
            r0 = this;
            java.lang.Object r0 = r0.f22881a
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.size()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            java.util.Set r0 = r1.e()
            if (r0 == 0) goto Lb
            java.util.Iterator r1 = r0.iterator()
            return r1
        Lb:
            Uf.t$a r0 = new Uf.t$a
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object[] n() {
            r0 = this;
            java.lang.Object[] r0 = r0.f22883c
            java.util.Objects.requireNonNull(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            return r0
    }

    public final int[] q() {
            r0 = this;
            int[] r0 = r0.f22882b
            java.util.Objects.requireNonNull(r0)
            int[] r0 = (int[]) r0
            return r0
    }

    public final int r(int r9, int r10, int r11, int r12) {
            r8 = this;
            java.lang.Object r0 = F3.m.B(r10)
            int r10 = r10 + (-1)
            if (r12 == 0) goto Le
            r11 = r11 & r10
            int r12 = r12 + 1
            F3.m.K(r11, r12, r0)
        Le:
            java.lang.Object r11 = r8.f22881a
            java.util.Objects.requireNonNull(r11)
            int[] r12 = r8.q()
            r1 = 0
        L18:
            if (r1 > r9) goto L3c
            int r2 = F3.m.J(r1, r11)
        L1e:
            if (r2 == 0) goto L39
            int r3 = r2 + (-1)
            r4 = r12[r3]
            int r5 = ~r9
            r5 = r5 & r4
            r5 = r5 | r1
            r6 = r5 & r10
            int r7 = F3.m.J(r6, r0)
            F3.m.K(r6, r2, r0)
            int r2 = F3.m.E(r5, r7, r10)
            r12[r3] = r2
            r2 = r4 & r9
            goto L1e
        L39:
            int r1 = r1 + 1
            goto L18
        L3c:
            r8.f22881a = r0
            int r9 = java.lang.Integer.numberOfLeadingZeros(r10)
            int r9 = 32 - r9
            int r11 = r8.f22884d
            r12 = 31
            int r9 = F3.m.E(r11, r9, r12)
            r8.f22884d = r9
            return r10
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r11) {
            r10 = this;
            boolean r0 = r10.g()
            r1 = 0
            if (r0 == 0) goto L8
            goto L33
        L8:
            java.util.Set r0 = r10.e()
            if (r0 == 0) goto L13
            boolean r10 = r0.remove(r11)
            return r10
        L13:
            int r0 = r10.f22884d
            r0 = r0 & 31
            r2 = 1
            int r0 = r2 << r0
            int r5 = r0 + (-1)
            java.lang.Object r6 = r10.f22881a
            java.util.Objects.requireNonNull(r6)
            int[] r7 = r10.q()
            java.lang.Object[] r8 = r10.n()
            r9 = 0
            r4 = 0
            r3 = r11
            int r11 = F3.m.H(r3, r4, r5, r6, r7, r8, r9)
            r0 = -1
            if (r11 != r0) goto L34
        L33:
            return r1
        L34:
            java.lang.Object r0 = r10.f22881a
            java.util.Objects.requireNonNull(r0)
            int[] r3 = r10.q()
            java.lang.Object[] r4 = r10.n()
            int r6 = r10.size()
            int r7 = r6 + (-1)
            r8 = 0
            if (r11 >= r7) goto L77
            r9 = r4[r7]
            r4[r11] = r9
            r4[r7] = r8
            r4 = r3[r7]
            r3[r11] = r4
            r3[r7] = r1
            int r1 = Bd.c.o(r9)
            r1 = r1 & r5
            int r4 = F3.m.J(r1, r0)
            if (r4 != r6) goto L66
            int r11 = r11 + r2
            F3.m.K(r1, r11, r0)
            goto L7b
        L66:
            int r4 = r4 - r2
            r0 = r3[r4]
            r1 = r0 & r5
            if (r1 != r6) goto L75
            int r11 = r11 + r2
            int r11 = F3.m.E(r0, r11, r5)
            r3[r4] = r11
            goto L7b
        L75:
            r4 = r1
            goto L66
        L77:
            r4[r11] = r8
            r3[r11] = r1
        L7b:
            int r11 = r10.f22885e
            int r11 = r11 - r2
            r10.f22885e = r11
            int r11 = r10.f22884d
            int r11 = r11 + 32
            r10.f22884d = r11
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r1 = this;
            java.util.Set r0 = r1.e()
            if (r0 == 0) goto Lb
            int r1 = r0.size()
            return r1
        Lb:
            int r1 = r1.f22885e
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray() {
            r1 = this;
            boolean r0 = r1.g()
            if (r0 == 0) goto La
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            return r1
        La:
            java.util.Set r0 = r1.e()
            if (r0 == 0) goto L15
            java.lang.Object[] r1 = r0.toArray()
            return r1
        L15:
            java.lang.Object[] r0 = r1.n()
            int r1 = r1.f22885e
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] r5) {
            r4 = this;
            boolean r0 = r4.g()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto Le
            int r4 = r5.length
            if (r4 <= 0) goto Ld
            r5[r2] = r1
        Ld:
            return r5
        Le:
            java.util.Set r0 = r4.e()
            if (r0 == 0) goto L19
            java.lang.Object[] r4 = r0.toArray(r5)
            return r4
        L19:
            java.lang.Object[] r0 = r4.n()
            int r4 = r4.f22885e
            int r3 = r0.length
            F3.m.w(r2, r4, r3)
            int r3 = r5.length
            if (r3 >= r4) goto L35
            java.lang.Class r5 = r5.getClass()
            java.lang.Class r5 = r5.getComponentType()
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r5, r4)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            goto L3a
        L35:
            int r3 = r5.length
            if (r3 <= r4) goto L3a
            r5[r4] = r1
        L3a:
            java.lang.System.arraycopy(r0, r2, r5, r2, r4)
            return r5
    }
}
