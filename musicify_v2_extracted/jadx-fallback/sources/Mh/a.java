package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.p<T> f12524a;

    /* JADX INFO: renamed from: Mh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0120a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.n<T>, Ah.b {
        private static final long serialVersionUID = -2467358622224974244L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12525a;

        public C0120a(p522zh.o<? super T> r1) {
                r0 = this;
                r0.<init>()
                r0.f12525a = r1
                return
        }

        public final void a(T r3) {
                r2 = this;
                java.lang.Object r0 = r2.get()
                Eh.b r1 = Eh.b.DISPOSED
                if (r0 == r1) goto L2f
                java.lang.Object r0 = r2.getAndSet(r1)
                Ah.b r0 = (Ah.b) r0
                if (r0 == r1) goto L2f
                zh.o<? super T> r2 = r2.f12525a
                if (r3 != 0) goto L20
                java.lang.String r3 = "onSuccess called with a null value."
                java.lang.NullPointerException r3 = Rh.f.a(r3)     // Catch: java.lang.Throwable -> L1e
                r2.onError(r3)     // Catch: java.lang.Throwable -> L1e
                goto L23
            L1e:
                r2 = move-exception
                goto L29
            L20:
                r2.onSuccess(r3)     // Catch: java.lang.Throwable -> L1e
            L23:
                if (r0 == 0) goto L2f
                r0.dispose()
                return
            L29:
                if (r0 == 0) goto L2e
                r0.dispose()
            L2e:
                throw r2
            L2f:
                return
        }

        public final void b(Dh.d r3) {
                r2 = this;
                Eh.a r0 = new Eh.a
                r0.<init>(r3)
            L5:
                java.lang.Object r3 = r2.get()
                Ah.b r3 = (Ah.b) r3
                Eh.b r1 = Eh.b.DISPOSED
                if (r3 != r1) goto L13
                r0.dispose()
                return
            L13:
                boolean r1 = r2.compareAndSet(r3, r0)
                if (r1 == 0) goto L1f
                if (r3 == 0) goto L1e
                r3.dispose()
            L1e:
                return
            L1f:
                java.lang.Object r1 = r2.get()
                if (r1 == r3) goto L13
                goto L5
        }

        public final boolean c(java.lang.Throwable r3) {
                r2 = this;
                java.lang.Object r0 = r2.get()
                Eh.b r1 = Eh.b.DISPOSED
                if (r0 == r1) goto L23
                java.lang.Object r0 = r2.getAndSet(r1)
                Ah.b r0 = (Ah.b) r0
                if (r0 == r1) goto L23
                zh.o<? super T> r2 = r2.f12525a     // Catch: java.lang.Throwable -> L1c
                r2.onError(r3)     // Catch: java.lang.Throwable -> L1c
                if (r0 == 0) goto L1a
                r0.dispose()
            L1a:
                r2 = 1
                return r2
            L1c:
                r2 = move-exception
                if (r0 == 0) goto L22
                r0.dispose()
            L22:
                throw r2
            L23:
                r2 = 0
                return r2
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Eh.b.a(r0)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                java.lang.Object r0 = r0.get()
                Ah.b r0 = (Ah.b) r0
                boolean r0 = Eh.b.g(r0)
                return r0
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final java.lang.String toString() {
                r3 = this;
                java.lang.Class<Mh.a$a> r0 = Mh.a.C0120a.class
                java.lang.String r0 = r0.getSimpleName()
                java.lang.String r3 = super.toString()
                java.lang.String r1 = "{"
                java.lang.String r2 = "}"
                java.lang.String r3 = I3.C1283d.d(r0, r1, r3, r2)
                return r3
        }
    }

    public a(p522zh.p<T> r1) {
            r0 = this;
            r0.<init>()
            r0.f12524a = r1
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            Mh.a$a r0 = new Mh.a$a
            r0.<init>(r2)
            r2.a(r0)
            zh.p<T> r1 = r1.f12524a     // Catch: java.lang.Throwable -> Le
            r1.subscribe(r0)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r1 = move-exception
            Bh.b.j(r1)
            boolean r2 = r0.c(r1)
            if (r2 != 0) goto L1b
            Vh.a.a(r1)
        L1b:
            return
    }
}
