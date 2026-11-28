package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends Fj.k<T> implements java.util.Iterator<T>, kotlin.coroutines.Continuation<kotlin.Unit>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f4492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Iterator<? extends T> f4493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.coroutines.Continuation<? super kotlin.Unit> f4494d;

    @Override // Fj.k
    public final p129fi.a a(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f4492b = r1
            r1 = 3
            r0.f4491a = r1
            r0.f4494d = r2
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            java.lang.String r1 = "frame"
            kotlin.jvm.internal.l.g(r2, r1)
            return r0
    }

    @Override // Fj.k
    public final java.lang.Object b(java.util.Iterator r2, p150gi.h r3) {
            r1 = this;
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L9
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L9:
            r1.f4493c = r2
            r2 = 2
            r1.f4491a = r2
            r1.f4494d = r3
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            return r1
    }

    public final java.lang.RuntimeException c() {
            r3 = this;
            int r0 = r3.f4491a
            r1 = 4
            if (r0 == r1) goto L26
            r1 = 5
            if (r0 == r1) goto L1e
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected state of the iterator: "
            r1.<init>(r2)
            int r3 = r3.f4491a
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            return r0
        L1e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Iterator has failed."
            r3.<init>(r0)
            return r3
        L26:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            return r3
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            ei.f r0 = p108ei.f.f57341a
            return r0
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r4 = this;
        L0:
            int r0 = r4.f4491a
            r1 = 0
            if (r0 == 0) goto L29
            r2 = 2
            r3 = 1
            if (r0 == r3) goto L19
            if (r0 == r2) goto L18
            r1 = 3
            if (r0 == r1) goto L18
            r1 = 4
            if (r0 != r1) goto L13
            r4 = 0
            return r4
        L13:
            java.lang.RuntimeException r4 = r4.c()
            throw r4
        L18:
            return r3
        L19:
            java.util.Iterator<? extends T> r0 = r4.f4493c
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L27
            r4.f4491a = r2
            return r3
        L27:
            r4.f4493c = r1
        L29:
            r0 = 5
            r4.f4491a = r0
            kotlin.coroutines.Continuation<? super kotlin.Unit> r0 = r4.f4494d
            kotlin.jvm.internal.l.d(r0)
            r4.f4494d = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.resumeWith(r1)
            goto L0
    }

    @Override // java.util.Iterator
    public final T next() {
            r3 = this;
            int r0 = r3.f4491a
            if (r0 == 0) goto L27
            r1 = 1
            if (r0 == r1) goto L27
            r2 = 2
            if (r0 == r2) goto L1b
            r1 = 3
            if (r0 != r1) goto L16
            r0 = 0
            r3.f4491a = r0
            T r0 = r3.f4492b
            r1 = 0
            r3.f4492b = r1
            return r0
        L16:
            java.lang.RuntimeException r3 = r3.c()
            throw r3
        L1b:
            r3.f4491a = r1
            java.util.Iterator<? extends T> r3 = r3.f4493c
            kotlin.jvm.internal.l.d(r3)
            java.lang.Object r3 = r3.next()
            return r3
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r3 = r3.next()
            return r3
        L32:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r1) {
            r0 = this;
            p020ai.r.b(r1)
            r1 = 4
            r0.f4491a = r1
            return
    }
}
