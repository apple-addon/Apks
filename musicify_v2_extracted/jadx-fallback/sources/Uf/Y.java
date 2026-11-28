package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<K, V> extends Uf.v0.c<java.util.Map.Entry<K, V>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                java.util.Map r0 = r0.d()
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof java.util.Map.Entry
                if (r0 == 0) goto L2f
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r0 = r3.getKey()
                java.util.Map r1 = r2.d()
                r1.getClass()
                java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L16
                goto L17
            L16:
                r1 = 0
            L17:
                java.lang.Object r3 = r3.getValue()
                boolean r3 = p242la.C5335f0.r(r1, r3)
                if (r3 == 0) goto L2f
                if (r1 != 0) goto L2d
                java.util.Map r2 = r2.d()
                boolean r2 = r2.containsKey(r0)
                if (r2 == 0) goto L2f
            L2d:
                r2 = 1
                return r2
            L2f:
                r2 = 0
                return r2
        }

        public abstract java.util.Map<K, V> d();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
                r0 = this;
                java.util.Map r0 = r0.d()
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r1.contains(r2)
                if (r0 == 0) goto L1d
                boolean r0 = r2 instanceof java.util.Map.Entry
                if (r0 == 0) goto L1d
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.util.Map r1 = r1.d()
                java.util.Set r1 = r1.keySet()
                java.lang.Object r2 = r2.getKey()
                boolean r1 = r1.remove(r2)
                return r1
            L1d:
                r1 = 0
                return r1
        }

        @Override // Uf.v0.c, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(java.util.Collection<?> r3) {
                r2 = this;
                r3.getClass()     // Catch: java.lang.UnsupportedOperationException -> Lb
                r0 = r3
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.UnsupportedOperationException -> Lb
                boolean r2 = Uf.v0.e(r2, r0)     // Catch: java.lang.UnsupportedOperationException -> Lb
                return r2
            Lb:
                java.util.Iterator r3 = r3.iterator()
                r0 = 0
            L10:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r3.next()
                boolean r1 = r2.remove(r1)
                r0 = r0 | r1
                goto L10
            L20:
                return r0
        }

        @Override // Uf.v0.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(java.util.Collection<?> r4) {
                r3 = this;
                r4.getClass()     // Catch: java.lang.UnsupportedOperationException -> Lb
                r0 = r4
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.UnsupportedOperationException -> Lb
                boolean r3 = super.retainAll(r0)     // Catch: java.lang.UnsupportedOperationException -> Lb
                return r3
            Lb:
                int r0 = r4.size()
                java.util.HashSet r1 = new java.util.HashSet
                r2 = 3
                if (r0 >= r2) goto L1c
                java.lang.String r2 = "expectedSize"
                Fi.i.d(r0, r2)
                int r0 = r0 + 1
                goto L2c
            L1c:
                r2 = 1073741824(0x40000000, float:2.0)
                if (r0 >= r2) goto L29
                float r0 = (float) r0
                r2 = 1061158912(0x3f400000, float:0.75)
                float r0 = r0 / r2
                r2 = 1065353216(0x3f800000, float:1.0)
                float r0 = r0 + r2
                int r0 = (int) r0
                goto L2c
            L29:
                r0 = 2147483647(0x7fffffff, float:NaN)
            L2c:
                r1.<init>(r0)
                java.util.Iterator r4 = r4.iterator()
            L33:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L51
                java.lang.Object r0 = r4.next()
                boolean r2 = r3.contains(r0)
                if (r2 == 0) goto L33
                boolean r2 = r0 instanceof java.util.Map.Entry
                if (r2 == 0) goto L33
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getKey()
                r1.add(r0)
                goto L33
            L51:
                java.util.Map r3 = r3.d()
                java.util.Set r3 = r3.keySet()
                boolean r3 = r3.retainAll(r1)
                return r3
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                java.util.Map r0 = r0.d()
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<K, V1, V2> {
        V2 a(K r1, V1 r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<K, V> extends java.util.AbstractMap<K, V> {

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Uf.Y.a<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Uf.Y.c f22728a;

            public a(Uf.Y.c r1) {
                    r0 = this;
                    r0.f22728a = r1
                    r0.<init>()
                    return
            }

            @Override // Uf.Y.a
            public final java.util.Map<K, V> d() {
                    r0 = this;
                    Uf.Y$c r0 = r0.f22728a
                    return r0
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                    r2 = this;
                    Uf.Y$c r2 = r2.f22728a
                    Uf.Y$e r2 = (Uf.Y.e) r2
                    java.util.Map<K, V1> r0 = r2.f22730a
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r0 = r0.iterator()
                    Uf.Y$b<? super K, ? super V1, V2> r2 = r2.f22731b
                    r2.getClass()
                    Uf.V r1 = new Uf.V
                    r1.<init>(r2)
                    Uf.O r2 = new Uf.O
                    r2.<init>(r0, r1)
                    return r2
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
                r1 = this;
                Uf.Y$c$a r0 = new Uf.Y$c$a
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<K, V> extends Uf.v0.c<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Map<K, V> f22729a;

        public d(java.util.Map<K, V> r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                java.util.Map r1 = (java.util.Map) r1
                r0.f22729a = r1
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                boolean r0 = r0.containsKey(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e<K, V1, V2> extends Uf.Y.c<K, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Map<K, V1> f22730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uf.Y.b<? super K, ? super V1, V2> f22731b;

        public e(java.util.Map<K, V1> r1, Uf.Y.b<? super K, ? super V1, V2> r2) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                java.util.Map r1 = (java.util.Map) r1
                r0.f22730a = r1
                r0.f22731b = r2
                return
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
                r0 = this;
                java.util.Map<K, V1> r0 = r0.f22730a
                r0.clear()
                return
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(java.lang.Object r1) {
                r0 = this;
                java.util.Map<K, V1> r0 = r0.f22730a
                boolean r0 = r0.containsKey(r1)
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V2 get(java.lang.Object r3) {
                r2 = this;
                java.util.Map<K, V1> r0 = r2.f22730a
                java.lang.Object r1 = r0.get(r3)
                if (r1 != 0) goto L11
                boolean r0 = r0.containsKey(r3)
                if (r0 == 0) goto Lf
                goto L11
            Lf:
                r2 = 0
                return r2
            L11:
                Uf.Y$b<? super K, ? super V1, V2> r2 = r2.f22731b
                java.lang.Object r2 = r2.a(r3, r1)
                return r2
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final java.util.Set<K> keySet() {
                r0 = this;
                java.util.Map<K, V1> r0 = r0.f22730a
                java.util.Set r0 = r0.keySet()
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V2 remove(java.lang.Object r3) {
                r2 = this;
                java.util.Map<K, V1> r0 = r2.f22730a
                boolean r1 = r0.containsKey(r3)
                if (r1 == 0) goto L13
                java.lang.Object r0 = r0.remove(r3)
                Uf.Y$b<? super K, ? super V1, V2> r2 = r2.f22731b
                java.lang.Object r2 = r2.a(r3, r0)
                return r2
            L13:
                r2 = 0
                return r2
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
                r0 = this;
                java.util.Map<K, V1> r0 = r0.f22730a
                int r0 = r0.size()
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final java.util.Collection<V2> values() {
                r1 = this;
                Uf.Y$f r0 = new Uf.Y$f
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f<K, V> extends java.util.AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.AbstractMap f22732a;

        public f(java.util.AbstractMap r1) {
                r0 = this;
                r0.<init>()
                r0.f22732a = r1
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
                r0 = this;
                java.util.AbstractMap r0 = r0.f22732a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                java.util.AbstractMap r0 = r0.f22732a
                boolean r0 = r0.containsValue(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                java.util.AbstractMap r0 = r0.f22732a
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<V> iterator() {
                r1 = this;
                java.util.AbstractMap r1 = r1.f22732a
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
                Uf.W r0 = new Uf.W
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(java.lang.Object r4) {
                r3 = this;
                boolean r3 = super.remove(r4)     // Catch: java.lang.UnsupportedOperationException -> L5
                return r3
            L5:
                java.util.AbstractMap r3 = r3.f22732a
                java.util.Set r0 = r3.entrySet()
                java.util.Iterator r0 = r0.iterator()
            Lf:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L2e
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getValue()
                boolean r2 = p242la.C5335f0.r(r4, r2)
                if (r2 == 0) goto Lf
                java.lang.Object r4 = r1.getKey()
                r3.remove(r4)
                r3 = 1
                return r3
            L2e:
                r3 = 0
                return r3
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r5) {
                r4 = this;
                r5.getClass()     // Catch: java.lang.UnsupportedOperationException -> Lb
                r0 = r5
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.UnsupportedOperationException -> Lb
                boolean r4 = super.removeAll(r0)     // Catch: java.lang.UnsupportedOperationException -> Lb
                return r4
            Lb:
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                java.util.AbstractMap r4 = r4.f22732a
                java.util.Set r1 = r4.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L1a:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L38
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getValue()
                boolean r3 = r5.contains(r3)
                if (r3 == 0) goto L1a
                java.lang.Object r2 = r2.getKey()
                r0.add(r2)
                goto L1a
            L38:
                java.util.Set r4 = r4.keySet()
                boolean r4 = r4.removeAll(r0)
                return r4
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r5) {
                r4 = this;
                r5.getClass()     // Catch: java.lang.UnsupportedOperationException -> Lb
                r0 = r5
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.UnsupportedOperationException -> Lb
                boolean r4 = super.retainAll(r0)     // Catch: java.lang.UnsupportedOperationException -> Lb
                return r4
            Lb:
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                java.util.AbstractMap r4 = r4.f22732a
                java.util.Set r1 = r4.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L1a:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L38
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getValue()
                boolean r3 = r5.contains(r3)
                if (r3 == 0) goto L1a
                java.lang.Object r2 = r2.getKey()
                r0.add(r2)
                goto L1a
            L38:
                java.util.Set r4 = r4.keySet()
                boolean r4 = r4.retainAll(r0)
                return r4
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
                r0 = this;
                java.util.AbstractMap r0 = r0.f22732a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<K, V> extends java.util.AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public transient Uf.AbstractC2479e.b.a f22733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public transient Uf.Y.f f22734b;

        @Override // java.util.AbstractMap, java.util.Map
        public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
                r2 = this;
                Uf.e$b$a r0 = r2.f22733a
                if (r0 != 0) goto Lf
                r0 = r2
                Uf.e$b r0 = (Uf.AbstractC2479e.b) r0
                Uf.e$b$a r1 = new Uf.e$b$a
                r1.<init>(r0)
                r2.f22733a = r1
                return r1
            Lf:
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final java.util.Collection<V> values() {
                r1 = this;
                Uf.Y$f r0 = r1.f22734b
                if (r0 != 0) goto Lb
                Uf.Y$f r0 = new Uf.Y$f
                r0.<init>(r1)
                r1.f22734b = r0
            Lb:
                return r0
        }
    }

    public static boolean a(java.lang.Object r1, java.util.Map r2) {
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L17
            java.util.Map r1 = (java.util.Map) r1
            java.util.Set r2 = r2.entrySet()
            java.util.Set r1 = r1.entrySet()
            boolean r1 = r2.equals(r1)
            return r1
        L17:
            r1 = 0
            return r1
    }
}
