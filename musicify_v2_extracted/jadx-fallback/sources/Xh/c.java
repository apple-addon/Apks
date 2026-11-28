package Xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends Xh.d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Xh.c.C0280c[] f26414d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Xh.c.C0280c[] f26415e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.Object[] f26416f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f26417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Xh.c.C0280c<T>[]> f26418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26419c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Xh.c.a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f26420a;

        public a(T r1) {
                r0 = this;
                r0.<init>()
                r0.f26420a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(Xh.c.C0280c<T> r1);

        void add(T r1);

        void b(java.io.Serializable r1);

        boolean compareAndSet(java.lang.Object r1, java.lang.Object r2);
    }

    /* JADX INFO: renamed from: Xh.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0280c<T> extends java.util.concurrent.atomic.AtomicInteger implements Ah.b {
        private static final long serialVersionUID = 466549804534799122L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f26421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Xh.c<T> f26422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.io.Serializable f26423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f26424d;

        public C0280c(p522zh.k<? super T> r1, Xh.c<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f26421a = r1
                r0.f26422b = r2
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                boolean r0 = r1.f26424d
                if (r0 != 0) goto Lc
                r0 = 1
                r1.f26424d = r0
                Xh.c<T> r0 = r1.f26422b
                r0.r(r1)
            Lc:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f26424d
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends java.util.concurrent.atomic.AtomicReference<java.lang.Object> implements Xh.c.b<T> {
        private static final long serialVersionUID = 1107649250281456395L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Xh.c.a<java.lang.Object> f26427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Xh.c.a<java.lang.Object> f26428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f26429e;

        public d() {
                r2 = this;
                r2.<init>()
                r0 = 1
                r2.f26425a = r0
                Xh.c$a r0 = new Xh.c$a
                r1 = 0
                r0.<init>(r1)
                r2.f26428d = r0
                r2.f26427c = r0
                return
        }

        @Override // Xh.c.b
        public final void a(Xh.c.C0280c<T> r8) {
                r7 = this;
                int r0 = r8.getAndIncrement()
                if (r0 == 0) goto L7
                goto L33
            L7:
                zh.k<? super T> r0 = r8.f26421a
                java.io.Serializable r1 = r8.f26423c
                Xh.c$a r1 = (Xh.c.a) r1
                r2 = 1
                if (r1 != 0) goto L12
                Xh.c$a<java.lang.Object> r1 = r7.f26427c
            L12:
                r3 = r2
            L13:
                boolean r4 = r8.f26424d
                r5 = 0
                if (r4 == 0) goto L1b
                r8.f26423c = r5
                return
            L1b:
                java.lang.Object r4 = r1.get()
                Xh.c$a r4 = (Xh.c.a) r4
                if (r4 != 0) goto L34
                java.lang.Object r4 = r1.get()
                if (r4 == 0) goto L2a
                goto L13
            L2a:
                r8.f26423c = r1
                int r3 = -r3
                int r3 = r8.addAndGet(r3)
                if (r3 != 0) goto L13
            L33:
                return
            L34:
                T r1 = r4.f26420a
                boolean r6 = r7.f26429e
                if (r6 == 0) goto L54
                java.lang.Object r6 = r4.get()
                if (r6 != 0) goto L54
                Rh.g r7 = Rh.g.COMPLETE
                if (r1 != r7) goto L48
                r0.b()
                goto L4f
            L48:
                Rh.g$b r1 = (Rh.g.b) r1
                java.lang.Throwable r7 = r1.f18302a
                r0.onError(r7)
            L4f:
                r8.f26423c = r5
                r8.f26424d = r2
                return
            L54:
                r0.c(r1)
                r1 = r4
                goto L13
        }

        @Override // Xh.c.b
        public final void add(T r3) {
                r2 = this;
                Xh.c$a r0 = new Xh.c$a
                r0.<init>(r3)
                Xh.c$a<java.lang.Object> r3 = r2.f26428d
                r2.f26428d = r0
                int r1 = r2.f26426b
                int r1 = r1 + 1
                r2.f26426b = r1
                r3.set(r0)
                int r3 = r2.f26426b
                int r0 = r2.f26425a
                if (r3 <= r0) goto L26
                int r3 = r3 + (-1)
                r2.f26426b = r3
                Xh.c$a<java.lang.Object> r3 = r2.f26427c
                java.lang.Object r3 = r3.get()
                Xh.c$a r3 = (Xh.c.a) r3
                r2.f26427c = r3
            L26:
                return
        }

        @Override // Xh.c.b
        public final void b(java.io.Serializable r4) {
                r3 = this;
                Xh.c$a r0 = new Xh.c$a
                r0.<init>(r4)
                Xh.c$a<java.lang.Object> r4 = r3.f26428d
                r3.f26428d = r0
                int r1 = r3.f26426b
                r2 = 1
                int r1 = r1 + r2
                r3.f26426b = r1
                r4.lazySet(r0)
                Xh.c$a<java.lang.Object> r4 = r3.f26427c
                T r0 = r4.f26420a
                if (r0 == 0) goto L27
                Xh.c$a r0 = new Xh.c$a
                r1 = 0
                r0.<init>(r1)
                java.lang.Object r4 = r4.get()
                r0.lazySet(r4)
                r3.f26427c = r0
            L27:
                r3.f26429e = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends java.util.concurrent.atomic.AtomicReference<java.lang.Object> implements Xh.c.b<T> {
        private static final long serialVersionUID = -733876083048047795L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f26430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f26431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile int f26432c;

        public e() {
                r2 = this;
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 1
                r0.<init>(r1)
                r2.f26430a = r0
                return
        }

        @Override // Xh.c.b
        public final void a(Xh.c.C0280c<T> r10) {
                r9 = this;
                int r0 = r10.getAndIncrement()
                if (r0 == 0) goto L8
                goto L70
            L8:
                java.util.ArrayList r0 = r9.f26430a
                zh.k<? super T> r1 = r10.f26421a
                java.io.Serializable r2 = r10.f26423c
                java.lang.Integer r2 = (java.lang.Integer) r2
                r3 = 1
                if (r2 == 0) goto L19
                int r2 = r2.intValue()
            L17:
                r4 = r3
                goto L21
            L19:
                r2 = 0
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                r10.f26423c = r4
                goto L17
            L21:
                boolean r5 = r10.f26424d
                r6 = 0
                if (r5 == 0) goto L29
                r10.f26423c = r6
                return
            L29:
                int r5 = r9.f26432c
            L2b:
                if (r5 == r2) goto L5e
                boolean r7 = r10.f26424d
                if (r7 == 0) goto L34
                r10.f26423c = r6
                return
            L34:
                java.lang.Object r7 = r0.get(r2)
                boolean r8 = r9.f26431b
                if (r8 == 0) goto L58
                int r8 = r2 + 1
                if (r8 != r5) goto L58
                int r5 = r9.f26432c
                if (r8 != r5) goto L58
                Rh.g r9 = Rh.g.COMPLETE
                if (r7 != r9) goto L4c
                r1.b()
                goto L53
            L4c:
                Rh.g$b r7 = (Rh.g.b) r7
                java.lang.Throwable r9 = r7.f18302a
                r1.onError(r9)
            L53:
                r10.f26423c = r6
                r10.f26424d = r3
                return
            L58:
                r1.c(r7)
                int r2 = r2 + 1
                goto L2b
            L5e:
                int r5 = r9.f26432c
                if (r2 == r5) goto L63
                goto L21
            L63:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                r10.f26423c = r5
                int r4 = -r4
                int r4 = r10.addAndGet(r4)
                if (r4 != 0) goto L21
            L70:
                return
        }

        @Override // Xh.c.b
        public final void add(T r2) {
                r1 = this;
                java.util.ArrayList r0 = r1.f26430a
                r0.add(r2)
                int r2 = r1.f26432c
                int r2 = r2 + 1
                r1.f26432c = r2
                return
        }

        @Override // Xh.c.b
        public final void b(java.io.Serializable r2) {
                r1 = this;
                java.util.ArrayList r0 = r1.f26430a
                r0.add(r2)
                int r2 = r1.f26432c
                r0 = 1
                int r2 = r2 + r0
                r1.f26432c = r2
                r1.f26431b = r0
                return
        }
    }

    static {
            r0 = 0
            Xh.c$c[] r1 = new Xh.c.C0280c[r0]
            Xh.c.f26414d = r1
            Xh.c$c[] r1 = new Xh.c.C0280c[r0]
            Xh.c.f26415e = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            Xh.c.f26416f = r0
            return
    }

    public c(Xh.c.b<T> r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            r1.f26417a = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            Xh.c$c[] r0 = Xh.c.f26414d
            r2.<init>(r0)
            r1.f26418b = r2
            return
    }

    public static Xh.c p() {
            r0 = 1
            java.lang.String r1 = "maxSize"
            com.apple.android.music.library3.librarypin.j.i(r0, r1)
            Xh.c r0 = new Xh.c
            Xh.c$d r1 = new Xh.c$d
            r1.<init>()
            r0.<init>(r1)
            return r0
    }

    @Override // p522zh.k
    public final void a(Ah.b r1) {
            r0 = this;
            boolean r0 = r0.f26419c
            if (r0 == 0) goto L7
            r1.dispose()
        L7:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r4 = this;
            boolean r0 = r4.f26419c
            if (r0 == 0) goto L5
            goto L29
        L5:
            r0 = 1
            r4.f26419c = r0
            Rh.g r0 = Rh.g.COMPLETE
            java.util.concurrent.atomic.AtomicReference r1 = r4.f26417a
            r1.b(r0)
            r2 = 0
            r1.compareAndSet(r2, r0)
            java.util.concurrent.atomic.AtomicReference<Xh.c$c<T>[]> r4 = r4.f26418b
            Xh.c$c[] r0 = Xh.c.f26415e
            java.lang.Object r4 = r4.getAndSet(r0)
            Xh.c$c[] r4 = (Xh.c.C0280c[]) r4
            int r0 = r4.length
            r2 = 0
        L1f:
            if (r2 >= r0) goto L29
            r3 = r4[r2]
            r1.a(r3)
            int r2 = r2 + 1
            goto L1f
        L29:
            return
    }

    @Override // p522zh.k
    public final void c(T r4) {
            r3 = this;
            java.lang.String r0 = "onNext called with a null value."
            Rh.f.b(r4, r0)
            boolean r0 = r3.f26419c
            if (r0 == 0) goto La
            goto L23
        La:
            java.util.concurrent.atomic.AtomicReference r0 = r3.f26417a
            r0.add(r4)
            java.util.concurrent.atomic.AtomicReference<Xh.c$c<T>[]> r3 = r3.f26418b
            java.lang.Object r3 = r3.get()
            Xh.c$c[] r3 = (Xh.c.C0280c[]) r3
            int r4 = r3.length
            r1 = 0
        L19:
            if (r1 >= r4) goto L23
            r2 = r3[r1]
            r0.a(r2)
            int r1 = r1 + 1
            goto L19
        L23:
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r6) {
            r5 = this;
            Xh.c$c r0 = new Xh.c$c
            r0.<init>(r6, r5)
            r6.a(r0)
        L8:
            java.util.concurrent.atomic.AtomicReference<Xh.c$c<T>[]> r6 = r5.f26418b
            java.lang.Object r1 = r6.get()
            Xh.c$c[] r1 = (Xh.c.C0280c[]) r1
            Xh.c$c[] r2 = Xh.c.f26415e
            if (r1 != r2) goto L15
            goto L2e
        L15:
            int r2 = r1.length
            int r3 = r2 + 1
            Xh.c$c[] r3 = new Xh.c.C0280c[r3]
            r4 = 0
            java.lang.System.arraycopy(r1, r4, r3, r4, r2)
            r3[r2] = r0
        L20:
            boolean r2 = r6.compareAndSet(r1, r3)
            if (r2 == 0) goto L34
            boolean r6 = r0.f26424d
            if (r6 == 0) goto L2e
            r5.r(r0)
            return
        L2e:
            java.util.concurrent.atomic.AtomicReference r5 = r5.f26417a
            r5.a(r0)
            return
        L34:
            java.lang.Object r2 = r6.get()
            if (r2 == r1) goto L20
            goto L8
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r4) {
            r3 = this;
            java.lang.String r0 = "onError called with a null Throwable."
            Rh.f.b(r4, r0)
            boolean r0 = r3.f26419c
            if (r0 == 0) goto Ld
            Vh.a.a(r4)
            return
        Ld:
            r0 = 1
            r3.f26419c = r0
            Rh.g$b r0 = new Rh.g$b
            r0.<init>(r4)
            java.util.concurrent.atomic.AtomicReference r4 = r3.f26417a
            r4.b(r0)
            r1 = 0
            r4.compareAndSet(r1, r0)
            java.util.concurrent.atomic.AtomicReference<Xh.c$c<T>[]> r3 = r3.f26418b
            Xh.c$c[] r0 = Xh.c.f26415e
            java.lang.Object r3 = r3.getAndSet(r0)
            Xh.c$c[] r3 = (Xh.c.C0280c[]) r3
            int r0 = r3.length
            r1 = 0
        L2a:
            if (r1 >= r0) goto L34
            r2 = r3[r1]
            r4.a(r2)
            int r1 = r1 + 1
            goto L2a
        L34:
            return
    }

    public final boolean q() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<Xh.c$c<T>[]> r0 = r0.f26418b
            java.lang.Object r0 = r0.get()
            Xh.c$c[] r0 = (Xh.c.C0280c[]) r0
            int r0 = r0.length
            if (r0 == 0) goto Ld
            r0 = 1
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final void r(Xh.c.C0280c<T> r8) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<Xh.c$c<T>[]> r0 = r7.f26418b
            java.lang.Object r1 = r0.get()
            Xh.c$c[] r1 = (Xh.c.C0280c[]) r1
            Xh.c$c[] r2 = Xh.c.f26415e
            if (r1 == r2) goto L42
            Xh.c$c[] r2 = Xh.c.f26414d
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
            Xh.c$c[] r2 = new Xh.c.C0280c[r2]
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
