package wk;

/* JADX INFO: renamed from: wk.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6720j implements java.io.Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f82421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f82422c;

    /* JADX INFO: renamed from: wk.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements wk.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.AbstractC6720j f82423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f82424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f82425c;

        public a(wk.AbstractC6720j r2, long r3) {
                r1 = this;
                java.lang.String r0 = "fileHandle"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f82423a = r2
                r1.f82424b = r3
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r2 = this;
                boolean r0 = r2.f82425c
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r2.f82425c = r0
                wk.j r2 = r2.f82423a
                java.util.concurrent.locks.ReentrantLock r0 = r2.f82422c
                r0.lock()
                int r1 = r2.f82421b     // Catch: java.lang.Throwable -> L25
                int r1 = r1 + (-1)
                r2.f82421b = r1     // Catch: java.lang.Throwable -> L25
                if (r1 != 0) goto L27
                boolean r1 = r2.f82420a     // Catch: java.lang.Throwable -> L25
                if (r1 != 0) goto L1c
                goto L27
            L1c:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L25
                r0.unlock()
                r2.a()
                return
            L25:
                r2 = move-exception
                goto L2b
            L27:
                r0.unlock()
                return
            L2b:
                r0.unlock()
                throw r2
        }

        @Override // wk.I
        public final long m0(wk.C6716f r18, long r19) {
                r17 = this;
                r0 = r17
                r1 = r18
                r2 = r19
                java.lang.String r4 = "sink"
                kotlin.jvm.internal.l.g(r1, r4)
                boolean r4 = r0.f82425c
                if (r4 != 0) goto L80
                long r4 = r0.f82424b
                wk.j r6 = r0.f82423a
                r6.getClass()
                r7 = 0
                int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r7 < 0) goto L70
                long r2 = r2 + r4
                r7 = r4
            L1e:
                int r9 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r9 >= 0) goto L63
                r9 = 1
                wk.D r14 = r1.S(r9)
                int r10 = r14.f82382c
                r19 = -1
                long r12 = r2 - r7
                int r9 = 8192 - r10
                r15 = r2
                long r2 = (long) r9
                long r2 = java.lang.Math.min(r12, r2)
                int r11 = (int) r2
                byte[] r9 = r14.f82380a
                int r2 = r6.b(r7, r9, r10, r11)
                r3 = -1
                if (r2 != r3) goto L55
                int r2 = r14.f82381b
                int r3 = r14.f82382c
                if (r2 != r3) goto L4e
                wk.D r2 = r14.a()
                r1.f82413a = r2
                wk.E.a(r14)
            L4e:
                int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r1 != 0) goto L65
                r7 = r19
                goto L66
            L55:
                int r3 = r14.f82382c
                int r3 = r3 + r2
                r14.f82382c = r3
                long r2 = (long) r2
                long r7 = r7 + r2
                long r9 = r1.f82414b
                long r9 = r9 + r2
                r1.f82414b = r9
                r2 = r15
                goto L1e
            L63:
                r19 = -1
            L65:
                long r7 = r7 - r4
            L66:
                int r1 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
                if (r1 == 0) goto L6f
                long r1 = r0.f82424b
                long r1 = r1 + r7
                r0.f82424b = r1
            L6f:
                return r7
            L70:
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r0 = C3.J.b(r2, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L80:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "closed"
                r0.<init>(r1)
                throw r0
        }

        @Override // wk.I
        public final wk.J q() {
                r0 = this;
                wk.J$a r0 = wk.J.f82393d
                return r0
        }
    }

    public AbstractC6720j() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            r1.f82422c = r0
            return
    }

    public abstract void a() throws java.io.IOException;

    public abstract int b(long r1, byte[] r3, int r4, int r5) throws java.io.IOException;

    public abstract long c() throws java.io.IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f82422c
            r0.lock()
            boolean r1 = r2.f82420a     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto Ld
            r0.unlock()
            return
        Ld:
            r1 = 1
            r2.f82420a = r1     // Catch: java.lang.Throwable -> L21
            int r1 = r2.f82421b     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L18
            r0.unlock()
            return
        L18:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L21
            r0.unlock()
            r2.a()
            return
        L21:
            r2 = move-exception
            r0.unlock()
            throw r2
    }

    public final long h() throws java.io.IOException {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f82422c
            r0.lock()
            boolean r1 = r2.f82420a     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            long r0 = r2.c()
            return r0
        L13:
            r2 = move-exception
            goto L1d
        L15:
            java.lang.String r2 = "closed"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L13
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L13
            throw r1     // Catch: java.lang.Throwable -> L13
        L1d:
            r0.unlock()
            throw r2
    }

    public final wk.AbstractC6720j.a i(long r3) throws java.io.IOException {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f82422c
            r0.lock()
            boolean r1 = r2.f82420a     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            int r1 = r2.f82421b     // Catch: java.lang.Throwable -> L18
            int r1 = r1 + 1
            r2.f82421b = r1     // Catch: java.lang.Throwable -> L18
            r0.unlock()
            wk.j$a r0 = new wk.j$a
            r0.<init>(r2, r3)
            return r0
        L18:
            r2 = move-exception
            goto L22
        L1a:
            java.lang.String r2 = "closed"
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L18
            throw r3     // Catch: java.lang.Throwable -> L18
        L22:
            r0.unlock()
            throw r2
    }
}
