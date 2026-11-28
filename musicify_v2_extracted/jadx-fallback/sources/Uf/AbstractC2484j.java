package Uf;

/* JADX INFO: renamed from: Uf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2484j<K, V> implements Uf.Z<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient java.util.Collection<java.util.Map.Entry<K, V>> f22804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient java.util.Set<K> f22805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient java.util.Collection<V> f22806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient java.util.Map<K, java.util.Collection<V>> f22807d;

    /* JADX INFO: renamed from: Uf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.c0<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2484j f22808a;

        public a(Uf.AbstractC2484j r1) {
                r0 = this;
                r0.f22808a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                r0 = this;
                Uf.j r0 = r0.f22808a
                java.util.Iterator r0 = r0.h()
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Uf.AbstractC2484j<K, V>.a implements java.util.Set<java.util.Map.Entry<K, V>> {
        @Override // java.util.Collection, java.util.Set
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                boolean r0 = Uf.v0.a(r0, r1)
                return r0
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
                r0 = this;
                int r0 = Uf.v0.c(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends java.util.AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2479e f22809a;

        public c(Uf.AbstractC2479e r1) {
                r0 = this;
                r0.f22809a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
                r0 = this;
                Uf.e r0 = r0.f22809a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                Uf.e r0 = r0.f22809a
                boolean r0 = r0.d(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<V> iterator() {
                r1 = this;
                Uf.e r1 = r1.f22809a
                Uf.d r0 = new Uf.d
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
                r0 = this;
                Uf.e r0 = r0.f22809a
                int r0 = r0.f22743f
                return r0
        }
    }

    public AbstractC2484j() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Uf.Z
    public java.util.Collection<java.util.Map.Entry<K, V>> a() {
            r1 = this;
            java.util.Collection<java.util.Map$Entry<K, V>> r0 = r1.f22804a
            if (r0 != 0) goto La
            java.util.Collection r0 = r1.f()
            r1.f22804a = r0
        La:
            return r0
    }

    @Override // Uf.Z
    public java.util.Map<K, java.util.Collection<V>> b() {
            r1 = this;
            java.util.Map<K, java.util.Collection<V>> r0 = r1.f22807d
            if (r0 != 0) goto La
            java.util.Map r0 = r1.e()
            r1.f22807d = r0
        La:
            return r0
    }

    public final boolean c(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.util.Map r0 = r0.b()
            java.lang.Object r0 = r0.get(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L14
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L14
            r0 = 1
            return r0
        L14:
            r0 = 0
            return r0
    }

    public boolean d(java.lang.Object r2) {
            r1 = this;
            java.util.Map r1 = r1.b()
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r1.next()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Lc
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }

    public abstract java.util.Map<K, java.util.Collection<V>> e();

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Uf.Z
            if (r0 == 0) goto L17
            Uf.Z r2 = (Uf.Z) r2
            java.util.Map r1 = r1.b()
            java.util.Map r2 = r2.b()
            boolean r1 = r1.equals(r2)
            return r1
        L17:
            r1 = 0
            return r1
    }

    public abstract java.util.Collection<java.util.Map.Entry<K, V>> f();

    public abstract java.util.Set<K> g();

    public abstract java.util.Iterator<java.util.Map.Entry<K, V>> h();

    public final int hashCode() {
            r0 = this;
            java.util.Map r0 = r0.b()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // Uf.Z
    public java.util.Set<K> keySet() {
            r1 = this;
            java.util.Set<K> r0 = r1.f22805b
            if (r0 != 0) goto La
            java.util.Set r0 = r1.g()
            r1.f22805b = r0
        La:
            return r0
    }

    @Override // Uf.Z
    public boolean remove(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.util.Map r0 = r0.b()
            java.lang.Object r0 = r0.get(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L14
            boolean r0 = r0.remove(r2)
            if (r0 == 0) goto L14
            r0 = 1
            return r0
        L14:
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.Map r0 = r0.b()
            java.lang.String r0 = r0.toString()
            return r0
    }
}
