package Uf;

/* JADX INFO: renamed from: Uf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2485k<E> extends java.util.AbstractCollection<E> implements Uf.f0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Uf.AbstractC2485k.a f22810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Uf.AbstractC2485k.b f22811b;

    /* JADX INFO: renamed from: Uf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.g0.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2485k f22812a;

        public a(Uf.AbstractC2485k r1) {
                r0 = this;
                r0.f22812a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<E> iterator() {
                r1 = this;
                Uf.k r1 = r1.f22812a
                Uf.h r1 = (Uf.AbstractC2482h) r1
                r1.getClass()
                Uf.f r0 = new Uf.f
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Uf.g0.c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2485k f22813a;

        public b(Uf.AbstractC2485k r1) {
                r0 = this;
                r0.f22813a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<Uf.f0.a<E>> iterator() {
                r1 = this;
                Uf.k r1 = r1.f22813a
                Uf.h r1 = (Uf.AbstractC2482h) r1
                r1.getClass()
                Uf.g r0 = new Uf.g
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.k r0 = r0.f22813a
                Uf.h r0 = (Uf.AbstractC2482h) r0
                Uf.i0<E> r0 = r0.f22786c
                int r0 = r0.f22795c
                return r0
        }
    }

    public AbstractC2485k() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E r2) {
            r1 = this;
            Uf.h r1 = (Uf.AbstractC2482h) r1
            r0 = 1
            r1.d(r0, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends E> r6) {
            r5 = this;
            r6.getClass()
            boolean r0 = r6 instanceof Uf.f0
            r1 = 0
            if (r0 == 0) goto L6d
            Uf.f0 r6 = (Uf.f0) r6
            boolean r0 = r6 instanceof Uf.AbstractC2482h
            if (r0 == 0) goto L41
            Uf.h r6 = (Uf.AbstractC2482h) r6
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L17
            goto L73
        L17:
            Uf.i0<E> r0 = r6.f22786c
            int r0 = r0.f22795c
            r2 = -1
            if (r0 != 0) goto L1f
        L1e:
            r1 = r2
        L1f:
            if (r1 < 0) goto L6b
            Uf.i0<E> r0 = r6.f22786c
            int r3 = r0.f22795c
            F3.m.s(r1, r3)
            java.lang.Object[] r0 = r0.f22793a
            r0 = r0[r1]
            Uf.i0<E> r3 = r6.f22786c
            int r3 = r3.c(r1)
            r4 = r5
            Uf.h r4 = (Uf.AbstractC2482h) r4
            r4.d(r3, r0)
            Uf.i0<E> r0 = r6.f22786c
            int r1 = r1 + 1
            int r0 = r0.f22795c
            if (r1 >= r0) goto L1e
            goto L1f
        L41:
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L48
            goto L73
        L48:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L50:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r6.next()
            Uf.f0$a r0 = (Uf.f0.a) r0
            java.lang.Object r1 = r0.a()
            int r0 = r0.getCount()
            r2 = r5
            Uf.h r2 = (Uf.AbstractC2482h) r2
            r2.d(r0, r1)
            goto L50
        L6b:
            r5 = 1
            return r5
        L6d:
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L74
        L73:
            return r1
        L74:
            java.util.Iterator r6 = r6.iterator()
            boolean r5 = Uf.Q.a(r5, r6)
            return r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Uf.h r0 = (Uf.AbstractC2482h) r0
            Uf.i0<E> r0 = r0.f22786c
            int r0 = r0.b(r1)
            if (r0 <= 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // Uf.f0
    public final java.util.Set<E> e0() {
            r1 = this;
            Uf.k$a r0 = r1.f22810a
            if (r0 != 0) goto Lb
            Uf.k$a r0 = new Uf.k$a
            r0.<init>(r1)
            r1.f22810a = r0
        Lb:
            return r0
    }

    @Override // Uf.f0
    public final java.util.Set<Uf.f0.a<E>> entrySet() {
            r1 = this;
            Uf.k$b r0 = r1.f22811b
            if (r0 != 0) goto Lb
            Uf.k$b r0 = new Uf.k$b
            r0.<init>(r1)
            r1.f22811b = r0
        Lb:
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
            java.util.Set r0 = r0.entrySet()
            java.util.AbstractSet r0 = (java.util.AbstractSet) r0
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            java.util.Set r0 = r0.entrySet()
            java.util.AbstractCollection r0 = (java.util.AbstractCollection) r0
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            Uf.h r1 = (Uf.AbstractC2482h) r1
            r0 = 1
            int r1 = r1.f(r0, r2)
            if (r1 <= 0) goto La
            return r0
        La:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(java.util.Collection<?> r2) {
            r1 = this;
            boolean r0 = r2 instanceof Uf.f0
            if (r0 == 0) goto La
            Uf.f0 r2 = (Uf.f0) r2
            java.util.Set r2 = r2.e0()
        La:
            java.util.Set r1 = r1.e0()
            Uf.v0$c r1 = (Uf.v0.c) r1
            boolean r1 = Uf.v0.e(r1, r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r2) {
            r1 = this;
            r2.getClass()
            boolean r0 = r2 instanceof Uf.f0
            if (r0 == 0) goto Ld
            Uf.f0 r2 = (Uf.f0) r2
            java.util.Set r2 = r2.e0()
        Ld:
            java.util.Set r1 = r1.e0()
            Uf.v0$c r1 = (Uf.v0.c) r1
            boolean r1 = r1.retainAll(r2)
            return r1
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r0 = this;
            java.util.Set r0 = r0.entrySet()
            java.lang.String r0 = r0.toString()
            return r0
    }
}
