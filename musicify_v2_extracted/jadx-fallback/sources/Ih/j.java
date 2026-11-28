package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List f7740b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends Qh.b<T> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Iterator<? extends T> f7741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f7742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7743c;

        public a(java.util.Iterator<? extends T> r1) {
                r0 = this;
                r0.<init>()
                r0.f7741a = r1
                return
        }

        public abstract void a();

        public abstract void b(long r1);

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f7742b = r0
                return
        }

        @Override // Th.g
        public final void clear() {
                r1 = this;
                r0 = 0
                r1.f7741a = r0
                return
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Th.g
        public final boolean isEmpty() {
                r2 = this;
                java.util.Iterator<? extends T> r0 = r2.f7741a
                if (r0 == 0) goto L15
                boolean r1 = r2.f7743c
                if (r1 == 0) goto L13
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto Lf
                goto L13
            Lf:
                r0 = 0
                r2.f7741a = r0
                goto L15
            L13:
                r2 = 0
                return r2
            L15:
                r2 = 1
                return r2
        }

        @Override // Th.g
        public final T poll() {
                r2 = this;
                java.util.Iterator<? extends T> r0 = r2.f7741a
                if (r0 != 0) goto L5
                goto L13
            L5:
                boolean r1 = r2.f7743c
                if (r1 != 0) goto Ld
                r0 = 1
                r2.f7743c = r0
                goto L15
            Ld:
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L15
            L13:
                r2 = 0
                return r2
            L15:
                java.util.Iterator<? extends T> r2 = r2.f7741a
                java.lang.Object r2 = r2.next()
                java.lang.String r0 = "Iterator.next() returned a null value"
                java.util.Objects.requireNonNull(r2, r0)
                return r2
        }

        @Override // zk.c
        public final void s(long r5) {
                r4 = this;
                boolean r0 = Qh.g.g(r5)
                if (r0 == 0) goto L20
                long r0 = com.apple.android.music.library3.librarypin.q.d(r4, r5)
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L20
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 != 0) goto L1d
                r4.a()
                return
            L1d:
                r4.b(r5)
            L20:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Ih.j.a<T> {
        private static final long serialVersionUID = -6022804456014692607L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Th.a<? super T> f7744d;

        public b(Th.a<? super T> r1, java.util.Iterator<? extends T> r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f7744d = r1
                return
        }

        @Override // Ih.j.a
        public final void a() {
                r4 = this;
                java.util.Iterator<? extends T> r0 = r4.f7741a
                Th.a<? super T> r1 = r4.f7744d
            L4:
                boolean r2 = r4.f7742b
                if (r2 == 0) goto L9
                goto L34
            L9:
                java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L3d
                boolean r3 = r4.f7742b
                if (r3 == 0) goto L12
                goto L34
            L12:
                if (r2 != 0) goto L1f
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r0 = "Iterator.next() returned a null value"
                r4.<init>(r0)
                r1.onError(r4)
                return
            L1f:
                r1.f(r2)
                boolean r2 = r4.f7742b
                if (r2 == 0) goto L27
                goto L34
            L27:
                boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L35
                if (r2 != 0) goto L4
                boolean r4 = r4.f7742b
                if (r4 != 0) goto L34
                r1.b()
            L34:
                return
            L35:
                r4 = move-exception
                Bh.b.j(r4)
                r1.onError(r4)
                return
            L3d:
                r4 = move-exception
                Bh.b.j(r4)
                r1.onError(r4)
                return
        }

        @Override // Ih.j.a
        public final void b(long r9) {
                r8 = this;
                java.util.Iterator<? extends T> r0 = r8.f7741a
                Th.a<? super T> r1 = r8.f7744d
                r2 = 0
            L6:
                r4 = r2
            L7:
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 == 0) goto L53
                boolean r6 = r8.f7742b
                if (r6 == 0) goto L10
                goto L64
            L10:
                java.lang.Object r6 = r0.next()     // Catch: java.lang.Throwable -> L4b
                boolean r7 = r8.f7742b
                if (r7 == 0) goto L19
                goto L64
            L19:
                if (r6 != 0) goto L26
                java.lang.NullPointerException r8 = new java.lang.NullPointerException
                java.lang.String r9 = "Iterator.next() returned a null value"
                r8.<init>(r9)
                r1.onError(r8)
                return
            L26:
                boolean r6 = r1.f(r6)
                boolean r7 = r8.f7742b
                if (r7 == 0) goto L2f
                goto L64
            L2f:
                boolean r7 = r0.hasNext()     // Catch: java.lang.Throwable -> L43
                if (r7 != 0) goto L3d
                boolean r8 = r8.f7742b
                if (r8 != 0) goto L64
                r1.b()
                return
            L3d:
                if (r6 == 0) goto L7
                r6 = 1
                long r4 = r4 + r6
                goto L7
            L43:
                r8 = move-exception
                Bh.b.j(r8)
                r1.onError(r8)
                return
            L4b:
                r8 = move-exception
                Bh.b.j(r8)
                r1.onError(r8)
                return
            L53:
                long r9 = r8.get()
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 != 0) goto L7
                long r9 = -r4
                long r9 = r8.addAndGet(r9)
                int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r4 != 0) goto L6
            L64:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends Ih.j.a<T> {
        private static final long serialVersionUID = -6022804456014692607L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p522zh.f f7745d;

        public c(p522zh.f r1, java.util.Iterator r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f7745d = r1
                return
        }

        @Override // Ih.j.a
        public final void a() {
                r4 = this;
                java.util.Iterator<? extends T> r0 = r4.f7741a
                zh.f r1 = r4.f7745d
            L4:
                boolean r2 = r4.f7742b
                if (r2 == 0) goto L9
                goto L34
            L9:
                java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L3d
                boolean r3 = r4.f7742b
                if (r3 == 0) goto L12
                goto L34
            L12:
                if (r2 != 0) goto L1f
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r0 = "Iterator.next() returned a null value"
                r4.<init>(r0)
                r1.onError(r4)
                return
            L1f:
                r1.c(r2)
                boolean r2 = r4.f7742b
                if (r2 == 0) goto L27
                goto L34
            L27:
                boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L35
                if (r2 != 0) goto L4
                boolean r4 = r4.f7742b
                if (r4 != 0) goto L34
                r1.b()
            L34:
                return
            L35:
                r4 = move-exception
                Bh.b.j(r4)
                r1.onError(r4)
                return
            L3d:
                r4 = move-exception
                Bh.b.j(r4)
                r1.onError(r4)
                return
        }

        @Override // Ih.j.a
        public final void b(long r9) {
                r8 = this;
                java.util.Iterator<? extends T> r0 = r8.f7741a
                zh.f r1 = r8.f7745d
                r2 = 0
            L6:
                r4 = r2
            L7:
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 == 0) goto L50
                boolean r6 = r8.f7742b
                if (r6 == 0) goto L10
                goto L61
            L10:
                java.lang.Object r6 = r0.next()     // Catch: java.lang.Throwable -> L48
                boolean r7 = r8.f7742b
                if (r7 == 0) goto L19
                goto L61
            L19:
                if (r6 != 0) goto L26
                java.lang.NullPointerException r8 = new java.lang.NullPointerException
                java.lang.String r9 = "Iterator.next() returned a null value"
                r8.<init>(r9)
                r1.onError(r8)
                return
            L26:
                r1.c(r6)
                boolean r6 = r8.f7742b
                if (r6 == 0) goto L2e
                goto L61
            L2e:
                boolean r6 = r0.hasNext()     // Catch: java.lang.Throwable -> L40
                if (r6 != 0) goto L3c
                boolean r8 = r8.f7742b
                if (r8 != 0) goto L61
                r1.b()
                return
            L3c:
                r6 = 1
                long r4 = r4 + r6
                goto L7
            L40:
                r8 = move-exception
                Bh.b.j(r8)
                r1.onError(r8)
                return
            L48:
                r8 = move-exception
                Bh.b.j(r8)
                r1.onError(r8)
                return
            L50:
                long r9 = r8.get()
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 != 0) goto L7
                long r9 = -r4
                long r9 = r8.addAndGet(r9)
                int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r4 != 0) goto L6
            L61:
                return
        }
    }

    public j(java.util.List r1) {
            r0 = this;
            r0.<init>()
            java.util.List r1 = (java.util.List) r1
            r0.f7740b = r1
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            java.util.List r2 = r2.f7740b     // Catch: java.lang.Throwable -> L36
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L36
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L15
            Qh.d r2 = Qh.d.INSTANCE
            r3.d(r2)
            r3.b()
            return
        L15:
            boolean r0 = r3 instanceof Th.a
            if (r0 == 0) goto L25
            Ih.j$b r0 = new Ih.j$b
            r1 = r3
            Th.a r1 = (Th.a) r1
            r0.<init>(r1, r2)
            r3.d(r0)
            return
        L25:
            Ih.j$c r0 = new Ih.j$c
            r0.<init>(r3, r2)
            r3.d(r0)
            return
        L2e:
            r2 = move-exception
            Bh.b.j(r2)
            Qh.d.a(r2, r3)
            return
        L36:
            r2 = move-exception
            Bh.b.j(r2)
            Qh.d.a(r2, r3)
            return
    }
}
