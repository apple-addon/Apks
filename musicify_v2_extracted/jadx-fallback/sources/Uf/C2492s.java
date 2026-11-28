package Uf;

/* JADX INFO: renamed from: Uf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2492s<K, V> extends java.util.AbstractMap<K, V> implements java.io.Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.Object f22861k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient java.lang.Object f22862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f22863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient java.lang.Object[] f22864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient java.lang.Object[] f22865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f22866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f22867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Uf.C2492s.c f22868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient Uf.C2492s.a f22869h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Uf.C2492s.e f22870j;

    /* JADX INFO: renamed from: Uf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.C2492s f22871a;

        public a(Uf.C2492s r1) {
                r0 = this;
                r0.f22871a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                Uf.s r0 = r0.f22871a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r4) {
                r3 = this;
                Uf.s r3 = r3.f22871a
                java.util.Map r0 = r3.c()
                if (r0 == 0) goto L11
                java.util.Set r3 = r0.entrySet()
                boolean r3 = r3.contains(r4)
                return r3
            L11:
                boolean r0 = r4 instanceof java.util.Map.Entry
                r1 = 0
                if (r0 == 0) goto L35
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r0 = r4.getKey()
                int r0 = r3.f(r0)
                r2 = -1
                if (r0 == r2) goto L35
                java.lang.Object[] r3 = r3.o()
                r3 = r3[r0]
                java.lang.Object r4 = r4.getValue()
                boolean r3 = p242la.C5335f0.r(r3, r4)
                if (r3 == 0) goto L35
                r3 = 1
                return r3
            L35:
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                r1 = this;
                Uf.s r1 = r1.f22871a
                java.util.Map r0 = r1.c()
                if (r0 == 0) goto L11
                java.util.Set r1 = r0.entrySet()
                java.util.Iterator r1 = r1.iterator()
                return r1
            L11:
                Uf.q r0 = new Uf.q
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r9) {
                r8 = this;
                Uf.s r8 = r8.f22871a
                java.util.Map r0 = r8.c()
                if (r0 == 0) goto L11
                java.util.Set r8 = r0.entrySet()
                boolean r8 = r8.remove(r9)
                return r8
            L11:
                boolean r0 = r9 instanceof java.util.Map.Entry
                if (r0 == 0) goto L53
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                boolean r0 = r8.j()
                if (r0 == 0) goto L1e
                goto L53
            L1e:
                int r3 = r8.d()
                java.lang.Object r1 = r9.getKey()
                java.lang.Object r2 = r9.getValue()
                java.lang.Object r4 = r8.f22862a
                java.util.Objects.requireNonNull(r4)
                int[] r5 = r8.l()
                java.lang.Object[] r6 = r8.m()
                java.lang.Object[] r7 = r8.o()
                int r9 = F3.m.H(r1, r2, r3, r4, r5, r6, r7)
                r0 = -1
                if (r9 != r0) goto L43
                goto L53
            L43:
                r8.i(r9, r3)
                int r9 = r8.f22867f
                r0 = 1
                int r9 = r9 - r0
                r8.f22867f = r9
                int r9 = r8.f22866e
                int r9 = r9 + 32
                r8.f22866e = r9
                return r0
            L53:
                r8 = 0
                return r8
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.s r0 = r0.f22871a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class b<T> implements java.util.Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.C2492s f22875d;

        public b(Uf.C2492s r2) {
                r1 = this;
                r1.<init>()
                r1.f22875d = r2
                int r0 = r2.f22866e
                r1.f22872a = r0
                boolean r2 = r2.isEmpty()
                r0 = -1
                if (r2 == 0) goto L12
                r2 = r0
                goto L13
            L12:
                r2 = 0
            L13:
                r1.f22873b = r2
                r1.f22874c = r0
                return
        }

        public abstract T a(int r1);

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                int r0 = r0.f22873b
                if (r0 < 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final T next() {
                r3 = this;
                Uf.s r0 = r3.f22875d
                int r1 = r0.f22866e
                int r2 = r3.f22872a
                if (r1 != r2) goto L29
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L23
                int r1 = r3.f22873b
                r3.f22874c = r1
                java.lang.Object r1 = r3.a(r1)
                int r2 = r3.f22873b
                int r2 = r2 + 1
                int r0 = r0.f22867f
                if (r2 >= r0) goto L1f
                goto L20
            L1f:
                r2 = -1
            L20:
                r3.f22873b = r2
                return r1
            L23:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
            L29:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r4 = this;
                Uf.s r0 = r4.f22875d
                int r1 = r0.f22866e
                int r2 = r4.f22872a
                if (r1 != r2) goto L2f
                int r1 = r4.f22874c
                r2 = 1
                if (r1 < 0) goto Lf
                r1 = r2
                goto L10
            Lf:
                r1 = 0
            L10:
                java.lang.String r3 = "no calls to next() since the last call to remove()"
                F3.m.x(r3, r1)
                int r1 = r4.f22872a
                int r1 = r1 + 32
                r4.f22872a = r1
                int r1 = r4.f22874c
                java.lang.Object[] r3 = r0.m()
                r1 = r3[r1]
                r0.remove(r1)
                int r0 = r4.f22873b
                int r0 = r0 - r2
                r4.f22873b = r0
                r0 = -1
                r4.f22874c = r0
                return
            L2f:
                java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: renamed from: Uf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends java.util.AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.C2492s f22876a;

        public c(Uf.C2492s r1) {
                r0 = this;
                r0.f22876a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                Uf.s r0 = r0.f22876a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                Uf.s r0 = r0.f22876a
                boolean r0 = r0.containsKey(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<K> iterator() {
                r1 = this;
                Uf.s r1 = r1.f22876a
                java.util.Map r0 = r1.c()
                if (r0 == 0) goto L11
                java.util.Set r1 = r0.keySet()
                java.util.Iterator r1 = r1.iterator()
                return r1
            L11:
                Uf.p r0 = new Uf.p
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r2) {
                r1 = this;
                Uf.s r1 = r1.f22876a
                java.util.Map r0 = r1.c()
                if (r0 == 0) goto L11
                java.util.Set r1 = r0.keySet()
                boolean r1 = r1.remove(r2)
                return r1
            L11:
                java.lang.Object r1 = r1.k(r2)
                java.lang.Object r2 = Uf.C2492s.f22861k
                if (r1 == r2) goto L1b
                r1 = 1
                return r1
            L1b:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.s r0 = r0.f22876a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d extends Uf.AbstractC2483i<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Uf.C2492s f22879c;

        public d(Uf.C2492s r2, int r3) {
                r1 = this;
                r1.<init>()
                r1.f22879c = r2
                java.lang.Object r0 = Uf.C2492s.f22861k
                java.lang.Object[] r2 = r2.m()
                r2 = r2[r3]
                r1.f22877a = r2
                r1.f22878b = r3
                return
        }

        public final void a() {
                r4 = this;
                int r0 = r4.f22878b
                r1 = -1
                K r2 = r4.f22877a
                Uf.s r3 = r4.f22879c
                if (r0 == r1) goto L1f
                int r1 = r3.size()
                if (r0 >= r1) goto L1f
                int r0 = r4.f22878b
                java.lang.Object[] r1 = r3.m()
                r0 = r1[r0]
                boolean r0 = p242la.C5335f0.r(r2, r0)
                if (r0 != 0) goto L1e
                goto L1f
            L1e:
                return
            L1f:
                java.lang.Object r0 = Uf.C2492s.f22861k
                int r0 = r3.f(r2)
                r4.f22878b = r0
                return
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
                r0 = this;
                K r0 = r0.f22877a
                return r0
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
                r2 = this;
                Uf.s r0 = r2.f22879c
                java.util.Map r1 = r0.c()
                if (r1 == 0) goto Lf
                K r2 = r2.f22877a
                java.lang.Object r2 = r1.get(r2)
                return r2
            Lf:
                r2.a()
                int r2 = r2.f22878b
                r1 = -1
                if (r2 != r1) goto L19
                r2 = 0
                return r2
            L19:
                java.lang.Object[] r0 = r0.o()
                r2 = r0[r2]
                return r2
        }

        @Override // Uf.AbstractC2483i, java.util.Map.Entry
        public final V setValue(V r5) {
                r4 = this;
                Uf.s r0 = r4.f22879c
                java.util.Map r1 = r0.c()
                K r2 = r4.f22877a
                if (r1 == 0) goto Lf
                java.lang.Object r4 = r1.put(r2, r5)
                return r4
            Lf:
                r4.a()
                int r1 = r4.f22878b
                r3 = -1
                if (r1 != r3) goto L1c
                r0.put(r2, r5)
                r4 = 0
                return r4
            L1c:
                java.lang.Object[] r2 = r0.o()
                r1 = r2[r1]
                int r4 = r4.f22878b
                java.lang.Object[] r0 = r0.o()
                r0[r4] = r5
                return r1
        }
    }

    /* JADX INFO: renamed from: Uf.s$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends java.util.AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.C2492s f22880a;

        public e(Uf.C2492s r1) {
                r0 = this;
                r0.f22880a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
                r0 = this;
                Uf.s r0 = r0.f22880a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<V> iterator() {
                r1 = this;
                Uf.s r1 = r1.f22880a
                java.util.Map r0 = r1.c()
                if (r0 == 0) goto L11
                java.util.Collection r1 = r0.values()
                java.util.Iterator r1 = r1.iterator()
                return r1
            L11:
                Uf.r r0 = new Uf.r
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
                r0 = this;
                Uf.s r0 = r0.f22880a
                int r0 = r0.size()
                return r0
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Uf.C2492s.f22861k = r0
            return
    }

    public static <K, V> Uf.C2492s<K, V> a() {
            Uf.s r0 = new Uf.s
            r0.<init>()
            r1 = 3
            r0.h(r1)
            return r0
    }

    public static <K, V> Uf.C2492s<K, V> b(int r1) {
            Uf.s r0 = new Uf.s
            r0.<init>()
            r0.h(r1)
            return r0
    }

    private void readObject(java.io.ObjectInputStream r5) throws java.io.IOException, java.lang.ClassNotFoundException {
            r4 = this;
            r5.defaultReadObject()
            int r0 = r5.readInt()
            if (r0 < 0) goto L1e
            r4.h(r0)
            r1 = 0
        Ld:
            if (r1 >= r0) goto L1d
            java.lang.Object r2 = r5.readObject()
            java.lang.Object r3 = r5.readObject()
            r4.put(r2, r3)
            int r1 = r1 + 1
            goto Ld
        L1d:
            return
        L1e:
            java.io.InvalidObjectException r4 = new java.io.InvalidObjectException
            r5 = 25
            java.lang.String r1 = "Invalid size: "
            java.lang.String r5 = J3.C1358q.b(r5, r0, r1)
            r4.<init>(r5)
            throw r4
    }

    private void writeObject(java.io.ObjectOutputStream r3) throws java.io.IOException {
            r2 = this;
            r3.defaultWriteObject()
            int r0 = r2.size()
            r3.writeInt(r0)
            java.util.Map r0 = r2.c()
            if (r0 == 0) goto L19
            java.util.Set r2 = r0.entrySet()
            java.util.Iterator r2 = r2.iterator()
            goto L1f
        L19:
            Uf.q r0 = new Uf.q
            r0.<init>(r2)
            r2 = r0
        L1f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            r3.writeObject(r1)
            java.lang.Object r0 = r0.getValue()
            r3.writeObject(r0)
            goto L1f
        L3a:
            return
    }

    public final java.util.Map<K, V> c() {
            r1 = this;
            java.lang.Object r1 = r1.f22862a
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L9
            java.util.Map r1 = (java.util.Map) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r5 = this;
            boolean r0 = r5.j()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r5.f22866e
            int r0 = r0 + 32
            r5.f22866e = r0
            java.util.Map r0 = r5.c()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L28
            int r3 = r5.size()
            r4 = 3
            int r3 = Yf.b.j1(r3, r4)
            r5.f22866e = r3
            r0.clear()
            r5.f22862a = r2
            r5.f22867f = r1
            return
        L28:
            java.lang.Object[] r0 = r5.m()
            int r3 = r5.f22867f
            java.util.Arrays.fill(r0, r1, r3, r2)
            java.lang.Object[] r0 = r5.o()
            int r3 = r5.f22867f
            java.util.Arrays.fill(r0, r1, r3, r2)
            java.lang.Object r0 = r5.f22862a
            java.util.Objects.requireNonNull(r0)
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L49
            byte[] r0 = (byte[]) r0
            java.util.Arrays.fill(r0, r1)
            goto L58
        L49:
            boolean r2 = r0 instanceof short[]
            if (r2 == 0) goto L53
            short[] r0 = (short[]) r0
            java.util.Arrays.fill(r0, r1)
            goto L58
        L53:
            int[] r0 = (int[]) r0
            java.util.Arrays.fill(r0, r1)
        L58:
            int[] r0 = r5.l()
            int r2 = r5.f22867f
            java.util.Arrays.fill(r0, r1, r2, r1)
            r5.f22867f = r1
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.util.Map r0 = r1.c()
            if (r0 == 0) goto Lb
            boolean r1 = r0.containsKey(r2)
            return r1
        Lb:
            int r1 = r1.f(r2)
            r2 = -1
            if (r1 == r2) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(java.lang.Object r4) {
            r3 = this;
            java.util.Map r0 = r3.c()
            if (r0 == 0) goto Lb
            boolean r3 = r0.containsValue(r4)
            return r3
        Lb:
            r0 = 0
            r1 = r0
        Ld:
            int r2 = r3.f22867f
            if (r1 >= r2) goto L22
            java.lang.Object[] r2 = r3.o()
            r2 = r2[r1]
            boolean r2 = p242la.C5335f0.r(r4, r2)
            if (r2 == 0) goto L1f
            r3 = 1
            return r3
        L1f:
            int r1 = r1 + 1
            goto Ld
        L22:
            return r0
    }

    public final int d() {
            r1 = this;
            int r1 = r1.f22866e
            r1 = r1 & 31
            r0 = 1
            int r1 = r0 << r1
            int r1 = r1 - r0
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            Uf.s$a r0 = r1.f22869h
            if (r0 != 0) goto Lb
            Uf.s$a r0 = new Uf.s$a
            r0.<init>(r1)
            r1.f22869h = r0
        Lb:
            return r0
    }

    public final int f(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r7.j()
            r1 = -1
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = Bd.c.o(r8)
            int r2 = r7.d()
            java.lang.Object r3 = r7.f22862a
            java.util.Objects.requireNonNull(r3)
            r4 = r0 & r2
            int r3 = F3.m.J(r4, r3)
            if (r3 != 0) goto L1e
            return r1
        L1e:
            int r4 = ~r2
            r0 = r0 & r4
        L20:
            int r3 = r3 + (-1)
            int[] r5 = r7.l()
            r5 = r5[r3]
            r6 = r5 & r4
            if (r6 != r0) goto L39
            java.lang.Object[] r6 = r7.m()
            r6 = r6[r3]
            boolean r6 = p242la.C5335f0.r(r8, r6)
            if (r6 == 0) goto L39
            return r3
        L39:
            r3 = r5 & r2
            if (r3 != 0) goto L20
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(java.lang.Object r2) {
            r1 = this;
            java.util.Map r0 = r1.c()
            if (r0 == 0) goto Lb
            java.lang.Object r1 = r0.get(r2)
            return r1
        Lb:
            int r2 = r1.f(r2)
            r0 = -1
            if (r2 != r0) goto L14
            r1 = 0
            return r1
        L14:
            java.lang.Object[] r1 = r1.o()
            r1 = r1[r2]
            return r1
    }

    public final void h(int r4) {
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
            r3.f22866e = r4
            return
    }

    public final void i(int r10, int r11) {
            r9 = this;
            java.lang.Object r0 = r9.f22862a
            java.util.Objects.requireNonNull(r0)
            int[] r1 = r9.l()
            java.lang.Object[] r2 = r9.m()
            java.lang.Object[] r3 = r9.o()
            int r9 = r9.size()
            int r4 = r9 + (-1)
            r5 = 0
            r6 = 0
            if (r10 >= r4) goto L51
            r7 = r2[r4]
            r2[r10] = r7
            r8 = r3[r4]
            r3[r10] = r8
            r2[r4] = r6
            r3[r4] = r6
            r2 = r1[r4]
            r1[r10] = r2
            r1[r4] = r5
            int r2 = Bd.c.o(r7)
            r2 = r2 & r11
            int r3 = F3.m.J(r2, r0)
            if (r3 != r9) goto L3e
            int r10 = r10 + 1
            F3.m.K(r2, r10, r0)
            return
        L3e:
            int r3 = r3 + (-1)
            r0 = r1[r3]
            r2 = r0 & r11
            if (r2 != r9) goto L4f
            int r10 = r10 + 1
            int r9 = F3.m.E(r0, r10, r11)
            r1[r3] = r9
            return
        L4f:
            r3 = r2
            goto L3e
        L51:
            r2[r10] = r6
            r3[r10] = r6
            r1[r10] = r5
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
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

    public final boolean j() {
            r0 = this;
            java.lang.Object r0 = r0.f22862a
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final java.lang.Object k(java.lang.Object r10) {
            r9 = this;
            boolean r0 = r9.j()
            java.lang.Object r1 = Uf.C2492s.f22861k
            if (r0 == 0) goto L9
            goto L24
        L9:
            int r4 = r9.d()
            java.lang.Object r5 = r9.f22862a
            java.util.Objects.requireNonNull(r5)
            int[] r6 = r9.l()
            java.lang.Object[] r7 = r9.m()
            r8 = 0
            r3 = 0
            r2 = r10
            int r10 = F3.m.H(r2, r3, r4, r5, r6, r7, r8)
            r0 = -1
            if (r10 != r0) goto L25
        L24:
            return r1
        L25:
            java.lang.Object[] r0 = r9.o()
            r0 = r0[r10]
            r9.i(r10, r4)
            int r10 = r9.f22867f
            int r10 = r10 + (-1)
            r9.f22867f = r10
            int r10 = r9.f22866e
            int r10 = r10 + 32
            r9.f22866e = r10
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set<K> keySet() {
            r1 = this;
            Uf.s$c r0 = r1.f22868g
            if (r0 != 0) goto Lb
            Uf.s$c r0 = new Uf.s$c
            r0.<init>(r1)
            r1.f22868g = r0
        Lb:
            return r0
    }

    public final int[] l() {
            r0 = this;
            int[] r0 = r0.f22863b
            java.util.Objects.requireNonNull(r0)
            int[] r0 = (int[]) r0
            return r0
    }

    public final java.lang.Object[] m() {
            r0 = this;
            java.lang.Object[] r0 = r0.f22864c
            java.util.Objects.requireNonNull(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            return r0
    }

    public final java.lang.Object[] o() {
            r0 = this;
            java.lang.Object[] r0 = r0.f22865d
            java.util.Objects.requireNonNull(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            return r0
    }

    public final int p(int r9, int r10, int r11, int r12) {
            r8 = this;
            java.lang.Object r0 = F3.m.B(r10)
            int r10 = r10 + (-1)
            if (r12 == 0) goto Le
            r11 = r11 & r10
            int r12 = r12 + 1
            F3.m.K(r11, r12, r0)
        Le:
            java.lang.Object r11 = r8.f22862a
            java.util.Objects.requireNonNull(r11)
            int[] r12 = r8.l()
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
            r8.f22862a = r0
            int r9 = java.lang.Integer.numberOfLeadingZeros(r10)
            int r9 = 32 - r9
            int r11 = r8.f22866e
            r12 = 31
            int r9 = F3.m.E(r11, r9, r12)
            r8.f22866e = r9
            return r10
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K r20, V r21) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            boolean r3 = r0.j()
            r4 = 1
            if (r3 == 0) goto L59
            boolean r3 = r0.j()
            java.lang.String r5 = "Arrays already allocated"
            F3.m.x(r5, r3)
            int r3 = r0.f22866e
            int r5 = r3 + 1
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
            r0.f22862a = r6
            int r5 = r5 - r4
            int r5 = java.lang.Integer.numberOfLeadingZeros(r5)
            int r5 = 32 - r5
            int r6 = r0.f22866e
            r7 = 31
            int r5 = F3.m.E(r6, r5, r7)
            r0.f22866e = r5
            int[] r5 = new int[r3]
            r0.f22863b = r5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r0.f22864c = r5
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r0.f22865d = r3
        L59:
            java.util.Map r3 = r0.c()
            if (r3 == 0) goto L64
            java.lang.Object r0 = r3.put(r1, r2)
            return r0
        L64:
            int[] r3 = r0.l()
            java.lang.Object[] r5 = r0.m()
            java.lang.Object[] r6 = r0.o()
            int r7 = r0.f22867f
            int r8 = r7 + 1
            int r9 = Bd.c.o(r1)
            int r10 = r0.d()
            r11 = r9 & r10
            java.lang.Object r12 = r0.f22862a
            java.util.Objects.requireNonNull(r12)
            int r12 = F3.m.J(r11, r12)
            if (r12 != 0) goto La0
            if (r8 <= r10) goto L97
            int r3 = F3.m.F(r10)
            int r10 = r0.p(r10, r3, r9, r7)
        L93:
            r17 = r4
            goto L119
        L97:
            java.lang.Object r3 = r0.f22862a
            java.util.Objects.requireNonNull(r3)
            F3.m.K(r11, r8, r3)
            goto L93
        La0:
            int r11 = ~r10
            r15 = r9 & r11
            r16 = 0
        La5:
            int r12 = r12 - r4
            r13 = r3[r12]
            r17 = r4
            r4 = r13 & r11
            if (r4 != r15) goto Lbb
            r4 = r5[r12]
            boolean r4 = p242la.C5335f0.r(r1, r4)
            if (r4 == 0) goto Lbb
            r0 = r6[r12]
            r6[r12] = r2
            return r0
        Lbb:
            r4 = r13 & r10
            int r14 = r16 + 1
            if (r4 != 0) goto L173
            r4 = 9
            if (r14 < r4) goto L108
            int r3 = r0.d()
            int r3 = r3 + 1
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r3, r5)
            boolean r3 = r0.isEmpty()
            r5 = -1
            if (r3 == 0) goto Ldb
        Ld9:
            r13 = r5
            goto Ldc
        Ldb:
            r13 = 0
        Ldc:
            if (r13 < 0) goto Lf4
            java.lang.Object[] r3 = r0.m()
            r3 = r3[r13]
            java.lang.Object[] r6 = r0.o()
            r6 = r6[r13]
            r4.put(r3, r6)
            int r13 = r13 + 1
            int r3 = r0.f22867f
            if (r13 >= r3) goto Ld9
            goto Ldc
        Lf4:
            r0.f22862a = r4
            r3 = 0
            r0.f22863b = r3
            r0.f22864c = r3
            r0.f22865d = r3
            int r3 = r0.f22866e
            int r3 = r3 + 32
            r0.f22866e = r3
            java.lang.Object r0 = r4.put(r1, r2)
            return r0
        L108:
            if (r8 <= r10) goto L113
            int r3 = F3.m.F(r10)
            int r10 = r0.p(r10, r3, r9, r7)
            goto L119
        L113:
            int r4 = F3.m.E(r13, r8, r10)
            r3[r12] = r4
        L119:
            int[] r3 = r0.l()
            int r3 = r3.length
            if (r8 <= r3) goto L151
            int r4 = r3 >>> 1
            r12 = r17
            int r4 = java.lang.Math.max(r12, r4)
            int r4 = r4 + r3
            r4 = r4 | r12
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            int r4 = java.lang.Math.min(r5, r4)
            if (r4 == r3) goto L151
            int[] r3 = r0.l()
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f22863b = r3
            java.lang.Object[] r3 = r0.m()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f22864c = r3
            java.lang.Object[] r3 = r0.o()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f22865d = r3
        L151:
            r13 = 0
            int r3 = F3.m.E(r9, r13, r10)
            int[] r4 = r0.l()
            r4[r7] = r3
            java.lang.Object[] r3 = r0.m()
            r3[r7] = r1
            java.lang.Object[] r1 = r0.o()
            r1[r7] = r2
            r0.f22867f = r8
            int r1 = r0.f22866e
            int r1 = r1 + 32
            r0.f22866e = r1
            r18 = 0
            return r18
        L173:
            r18 = 0
            r12 = r4
            r16 = r14
            r4 = r17
            goto La5
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r2) {
            r1 = this;
            java.util.Map r0 = r1.c()
            if (r0 == 0) goto Lb
            java.lang.Object r1 = r0.remove(r2)
            return r1
        Lb:
            java.lang.Object r1 = r1.k(r2)
            java.lang.Object r2 = Uf.C2492s.f22861k
            if (r1 != r2) goto L14
            r1 = 0
        L14:
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            java.util.Map r0 = r1.c()
            if (r0 == 0) goto Lb
            int r1 = r0.size()
            return r1
        Lb:
            int r1 = r1.f22867f
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Collection<V> values() {
            r1 = this;
            Uf.s$e r0 = r1.f22870j
            if (r0 != 0) goto Lb
            Uf.s$e r0 = new Uf.s$e
            r0.<init>(r1)
            r1.f22870j = r0
        Lb:
            return r0
    }
}
