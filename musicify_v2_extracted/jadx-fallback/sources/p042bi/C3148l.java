package p042bi;

/* JADX INFO: renamed from: bi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3148l<E> extends p042bi.AbstractC3143g<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object[] f36247d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f36249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36250c;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            p042bi.C3148l.f36247d = r0
            return
    }

    public C3148l() {
            r1 = this;
            r1.<init>()
            java.lang.Object[] r0 = p042bi.C3148l.f36247d
            r1.f36249b = r0
            return
    }

    public C3148l(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto L8
            java.lang.Object[] r2 = p042bi.C3148l.f36247d
            goto Lc
        L8:
            if (r2 <= 0) goto Lf
            java.lang.Object[] r2 = new java.lang.Object[r2]
        Lc:
            r1.f36249b = r2
            return
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Illegal Capacity: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    public final void A(int r4, int r5) {
            r3 = this;
            r0 = 0
            if (r4 >= r5) goto L9
            java.lang.Object[] r3 = r3.f36249b
            p242la.C5335f0.v(r3, r0, r4, r5)
            return
        L9:
            java.lang.Object[] r1 = r3.f36249b
            int r2 = r1.length
            java.util.Arrays.fill(r1, r4, r2, r0)
            java.lang.Object[] r3 = r3.f36249b
            r4 = 0
            p242la.C5335f0.v(r3, r0, r4, r5)
            return
    }

    public final int B(int r2) {
            r1 = this;
            java.lang.Object[] r1 = r1.f36249b
            int r0 = r1.length
            if (r2 < r0) goto L7
            int r1 = r1.length
            int r2 = r2 - r1
        L7:
            return r2
    }

    public final void D() {
            r1 = this;
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r8, E r9) {
            r7 = this;
            int r0 = r7.f36250c
            if (r8 < 0) goto La1
            if (r8 > r0) goto La1
            if (r8 != r0) goto Lc
            r7.addLast(r9)
            return
        Lc:
            if (r8 != 0) goto L12
            r7.addFirst(r9)
            return
        L12:
            r7.D()
            int r0 = r7.f36250c
            r1 = 1
            int r0 = r0 + r1
            r7.g(r0)
            int r0 = r7.f36248a
            int r0 = r0 + r8
            int r0 = r7.B(r0)
            int r2 = r7.f36250c
            int r3 = r2 + 1
            int r3 = r3 >> r1
            r4 = 0
            if (r8 >= r3) goto L72
            java.lang.String r8 = "<this>"
            if (r0 != 0) goto L35
            java.lang.Object[] r0 = r7.f36249b
            kotlin.jvm.internal.l.g(r0, r8)
            int r0 = r0.length
        L35:
            int r0 = r0 - r1
            int r2 = r7.f36248a
            if (r2 != 0) goto L42
            java.lang.Object[] r2 = r7.f36249b
            kotlin.jvm.internal.l.g(r2, r8)
            int r8 = r2.length
            int r8 = r8 - r1
            goto L44
        L42:
            int r8 = r2 + (-1)
        L44:
            int r2 = r7.f36248a
            if (r0 < r2) goto L56
            java.lang.Object[] r3 = r7.f36249b
            r4 = r3[r2]
            r3[r8] = r4
            int r4 = r2 + 1
            int r5 = r0 + 1
            p242la.C5335f0.g(r2, r4, r5, r3, r3)
            goto L6b
        L56:
            java.lang.Object[] r3 = r7.f36249b
            int r5 = r2 + (-1)
            int r6 = r3.length
            p242la.C5335f0.g(r5, r2, r6, r3, r3)
            java.lang.Object[] r2 = r7.f36249b
            int r3 = r2.length
            int r3 = r3 - r1
            r5 = r2[r4]
            r2[r3] = r5
            int r3 = r0 + 1
            p242la.C5335f0.g(r4, r1, r3, r2, r2)
        L6b:
            java.lang.Object[] r2 = r7.f36249b
            r2[r0] = r9
            r7.f36248a = r8
            goto L9b
        L72:
            int r8 = r7.f36248a
            int r2 = r2 + r8
            int r8 = r7.B(r2)
            if (r0 >= r8) goto L83
            java.lang.Object[] r2 = r7.f36249b
            int r3 = r0 + 1
            p242la.C5335f0.g(r3, r0, r8, r2, r2)
            goto L97
        L83:
            java.lang.Object[] r2 = r7.f36249b
            p242la.C5335f0.g(r1, r4, r8, r2, r2)
            java.lang.Object[] r8 = r7.f36249b
            int r2 = r8.length
            int r2 = r2 - r1
            r2 = r8[r2]
            r8[r4] = r2
            int r2 = r0 + 1
            int r3 = r8.length
            int r3 = r3 - r1
            p242la.C5335f0.g(r2, r0, r3, r8, r8)
        L97:
            java.lang.Object[] r8 = r7.f36249b
            r8[r0] = r9
        L9b:
            int r8 = r7.f36250c
            int r8 = r8 + r1
            r7.f36250c = r8
            return
        La1:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r9 = "index: "
            java.lang.String r1 = ", size: "
            java.lang.String r8 = J3.r.d(r8, r0, r9, r1)
            r7.<init>(r8)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r1) {
            r0 = this;
            r0.addLast(r1)
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r9, java.util.Collection<? extends E> r10) {
            r8 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r8.f36250c
            if (r9 < 0) goto Ldb
            if (r9 > r0) goto Ldb
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L13
            return r1
        L13:
            int r0 = r8.f36250c
            if (r9 != r0) goto L1c
            boolean r8 = r8.addAll(r10)
            return r8
        L1c:
            r8.D()
            int r0 = r8.f36250c
            int r2 = r10.size()
            int r2 = r2 + r0
            r8.g(r2)
            int r0 = r8.f36248a
            int r2 = r8.f36250c
            int r2 = r2 + r0
            int r0 = r8.B(r2)
            int r2 = r8.f36248a
            int r2 = r2 + r9
            int r2 = r8.B(r2)
            int r3 = r10.size()
            int r4 = r8.f36250c
            r5 = 1
            int r4 = r4 + r5
            int r4 = r4 >> r5
            if (r9 >= r4) goto L95
            int r9 = r8.f36248a
            int r0 = r9 - r3
            if (r2 < r9) goto L6e
            if (r0 < 0) goto L52
            java.lang.Object[] r1 = r8.f36249b
            p242la.C5335f0.g(r0, r9, r2, r1, r1)
            goto L8a
        L52:
            java.lang.Object[] r4 = r8.f36249b
            int r6 = r4.length
            int r0 = r0 + r6
            int r6 = r2 - r9
            int r7 = r4.length
            int r7 = r7 - r0
            if (r7 < r6) goto L60
            p242la.C5335f0.g(r0, r9, r2, r4, r4)
            goto L8a
        L60:
            int r6 = r9 + r7
            p242la.C5335f0.g(r0, r9, r6, r4, r4)
            java.lang.Object[] r9 = r8.f36249b
            int r4 = r8.f36248a
            int r4 = r4 + r7
            p242la.C5335f0.g(r1, r4, r2, r9, r9)
            goto L8a
        L6e:
            java.lang.Object[] r4 = r8.f36249b
            int r6 = r4.length
            p242la.C5335f0.g(r0, r9, r6, r4, r4)
            if (r3 < r2) goto L7e
            java.lang.Object[] r9 = r8.f36249b
            int r4 = r9.length
            int r4 = r4 - r3
            p242la.C5335f0.g(r4, r1, r2, r9, r9)
            goto L8a
        L7e:
            java.lang.Object[] r9 = r8.f36249b
            int r4 = r9.length
            int r4 = r4 - r3
            p242la.C5335f0.g(r4, r1, r3, r9, r9)
            java.lang.Object[] r9 = r8.f36249b
            p242la.C5335f0.g(r1, r3, r2, r9, r9)
        L8a:
            r8.f36248a = r0
            int r2 = r2 - r3
            int r9 = r8.y(r2)
            r8.f(r9, r10)
            return r5
        L95:
            int r9 = r2 + r3
            if (r2 >= r0) goto Lb9
            int r3 = r3 + r0
            java.lang.Object[] r4 = r8.f36249b
            int r6 = r4.length
            if (r3 > r6) goto La3
            p242la.C5335f0.g(r9, r2, r0, r4, r4)
            goto Ld7
        La3:
            int r6 = r4.length
            if (r9 < r6) goto Lac
            int r1 = r4.length
            int r9 = r9 - r1
            p242la.C5335f0.g(r9, r2, r0, r4, r4)
            goto Ld7
        Lac:
            int r6 = r4.length
            int r3 = r3 - r6
            int r3 = r0 - r3
            p242la.C5335f0.g(r1, r3, r0, r4, r4)
            java.lang.Object[] r0 = r8.f36249b
            p242la.C5335f0.g(r9, r2, r3, r0, r0)
            goto Ld7
        Lb9:
            java.lang.Object[] r4 = r8.f36249b
            p242la.C5335f0.g(r3, r1, r0, r4, r4)
            java.lang.Object[] r0 = r8.f36249b
            int r4 = r0.length
            if (r9 < r4) goto Lca
            int r1 = r0.length
            int r9 = r9 - r1
            int r1 = r0.length
            p242la.C5335f0.g(r9, r2, r1, r0, r0)
            goto Ld7
        Lca:
            int r4 = r0.length
            int r4 = r4 - r3
            int r6 = r0.length
            p242la.C5335f0.g(r1, r4, r6, r0, r0)
            java.lang.Object[] r0 = r8.f36249b
            int r1 = r0.length
            int r1 = r1 - r3
            p242la.C5335f0.g(r9, r2, r1, r0, r0)
        Ld7:
            r8.f(r2, r10)
            return r5
        Ldb:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            java.lang.String r10 = "index: "
            java.lang.String r1 = ", size: "
            java.lang.String r9 = J3.r.d(r9, r0, r10, r1)
            r8.<init>(r9)
            throw r8
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Ld
            r2 = 0
            return r2
        Ld:
            r2.D()
            int r0 = r2.d()
            int r1 = r3.size()
            int r1 = r1 + r0
            r2.g(r1)
            int r0 = r2.f36248a
            int r1 = r2.d()
            int r1 = r1 + r0
            int r0 = r2.B(r1)
            r2.f(r0, r3)
            r2 = 1
            return r2
    }

    public final void addFirst(E r3) {
            r2 = this;
            r2.D()
            int r0 = r2.f36250c
            int r0 = r0 + 1
            r2.g(r0)
            int r0 = r2.f36248a
            if (r0 != 0) goto L16
            java.lang.Object[] r0 = r2.f36249b
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.length
        L16:
            int r0 = r0 + (-1)
            r2.f36248a = r0
            java.lang.Object[] r1 = r2.f36249b
            r1[r0] = r3
            int r3 = r2.f36250c
            int r3 = r3 + 1
            r2.f36250c = r3
            return
    }

    public final void addLast(E r4) {
            r3 = this;
            r3.D()
            int r0 = r3.d()
            int r0 = r0 + 1
            r3.g(r0)
            java.lang.Object[] r0 = r3.f36249b
            int r1 = r3.f36248a
            int r2 = r3.d()
            int r2 = r2 + r1
            int r1 = r3.B(r2)
            r0[r1] = r4
            int r4 = r3.d()
            int r4 = r4 + 1
            r3.f36250c = r4
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L19
            r2.D()
            int r0 = r2.f36248a
            int r1 = r2.d()
            int r1 = r1 + r0
            int r0 = r2.B(r1)
            int r1 = r2.f36248a
            r2.A(r1, r0)
        L19:
            r0 = 0
            r2.f36248a = r0
            r2.f36250c = r0
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.indexOf(r1)
            r1 = -1
            if (r0 == r1) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
            r0 = this;
            int r0 = r0.f36250c
            return r0
    }

    @Override // p042bi.AbstractC3143g
    public final E e(int r9) {
            r8 = this;
            int r0 = r8.f36250c
            if (r9 < 0) goto L8f
            if (r9 >= r0) goto L8f
            int r0 = p042bi.o.s(r8)
            if (r9 != r0) goto L11
            java.lang.Object r8 = r8.removeLast()
            return r8
        L11:
            if (r9 != 0) goto L18
            java.lang.Object r8 = r8.removeFirst()
            return r8
        L18:
            r8.D()
            int r0 = r8.f36248a
            int r0 = r0 + r9
            int r0 = r8.B(r0)
            java.lang.Object[] r1 = r8.f36249b
            r2 = r1[r0]
            int r3 = r8.f36250c
            r4 = 1
            int r3 = r3 >> r4
            r5 = 0
            r6 = 0
            if (r9 >= r3) goto L59
            int r9 = r8.f36248a
            if (r0 < r9) goto L38
            int r3 = r9 + 1
            p242la.C5335f0.g(r3, r9, r0, r1, r1)
            goto L4c
        L38:
            p242la.C5335f0.g(r4, r6, r0, r1, r1)
            java.lang.Object[] r9 = r8.f36249b
            int r0 = r9.length
            int r0 = r0 - r4
            r0 = r9[r0]
            r9[r6] = r0
            int r0 = r8.f36248a
            int r1 = r0 + 1
            int r3 = r9.length
            int r3 = r3 - r4
            p242la.C5335f0.g(r1, r0, r3, r9, r9)
        L4c:
            java.lang.Object[] r9 = r8.f36249b
            int r0 = r8.f36248a
            r9[r0] = r5
            int r9 = r8.s(r0)
            r8.f36248a = r9
            goto L89
        L59:
            int r9 = r8.f36248a
            int r1 = p042bi.o.s(r8)
            int r1 = r1 + r9
            int r9 = r8.B(r1)
            if (r0 > r9) goto L70
            java.lang.Object[] r1 = r8.f36249b
            int r3 = r0 + 1
            int r6 = r9 + 1
            p242la.C5335f0.g(r0, r3, r6, r1, r1)
            goto L85
        L70:
            java.lang.Object[] r1 = r8.f36249b
            int r3 = r0 + 1
            int r7 = r1.length
            p242la.C5335f0.g(r0, r3, r7, r1, r1)
            java.lang.Object[] r0 = r8.f36249b
            int r1 = r0.length
            int r1 = r1 - r4
            r3 = r0[r6]
            r0[r1] = r3
            int r1 = r9 + 1
            p242la.C5335f0.g(r6, r4, r1, r0, r0)
        L85:
            java.lang.Object[] r0 = r8.f36249b
            r0[r9] = r5
        L89:
            int r9 = r8.f36250c
            int r9 = r9 - r4
            r8.f36250c = r9
            return r2
        L8f:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r9 = J3.r.d(r9, r0, r1, r2)
            r8.<init>(r9)
            throw r8
    }

    public final void f(int r5, java.util.Collection<? extends E> r6) {
            r4 = this;
            java.util.Iterator r0 = r6.iterator()
            java.lang.Object[] r1 = r4.f36249b
            int r1 = r1.length
        L7:
            if (r5 >= r1) goto L1a
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object[] r2 = r4.f36249b
            java.lang.Object r3 = r0.next()
            r2[r5] = r3
            int r5 = r5 + 1
            goto L7
        L1a:
            int r5 = r4.f36248a
            r1 = 0
        L1d:
            if (r1 >= r5) goto L30
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object[] r2 = r4.f36249b
            java.lang.Object r3 = r0.next()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L1d
        L30:
            int r5 = r4.f36250c
            int r6 = r6.size()
            int r6 = r6 + r5
            r4.f36250c = r6
            return
    }

    public final E first() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.Object[] r0 = r1.f36249b
            int r1 = r1.f36248a
            r1 = r0[r1]
            return r1
        Ld:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "ArrayDeque is empty."
            r1.<init>(r0)
            throw r1
    }

    public final void g(int r5) {
            r4 = this;
            if (r5 < 0) goto L44
            java.lang.Object[] r0 = r4.f36249b
            int r1 = r0.length
            if (r5 > r1) goto L8
            return
        L8:
            java.lang.Object[] r1 = p042bi.C3148l.f36247d
            if (r0 != r1) goto L16
            r0 = 10
            if (r5 >= r0) goto L11
            r5 = r0
        L11:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r4.f36249b = r5
            return
        L16:
            int r1 = r0.length
            int r2 = r1 >> 1
            int r1 = r1 + r2
            int r2 = r1 - r5
            if (r2 >= 0) goto L1f
            r1 = r5
        L1f:
            r2 = 2147483639(0x7ffffff7, float:NaN)
            int r3 = r1 - r2
            if (r3 <= 0) goto L2d
            if (r5 <= r2) goto L2c
            r1 = 2147483647(0x7fffffff, float:NaN)
            goto L2d
        L2c:
            r1 = r2
        L2d:
            java.lang.Object[] r5 = new java.lang.Object[r1]
            int r1 = r4.f36248a
            int r2 = r0.length
            r3 = 0
            p242la.C5335f0.g(r3, r1, r2, r0, r5)
            java.lang.Object[] r0 = r4.f36249b
            int r1 = r0.length
            int r2 = r4.f36248a
            int r1 = r1 - r2
            p242la.C5335f0.g(r1, r3, r2, r0, r5)
            r4.f36248a = r3
            r4.f36249b = r5
            return
        L44:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Deque is too big."
            r4.<init>(r5)
            throw r4
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r4) {
            r3 = this;
            int r0 = r3.d()
            if (r4 < 0) goto L14
            if (r4 >= r0) goto L14
            java.lang.Object[] r0 = r3.f36249b
            int r1 = r3.f36248a
            int r1 = r1 + r4
            int r3 = r3.B(r1)
            r3 = r0[r3]
            return r3
        L14:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
            r3.<init>(r4)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f36248a
            int r1 = r4.d()
            int r1 = r1 + r0
            int r0 = r4.B(r1)
            int r1 = r4.f36248a
            if (r1 >= r0) goto L22
        Lf:
            if (r1 >= r0) goto L50
            java.lang.Object[] r2 = r4.f36249b
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.l.c(r5, r2)
            if (r2 == 0) goto L1f
            int r4 = r4.f36248a
        L1d:
            int r1 = r1 - r4
            return r1
        L1f:
            int r1 = r1 + 1
            goto Lf
        L22:
            if (r1 < r0) goto L50
            java.lang.Object[] r2 = r4.f36249b
            int r2 = r2.length
        L27:
            if (r1 >= r2) goto L39
            java.lang.Object[] r3 = r4.f36249b
            r3 = r3[r1]
            boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
            if (r3 == 0) goto L36
            int r4 = r4.f36248a
            goto L1d
        L36:
            int r1 = r1 + 1
            goto L27
        L39:
            r1 = 0
        L3a:
            if (r1 >= r0) goto L50
            java.lang.Object[] r2 = r4.f36249b
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.l.c(r5, r2)
            if (r2 == 0) goto L4d
            java.lang.Object[] r5 = r4.f36249b
            int r5 = r5.length
            int r1 = r1 + r5
            int r4 = r4.f36248a
            goto L1d
        L4d:
            int r1 = r1 + 1
            goto L3a
        L50:
            r4 = -1
            return r4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.d()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final E last() {
            r3 = this;
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L16
            java.lang.Object[] r0 = r3.f36249b
            int r1 = r3.f36248a
            int r2 = p042bi.o.s(r3)
            int r2 = r2 + r1
            int r3 = r3.B(r2)
            r3 = r0[r3]
            return r3
        L16:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = "ArrayDeque is empty."
            r3.<init>(r0)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f36248a
            int r1 = r4.f36250c
            int r1 = r1 + r0
            int r0 = r4.B(r1)
            int r1 = r4.f36248a
            r2 = -1
            if (r1 >= r0) goto L25
            int r0 = r0 + (-1)
            if (r1 > r0) goto L5f
        L12:
            java.lang.Object[] r3 = r4.f36249b
            r3 = r3[r0]
            boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
            if (r3 == 0) goto L20
            int r4 = r4.f36248a
        L1e:
            int r0 = r0 - r4
            return r0
        L20:
            if (r0 == r1) goto L5f
            int r0 = r0 + (-1)
            goto L12
        L25:
            if (r1 <= r0) goto L5f
            int r0 = r0 + (-1)
        L29:
            if (r2 >= r0) goto L3f
            java.lang.Object[] r1 = r4.f36249b
            r1 = r1[r0]
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 == 0) goto L3c
            java.lang.Object[] r5 = r4.f36249b
            int r5 = r5.length
            int r0 = r0 + r5
            int r4 = r4.f36248a
            goto L1e
        L3c:
            int r0 = r0 + (-1)
            goto L29
        L3f:
            java.lang.Object[] r0 = r4.f36249b
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.length
            int r0 = r0 + (-1)
            int r1 = r4.f36248a
            if (r1 > r0) goto L5f
        L4d:
            java.lang.Object[] r3 = r4.f36249b
            r3 = r3[r0]
            boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
            if (r3 == 0) goto L5a
            int r4 = r4.f36248a
            goto L1e
        L5a:
            if (r0 == r1) goto L5f
            int r0 = r0 + (-1)
            goto L4d
        L5f:
            return r2
    }

    public final E q() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.Object[] r0 = r1.f36249b
            int r1 = r1.f36248a
            r1 = r0[r1]
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 != r0) goto L9
            r1 = 0
            return r1
        L9:
            r1.e(r2)
            r1 = 1
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection<?> r12) {
            r11 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L8f
            java.lang.Object[] r0 = r11.f36249b
            int r0 = r0.length
            if (r0 != 0) goto L13
            goto L8f
        L13:
            int r0 = r11.f36248a
            int r2 = r11.f36250c
            int r2 = r2 + r0
            int r0 = r11.B(r2)
            int r2 = r11.f36248a
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L41
            r5 = r2
        L23:
            if (r2 >= r0) goto L3b
            java.lang.Object[] r6 = r11.f36249b
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 != 0) goto L37
            java.lang.Object[] r7 = r11.f36249b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L38
        L37:
            r1 = r3
        L38:
            int r2 = r2 + 1
            goto L23
        L3b:
            java.lang.Object[] r12 = r11.f36249b
            p242la.C5335f0.v(r12, r4, r5, r0)
            goto L81
        L41:
            java.lang.Object[] r5 = r11.f36249b
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L46:
            if (r2 >= r5) goto L60
            java.lang.Object[] r8 = r11.f36249b
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 != 0) goto L5c
            java.lang.Object[] r8 = r11.f36249b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L5d
        L5c:
            r7 = r3
        L5d:
            int r2 = r2 + 1
            goto L46
        L60:
            int r2 = r11.B(r6)
            r5 = r2
        L65:
            if (r1 >= r0) goto L80
            java.lang.Object[] r2 = r11.f36249b
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 != 0) goto L7c
            java.lang.Object[] r2 = r11.f36249b
            r2[r5] = r6
            int r5 = r11.s(r5)
            goto L7d
        L7c:
            r7 = r3
        L7d:
            int r1 = r1 + 1
            goto L65
        L80:
            r1 = r7
        L81:
            if (r1 == 0) goto L8f
            r11.D()
            int r12 = r11.f36248a
            int r5 = r5 - r12
            int r12 = r11.y(r5)
            r11.f36250c = r12
        L8f:
            return r1
    }

    public final E removeFirst() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L21
            r4.D()
            java.lang.Object[] r0 = r4.f36249b
            int r1 = r4.f36248a
            r2 = r0[r1]
            r3 = 0
            r0[r1] = r3
            int r0 = r4.s(r1)
            r4.f36248a = r0
            int r0 = r4.d()
            int r0 = r0 + (-1)
            r4.f36250c = r0
            return r2
        L21:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r0 = "ArrayDeque is empty."
            r4.<init>(r0)
            throw r4
    }

    public final E removeLast() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L24
            r4.D()
            int r0 = r4.f36248a
            int r1 = p042bi.o.s(r4)
            int r1 = r1 + r0
            int r0 = r4.B(r1)
            java.lang.Object[] r1 = r4.f36249b
            r2 = r1[r0]
            r3 = 0
            r1[r0] = r3
            int r0 = r4.d()
            int r0 = r0 + (-1)
            r4.f36250c = r0
            return r2
        L24:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r0 = "ArrayDeque is empty."
            r4.<init>(r0)
            throw r4
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r8, int r9) {
            r7 = this;
            int r0 = r7.f36250c
            p042bi.AbstractC3139c.a.b(r8, r9, r0)
            int r0 = r9 - r8
            if (r0 != 0) goto La
            return
        La:
            int r1 = r7.f36250c
            if (r0 != r1) goto L12
            r7.clear()
            return
        L12:
            r1 = 1
            if (r0 != r1) goto L19
            r7.e(r8)
            return
        L19:
            r7.D()
            int r2 = r7.f36250c
            int r2 = r2 - r9
            if (r8 >= r2) goto L64
            int r2 = r7.f36248a
            int r3 = r8 + (-1)
            int r3 = r3 + r2
            int r2 = r7.B(r3)
            int r3 = r7.f36248a
            int r9 = r9 - r1
            int r9 = r9 + r3
            int r9 = r7.B(r9)
        L32:
            if (r8 <= 0) goto L55
            int r1 = r2 + 1
            int r3 = r9 + 1
            int r3 = java.lang.Math.min(r1, r3)
            int r3 = java.lang.Math.min(r8, r3)
            java.lang.Object[] r4 = r7.f36249b
            int r9 = r9 - r3
            int r5 = r9 + 1
            int r2 = r2 - r3
            int r6 = r2 + 1
            p242la.C5335f0.g(r5, r6, r1, r4, r4)
            int r2 = r7.y(r2)
            int r9 = r7.y(r9)
            int r8 = r8 - r3
            goto L32
        L55:
            int r8 = r7.f36248a
            int r8 = r8 + r0
            int r8 = r7.B(r8)
            int r9 = r7.f36248a
            r7.A(r9, r8)
            r7.f36248a = r8
            goto La8
        L64:
            int r1 = r7.f36248a
            int r1 = r1 + r9
            int r1 = r7.B(r1)
            int r2 = r7.f36248a
            int r2 = r2 + r8
            int r8 = r7.B(r2)
            int r2 = r7.f36250c
        L74:
            int r2 = r2 - r9
            if (r2 <= 0) goto L96
            java.lang.Object[] r9 = r7.f36249b
            int r3 = r9.length
            int r3 = r3 - r1
            int r9 = r9.length
            int r9 = r9 - r8
            int r9 = java.lang.Math.min(r3, r9)
            int r9 = java.lang.Math.min(r2, r9)
            java.lang.Object[] r3 = r7.f36249b
            int r4 = r1 + r9
            p242la.C5335f0.g(r8, r1, r4, r3, r3)
            int r1 = r7.B(r4)
            int r8 = r8 + r9
            int r8 = r7.B(r8)
            goto L74
        L96:
            int r8 = r7.f36248a
            int r9 = r7.f36250c
            int r9 = r9 + r8
            int r8 = r7.B(r9)
            int r9 = r8 - r0
            int r9 = r7.y(r9)
            r7.A(r9, r8)
        La8:
            int r8 = r7.f36250c
            int r8 = r8 - r0
            r7.f36250c = r8
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection<?> r12) {
            r11 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L8f
            java.lang.Object[] r0 = r11.f36249b
            int r0 = r0.length
            if (r0 != 0) goto L13
            goto L8f
        L13:
            int r0 = r11.f36248a
            int r2 = r11.f36250c
            int r2 = r2 + r0
            int r0 = r11.B(r2)
            int r2 = r11.f36248a
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L41
            r5 = r2
        L23:
            if (r2 >= r0) goto L3b
            java.lang.Object[] r6 = r11.f36249b
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L37
            java.lang.Object[] r7 = r11.f36249b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L38
        L37:
            r1 = r3
        L38:
            int r2 = r2 + 1
            goto L23
        L3b:
            java.lang.Object[] r12 = r11.f36249b
            p242la.C5335f0.v(r12, r4, r5, r0)
            goto L81
        L41:
            java.lang.Object[] r5 = r11.f36249b
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L46:
            if (r2 >= r5) goto L60
            java.lang.Object[] r8 = r11.f36249b
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L5c
            java.lang.Object[] r8 = r11.f36249b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L5d
        L5c:
            r7 = r3
        L5d:
            int r2 = r2 + 1
            goto L46
        L60:
            int r2 = r11.B(r6)
            r5 = r2
        L65:
            if (r1 >= r0) goto L80
            java.lang.Object[] r2 = r11.f36249b
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 == 0) goto L7c
            java.lang.Object[] r2 = r11.f36249b
            r2[r5] = r6
            int r5 = r11.s(r5)
            goto L7d
        L7c:
            r7 = r3
        L7d:
            int r1 = r1 + 1
            goto L65
        L80:
            r1 = r7
        L81:
            if (r1 == 0) goto L8f
            r11.D()
            int r12 = r11.f36248a
            int r5 = r5 - r12
            int r12 = r11.y(r5)
            r11.f36250c = r12
        L8f:
            return r1
    }

    public final int s(int r2) {
            r1 = this;
            java.lang.Object[] r1 = r1.f36249b
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.length
            int r1 = r1 + (-1)
            if (r2 != r1) goto Le
            r1 = 0
            return r1
        Le:
            int r2 = r2 + 1
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int r3, E r4) {
            r2 = this;
            int r0 = r2.d()
            if (r3 < 0) goto L16
            if (r3 >= r0) goto L16
            int r0 = r2.f36248a
            int r0 = r0 + r3
            int r3 = r2.B(r0)
            java.lang.Object[] r2 = r2.f36249b
            r0 = r2[r3]
            r2[r3] = r4
            return r0
        L16:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "index: "
            java.lang.String r1 = ", size: "
            java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
            r2.<init>(r3)
            throw r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray() {
            r1 = this;
            int r0 = r1.d()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] r6) {
            r5 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r6.length
            int r1 = r5.f36250c
            if (r0 < r1) goto Lb
            goto L1e
        Lb:
            java.lang.Class r6 = r6.getClass()
            java.lang.Class r6 = r6.getComponentType()
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r1)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>"
            kotlin.jvm.internal.l.e(r6, r0)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
        L1e:
            int r0 = r5.f36248a
            int r1 = r5.f36250c
            int r1 = r1 + r0
            int r0 = r5.B(r1)
            int r1 = r5.f36248a
            if (r1 >= r0) goto L32
            java.lang.Object[] r2 = r5.f36249b
            r3 = 2
            p242la.C5335f0.l(r1, r0, r3, r2, r6)
            goto L4a
        L32:
            boolean r1 = r5.isEmpty()
            if (r1 != 0) goto L4a
            java.lang.Object[] r1 = r5.f36249b
            int r2 = r5.f36248a
            int r3 = r1.length
            r4 = 0
            p242la.C5335f0.g(r4, r2, r3, r1, r6)
            java.lang.Object[] r1 = r5.f36249b
            int r2 = r1.length
            int r3 = r5.f36248a
            int r2 = r2 - r3
            p242la.C5335f0.g(r2, r4, r0, r1, r6)
        L4a:
            int r5 = r5.f36250c
            int r0 = r6.length
            if (r5 >= r0) goto L52
            r0 = 0
            r6[r5] = r0
        L52:
            return r6
    }

    public final E u() {
            r3 = this;
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L8
            r3 = 0
            return r3
        L8:
            java.lang.Object[] r0 = r3.f36249b
            int r1 = r3.f36248a
            int r2 = p042bi.o.s(r3)
            int r2 = r2 + r1
            int r3 = r3.B(r2)
            r3 = r0[r3]
            return r3
    }

    public final int y(int r1) {
            r0 = this;
            if (r1 >= 0) goto L6
            java.lang.Object[] r0 = r0.f36249b
            int r0 = r0.length
            int r1 = r1 + r0
        L6:
            return r1
    }
}
