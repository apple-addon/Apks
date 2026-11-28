package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<E> implements Uf.f0.a<E> {
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof Uf.f0.a
                if (r0 == 0) goto L20
                Uf.f0$a r3 = (Uf.f0.a) r3
                Uf.i0$a r2 = (Uf.i0.a) r2
                int r0 = r2.getCount()
                int r1 = r3.getCount()
                if (r0 != r1) goto L20
                java.lang.Object r3 = r3.a()
                K r2 = r2.f22801a
                boolean r2 = p242la.C5335f0.r(r2, r3)
                if (r2 == 0) goto L20
                r2 = 1
                return r2
            L20:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r1 = this;
                Uf.i0$a r1 = (Uf.i0.a) r1
                K r0 = r1.f22801a
                if (r0 != 0) goto L8
                r0 = 0
                goto Lc
            L8:
                int r0 = r0.hashCode()
            Lc:
                int r1 = r1.getCount()
                r1 = r1 ^ r0
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                Uf.i0$a r3 = (Uf.i0.a) r3
                K r0 = r3.f22801a
                java.lang.String r0 = java.lang.String.valueOf(r0)
                int r3 = r3.getCount()
                r1 = 1
                if (r3 != r1) goto L10
                return r0
            L10:
                int r1 = r0.length()
                int r1 = r1 + 14
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                r2.append(r0)
                java.lang.String r0 = " x "
                r2.append(r0)
                r2.append(r3)
                java.lang.String r3 = r2.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<E> extends Uf.v0.c<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                Uf.k$a r0 = (Uf.AbstractC2485k.a) r0
                Uf.k r0 = r0.f22812a
                Uf.h r0 = (Uf.AbstractC2482h) r0
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                Uf.k$a r0 = (Uf.AbstractC2485k.a) r0
                Uf.k r0 = r0.f22812a
                boolean r0 = r0.contains(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(java.util.Collection<?> r1) {
                r0 = this;
                Uf.k$a r0 = (Uf.AbstractC2485k.a) r0
                Uf.k r0 = r0.f22812a
                boolean r0 = r0.containsAll(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
                r0 = this;
                Uf.k$a r0 = (Uf.AbstractC2485k.a) r0
                Uf.k r0 = r0.f22812a
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r2) {
                r1 = this;
                Uf.k$a r1 = (Uf.AbstractC2485k.a) r1
                r0 = 2147483647(0x7fffffff, float:NaN)
                Uf.k r1 = r1.f22812a
                Uf.h r1 = (Uf.AbstractC2482h) r1
                int r1 = r1.f(r0, r2)
                if (r1 <= 0) goto L11
                r1 = 1
                return r1
            L11:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.k$a r0 = (Uf.AbstractC2485k.a) r0
                Uf.k r0 = r0.f22812a
                java.util.Set r0 = r0.entrySet()
                Uf.k$b r0 = (Uf.AbstractC2485k.b) r0
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> extends Uf.v0.c<Uf.f0.a<E>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                Uf.k$b r0 = (Uf.AbstractC2485k.b) r0
                Uf.k r0 = r0.f22813a
                Uf.h r0 = (Uf.AbstractC2482h) r0
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Uf.f0.a
                if (r0 == 0) goto L25
                Uf.f0$a r2 = (Uf.f0.a) r2
                int r0 = r2.getCount()
                if (r0 > 0) goto Ld
                goto L25
            Ld:
                Uf.k$b r1 = (Uf.AbstractC2485k.b) r1
                java.lang.Object r0 = r2.a()
                Uf.k r1 = r1.f22813a
                Uf.h r1 = (Uf.AbstractC2482h) r1
                Uf.i0<E> r1 = r1.f22786c
                int r1 = r1.b(r0)
                int r2 = r2.getCount()
                if (r1 != r2) goto L25
                r1 = 1
                return r1
            L25:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r7) {
                r6 = this;
                boolean r0 = r7 instanceof Uf.f0.a
                r1 = 0
                if (r0 == 0) goto L47
                Uf.f0$a r7 = (Uf.f0.a) r7
                java.lang.Object r0 = r7.a()
                int r7 = r7.getCount()
                if (r7 == 0) goto L47
                Uf.k$b r6 = (Uf.AbstractC2485k.b) r6
                Uf.k r6 = r6.f22813a
                Uf.h r6 = (Uf.AbstractC2482h) r6
                r6.getClass()
                java.lang.String r2 = "oldCount"
                Fi.i.d(r7, r2)
                java.lang.String r2 = "newCount"
                Fi.i.d(r1, r2)
                Uf.i0<E> r2 = r6.f22786c
                int r0 = r2.d(r0)
                r2 = -1
                r3 = 1
                if (r0 != r2) goto L32
                if (r7 == 0) goto L31
                goto L47
            L31:
                return r3
            L32:
                Uf.i0<E> r2 = r6.f22786c
                int r2 = r2.c(r0)
                if (r2 == r7) goto L3b
                goto L47
            L3b:
                Uf.i0<E> r1 = r6.f22786c
                r1.g(r0)
                long r0 = r6.f22787d
                long r4 = (long) r7
                long r0 = r0 - r4
                r6.f22787d = r0
                return r3
            L47:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<E> implements java.util.Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uf.AbstractC2482h f22780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Iterator<Uf.f0.a<E>> f22781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uf.f0.a<E> f22782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22784e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f22785f;

        public d(Uf.AbstractC2482h r1, java.util.Iterator r2) {
                r0 = this;
                r0.<init>()
                r0.f22780a = r1
                r0.f22781b = r2
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f22783d
                if (r0 > 0) goto Lf
                java.util.Iterator<Uf.f0$a<E>> r1 = r1.f22781b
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
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L2e
                int r0 = r2.f22783d
                if (r0 != 0) goto L1c
                java.util.Iterator<Uf.f0$a<E>> r0 = r2.f22781b
                java.lang.Object r0 = r0.next()
                Uf.f0$a r0 = (Uf.f0.a) r0
                r2.f22782c = r0
                int r0 = r0.getCount()
                r2.f22783d = r0
                r2.f22784e = r0
            L1c:
                int r0 = r2.f22783d
                r1 = 1
                int r0 = r0 - r1
                r2.f22783d = r0
                r2.f22785f = r1
                Uf.f0$a<E> r2 = r2.f22782c
                java.util.Objects.requireNonNull(r2)
                java.lang.Object r2 = r2.a()
                return r2
            L2e:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r3 = this;
                boolean r0 = r3.f22785f
                java.lang.String r1 = "no calls to next() since the last call to remove()"
                F3.m.x(r1, r0)
                int r0 = r3.f22784e
                r1 = 1
                if (r0 != r1) goto L12
                java.util.Iterator<Uf.f0$a<E>> r0 = r3.f22781b
                r0.remove()
                goto L20
            L12:
                Uf.f0$a<E> r0 = r3.f22782c
                java.util.Objects.requireNonNull(r0)
                java.lang.Object r0 = r0.a()
                Uf.h r2 = r3.f22780a
                r2.remove(r0)
            L20:
                int r0 = r3.f22784e
                int r0 = r0 - r1
                r3.f22784e = r0
                r0 = 0
                r3.f22785f = r0
                return
        }
    }

    public static boolean a(Uf.f0<?> r2, java.lang.Object r3) {
            if (r3 != r2) goto L3
            goto L49
        L3:
            boolean r0 = r3 instanceof Uf.f0
            if (r0 == 0) goto L4b
            Uf.f0 r3 = (Uf.f0) r3
            int r0 = r2.size()
            int r1 = r3.size()
            if (r0 != r1) goto L4b
            java.util.Set r0 = r2.entrySet()
            int r0 = r0.size()
            java.util.Set r1 = r3.entrySet()
            int r1 = r1.size()
            if (r0 == r1) goto L26
            goto L4b
        L26:
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L2e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r3.next()
            Uf.f0$a r0 = (Uf.f0.a) r0
            java.lang.Object r1 = r0.a()
            int r1 = r2.v0(r1)
            int r0 = r0.getCount()
            if (r1 == r0) goto L2e
            goto L4b
        L49:
            r2 = 1
            return r2
        L4b:
            r2 = 0
            return r2
    }
}
