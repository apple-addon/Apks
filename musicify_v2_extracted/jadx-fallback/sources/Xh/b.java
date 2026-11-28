package Xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends Xh.d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Xh.b.a[] f26408c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Xh.b.a[] f26409d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Xh.b.a<T>[]> f26410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Throwable f26411b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicBoolean implements Ah.b {
        private static final long serialVersionUID = 3562861878281475070L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f26412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Xh.b<T> f26413b;

        public a(p522zh.k<? super T> r1, Xh.b<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f26412a = r1
                r0.f26413b = r2
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r2 = this;
                r0 = 0
                r1 = 1
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto Ld
                Xh.b<T> r0 = r2.f26413b
                r0.q(r2)
            Ld:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.get()
                return r0
        }
    }

    static {
            r0 = 0
            Xh.b$a[] r1 = new Xh.b.a[r0]
            Xh.b.f26408c = r1
            Xh.b$a[] r0 = new Xh.b.a[r0]
            Xh.b.f26409d = r0
            return
    }

    public b() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            Xh.b$a[] r1 = Xh.b.f26409d
            r0.<init>(r1)
            r2.f26410a = r0
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r1 = r1.f26410a
            java.lang.Object r1 = r1.get()
            Xh.b$a[] r0 = Xh.b.f26408c
            if (r1 != r0) goto Ld
            r2.dispose()
        Ld:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r4 = r4.f26410a
            java.lang.Object r0 = r4.get()
            Xh.b$a[] r1 = Xh.b.f26408c
            if (r0 != r1) goto Lb
            goto L25
        Lb:
            java.lang.Object r4 = r4.getAndSet(r1)
            Xh.b$a[] r4 = (Xh.b.a[]) r4
            int r0 = r4.length
            r1 = 0
        L13:
            if (r1 >= r0) goto L25
            r2 = r4[r1]
            boolean r3 = r2.get()
            if (r3 != 0) goto L22
            zh.k<? super T> r2 = r2.f26412a
            r2.b()
        L22:
            int r1 = r1 + 1
            goto L13
        L25:
            return
    }

    @Override // p522zh.k
    public final void c(T r5) {
            r4 = this;
            java.lang.String r0 = "onNext called with a null value."
            Rh.f.b(r5, r0)
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r4 = r4.f26410a
            java.lang.Object r4 = r4.get()
            Xh.b$a[] r4 = (Xh.b.a[]) r4
            int r0 = r4.length
            r1 = 0
        Lf:
            if (r1 >= r0) goto L21
            r2 = r4[r1]
            boolean r3 = r2.get()
            if (r3 != 0) goto L1e
            zh.k<? super T> r2 = r2.f26412a
            r2.c(r5)
        L1e:
            int r1 = r1 + 1
            goto Lf
        L21:
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Xh.b$a r0 = new Xh.b$a
            r0.<init>(r7, r6)
            r7.a(r0)
        L8:
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r1 = r6.f26410a
            java.lang.Object r2 = r1.get()
            Xh.b$a[] r2 = (Xh.b.a[]) r2
            Xh.b$a[] r3 = Xh.b.f26408c
            if (r2 != r3) goto L20
            java.lang.Throwable r6 = r6.f26411b
            if (r6 == 0) goto L1c
            r7.onError(r6)
            return
        L1c:
            r7.b()
            return
        L20:
            int r3 = r2.length
            int r4 = r3 + 1
            Xh.b$a[] r4 = new Xh.b.a[r4]
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r4, r5, r3)
            r4[r3] = r0
        L2b:
            boolean r3 = r1.compareAndSet(r2, r4)
            if (r3 == 0) goto L3b
            boolean r7 = r0.get()
            if (r7 == 0) goto L3a
            r6.q(r0)
        L3a:
            return
        L3b:
            java.lang.Object r3 = r1.get()
            if (r3 == r2) goto L2b
            goto L8
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r5) {
            r4 = this;
            java.lang.String r0 = "onError called with a null Throwable."
            Rh.f.b(r5, r0)
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r0 = r4.f26410a
            java.lang.Object r1 = r0.get()
            Xh.b$a[] r2 = Xh.b.f26408c
            if (r1 != r2) goto L13
            Vh.a.a(r5)
            return
        L13:
            r4.f26411b = r5
            java.lang.Object r4 = r0.getAndSet(r2)
            Xh.b$a[] r4 = (Xh.b.a[]) r4
            int r0 = r4.length
            r1 = 0
        L1d:
            if (r1 >= r0) goto L33
            r2 = r4[r1]
            boolean r3 = r2.get()
            if (r3 == 0) goto L2b
            Vh.a.a(r5)
            goto L30
        L2b:
            zh.k<? super T> r2 = r2.f26412a
            r2.onError(r5)
        L30:
            int r1 = r1 + 1
            goto L1d
        L33:
            return
    }

    public final boolean p() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r0 = r0.f26410a
            java.lang.Object r0 = r0.get()
            Xh.b$a[] r0 = (Xh.b.a[]) r0
            int r0 = r0.length
            if (r0 == 0) goto Ld
            r0 = 1
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final void q(Xh.b.a<T> r8) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<Xh.b$a<T>[]> r0 = r7.f26410a
            java.lang.Object r1 = r0.get()
            Xh.b$a[] r1 = (Xh.b.a[]) r1
            Xh.b$a[] r2 = Xh.b.f26408c
            if (r1 == r2) goto L42
            Xh.b$a[] r2 = Xh.b.f26409d
            if (r1 != r2) goto L11
            goto L42
        L11:
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L14:
            if (r5 >= r3) goto L1e
            r6 = r1[r5]
            if (r6 != r8) goto L1b
            goto L1f
        L1b:
            int r5 = r5 + 1
            goto L14
        L1e:
            r5 = -1
        L1f:
            if (r5 >= 0) goto L22
            goto L42
        L22:
            r6 = 1
            if (r3 != r6) goto L26
            goto L34
        L26:
            int r2 = r3 + (-1)
            Xh.b$a[] r2 = new Xh.b.a[r2]
            java.lang.System.arraycopy(r1, r4, r2, r4, r5)
            int r4 = r5 + 1
            int r3 = r3 - r5
            int r3 = r3 - r6
            java.lang.System.arraycopy(r1, r4, r2, r5, r3)
        L34:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto L3b
            goto L42
        L3b:
            java.lang.Object r3 = r0.get()
            if (r3 == r1) goto L34
            goto L0
        L42:
            return
    }
}
