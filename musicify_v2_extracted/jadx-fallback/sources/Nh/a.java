package Nh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements Th.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Nh.a.C0133a<T>> f13448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Nh.a.C0133a<T>> f13449b;

    /* JADX INFO: renamed from: Nh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0133a<E> extends java.util.concurrent.atomic.AtomicReference<Nh.a.C0133a<E>> {
        private static final long serialVersionUID = 2404266111789071508L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E f13450a;

        public C0133a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public a() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f13448a = r0
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r2.f13449b = r1
            Nh.a$a r2 = new Nh.a$a
            r2.<init>()
            r1.lazySet(r2)
            java.lang.Object r2 = r0.getAndSet(r2)
            Nh.a$a r2 = (Nh.a.C0133a) r2
            return
    }

    @Override // Th.g
    public final void clear() {
            r1 = this;
        L0:
            java.lang.Object r0 = r1.poll()
            if (r0 == 0) goto Ld
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld
            goto L0
        Ld:
            return
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<Nh.a$a<T>> r0 = r1.f13449b
            java.lang.Object r0 = r0.get()
            Nh.a$a r0 = (Nh.a.C0133a) r0
            java.util.concurrent.atomic.AtomicReference<Nh.a$a<T>> r1 = r1.f13448a
            java.lang.Object r1 = r1.get()
            Nh.a$a r1 = (Nh.a.C0133a) r1
            if (r0 != r1) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // Th.g
    public final boolean offer(T r2) {
            r1 = this;
            if (r2 == 0) goto L16
            Nh.a$a r0 = new Nh.a$a
            r0.<init>()
            r0.f13450a = r2
            java.util.concurrent.atomic.AtomicReference<Nh.a$a<T>> r1 = r1.f13448a
            java.lang.Object r1 = r1.getAndSet(r0)
            Nh.a$a r1 = (Nh.a.C0133a) r1
            r1.lazySet(r0)
            r1 = 1
            return r1
        L16:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Null is not a valid element"
            r1.<init>(r2)
            throw r1
    }

    @Override // Th.g
    public final T poll() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference<Nh.a$a<T>> r0 = r4.f13449b
            java.lang.Object r1 = r0.get()
            Nh.a$a r1 = (Nh.a.C0133a) r1
            java.lang.Object r2 = r1.get()
            Nh.a$a r2 = (Nh.a.C0133a) r2
            r3 = 0
            if (r2 == 0) goto L19
            E r4 = r2.f13450a
            r2.f13450a = r3
            r0.lazySet(r2)
            return r4
        L19:
            java.util.concurrent.atomic.AtomicReference<Nh.a$a<T>> r4 = r4.f13448a
            java.lang.Object r4 = r4.get()
            Nh.a$a r4 = (Nh.a.C0133a) r4
            if (r1 == r4) goto L34
        L23:
            java.lang.Object r4 = r1.get()
            Nh.a$a r4 = (Nh.a.C0133a) r4
            if (r4 != 0) goto L2c
            goto L23
        L2c:
            E r1 = r4.f13450a
            r4.f13450a = r3
            r0.lazySet(r4)
            return r1
        L34:
            return r3
    }
}
