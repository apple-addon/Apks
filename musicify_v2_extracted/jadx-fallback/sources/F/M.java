package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M<E> extends F.Z<E> implements p328pi.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.L<E> f3505b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fj.j f3507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F.M<E> f3508c;

        /* JADX INFO: renamed from: F.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", l = {1188}, m = "invokeSuspend")
        public static final class C0044a extends p150gi.h implements p308oi.p<Fj.k<? super E>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public F.M.a f3509a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public F.M f3510b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long[] f3511c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f3512d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f3513e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f3514f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f3515g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public long f3516h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f3517j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f3518k;
            public final /* synthetic */ F.M<E> l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final /* synthetic */ F.M.a f3519x;

            public C0044a(F.M<E> r1, F.M.a r2, kotlin.coroutines.Continuation<? super F.M.a.C0044a> r3) {
                    r0 = this;
                    r0.l = r1
                    r0.f3519x = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    F.M$a$a r0 = new F.M$a$a
                    F.M<E> r1 = r2.l
                    F.M$a r2 = r2.f3519x
                    r0.<init>(r1, r2, r4)
                    r0.f3518k = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Fj.k r1 = (Fj.k) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    F.M$a$a r0 = (F.M.a.C0044a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                    r21 = this;
                    r0 = r21
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f3517j
                    r3 = 1
                    r5 = 8
                    if (r2 == 0) goto L2e
                    if (r2 != r3) goto L26
                    int r2 = r0.f3515g
                    int r6 = r0.f3514f
                    long r7 = r0.f3516h
                    int r9 = r0.f3513e
                    int r10 = r0.f3512d
                    long[] r11 = r0.f3511c
                    F.M r12 = r0.f3510b
                    F.M$a r13 = r0.f3509a
                    java.lang.Object r14 = r0.f3518k
                    Fj.k r14 = (Fj.k) r14
                    p020ai.r.b(r22)
                    goto L97
                L26:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L2e:
                    p020ai.r.b(r22)
                    java.lang.Object r2 = r0.f3518k
                    Fj.k r2 = (Fj.k) r2
                    F.M<E> r6 = r0.l
                    F.L<E> r7 = r6.f3505b
                    long[] r7 = r7.f3554a
                    int r8 = r7.length
                    int r8 = r8 + (-2)
                    if (r8 < 0) goto La7
                    F.M$a r9 = r0.f3519x
                    r10 = 0
                L43:
                    r11 = r7[r10]
                    long r13 = ~r11
                    r15 = 7
                    long r13 = r13 << r15
                    long r13 = r13 & r11
                    r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                    long r13 = r13 & r15
                    int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                    if (r13 == 0) goto La2
                    int r13 = r10 - r8
                    int r13 = ~r13
                    int r13 = r13 >>> 31
                    int r13 = 8 - r13
                    r14 = r2
                    r2 = 0
                    r19 = r11
                    r12 = r6
                    r11 = r7
                    r6 = r13
                    r13 = r9
                    r9 = r10
                    r10 = r8
                    r7 = r19
                L66:
                    if (r2 >= r6) goto L9a
                    r15 = 255(0xff, double:1.26E-321)
                    long r15 = r15 & r7
                    r17 = 128(0x80, double:6.3E-322)
                    int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                    if (r15 >= 0) goto L97
                    int r15 = r9 << 3
                    int r15 = r15 + r2
                    r13.f3506a = r15
                    F.L<E> r4 = r12.f3505b
                    java.lang.Object[] r4 = r4.f3555b
                    r4 = r4[r15]
                    r0.f3518k = r14
                    r0.f3509a = r13
                    r0.f3510b = r12
                    r0.f3511c = r11
                    r0.f3512d = r10
                    r0.f3513e = r9
                    r0.f3516h = r7
                    r0.f3514f = r6
                    r0.f3515g = r2
                    r0.f3517j = r3
                    fi.a r4 = r14.a(r4, r0)
                    if (r4 != r1) goto L97
                    return r1
                L97:
                    long r7 = r7 >> r5
                    int r2 = r2 + r3
                    goto L66
                L9a:
                    if (r6 != r5) goto La7
                    r8 = r10
                    r7 = r11
                    r6 = r12
                    r2 = r14
                    r10 = r9
                    r9 = r13
                La2:
                    if (r10 == r8) goto La7
                    int r10 = r10 + 1
                    goto L43
                La7:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(F.M<E> r3) {
                r2 = this;
                r2.<init>()
                r2.f3508c = r3
                r0 = -1
                r2.f3506a = r0
                F.M$a$a r0 = new F.M$a$a
                r1 = 0
                r0.<init>(r3, r2, r1)
                Fj.j r3 = com.apple.android.music.library3.librarypin.q.l(r0)
                r2.f3507b = r3
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                Fj.j r0 = r0.f3507b
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final E next() {
                r0 = this;
                Fj.j r0 = r0.f3507b
                java.lang.Object r0 = r0.next()
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r3 = this;
                int r0 = r3.f3506a
                r1 = -1
                if (r0 == r1) goto Le
                F.M<E> r2 = r3.f3508c
                F.L<E> r2 = r2.f3505b
                r2.m(r0)
                r3.f3506a = r1
            Le:
                return
        }
    }

    public M(F.L<E> r1) {
            r0 = this;
            r0.<init>(r1)
            r0.f3505b = r1
            return
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean add(E r1) {
            r0 = this;
            F.L<E> r0 = r0.f3505b
            boolean r0 = r0.d(r1)
            return r0
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Collection r3 = (java.util.Collection) r3
            F.L<E> r2 = r2.f3505b
            r2.getClass()
            int r0 = r2.f3557d
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r3.next()
            r2.k(r1)
            goto L14
        L22:
            int r2 = r2.f3557d
            if (r0 == r2) goto L28
            r2 = 1
            return r2
        L28:
            r2 = 0
            return r2
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final void clear() {
            r0 = this;
            F.L<E> r0 = r0.f3505b
            r0.e()
            return
    }

    @Override // F.Z, java.util.Set, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            F.M$a r0 = new F.M$a
            r0.<init>(r1)
            return r0
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            F.L<E> r0 = r0.f3505b
            boolean r0 = r0.l(r1)
            return r0
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            F.L<E> r2 = r2.f3505b
            r2.getClass()
            int r0 = r2.f3557d
            java.util.Iterator r3 = r3.iterator()
        L12:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r3.next()
            r2.i(r1)
            goto L12
        L20:
            int r2 = r2.f3557d
            if (r0 == r2) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r18) {
            r17 = this;
            r0 = r18
            java.lang.String r1 = "elements"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r17
            F.L<E> r1 = r1.f3505b
            r1.getClass()
            java.lang.Object[] r2 = r1.f3555b
            int r3 = r1.f3557d
            long[] r4 = r1.f3554a
            int r5 = r4.length
            int r5 = r5 + (-2)
            r6 = 0
            if (r5 < 0) goto L5c
            r7 = r6
        L1b:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L57
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L35:
            if (r12 >= r10) goto L55
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L51
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r0
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            r15 = r2[r13]
            boolean r14 = p042bi.v.T(r14, r15)
            if (r14 != 0) goto L51
            r1.m(r13)
        L51:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L35
        L55:
            if (r10 != r11) goto L5c
        L57:
            if (r7 == r5) goto L5c
            int r7 = r7 + 1
            goto L1b
        L5c:
            int r0 = r1.f3557d
            if (r3 == r0) goto L62
            r0 = 1
            return r0
        L62:
            return r6
    }
}
