package Uf;

/* JADX INFO: renamed from: Uf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2482h<E> extends Uf.AbstractC2485k<E> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Uf.i0<E> f22786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient long f22787d;

    /* JADX INFO: renamed from: Uf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a<T> implements java.util.Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2482h f22791d;

        public a(Uf.AbstractC2482h r3) {
                r2 = this;
                r2.<init>()
                r2.f22791d = r3
                Uf.i0<E> r3 = r3.f22786c
                int r0 = r3.f22795c
                r1 = -1
                if (r0 != 0) goto Le
                r0 = r1
                goto Lf
            Le:
                r0 = 0
            Lf:
                r2.f22788a = r0
                r2.f22789b = r1
                int r3 = r3.f22796d
                r2.f22790c = r3
                return
        }

        public abstract T a(int r1);

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                Uf.h r0 = r2.f22791d
                Uf.i0<E> r0 = r0.f22786c
                int r0 = r0.f22796d
                int r1 = r2.f22790c
                if (r0 != r1) goto L12
                int r2 = r2.f22788a
                if (r2 < 0) goto L10
                r2 = 1
                return r2
            L10:
                r2 = 0
                return r2
            L12:
                java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final T next() {
                r3 = this;
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1f
                int r0 = r3.f22788a
                java.lang.Object r0 = r3.a(r0)
                int r1 = r3.f22788a
                r3.f22789b = r1
                Uf.h r2 = r3.f22791d
                Uf.i0<E> r2 = r2.f22786c
                int r1 = r1 + 1
                int r2 = r2.f22795c
                if (r1 >= r2) goto L1b
                goto L1c
            L1b:
                r1 = -1
            L1c:
                r3.f22788a = r1
                return r0
            L1f:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r8 = this;
                Uf.h r0 = r8.f22791d
                Uf.i0<E> r1 = r0.f22786c
                int r1 = r1.f22796d
                int r2 = r8.f22790c
                if (r1 != r2) goto L39
                int r1 = r8.f22789b
                r2 = 1
                r3 = -1
                if (r1 == r3) goto L12
                r1 = r2
                goto L13
            L12:
                r1 = 0
            L13:
                java.lang.String r4 = "no calls to next() since the last call to remove()"
                F3.m.x(r4, r1)
                long r4 = r0.f22787d
                Uf.i0<E> r1 = r0.f22786c
                int r6 = r8.f22789b
                int r1 = r1.g(r6)
                long r6 = (long) r1
                long r4 = r4 - r6
                r0.f22787d = r4
                Uf.i0<E> r1 = r0.f22786c
                int r4 = r8.f22788a
                r1.getClass()
                int r4 = r4 - r2
                r8.f22788a = r4
                r8.f22789b = r3
                Uf.i0<E> r0 = r0.f22786c
                int r0 = r0.f22796d
                r8.f22790c = r0
                return
            L39:
                java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
                r8.<init>()
                throw r8
        }
    }

    private void readObject(java.io.ObjectInputStream r5) throws java.io.IOException, java.lang.ClassNotFoundException {
            r4 = this;
            r5.defaultReadObject()
            int r0 = r5.readInt()
            Uf.i0 r1 = r4.e()
            r4.f22786c = r1
            r1 = 0
        Le:
            if (r1 >= r0) goto L1e
            java.lang.Object r2 = r5.readObject()
            int r3 = r5.readInt()
            r4.d(r3, r2)
            int r1 = r1 + 1
            goto Le
        L1e:
            return
    }

    private void writeObject(java.io.ObjectOutputStream r3) throws java.io.IOException {
            r2 = this;
            r3.defaultWriteObject()
            java.util.Set r0 = r2.entrySet()
            Uf.k$b r0 = (Uf.AbstractC2485k.b) r0
            int r0 = r0.size()
            r3.writeInt(r0)
            java.util.Set r2 = r2.entrySet()
            Uf.k$b r2 = (Uf.AbstractC2485k.b) r2
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r2.next()
            Uf.f0$a r0 = (Uf.f0.a) r0
            java.lang.Object r1 = r0.a()
            r3.writeObject(r1)
            int r0 = r0.getCount()
            r3.writeInt(r0)
            goto L1a
        L35:
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r6 = this;
            Uf.i0<E> r0 = r6.f22786c
            int r1 = r0.f22796d
            int r1 = r1 + 1
            r0.f22796d = r1
            java.lang.Object[] r1 = r0.f22793a
            int r2 = r0.f22795c
            r3 = 0
            r4 = 0
            java.util.Arrays.fill(r1, r3, r2, r4)
            int[] r1 = r0.f22794b
            int r2 = r0.f22795c
            java.util.Arrays.fill(r1, r3, r2, r3)
            int[] r1 = r0.f22797e
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            long[] r1 = r0.f22798f
            r4 = -1
            java.util.Arrays.fill(r1, r4)
            r0.f22795c = r3
            r0 = 0
            r6.f22787d = r0
            return
    }

    public final int d(int r10, java.lang.Object r11) {
            r9 = this;
            if (r10 != 0) goto L9
            Uf.i0<E> r9 = r9.f22786c
            int r9 = r9.b(r11)
            return r9
        L9:
            r0 = 1
            r1 = 0
            if (r10 <= 0) goto Lf
            r2 = r0
            goto L10
        Lf:
            r2 = r1
        L10:
            java.lang.String r3 = "occurrences cannot be negative: %s"
            F3.m.k(r10, r3, r2)
            Uf.i0<E> r2 = r9.f22786c
            int r2 = r2.d(r11)
            r3 = -1
            if (r2 != r3) goto L2a
            Uf.i0<E> r0 = r9.f22786c
            r0.f(r10, r11)
            long r2 = r9.f22787d
            long r10 = (long) r10
            long r2 = r2 + r10
            r9.f22787d = r2
            return r1
        L2a:
            Uf.i0<E> r11 = r9.f22786c
            int r11 = r11.c(r2)
            long r3 = (long) r11
            long r5 = (long) r10
            long r3 = r3 + r5
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 > 0) goto L3b
            goto L3c
        L3b:
            r0 = r1
        L3c:
            java.lang.String r10 = "too many occurrences: %s"
            F3.m.o(r0, r10, r3)
            Uf.i0<E> r10 = r9.f22786c
            int r0 = (int) r3
            int r1 = r10.f22795c
            F3.m.s(r2, r1)
            int[] r10 = r10.f22794b
            r10[r2] = r0
            long r0 = r9.f22787d
            long r0 = r0 + r5
            r9.f22787d = r0
            return r11
    }

    public abstract Uf.i0 e();

    public final int f(int r5, java.lang.Object r6) {
            r4 = this;
            if (r5 != 0) goto L9
            Uf.i0<E> r4 = r4.f22786c
            int r4 = r4.b(r6)
            return r4
        L9:
            r0 = 0
            if (r5 <= 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r0
        Lf:
            java.lang.String r2 = "occurrences cannot be negative: %s"
            F3.m.k(r5, r2, r1)
            Uf.i0<E> r1 = r4.f22786c
            int r6 = r1.d(r6)
            r1 = -1
            if (r6 != r1) goto L1e
            return r0
        L1e:
            Uf.i0<E> r0 = r4.f22786c
            int r0 = r0.c(r6)
            if (r0 <= r5) goto L34
            Uf.i0<E> r1 = r4.f22786c
            int r2 = r0 - r5
            int r3 = r1.f22795c
            F3.m.s(r6, r3)
            int[] r1 = r1.f22794b
            r1[r6] = r2
            goto L3a
        L34:
            Uf.i0<E> r5 = r4.f22786c
            r5.g(r6)
            r5 = r0
        L3a:
            long r1 = r4.f22787d
            long r5 = (long) r5
            long r1 = r1 - r5
            r4.f22787d = r1
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<E> iterator() {
            r2 = this;
            Uf.g0$d r0 = new Uf.g0$d
            java.util.Set r1 = r2.entrySet()
            Uf.k$b r1 = (Uf.AbstractC2485k.b) r1
            java.util.Iterator r1 = r1.iterator()
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
            r2 = this;
            long r0 = r2.f22787d
            int r2 = Yf.b.m1(r0)
            return r2
    }

    @Override // Uf.f0
    public final int v0(java.lang.Object r1) {
            r0 = this;
            Uf.i0<E> r0 = r0.f22786c
            int r0 = r0.b(r1)
            return r0
    }
}
