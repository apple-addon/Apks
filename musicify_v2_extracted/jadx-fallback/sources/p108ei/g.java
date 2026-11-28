package p108ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> implements kotlin.coroutines.Continuation<T>, p150gi.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<p108ei.g<?>, java.lang.Object> f57342b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.Continuation<T> f57343a;
    private volatile java.lang.Object result;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "result"
            java.lang.Class<ei.g> r2 = p108ei.g.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            p108ei.g.f57342b = r0
            return
    }

    public g(kotlin.coroutines.Continuation<? super T> r2) {
            r1 = this;
            fi.a r0 = p129fi.a.UNDECIDED
            r1.<init>()
            r1.f57343a = r2
            r1.result = r0
            return
    }

    public g(kotlin.coroutines.Continuation r1, p129fi.a r2) {
            r0 = this;
            r0.<init>()
            r0.f57343a = r1
            r0.result = r2
            return
    }

    public final java.lang.Object a() {
            r4 = this;
            java.lang.Object r0 = r4.result
            fi.a r1 = p129fi.a.UNDECIDED
            if (r0 != r1) goto L1b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<ei.g<?>, java.lang.Object> r2 = p108ei.g.f57342b
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
        La:
            boolean r0 = r2.compareAndSet(r4, r1, r3)
            if (r0 == 0) goto L13
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r4
        L13:
            java.lang.Object r0 = r2.get(r4)
            if (r0 == r1) goto La
            java.lang.Object r0 = r4.result
        L1b:
            fi.a r4 = p129fi.a.RESUMED
            if (r0 != r4) goto L22
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r4
        L22:
            boolean r4 = r0 instanceof ai.q.a
            if (r4 != 0) goto L27
            return r0
        L27:
            ai.q$a r0 = (ai.q.a) r0
            java.lang.Throwable r4 = r0.f29112a
            throw r4
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
            r1 = this;
            kotlin.coroutines.Continuation<T> r1 = r1.f57343a
            boolean r0 = r1 instanceof p150gi.d
            if (r0 == 0) goto L9
            gi.d r1 = (p150gi.d) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            kotlin.coroutines.Continuation<T> r0 = r0.f57343a
            ei.e r0 = r0.getContext()
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r5) {
            r4 = this;
        L0:
            java.lang.Object r0 = r4.result
            fi.a r1 = p129fi.a.UNDECIDED
            if (r0 != r1) goto L16
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<ei.g<?>, java.lang.Object> r2 = p108ei.g.f57342b
        L8:
            boolean r0 = r2.compareAndSet(r4, r1, r5)
            if (r0 == 0) goto Lf
            return
        Lf:
            java.lang.Object r0 = r2.get(r4)
            if (r0 == r1) goto L8
            goto L0
        L16:
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L31
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<ei.g<?>, java.lang.Object> r0 = p108ei.g.f57342b
            fi.a r2 = p129fi.a.RESUMED
        L1e:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L2a
            kotlin.coroutines.Continuation<T> r4 = r4.f57343a
            r4.resumeWith(r5)
            return
        L2a:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L1e
            goto L0
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Already resumed"
            r4.<init>(r5)
            throw r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SafeContinuation for "
            r0.<init>(r1)
            kotlin.coroutines.Continuation<T> r2 = r2.f57343a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
