package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class J<E> extends Uf.K<E> implements Uf.f0<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f22695d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Uf.l0 f22696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Uf.L<Uf.f0.a<E>> f22697c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.z0<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public E f22699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Uf.z0 f22700c;

        public a(Uf.z0 r1) {
                r0 = this;
                r0.<init>()
                r0.f22700c = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f22698a
                if (r0 > 0) goto Lf
                Uf.z0 r1 = r1.f22700c
                boolean r1 = r1.hasNext()
                if (r1 == 0) goto Ld
                goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }

        @Override // java.util.Iterator
        public final E next() {
                r2 = this;
                int r0 = r2.f22698a
                if (r0 > 0) goto L18
                Uf.z0 r0 = r2.f22700c
                java.lang.Object r0 = r0.next()
                Uf.f0$a r0 = (Uf.f0.a) r0
                java.lang.Object r1 = r0.a()
                r2.f22699b = r1
                int r0 = r0.getCount()
                r2.f22698a = r0
            L18:
                int r0 = r2.f22698a
                int r0 = r0 + (-1)
                r2.f22698a = r0
                E r2 = r2.f22699b
                java.util.Objects.requireNonNull(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends Uf.C.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uf.i0<E> f22701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f22702b;

        @Override // Uf.C.b
        public final Uf.C.b a(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                r1.c(r0, r2)
                return r1
        }

        public final void c(int r7, java.lang.Object r8) {
                r6 = this;
                Uf.i0<E> r0 = r6.f22701a
                java.util.Objects.requireNonNull(r0)
                if (r7 != 0) goto L8
                return
            L8:
                boolean r0 = r6.f22702b
                if (r0 == 0) goto L3b
                Uf.i0 r0 = new Uf.i0
                Uf.i0<E> r1 = r6.f22701a
                r0.<init>()
                int r2 = r1.f22795c
                r0.e(r2)
                int r2 = r1.f22795c
                r3 = -1
                if (r2 != 0) goto L1f
            L1d:
                r2 = r3
                goto L20
            L1f:
                r2 = 0
            L20:
                if (r2 == r3) goto L39
                int r4 = r1.f22795c
                F3.m.s(r2, r4)
                java.lang.Object[] r4 = r1.f22793a
                r4 = r4[r2]
                int r5 = r1.c(r2)
                r0.f(r5, r4)
                int r2 = r2 + 1
                int r4 = r1.f22795c
                if (r2 >= r4) goto L1d
                goto L20
            L39:
                r6.f22701a = r0
            L3b:
                r0 = 0
                r6.f22702b = r0
                r8.getClass()
                Uf.i0<E> r6 = r6.f22701a
                int r0 = r6.b(r8)
                int r0 = r0 + r7
                r6.f(r0, r8)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends Uf.M<Uf.f0.a<E>> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.J f22703d;

        public c(Uf.J r1) {
                r0 = this;
                r0.f22703d = r1
                r0.<init>()
                return
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Uf.f0.a
                if (r0 == 0) goto L23
                Uf.f0$a r2 = (Uf.f0.a) r2
                int r0 = r2.getCount()
                if (r0 > 0) goto Ld
                goto L23
            Ld:
                java.lang.Object r0 = r2.a()
                Uf.J r1 = r1.f22703d
                Uf.n0 r1 = (Uf.n0) r1
                Uf.i0<E> r1 = r1.f22840e
                int r1 = r1.b(r0)
                int r2 = r2.getCount()
                if (r1 != r2) goto L23
                r1 = 1
                return r1
            L23:
                r1 = 0
                return r1
        }

        @Override // Uf.M
        public final java.lang.Object get(int r1) {
                r0 = this;
                Uf.J r0 = r0.f22703d
                Uf.i0$a r0 = r0.y(r1)
                return r0
        }

        @Override // Uf.L, java.util.Collection, java.util.Set
        public final int hashCode() {
                r0 = this;
                Uf.J r0 = r0.f22703d
                int r0 = r0.hashCode()
                return r0
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                Uf.J r0 = r0.f22703d
                boolean r0 = r0.q()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.J r0 = r0.f22703d
                Uf.L r0 = r0.s()
                int r0 = r0.size()
                return r0
        }

        @Override // Uf.L, Uf.C
        public java.lang.Object writeReplace() {
                r1 = this;
                Uf.J$d r0 = new Uf.J$d
                Uf.J r1 = r1.f22703d
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<E> implements java.io.Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uf.J<E> f22704a;

        public d(Uf.J<E> r1) {
                r0 = this;
                r0.<init>()
                r0.f22704a = r1
                return
        }

        public java.lang.Object readResolve() {
                r0 = this;
                Uf.J<E> r0 = r0.f22704a
                Uf.L r0 = r0.u()
                return r0
        }
    }

    public J() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Uf.n0 r0 = (Uf.n0) r0
            Uf.i0<E> r0 = r0.f22840e
            int r0 = r0.b(r1)
            if (r0 <= 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // Uf.C
    public final Uf.E<E> d() {
            r2 = this;
            Uf.l0 r0 = r2.f22696b
            if (r0 != 0) goto Ld
            Uf.E r0 = super.d()
            r1 = r0
            Uf.l0 r1 = (Uf.l0) r1
            r2.f22696b = r1
        Ld:
            return r0
    }

    @Override // Uf.C
    public final int e(int r4, java.lang.Object[] r5) {
            r3 = this;
            Uf.L r3 = r3.u()
            Uf.z0 r3 = r3.r()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r3.next()
            Uf.f0$a r0 = (Uf.f0.a) r0
            int r1 = r0.getCount()
            int r1 = r1 + r4
            java.lang.Object r2 = r0.a()
            java.util.Arrays.fill(r5, r4, r1, r2)
            int r0 = r0.getCount()
            int r4 = r4 + r0
            goto L8
        L26:
            return r4
    }

    @Override // Uf.f0
    public /* bridge */ /* synthetic */ java.util.Set e0() {
            r0 = this;
            Uf.L r0 = r0.s()
            return r0
    }

    @Override // Uf.f0
    public final /* bridge */ /* synthetic */ java.util.Set entrySet() {
            r0 = this;
            Uf.L r0 = r0.u()
            return r0
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = Uf.g0.a(r0, r1)
            return r0
    }

    @Override // java.util.Collection
    public final int hashCode() {
            r0 = this;
            Uf.L r0 = r0.u()
            int r0 = Uf.v0.c(r0)
            return r0
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Uf.z0 r0 = r0.r()
            return r0
    }

    @Override // Uf.C
    public final Uf.z0<E> r() {
            r1 = this;
            Uf.L r1 = r1.u()
            Uf.z0 r1 = r1.r()
            Uf.J$a r0 = new Uf.J$a
            r0.<init>(r1)
            return r0
    }

    public abstract Uf.L<E> s();

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r0 = this;
            Uf.L r0 = r0.u()
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final Uf.L<Uf.f0.a<E>> u() {
            r1 = this;
            Uf.L<Uf.f0$a<E>> r0 = r1.f22697c
            if (r0 != 0) goto L14
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            Uf.o0<java.lang.Object> r0 = Uf.o0.f22849k
            goto L12
        Ld:
            Uf.J$c r0 = new Uf.J$c
            r0.<init>(r1)
        L12:
            r1.f22697c = r0
        L14:
            return r0
    }

    @Override // Uf.C
    public abstract java.lang.Object writeReplace();

    public abstract Uf.i0.a y(int r1);
}
