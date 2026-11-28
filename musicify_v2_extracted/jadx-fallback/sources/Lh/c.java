package Lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lh.a f11792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Oh.f f11793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11794d;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T>, zk.c, java.lang.Runnable {
        private static final long serialVersionUID = 9222303586456402150L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Th.h<T> f11797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11798d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public zk.c f11799e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11800f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.Throwable f11801g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicLong f11802h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f11803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f11804k;

        public a(int r2, Th.h<T> r3, zh.l.b r4) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
                r0.<init>()
                r1.f11802h = r0
                r1.f11795a = r2
                r1.f11797c = r3
                int r3 = r2 >> 2
                int r2 = r2 - r3
                r1.f11796b = r2
                r1.f11798d = r4
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11800f
                if (r0 == 0) goto L5
                goto L13
            L5:
                r0 = 1
                r1.f11800f = r0
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L13
                zh.l$b r0 = r1.f11798d
                r0.b(r1)
            L13:
                return
        }

        @Override // zk.b
        public final void c(T r2) {
                r1 = this;
                boolean r0 = r1.f11800f
                if (r0 == 0) goto L5
                goto L26
            L5:
                Th.h<T> r0 = r1.f11797c
                boolean r2 = r0.offer(r2)
                if (r2 != 0) goto L1b
                zk.c r2 = r1.f11799e
                r2.cancel()
                Bh.f r2 = new Bh.f
                r2.<init>()
                r1.onError(r2)
                return
            L1b:
                int r2 = r1.getAndIncrement()
                if (r2 != 0) goto L26
                zh.l$b r2 = r1.f11798d
                r2.b(r1)
            L26:
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                boolean r0 = r1.f11803j
                if (r0 != 0) goto L1c
                r0 = 1
                r1.f11803j = r0
                zk.c r0 = r1.f11799e
                r0.cancel()
                zh.l$b r0 = r1.f11798d
                r0.dispose()
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L1c
                Th.h<T> r1 = r1.f11797c
                r1.clear()
            L1c:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11800f
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r1.f11801g = r2
                r2 = 1
                r1.f11800f = r2
                int r2 = r1.getAndIncrement()
                if (r2 != 0) goto L18
                zh.l$b r2 = r1.f11798d
                r2.b(r1)
            L18:
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto L16
                java.util.concurrent.atomic.AtomicLong r0 = r1.f11802h
                com.apple.android.music.library3.librarypin.q.d(r0, r2)
                int r2 = r1.getAndIncrement()
                if (r2 != 0) goto L16
                zh.l$b r2 = r1.f11798d
                r2.b(r1)
            L16:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zk.b<? super T>[] f11805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final zk.b<T>[] f11806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Lh.c f11807c;

        public b(Lh.c r1, zk.b<? super T>[] r2, zk.b<T>[] r3) {
                r0 = this;
                r0.<init>()
                r0.f11807c = r1
                r0.f11805a = r2
                r0.f11806b = r3
                return
        }
    }

    /* JADX INFO: renamed from: Lh.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0106c<T> extends Lh.c.a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final Th.a<? super T> l;

        public C0106c(Th.a<? super T> r1, int r2, Th.h<T> r3, zh.l.b r4) {
                r0 = this;
                r0.<init>(r2, r3, r4)
                r0.l = r1
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.f11799e
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L15
                r2.f11799e = r3
                Th.a<? super T> r0 = r2.l
                r0.d(r2)
                int r2 = r2.f11795a
                long r0 = (long) r2
                r3.s(r0)
            L15:
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r18 = this;
                r0 = r18
                int r1 = r0.f11804k
                Th.h<T> r2 = r0.f11797c
                Th.a<? super T> r3 = r0.l
                int r4 = r0.f11796b
                r5 = 1
                r6 = r5
            Lc:
                java.util.concurrent.atomic.AtomicLong r7 = r0.f11802h
                long r7 = r7.get()
                r9 = 0
                r11 = r9
            L15:
                int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r13 == 0) goto L68
                boolean r14 = r0.f11803j
                if (r14 == 0) goto L21
                r2.clear()
                return
            L21:
                boolean r14 = r0.f11800f
                if (r14 == 0) goto L35
                java.lang.Throwable r15 = r0.f11801g
                if (r15 == 0) goto L35
                r2.clear()
                r3.onError(r15)
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L35:
                java.lang.Object r15 = r2.poll()
                r16 = 0
                if (r15 != 0) goto L40
                r17 = r5
                goto L42
            L40:
                r17 = r16
            L42:
                if (r14 == 0) goto L4f
                if (r17 == 0) goto L4f
                r3.b()
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L4f:
                if (r17 == 0) goto L52
                goto L68
            L52:
                boolean r13 = r3.f(r15)
                if (r13 == 0) goto L5b
                r13 = 1
                long r11 = r11 + r13
            L5b:
                int r1 = r1 + 1
                if (r1 != r4) goto L15
                zk.c r13 = r0.f11799e
                long r14 = (long) r1
                r13.s(r14)
                r1 = r16
                goto L15
            L68:
                if (r13 != 0) goto L95
                boolean r7 = r0.f11803j
                if (r7 == 0) goto L72
                r2.clear()
                return
            L72:
                boolean r7 = r0.f11800f
                if (r7 == 0) goto L95
                java.lang.Throwable r7 = r0.f11801g
                if (r7 == 0) goto L86
                r2.clear()
                r3.onError(r7)
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L86:
                boolean r7 = r2.isEmpty()
                if (r7 == 0) goto L95
                r3.b()
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L95:
                int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r7 == 0) goto L9e
                java.util.concurrent.atomic.AtomicLong r7 = r0.f11802h
                com.apple.android.music.library3.librarypin.q.m(r7, r11)
            L9e:
                r0.f11804k = r1
                int r6 = -r6
                int r6 = r0.addAndGet(r6)
                if (r6 != 0) goto Lc
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends Lh.c.a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final zk.b<? super T> l;

        public d(zk.b<? super T> r1, int r2, Th.h<T> r3, zh.l.b r4) {
                r0 = this;
                r0.<init>(r2, r3, r4)
                r0.l = r1
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.f11799e
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L15
                r2.f11799e = r3
                zk.b<? super T> r0 = r2.l
                r0.d(r2)
                int r2 = r2.f11795a
                long r0 = (long) r2
                r3.s(r0)
            L15:
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r18 = this;
                r0 = r18
                int r1 = r0.f11804k
                Th.h<T> r2 = r0.f11797c
                zk.b<? super T> r3 = r0.l
                int r4 = r0.f11796b
                r5 = 1
                r6 = r5
            Lc:
                java.util.concurrent.atomic.AtomicLong r7 = r0.f11802h
                long r7 = r7.get()
                r9 = 0
                r11 = r9
            L15:
                int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r13 == 0) goto L65
                boolean r14 = r0.f11803j
                if (r14 == 0) goto L21
                r2.clear()
                return
            L21:
                boolean r14 = r0.f11800f
                if (r14 == 0) goto L35
                java.lang.Throwable r15 = r0.f11801g
                if (r15 == 0) goto L35
                r2.clear()
                r3.onError(r15)
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L35:
                java.lang.Object r15 = r2.poll()
                r16 = 0
                if (r15 != 0) goto L40
                r17 = r5
                goto L42
            L40:
                r17 = r16
            L42:
                if (r14 == 0) goto L4f
                if (r17 == 0) goto L4f
                r3.b()
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L4f:
                if (r17 == 0) goto L52
                goto L65
            L52:
                r3.c(r15)
                r13 = 1
                long r11 = r11 + r13
                int r1 = r1 + 1
                if (r1 != r4) goto L15
                zk.c r13 = r0.f11799e
                long r14 = (long) r1
                r13.s(r14)
                r1 = r16
                goto L15
            L65:
                if (r13 != 0) goto L92
                boolean r13 = r0.f11803j
                if (r13 == 0) goto L6f
                r2.clear()
                return
            L6f:
                boolean r13 = r0.f11800f
                if (r13 == 0) goto L92
                java.lang.Throwable r13 = r0.f11801g
                if (r13 == 0) goto L83
                r2.clear()
                r3.onError(r13)
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L83:
                boolean r13 = r2.isEmpty()
                if (r13 == 0) goto L92
                r3.b()
                zh.l$b r0 = r0.f11798d
                r0.dispose()
                return
            L92:
                int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r9 == 0) goto La5
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 == 0) goto La5
                java.util.concurrent.atomic.AtomicLong r7 = r0.f11802h
                long r8 = -r11
                r7.addAndGet(r8)
            La5:
                int r7 = r0.get()
                if (r7 != r6) goto Lb5
                r0.f11804k = r1
                int r6 = -r6
                int r6 = r0.addAndGet(r6)
                if (r6 != 0) goto Lc
                return
            Lb5:
                r6 = r7
                goto Lc
        }
    }

    public c(Lh.a r2, Oh.f r3, int r4) {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            r1.f11792b = r2
            r1.f11793c = r3
            r1.f11794d = r4
            return
    }

    @Override // p082de.AbstractC4927f
    public final int a1() {
            r0 = this;
            Lh.a r0 = r0.f11792b
            int r0 = r0.f11761c
            return r0
    }

    public final void h1(int r3, zk.b<? super T>[] r4, zk.b<T>[] r5, zh.l.b r6) {
            r2 = this;
            r4 = r4[r3]
            Th.h r0 = new Th.h
            int r2 = r2.f11794d
            r0.<init>(r2)
            boolean r1 = r4 instanceof Th.a
            if (r1 == 0) goto L17
            Lh.c$c r1 = new Lh.c$c
            Th.a r4 = (Th.a) r4
            r1.<init>(r4, r2, r0, r6)
            r5[r3] = r1
            return
        L17:
            Lh.c$d r1 = new Lh.c$d
            r1.<init>(r4, r2, r0, r6)
            r5[r3] = r1
            return
    }
}
