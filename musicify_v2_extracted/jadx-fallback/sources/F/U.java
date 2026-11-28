package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class U<E> implements java.util.Set<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.I f3540a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.collection.OrderedSetWrapper$iterator$1", f = "OrderedScatterSet.kt", l = {1454}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super E>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object[] f3541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long[] f3542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f3545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ F.U<E> f3546f;

        public a(F.U<E> r1, kotlin.coroutines.Continuation<? super F.U.a> r2) {
                r0 = this;
                r0.f3546f = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                F.U$a r0 = new F.U$a
                F.U<E> r1 = r1.f3546f
                r0.<init>(r1, r3)
                r0.f3545e = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                F.U$a r0 = (F.U.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f3544d
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r10.f3543c
                long[] r3 = r10.f3542b
                java.lang.Object[] r4 = r10.f3541a
                java.lang.Object r5 = r10.f3545e
                Fj.k r5 = (Fj.k) r5
                p020ai.r.b(r11)
                goto L34
            L17:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1f:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f3545e
                Fj.k r11 = (Fj.k) r11
                F.U<E> r1 = r10.f3546f
                F.I r1 = r1.f3540a
                java.lang.Object[] r3 = r1.f3532b
                long[] r4 = r1.f3533c
                int r1 = r1.f3535e
                r5 = r4
                r4 = r3
                r3 = r5
                r5 = r11
            L34:
                r11 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r11) goto L58
                r6 = r3[r1]
                r11 = 31
                long r6 = r6 >> r11
                r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
                long r6 = r6 & r8
                int r11 = (int) r6
                r1 = r4[r1]
                r10.f3545e = r5
                r10.f3541a = r4
                r10.f3542b = r3
                r10.f3543c = r11
                r10.f3544d = r2
                fi.a r1 = r5.a(r1, r10)
                if (r1 != r0) goto L56
                return r0
            L56:
                r1 = r11
                goto L34
            L58:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public U(F.I r2) {
            r1 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f3540a = r2
            return
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(E r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(java.util.Collection<? extends E> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            F.I r0 = r0.f3540a
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.next()
            F.I r1 = r2.f3540a
            boolean r0 = r1.a(r0)
            if (r0 != 0) goto Lb
            r2 = 0
            return r2
        L1f:
            r2 = 1
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1c
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r1 = r3.getClass()
            if (r0 == r1) goto L11
            goto L1c
        L11:
            F.U r3 = (F.U) r3
            F.I r2 = r2.f3540a
            F.I r3 = r3.f3540a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        L1c:
            r2 = 0
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
            r0 = this;
            F.I r0 = r0.f3540a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            F.I r0 = r0.f3540a
            int r0 = r0.f3537g
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<E> iterator() {
            r2 = this;
            F.U$a r0 = new F.U$a
            r1 = 0
            r0.<init>(r2, r1)
            Fj.j r2 = com.apple.android.music.library3.librarypin.q.l(r0)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
            r0 = this;
            F.I r0 = r0.f3540a
            int r0 = r0.f3537g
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

    public final java.lang.String toString() {
            r0 = this;
            F.I r0 = r0.f3540a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
