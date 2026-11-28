package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends Re.AbstractC2002x1 {
    public static final java.util.concurrent.atomic.AtomicLong l = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Re.S0 f17490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Re.S0 f17491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.PriorityBlockingQueue<Re.P0<?>> f17492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.LinkedBlockingQueue f17493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.Q0 f17494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Re.Q0 f17495h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f17496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.Semaphore f17497k;

    static {
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = -9223372036854775808
            r0.<init>(r1)
            Re.O0.l = r0
            return
    }

    public O0(Re.R0 r2) {
            r1 = this;
            r1.<init>(r2)
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f17496j = r2
            java.util.concurrent.Semaphore r2 = new java.util.concurrent.Semaphore
            r0 = 2
            r2.<init>(r0)
            r1.f17497k = r2
            java.util.concurrent.PriorityBlockingQueue r2 = new java.util.concurrent.PriorityBlockingQueue
            r2.<init>()
            r1.f17492e = r2
            java.util.concurrent.LinkedBlockingQueue r2 = new java.util.concurrent.LinkedBlockingQueue
            r2.<init>()
            r1.f17493f = r2
            Re.Q0 r2 = new Re.Q0
            java.lang.String r0 = "Thread death: Uncaught exception on worker thread"
            r2.<init>(r1, r0)
            r1.f17494g = r2
            Re.Q0 r2 = new Re.Q0
            java.lang.String r0 = "Thread death: Uncaught exception on network thread"
            r2.<init>(r1, r0)
            r1.f17495h = r2
            return
    }

    @Override // Re.C1987u1
    public final void g() {
            r1 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            Re.S0 r1 = r1.f17490c
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Call expected from worker thread"
            r1.<init>(r0)
            throw r1
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final Re.P0 m(java.util.concurrent.Callable r3) throws java.lang.IllegalStateException {
            r2 = this;
            r2.h()
            Re.P0 r0 = new Re.P0
            r1 = 0
            r0.<init>(r2, r3, r1)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            Re.S0 r1 = r2.f17490c
            if (r3 != r1) goto L28
            java.util.concurrent.PriorityBlockingQueue<Re.P0<?>> r3 = r2.f17492e
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L24
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Callable skipped the worker queue."
            Re.o0 r2 = r2.f17994j
            r2.b(r3)
        L24:
            r0.run()
            return r0
        L28:
            r2.o(r0)
            return r0
    }

    public final <T> T n(java.util.concurrent.atomic.AtomicReference<T> r3, long r4, java.lang.String r6, java.lang.Runnable r7) {
            r2 = this;
            java.lang.String r0 = "Interrupted waiting for "
            monitor-enter(r3)
            Re.O0 r1 = r2.k()     // Catch: java.lang.Throwable -> L24
            r1.r(r7)     // Catch: java.lang.Throwable -> L24
            r3.wait(r4)     // Catch: java.lang.Throwable -> L24 java.lang.InterruptedException -> L26
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L23
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.f17994j
            java.lang.String r4 = "Timed out waiting for "
            java.lang.String r4 = r4.concat(r6)
            r2.b(r4)
        L23:
            return r3
        L24:
            r2 = move-exception
            goto L36
        L26:
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L24
            Re.o0 r2 = r2.f17994j     // Catch: java.lang.Throwable -> L24
            java.lang.String r4 = r0.concat(r6)     // Catch: java.lang.Throwable -> L24
            r2.b(r4)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            r2 = 0
            return r2
        L36:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r2
    }

    public final void o(Re.P0<?> r4) {
            r3 = this;
            java.lang.Object r0 = r3.f17496j
            monitor-enter(r0)
            java.util.concurrent.PriorityBlockingQueue<Re.P0<?>> r1 = r3.f17492e     // Catch: java.lang.Throwable -> L22
            r1.add(r4)     // Catch: java.lang.Throwable -> L22
            Re.S0 r4 = r3.f17490c     // Catch: java.lang.Throwable -> L22
            if (r4 != 0) goto L24
            Re.S0 r4 = new Re.S0     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = "Measurement Worker"
            java.util.concurrent.PriorityBlockingQueue<Re.P0<?>> r2 = r3.f17492e     // Catch: java.lang.Throwable -> L22
            r4.<init>(r3, r1, r2)     // Catch: java.lang.Throwable -> L22
            r3.f17490c = r4     // Catch: java.lang.Throwable -> L22
            Re.Q0 r1 = r3.f17494g     // Catch: java.lang.Throwable -> L22
            r4.setUncaughtExceptionHandler(r1)     // Catch: java.lang.Throwable -> L22
            Re.S0 r3 = r3.f17490c     // Catch: java.lang.Throwable -> L22
            r3.start()     // Catch: java.lang.Throwable -> L22
            goto L2d
        L22:
            r3 = move-exception
            goto L32
        L24:
            java.lang.Object r3 = r4.f17622a     // Catch: java.lang.Throwable -> L22
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L22
            java.lang.Object r4 = r4.f17622a     // Catch: java.lang.Throwable -> L2f
            r4.notifyAll()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
        L2d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            return
        L2f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            throw r4     // Catch: java.lang.Throwable -> L22
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r3
    }

    public final void p(java.lang.Runnable r4) throws java.lang.IllegalStateException {
            r3 = this;
            r3.h()
            Re.P0 r0 = new Re.P0
            r1 = 0
            java.lang.String r2 = "Task exception on network thread"
            r0.<init>(r3, r4, r1, r2)
            java.lang.Object r4 = r3.f17496j
            monitor-enter(r4)
            java.util.concurrent.LinkedBlockingQueue r1 = r3.f17493f     // Catch: java.lang.Throwable -> L2d
            r1.add(r0)     // Catch: java.lang.Throwable -> L2d
            Re.S0 r0 = r3.f17491d     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L2f
            Re.S0 r0 = new Re.S0     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "Measurement Network"
            java.util.concurrent.LinkedBlockingQueue r2 = r3.f17493f     // Catch: java.lang.Throwable -> L2d
            r0.<init>(r3, r1, r2)     // Catch: java.lang.Throwable -> L2d
            r3.f17491d = r0     // Catch: java.lang.Throwable -> L2d
            Re.Q0 r1 = r3.f17495h     // Catch: java.lang.Throwable -> L2d
            r0.setUncaughtExceptionHandler(r1)     // Catch: java.lang.Throwable -> L2d
            Re.S0 r3 = r3.f17491d     // Catch: java.lang.Throwable -> L2d
            r3.start()     // Catch: java.lang.Throwable -> L2d
            goto L38
        L2d:
            r3 = move-exception
            goto L3d
        L2f:
            java.lang.Object r3 = r0.f17622a     // Catch: java.lang.Throwable -> L2d
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r0 = r0.f17622a     // Catch: java.lang.Throwable -> L3a
            r0.notifyAll()     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
        L38:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            return
        L3a:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            throw r0     // Catch: java.lang.Throwable -> L2d
        L3d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r3
    }

    public final Re.P0 q(java.util.concurrent.Callable r3) throws java.lang.IllegalStateException {
            r2 = this;
            r2.h()
            Re.P0 r0 = new Re.P0
            r1 = 1
            r0.<init>(r2, r3, r1)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            Re.S0 r1 = r2.f17490c
            if (r3 != r1) goto L15
            r0.run()
            return r0
        L15:
            r2.o(r0)
            return r0
    }

    public final void r(java.lang.Runnable r4) throws java.lang.IllegalStateException {
            r3 = this;
            r3.h()
            p283ne.C5538m.h(r4)
            Re.P0 r0 = new Re.P0
            r1 = 0
            java.lang.String r2 = "Task exception on worker thread"
            r0.<init>(r3, r4, r1, r2)
            r3.o(r0)
            return
    }

    public final void s(java.lang.Runnable r4) throws java.lang.IllegalStateException {
            r3 = this;
            r3.h()
            Re.P0 r0 = new Re.P0
            r1 = 1
            java.lang.String r2 = "Task exception on worker thread"
            r0.<init>(r3, r4, r1, r2)
            r3.o(r0)
            return
    }

    public final boolean t() {
            r1 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            Re.S0 r1 = r1.f17490c
            if (r0 != r1) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public final void u() {
            r1 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            Re.S0 r1 = r1.f17491d
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Call expected from network thread"
            r1.<init>(r0)
            throw r1
    }
}
