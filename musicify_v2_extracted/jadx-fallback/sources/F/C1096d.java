package F;

/* JADX INFO: renamed from: F.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1096d<K, V> implements java.util.Set<java.util.Map.Entry<? extends K, ? extends V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.V<K, V> f3599a;

    /* JADX INFO: renamed from: F.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.collection.Entries$iterator$1", f = "ScatterMap.kt", l = {1414}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super java.util.Map.Entry<? extends K, ? extends V>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F.C1096d f3600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long[] f3601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3605f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3606g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3607h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f3608j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ F.C1096d<K, V> f3609k;

        public a(F.C1096d<K, V> r1, kotlin.coroutines.Continuation<? super F.C1096d.a> r2) {
                r0 = this;
                r0.f3609k = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                F.d$a r0 = new F.d$a
                F.d<K, V> r1 = r1.f3609k
                r0.<init>(r1, r3)
                r0.f3608j = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                F.d$a r0 = (F.C1096d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                r20 = this;
                r0 = r20
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f3607h
                r3 = 1
                r5 = 8
                if (r2 == 0) goto L2c
                if (r2 != r3) goto L24
                int r2 = r0.f3605f
                int r6 = r0.f3604e
                long r7 = r0.f3606g
                int r9 = r0.f3603d
                int r10 = r0.f3602c
                long[] r11 = r0.f3601b
                F.d r12 = r0.f3600a
                java.lang.Object r13 = r0.f3608j
                Fj.k r13 = (Fj.k) r13
                p020ai.r.b(r21)
                goto L99
            L24:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2c:
                p020ai.r.b(r21)
                java.lang.Object r2 = r0.f3608j
                Fj.k r2 = (Fj.k) r2
                F.d<K, V> r6 = r0.f3609k
                F.V<K, V> r7 = r6.f3599a
                long[] r7 = r7.f3547a
                int r8 = r7.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto Lb0
                r9 = 0
            L3f:
                r10 = r7[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto La9
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r12
                r12 = r6
                r6 = r13
                r13 = r2
                r2 = 0
                r18 = r10
                r11 = r7
                r10 = r8
                r7 = r18
            L61:
                if (r2 >= r6) goto La1
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.3E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L99
                int r14 = r9 << 3
                int r14 = r14 + r2
                F.x r15 = new F.x
                F.V<K, V> r4 = r12.f3599a
                r17 = r5
                java.lang.Object[] r5 = r4.f3548b
                r5 = r5[r14]
                java.lang.Object[] r4 = r4.f3549c
                r4 = r4[r14]
                r15.<init>(r5, r4)
                r0.f3608j = r13
                r0.f3600a = r12
                r0.f3601b = r11
                r0.f3602c = r10
                r0.f3603d = r9
                r0.f3606g = r7
                r0.f3604e = r6
                r0.f3605f = r2
                r0.f3607h = r3
                fi.a r4 = r13.a(r15, r0)
                if (r4 != r1) goto L9b
                return r1
            L99:
                r17 = r5
            L9b:
                long r7 = r7 >> r17
                int r2 = r2 + r3
                r5 = r17
                goto L61
            La1:
                r4 = r5
                if (r6 != r4) goto Lb0
                r8 = r10
                r7 = r11
                r6 = r12
                r2 = r13
                goto Laa
            La9:
                r4 = r5
            Laa:
                if (r9 == r8) goto Lb0
                int r9 = r9 + 1
                r5 = r4
                goto L3f
            Lb0:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C1096d(F.V<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f3599a = r2
            return
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends java.util.Map.Entry<? extends K, ? extends V>> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Map.Entry
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            F.V<K, V> r1 = r1.f3599a
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r1 = r1.d(r0)
            java.lang.Object r2 = r2.getValue()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r5) {
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            return r1
        L12:
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            F.V<K, V> r3 = r4.f3599a
            java.lang.Object r2 = r3.d(r2)
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 != 0) goto L16
            r4 = 0
            return r4
        L38:
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            F.V<K, V> r0 = r0.f3599a
            boolean r0 = r0.e()
            return r0
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r2 = this;
            F.d$a r0 = new F.d$a
            r1 = 0
            r0.<init>(r2, r1)
            Fj.j r2 = com.apple.android.music.library3.librarypin.q.l(r0)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
            r0 = this;
            F.V<K, V> r0 = r0.f3599a
            int r0 = r0.f3551e
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
            return r1
    }
}
