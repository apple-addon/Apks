package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0<K, V> extends Uf.G<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Uf.m0 f22823g = null;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object f22824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.Object[] f22825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22826f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends Uf.L<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient Uf.G<K, V> f22827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient java.lang.Object[] f22828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final transient int f22829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final transient int f22830g;

        /* JADX INFO: renamed from: Uf.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0240a extends Uf.E<java.util.Map.Entry<K, V>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uf.m0.a f22831c;

            public C0240a(Uf.m0.a r1) {
                    r0 = this;
                    r0.f22831c = r1
                    r0.<init>()
                    return
            }

            @Override // java.util.List
            public final java.lang.Object get(int r3) {
                    r2 = this;
                    Uf.m0$a r2 = r2.f22831c
                    int r0 = r2.f22830g
                    F3.m.s(r3, r0)
                    int r3 = r3 * 2
                    int r0 = r2.f22829f
                    int r1 = r3 + r0
                    java.lang.Object[] r2 = r2.f22828e
                    r1 = r2[r1]
                    java.util.Objects.requireNonNull(r1)
                    r0 = r0 ^ 1
                    int r3 = r3 + r0
                    r2 = r2[r3]
                    java.util.Objects.requireNonNull(r2)
                    java.util.AbstractMap$SimpleImmutableEntry r3 = new java.util.AbstractMap$SimpleImmutableEntry
                    r3.<init>(r1, r2)
                    return r3
            }

            @Override // Uf.C
            public final boolean q() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                    r0 = this;
                    Uf.m0$a r0 = r0.f22831c
                    int r0 = r0.f22830g
                    return r0
            }
        }

        public a(Uf.G<K, V> r1, java.lang.Object[] r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f22827d = r1
                r0.f22828e = r2
                r0.f22829f = r3
                r0.f22830g = r4
                return
        }

        @Override // Uf.L
        public final Uf.E<java.util.Map.Entry<K, V>> A() {
                r1 = this;
                Uf.m0$a$a r0 = new Uf.m0$a$a
                r0.<init>(r1)
                return r0
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof java.util.Map.Entry
                r1 = 0
                if (r0 == 0) goto L1f
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r0 = r3.getKey()
                java.lang.Object r3 = r3.getValue()
                if (r3 == 0) goto L1f
                Uf.G<K, V> r2 = r2.f22827d
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = r3.equals(r2)
                if (r2 == 0) goto L1f
                r2 = 1
                return r2
            L1f:
                return r1
        }

        @Override // Uf.C
        public final int e(int r1, java.lang.Object[] r2) {
                r0 = this;
                Uf.E r0 = r0.d()
                int r0 = r0.e(r1, r2)
                return r0
        }

        @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
                r0 = this;
                Uf.z0 r0 = r0.r()
                return r0
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Uf.C
        public final Uf.z0<java.util.Map.Entry<K, V>> r() {
                r1 = this;
                Uf.E r1 = r1.d()
                r0 = 0
                Uf.E$b r1 = r1.B(r0)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                int r0 = r0.f22830g
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<K> extends Uf.L<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient Uf.G<K, ?> f22832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient Uf.m0.c f22833e;

        public b(Uf.G r1, Uf.m0.c r2) {
                r0 = this;
                r0.<init>()
                r0.f22832d = r1
                r0.f22833e = r2
                return
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                Uf.G<K, ?> r0 = r0.f22832d
                java.lang.Object r0 = r0.get(r1)
                if (r0 == 0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }

        @Override // Uf.L, Uf.C
        public final Uf.E<K> d() {
                r0 = this;
                Uf.m0$c r0 = r0.f22833e
                return r0
        }

        @Override // Uf.C
        public final int e(int r1, java.lang.Object[] r2) {
                r0 = this;
                Uf.m0$c r0 = r0.f22833e
                int r0 = r0.e(r1, r2)
                return r0
        }

        @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
                r0 = this;
                Uf.z0 r0 = r0.r()
                return r0
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Uf.C
        public final Uf.z0<K> r() {
                r1 = this;
                r0 = 0
                Uf.m0$c r1 = r1.f22833e
                Uf.E$b r1 = r1.B(r0)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.G<K, ?> r0 = r0.f22832d
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Uf.E<java.lang.Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient java.lang.Object[] f22834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient int f22835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f22836e;

        public c(java.lang.Object[] r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f22834c = r1
                r0.f22835d = r2
                r0.f22836e = r3
                return
        }

        @Override // java.util.List
        public final java.lang.Object get(int r2) {
                r1 = this;
                int r0 = r1.f22836e
                F3.m.s(r2, r0)
                int r2 = r2 * 2
                int r0 = r1.f22835d
                int r2 = r2 + r0
                java.lang.Object[] r1 = r1.f22834c
                r1 = r1[r2]
                java.util.Objects.requireNonNull(r1)
                return r1
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r0 = this;
                int r0 = r0.f22836e
                return r0
        }
    }

    static {
            Uf.m0 r0 = new Uf.m0
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r0.<init>(r1, r3, r2)
            Uf.m0.f22823g = r0
            return
    }

    public m0(int r1, java.lang.Object r2, java.lang.Object[] r3) {
            r0 = this;
            r0.<init>()
            r0.f22824d = r2
            r0.f22825e = r3
            r0.f22826f = r1
            return
    }

    public static <K, V> Uf.m0<K, V> j(int r4, java.lang.Object[] r5, Uf.G.a<K, V> r6) {
            if (r4 != 0) goto L5
            Uf.m0 r4 = Uf.m0.f22823g
            return r4
        L5:
            r0 = 0
            r1 = 1
            if (r4 != r1) goto L1a
            r4 = r5[r0]
            java.util.Objects.requireNonNull(r4)
            r4 = r5[r1]
            java.util.Objects.requireNonNull(r4)
            Uf.m0 r4 = new Uf.m0
            r6 = 0
            r4.<init>(r1, r6, r5)
            return r4
        L1a:
            int r2 = r5.length
            int r2 = r2 >> r1
            F3.m.v(r4, r2)
            int r2 = Uf.L.s(r4)
            java.lang.Object r2 = k(r5, r4, r2, r0)
            boolean r3 = r2 instanceof java.lang.Object[]
            if (r3 == 0) goto L4e
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r4 = 2
            r4 = r2[r4]
            Uf.G$a$a r4 = (Uf.G.a.C0235a) r4
            if (r6 == 0) goto L49
            r6.f22681c = r4
            r4 = r2[r0]
            r6 = r2[r1]
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r0 = r6 * 2
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            r2 = r4
            r4 = r6
            goto L4e
        L49:
            java.lang.IllegalArgumentException r4 = r4.a()
            throw r4
        L4e:
            Uf.m0 r6 = new Uf.m0
            r6.<init>(r4, r2, r5)
            return r6
    }

    public static java.lang.Object k(java.lang.Object[] r12, int r13, int r14, int r15) {
            r0 = 0
            r1 = 1
            if (r13 != r1) goto L11
            r13 = r12[r15]
            java.util.Objects.requireNonNull(r13)
            r13 = r15 ^ 1
            r12 = r12[r13]
            java.util.Objects.requireNonNull(r12)
            return r0
        L11:
            int r2 = r14 + (-1)
            r3 = 128(0x80, float:1.8E-43)
            r4 = -1
            r5 = 0
            if (r14 > r3) goto L78
            byte[] r14 = new byte[r14]
            java.util.Arrays.fill(r14, r4)
            r3 = r5
        L1f:
            if (r5 >= r13) goto L6c
            int r4 = r5 * 2
            int r4 = r4 + r15
            int r6 = r3 * 2
            int r6 = r6 + r15
            r7 = r12[r4]
            java.util.Objects.requireNonNull(r7)
            r4 = r4 ^ r1
            r4 = r12[r4]
            java.util.Objects.requireNonNull(r4)
            int r8 = r7.hashCode()
            int r8 = Bd.c.n(r8)
        L3a:
            r8 = r8 & r2
            r9 = r14[r8]
            r10 = 255(0xff, float:3.57E-43)
            r9 = r9 & r10
            if (r9 != r10) goto L50
            byte r9 = (byte) r6
            r14[r8] = r9
            if (r3 >= r5) goto L4d
            r12[r6] = r7
            r6 = r6 ^ 1
            r12[r6] = r4
        L4d:
            int r3 = r3 + 1
            goto L66
        L50:
            r10 = r12[r9]
            boolean r10 = r7.equals(r10)
            if (r10 == 0) goto L69
            Uf.G$a$a r0 = new Uf.G$a$a
            r6 = r9 ^ 1
            r8 = r12[r6]
            java.util.Objects.requireNonNull(r8)
            r0.<init>(r7, r4, r8)
            r12[r6] = r4
        L66:
            int r5 = r5 + 1
            goto L1f
        L69:
            int r8 = r8 + 1
            goto L3a
        L6c:
            if (r3 != r13) goto L6f
            return r14
        L6f:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r12 = new java.lang.Object[]{r14, r12, r0}
            return r12
        L78:
            r3 = 32768(0x8000, float:4.5918E-41)
            if (r14 > r3) goto Ldd
            short[] r14 = new short[r14]
            java.util.Arrays.fill(r14, r4)
            r3 = r5
        L83:
            if (r5 >= r13) goto Ld1
            int r4 = r5 * 2
            int r4 = r4 + r15
            int r6 = r3 * 2
            int r6 = r6 + r15
            r7 = r12[r4]
            java.util.Objects.requireNonNull(r7)
            r4 = r4 ^ r1
            r4 = r12[r4]
            java.util.Objects.requireNonNull(r4)
            int r8 = r7.hashCode()
            int r8 = Bd.c.n(r8)
        L9e:
            r8 = r8 & r2
            short r9 = r14[r8]
            r10 = 65535(0xffff, float:9.1834E-41)
            r9 = r9 & r10
            if (r9 != r10) goto Lb5
            short r9 = (short) r6
            r14[r8] = r9
            if (r3 >= r5) goto Lb2
            r12[r6] = r7
            r6 = r6 ^ 1
            r12[r6] = r4
        Lb2:
            int r3 = r3 + 1
            goto Lcb
        Lb5:
            r10 = r12[r9]
            boolean r10 = r7.equals(r10)
            if (r10 == 0) goto Lce
            Uf.G$a$a r0 = new Uf.G$a$a
            r6 = r9 ^ 1
            r8 = r12[r6]
            java.util.Objects.requireNonNull(r8)
            r0.<init>(r7, r4, r8)
            r12[r6] = r4
        Lcb:
            int r5 = r5 + 1
            goto L83
        Lce:
            int r8 = r8 + 1
            goto L9e
        Ld1:
            if (r3 != r13) goto Ld4
            return r14
        Ld4:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r12 = new java.lang.Object[]{r14, r12, r0}
            return r12
        Ldd:
            int[] r14 = new int[r14]
            java.util.Arrays.fill(r14, r4)
            r3 = r5
        Le3:
            if (r5 >= r13) goto L12c
            int r6 = r5 * 2
            int r6 = r6 + r15
            int r7 = r3 * 2
            int r7 = r7 + r15
            r8 = r12[r6]
            java.util.Objects.requireNonNull(r8)
            r6 = r6 ^ r1
            r6 = r12[r6]
            java.util.Objects.requireNonNull(r6)
            int r9 = r8.hashCode()
            int r9 = Bd.c.n(r9)
        Lfe:
            r9 = r9 & r2
            r10 = r14[r9]
            if (r10 != r4) goto L110
            r14[r9] = r7
            if (r3 >= r5) goto L10d
            r12[r7] = r8
            r7 = r7 ^ 1
            r12[r7] = r6
        L10d:
            int r3 = r3 + 1
            goto L126
        L110:
            r11 = r12[r10]
            boolean r11 = r8.equals(r11)
            if (r11 == 0) goto L129
            Uf.G$a$a r0 = new Uf.G$a$a
            r7 = r10 ^ 1
            r9 = r12[r7]
            java.util.Objects.requireNonNull(r9)
            r0.<init>(r8, r6, r9)
            r12[r7] = r6
        L126:
            int r5 = r5 + 1
            goto Le3
        L129:
            int r9 = r9 + 1
            goto Lfe
        L12c:
            if (r3 != r13) goto L12f
            return r14
        L12f:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r12 = new java.lang.Object[]{r14, r12, r0}
            return r12
    }

    public static java.lang.Object l(java.lang.Object r3, java.lang.Object[] r4, int r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L4
            goto L86
        L4:
            r0 = 1
            if (r5 != r0) goto L1a
            r3 = r4[r6]
            java.util.Objects.requireNonNull(r3)
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L86
            r3 = r6 ^ 1
            r3 = r4[r3]
            java.util.Objects.requireNonNull(r3)
            return r3
        L1a:
            if (r3 != 0) goto L1d
            goto L86
        L1d:
            boolean r5 = r3 instanceof byte[]
            if (r5 == 0) goto L48
            r5 = r3
            byte[] r5 = (byte[]) r5
            int r3 = r5.length
            int r6 = r3 + (-1)
            int r3 = r7.hashCode()
            int r3 = Bd.c.n(r3)
        L2f:
            r3 = r3 & r6
            r1 = r5[r3]
            r2 = 255(0xff, float:3.57E-43)
            r1 = r1 & r2
            if (r1 != r2) goto L38
            goto L86
        L38:
            r2 = r4[r1]
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L45
            r3 = r1 ^ 1
            r3 = r4[r3]
            return r3
        L45:
            int r3 = r3 + 1
            goto L2f
        L48:
            boolean r5 = r3 instanceof short[]
            if (r5 == 0) goto L74
            r5 = r3
            short[] r5 = (short[]) r5
            int r3 = r5.length
            int r6 = r3 + (-1)
            int r3 = r7.hashCode()
            int r3 = Bd.c.n(r3)
        L5a:
            r3 = r3 & r6
            short r1 = r5[r3]
            r2 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r2
            if (r1 != r2) goto L64
            goto L86
        L64:
            r2 = r4[r1]
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L71
            r3 = r1 ^ 1
            r3 = r4[r3]
            return r3
        L71:
            int r3 = r3 + 1
            goto L5a
        L74:
            int[] r3 = (int[]) r3
            int r5 = r3.length
            int r5 = r5 - r0
            int r6 = r7.hashCode()
            int r6 = Bd.c.n(r6)
        L80:
            r6 = r6 & r5
            r1 = r3[r6]
            r2 = -1
            if (r1 != r2) goto L88
        L86:
            r3 = 0
            return r3
        L88:
            r2 = r4[r1]
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L95
            r3 = r1 ^ 1
            r3 = r4[r3]
            return r3
        L95:
            int r6 = r6 + 1
            goto L80
    }

    @Override // Uf.G
    public final Uf.m0.a c() {
            r4 = this;
            Uf.m0$a r0 = new Uf.m0$a
            int r1 = r4.f22826f
            java.lang.Object[] r2 = r4.f22825e
            r3 = 0
            r0.<init>(r4, r2, r3, r1)
            return r0
    }

    @Override // Uf.G
    public final Uf.m0.b d() {
            r4 = this;
            Uf.m0$c r0 = new Uf.m0$c
            int r1 = r4.f22826f
            java.lang.Object[] r2 = r4.f22825e
            r3 = 0
            r0.<init>(r2, r3, r1)
            Uf.m0$b r1 = new Uf.m0$b
            r1.<init>(r4, r0)
            return r1
    }

    @Override // Uf.G
    public final Uf.C<V> f() {
            r3 = this;
            Uf.m0$c r0 = new Uf.m0$c
            r1 = 1
            int r2 = r3.f22826f
            java.lang.Object[] r3 = r3.f22825e
            r0.<init>(r3, r1, r2)
            return r0
    }

    @Override // Uf.G, java.util.Map
    public final V get(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f22826f
            r1 = 0
            java.lang.Object r2 = r3.f22824d
            java.lang.Object[] r3 = r3.f22825e
            java.lang.Object r3 = l(r2, r3, r0, r1, r4)
            if (r3 != 0) goto Le
            r3 = 0
        Le:
            return r3
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            int r0 = r0.f22826f
            return r0
    }
}
