package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0<K, V> implements java.util.Collection<V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.V<K, V> f3624a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.collection.Values$iterator$1", f = "ScatterMap.kt", l = {1446}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super V>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object[] f3625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long[] f3626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3629e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3630f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3631g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3632h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f3633j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ F.g0<K, V> f3634k;

        public a(F.g0<K, V> r1, kotlin.coroutines.Continuation<? super F.g0.a> r2) {
                r0 = this;
                r0.f3634k = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                F.g0$a r0 = new F.g0$a
                F.g0<K, V> r1 = r1.f3634k
                r0.<init>(r1, r3)
                r0.f3633j = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                F.g0$a r0 = (F.g0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                r20 = this;
                r0 = r20
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f3632h
                r3 = 1
                r4 = 0
                r5 = 8
                if (r2 == 0) goto L2c
                if (r2 != r3) goto L24
                int r2 = r0.f3630f
                int r6 = r0.f3629e
                long r7 = r0.f3631g
                int r9 = r0.f3628d
                int r10 = r0.f3627c
                long[] r11 = r0.f3626b
                java.lang.Object[] r12 = r0.f3625a
                java.lang.Object r13 = r0.f3633j
                Fj.k r13 = (Fj.k) r13
                p020ai.r.b(r21)
                goto L8b
            L24:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2c:
                p020ai.r.b(r21)
                java.lang.Object r2 = r0.f3633j
                Fj.k r2 = (Fj.k) r2
                F.g0<K, V> r6 = r0.f3634k
                F.V<K, V> r6 = r6.f3624a
                java.lang.Object[] r7 = r6.f3549c
                long[] r6 = r6.f3547a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto L99
                r9 = r4
            L41:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto L94
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r2
                r2 = r4
                r18 = r10
                r11 = r6
                r10 = r8
                r6 = r12
                r12 = r7
                r7 = r18
            L62:
                if (r2 >= r6) goto L8e
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.3E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L8b
                int r14 = r9 << 3
                int r14 = r14 + r2
                r14 = r12[r14]
                r0.f3633j = r13
                r0.f3625a = r12
                r0.f3626b = r11
                r0.f3627c = r10
                r0.f3628d = r9
                r0.f3631g = r7
                r0.f3629e = r6
                r0.f3630f = r2
                r0.f3632h = r3
                fi.a r14 = r13.a(r14, r0)
                if (r14 != r1) goto L8b
                return r1
            L8b:
                long r7 = r7 >> r5
                int r2 = r2 + r3
                goto L62
            L8e:
                if (r6 != r5) goto L99
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
            L94:
                if (r9 == r8) goto L99
                int r9 = r9 + 1
                goto L41
            L99:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public g0(F.V<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f3624a = r2
            return
    }

    @Override // java.util.Collection
    public final boolean add(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection<? extends V> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            F.V<K, V> r0 = r0.f3624a
            boolean r0 = r0.c(r1)
            return r0
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            return r1
        L12:
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r4.next()
            F.V<K, V> r2 = r3.f3624a
            boolean r0 = r2.c(r0)
            if (r0 != 0) goto L16
            r3 = 0
            return r3
        L2a:
            return r1
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            F.V<K, V> r0 = r0.f3624a
            boolean r0 = r0.e()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r2 = this;
            F.g0$a r0 = new F.g0$a
            r1 = 0
            r0.<init>(r2, r1)
            Fj.j r2 = com.apple.android.music.library3.librarypin.q.l(r0)
            return r2
    }

    @Override // java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean removeIf(java.util.function.Predicate<? super V> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final int size() {
            r0 = this;
            F.V<K, V> r0 = r0.f3624a
            int r0 = r0.f3551e
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
            return r1
    }
}
