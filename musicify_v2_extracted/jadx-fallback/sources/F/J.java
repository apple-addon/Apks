package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<E> extends F.U<E> implements p328pi.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.I<E> f3491b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fj.j f3493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F.J<E> f3494c;

        /* JADX INFO: renamed from: F.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", f = "OrderedScatterSet.kt", l = {1489}, m = "invokeSuspend")
        public static final class C0043a extends p150gi.h implements p308oi.p<Fj.k<? super E>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public F.J.a f3495a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public F.J f3496b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long[] f3497c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f3498d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f3499e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f3500f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ F.J<E> f3501g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ F.J.a f3502h;

            public C0043a(F.J<E> r1, F.J.a r2, kotlin.coroutines.Continuation<? super F.J.a.C0043a> r3) {
                    r0 = this;
                    r0.f3501g = r1
                    r0.f3502h = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    F.J$a$a r0 = new F.J$a$a
                    F.J<E> r1 = r2.f3501g
                    F.J$a r2 = r2.f3502h
                    r0.<init>(r1, r2, r4)
                    r0.f3500f = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Fj.k r1 = (Fj.k) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    F.J$a$a r0 = (F.J.a.C0043a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    r12 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r12.f3499e
                    r2 = 1
                    if (r1 == 0) goto L25
                    if (r1 != r2) goto L1d
                    int r1 = r12.f3498d
                    long[] r3 = r12.f3497c
                    F.J r4 = r12.f3496b
                    F.J$a r5 = r12.f3495a
                    java.lang.Object r6 = r12.f3500f
                    Fj.k r6 = (Fj.k) r6
                    p020ai.r.b(r13)
                    r11 = r3
                    r3 = r1
                    r1 = r4
                    r4 = r11
                    goto L37
                L1d:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L25:
                    p020ai.r.b(r13)
                    java.lang.Object r13 = r12.f3500f
                    Fj.k r13 = (Fj.k) r13
                    F.J<E> r1 = r12.f3501g
                    F.I<E> r3 = r1.f3491b
                    long[] r4 = r3.f3533c
                    int r3 = r3.f3535e
                    F.J$a r5 = r12.f3502h
                    r6 = r13
                L37:
                    r13 = 2147483647(0x7fffffff, float:NaN)
                    if (r3 == r13) goto L63
                    r7 = r4[r3]
                    r13 = 31
                    long r7 = r7 >> r13
                    r9 = 2147483647(0x7fffffff, double:1.060997895E-314)
                    long r7 = r7 & r9
                    int r13 = (int) r7
                    r5.f3492a = r3
                    F.I<E> r7 = r1.f3491b
                    java.lang.Object[] r7 = r7.f3532b
                    r3 = r7[r3]
                    r12.f3500f = r6
                    r12.f3495a = r5
                    r12.f3496b = r1
                    r12.f3497c = r4
                    r12.f3498d = r13
                    r12.f3499e = r2
                    fi.a r3 = r6.a(r3, r12)
                    if (r3 != r0) goto L61
                    return r0
                L61:
                    r3 = r13
                    goto L37
                L63:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    return r12
            }
        }

        public a(F.J<E> r3) {
                r2 = this;
                r2.<init>()
                r2.f3494c = r3
                r0 = -1
                r2.f3492a = r0
                F.J$a$a r0 = new F.J$a$a
                r1 = 0
                r0.<init>(r3, r2, r1)
                Fj.j r3 = com.apple.android.music.library3.librarypin.q.l(r0)
                r2.f3493b = r3
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                Fj.j r0 = r0.f3493b
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final E next() {
                r0 = this;
                Fj.j r0 = r0.f3493b
                java.lang.Object r0 = r0.next()
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r3 = this;
                int r0 = r3.f3492a
                r1 = -1
                if (r0 == r1) goto Le
                F.J<E> r2 = r3.f3494c
                F.I<E> r2 = r2.f3491b
                r2.h(r0)
                r3.f3492a = r1
            Le:
                return
        }
    }

    public J(F.I<E> r2) {
            r1 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r1.f3491b = r2
            return
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean add(E r1) {
            r0 = this;
            F.I<E> r0 = r0.f3491b
            boolean r0 = r0.b(r1)
            return r0
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends E> r13) {
            r12 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            F.I<E> r12 = r12.f3491b
            r12.getClass()
            int r0 = r12.f3537g
            java.util.Iterator r13 = r13.iterator()
        L12:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r13.next()
            int r2 = r12.d(r1)
            java.lang.Object[] r3 = r12.f3532b
            r3[r2] = r1
            long[] r1 = r12.f3533c
            int r3 = r12.f3534d
            long r4 = (long) r3
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = r4 & r6
            r8 = 4611686016279904256(0x3fffffff80000000, double:1.9999995231628418)
            long r4 = r4 | r8
            r1[r2] = r4
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r4) goto L4b
            r8 = r1[r3]
            r10 = -4611686016279904257(0xc00000007fffffff, double:-2.000000953674316)
            long r8 = r8 & r10
            long r10 = (long) r2
            long r5 = r10 & r6
            r7 = 31
            long r5 = r5 << r7
            long r5 = r5 | r8
            r1[r3] = r5
        L4b:
            r12.f3534d = r2
            int r1 = r12.f3535e
            if (r1 != r4) goto L12
            r12.f3535e = r2
            goto L12
        L54:
            int r12 = r12.f3537g
            if (r0 == r12) goto L5a
            r12 = 1
            return r12
        L5a:
            r12 = 0
            return r12
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final void clear() {
            r0 = this;
            F.I<E> r0 = r0.f3491b
            r0.c()
            return
    }

    @Override // F.U, java.util.Set, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            F.J$a r0 = new F.J$a
            r0.<init>(r1)
            return r0
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            F.I<E> r0 = r0.f3491b
            boolean r0 = r0.g(r1)
            return r0
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r19) {
            r18 = this;
            r0 = r19
            java.lang.String r1 = "elements"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = r18
            F.I<E> r1 = r1.f3491b
            r1.getClass()
            int r2 = r1.f3537g
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r3 = r0.hasNext()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r0.next()
            if (r3 == 0) goto L29
            int r6 = r3.hashCode()
            goto L2a
        L29:
            r6 = r5
        L2a:
            r7 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r6 = r6 * r7
            int r7 = r6 << 16
            r6 = r6 ^ r7
            r7 = r6 & 127(0x7f, float:1.78E-43)
            int r8 = r1.f3536f
            int r6 = r6 >>> 7
            r6 = r6 & r8
        L38:
            long[] r9 = r1.f3531a
            int r10 = r6 >> 3
            r11 = r6 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            int r10 = r10 + r4
            r9 = r9[r10]
            int r14 = 64 - r11
            long r9 = r9 << r14
            long r14 = (long) r11
            long r14 = -r14
            r11 = 63
            long r14 = r14 >> r11
            long r9 = r9 & r14
            long r9 = r9 | r12
            long r11 = (long) r7
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r11 = r11 * r13
            long r11 = r11 ^ r9
            long r13 = r11 - r13
            long r11 = ~r11
            long r11 = r11 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
        L62:
            r15 = 0
            int r17 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r17 == 0) goto L85
            int r15 = java.lang.Long.numberOfTrailingZeros(r11)
            int r15 = r15 >> 3
            int r15 = r15 + r6
            r15 = r15 & r8
            r18 = r4
            java.lang.Object[] r4 = r1.f3532b
            r4 = r4[r15]
            boolean r4 = kotlin.jvm.internal.l.c(r4, r3)
            if (r4 == 0) goto L7d
            goto L91
        L7d:
            r15 = 1
            long r15 = r11 - r15
            long r11 = r11 & r15
            r4 = r18
            goto L62
        L85:
            r18 = r4
            long r11 = ~r9
            r4 = 6
            long r11 = r11 << r4
            long r9 = r9 & r11
            long r9 = r9 & r13
            int r4 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r4 == 0) goto L98
            r15 = -1
        L91:
            if (r15 < 0) goto L16
            r1.h(r15)
            goto L16
        L98:
            int r5 = r5 + 8
            int r6 = r6 + r5
            r6 = r6 & r8
            r4 = r18
            goto L38
        L9f:
            r18 = r4
            int r0 = r1.f3537g
            if (r2 == r0) goto La6
            return r18
        La6:
            return r5
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            F.I<E> r1 = r1.f3491b
            boolean r1 = r1.i(r2)
            return r1
    }
}
