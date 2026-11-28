package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class m3 implements com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f54138d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.logging.Logger f54139e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.AbstractC4773i0 f54140f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Object f54141g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.Object f54142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.C4841z1 f54143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.l3 f54144c;

    static {
            java.lang.String r0 = "b"
            java.lang.String r1 = "a"
            java.lang.Class<com.google.android.gms.internal.play_billing.l3> r2 = com.google.android.gms.internal.play_billing.l3.class
            java.lang.String r3 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r4 = "false"
            java.lang.String r3 = java.lang.System.getProperty(r3, r4)
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            com.google.android.gms.internal.play_billing.m3.f54138d = r3
            java.lang.Class<com.google.android.gms.internal.play_billing.m3> r3 = com.google.android.gms.internal.play_billing.m3.class
            java.lang.String r4 = r3.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            com.google.android.gms.internal.play_billing.m3.f54139e = r4
            com.google.android.gms.internal.play_billing.m2 r5 = new com.google.android.gms.internal.play_billing.m2     // Catch: java.lang.Throwable -> L44
            java.lang.Class<java.lang.Thread> r4 = java.lang.Thread.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r4, r1)     // Catch: java.lang.Throwable -> L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r2, r0)     // Catch: java.lang.Throwable -> L44
            java.lang.String r4 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r4)     // Catch: java.lang.Throwable -> L44
            java.lang.Class<com.google.android.gms.internal.play_billing.z1> r2 = com.google.android.gms.internal.play_billing.C4841z1.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r0)     // Catch: java.lang.Throwable -> L44
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r0, r1)     // Catch: java.lang.Throwable -> L44
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L44
            r0 = 0
        L42:
            r11 = r0
            goto L4b
        L44:
            r0 = move-exception
            com.google.android.gms.internal.play_billing.a3 r5 = new com.google.android.gms.internal.play_billing.a3
            r5.<init>()
            goto L42
        L4b:
            com.google.android.gms.internal.play_billing.m3.f54140f = r5
            if (r11 == 0) goto L5c
            java.util.logging.Logger r6 = com.google.android.gms.internal.play_billing.m3.f54139e
            java.util.logging.Level r7 = java.util.logging.Level.SEVERE
            java.lang.String r10 = "SafeAtomicHelper is broken!"
            java.lang.String r8 = "com.android.billingclient.util.concurrent.AbstractResolvableFuture"
            java.lang.String r9 = "<clinit>"
            r6.logp(r7, r8, r9, r10, r11)
        L5c:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.internal.play_billing.m3.f54141g = r0
            return
    }

    public m3() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void b(com.google.android.gms.internal.play_billing.m3 r4) {
        L0:
            com.google.android.gms.internal.play_billing.l3 r0 = r4.f54144c
            com.google.android.gms.internal.play_billing.i0 r1 = com.google.android.gms.internal.play_billing.m3.f54140f
            com.google.android.gms.internal.play_billing.l3 r2 = com.google.android.gms.internal.play_billing.l3.f54128c
            boolean r2 = r1.e(r4, r0, r2)
            if (r2 == 0) goto L0
        Lc:
            r2 = 0
            if (r0 != 0) goto L3b
        Lf:
            com.google.android.gms.internal.play_billing.z1 r0 = r4.f54143b
            com.google.android.gms.internal.play_billing.z1 r3 = com.google.android.gms.internal.play_billing.C4841z1.f54183d
            boolean r3 = r1.c(r4, r0, r3)
            if (r3 == 0) goto Lf
            r4 = r2
        L1a:
            if (r0 == 0) goto L23
            com.google.android.gms.internal.play_billing.z1 r1 = r0.f54186c
            r0.f54186c = r4
            r4 = r0
            r0 = r1
            goto L1a
        L23:
            if (r4 == 0) goto L3a
            java.lang.Runnable r0 = r4.f54184a
            com.google.android.gms.internal.play_billing.z1 r1 = r4.f54186c
            boolean r3 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            if (r3 != 0) goto L34
            java.util.concurrent.Executor r4 = r4.f54185b
            d(r0, r4)
            r4 = r1
            goto L23
        L34:
            com.google.android.gms.internal.play_billing.G2 r0 = (com.google.android.gms.internal.play_billing.G2) r0
            r0.getClass()
            throw r2
        L3a:
            return
        L3b:
            java.lang.Thread r3 = r0.f54129a
            if (r3 == 0) goto L44
            r0.f54129a = r2
            java.util.concurrent.locks.LockSupport.unpark(r3)
        L44:
            com.google.android.gms.internal.play_billing.l3 r0 = r0.f54130b
            goto Lc
    }

    public static void d(java.lang.Runnable r6, java.util.concurrent.Executor r7) {
            r7.execute(r6)     // Catch: java.lang.RuntimeException -> L4
            return
        L4:
            r0 = move-exception
            r5 = r0
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "RuntimeException while executing runnable "
            java.lang.String r2 = " with executor "
            java.lang.String r4 = J4.C1480w1.d(r0, r6, r2, r7)
            java.lang.String r2 = "com.android.billingclient.util.concurrent.AbstractResolvableFuture"
            java.lang.String r3 = "executeListener"
            java.util.logging.Logger r0 = com.google.android.gms.internal.play_billing.m3.f54139e
            r0.logp(r1, r2, r3, r4, r5)
            return
    }

    public static final java.lang.Object f(java.lang.Object r2) throws java.util.concurrent.ExecutionException {
            boolean r0 = r2 instanceof com.google.android.gms.internal.play_billing.C4820u0
            if (r0 != 0) goto L18
            boolean r0 = r2 instanceof com.google.android.gms.internal.play_billing.C4742a1
            if (r0 != 0) goto Le
            java.lang.Object r0 = com.google.android.gms.internal.play_billing.m3.f54141g
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            com.google.android.gms.internal.play_billing.a1 r2 = (com.google.android.gms.internal.play_billing.C4742a1) r2
            java.lang.Throwable r2 = r2.f54076a
            r0.<init>(r2)
            throw r0
        L18:
            com.google.android.gms.internal.play_billing.u0 r2 = (com.google.android.gms.internal.play_billing.C4820u0) r2
            java.util.concurrent.CancellationException r2 = r2.f54173a
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            r0.initCause(r2)
            throw r0
    }

    public java.lang.String a() {
            r3 = this;
            java.lang.Object r0 = r3.f54142a
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            if (r1 == 0) goto Le
            com.google.android.gms.internal.play_billing.G2 r0 = (com.google.android.gms.internal.play_billing.G2) r0
            r0.getClass()
            java.lang.String r3 = "setFuture=[null]"
            return r3
        Le:
            boolean r0 = r3 instanceof java.util.concurrent.ScheduledFuture
            if (r0 == 0) goto L2e
            java.util.concurrent.ScheduledFuture r3 = (java.util.concurrent.ScheduledFuture) r3
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r3.getDelay(r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = "remaining delay=["
            r3.<init>(r2)
            r3.append(r0)
            java.lang.String r0 = " ms]"
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
        L2e:
            r3 = 0
            return r3
    }

    public final void c(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            r1 = 0
        L3:
            java.lang.Object r2 = r3.get()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            if (r1 == 0) goto L15
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
            r1.interrupt()     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
            goto L15
        L11:
            r3 = move-exception
            goto L35
        L13:
            r3 = move-exception
            goto L4d
        L15:
            java.lang.String r1 = "SUCCESS, result=["
            r4.append(r1)     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
            if (r2 != r3) goto L1f
            java.lang.String r3 = "this future"
            goto L23
        L1f:
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
        L23:
            r4.append(r3)     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
            return
        L2a:
            r3 = move-exception
            if (r1 == 0) goto L34
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
            r1.interrupt()     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
        L34:
            throw r3     // Catch: java.lang.RuntimeException -> L11 java.util.concurrent.ExecutionException -> L13 java.util.concurrent.CancellationException -> L47
        L35:
            java.lang.String r0 = "UNKNOWN, cause=["
            r4.append(r0)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = " thrown from get()]"
            r4.append(r3)
            return
        L47:
            java.lang.String r3 = "CANCELLED"
            r4.append(r3)
            return
        L4d:
            java.lang.String r1 = "FAILURE, cause=["
            r4.append(r1)
            java.lang.Throwable r3 = r3.getCause()
            r4.append(r3)
            r4.append(r0)
            return
        L5d:
            r1 = 1
            goto L3
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r6) {
            r5 = this;
            java.lang.Object r0 = r5.f54142a
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            r2 = 1
            r3 = 0
            if (r0 != 0) goto La
            r4 = r2
            goto Lb
        La:
            r4 = r3
        Lb:
            r1 = r1 | r4
            if (r1 == 0) goto L43
            boolean r1 = com.google.android.gms.internal.play_billing.m3.f54138d
            if (r1 == 0) goto L1f
            com.google.android.gms.internal.play_billing.u0 r6 = new com.google.android.gms.internal.play_billing.u0
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r4 = "Future.cancel() was called."
            r1.<init>(r4)
            r6.<init>(r1)
            goto L26
        L1f:
            if (r6 == 0) goto L24
            com.google.android.gms.internal.play_billing.u0 r6 = com.google.android.gms.internal.play_billing.C4820u0.f54171b
            goto L26
        L24:
            com.google.android.gms.internal.play_billing.u0 r6 = com.google.android.gms.internal.play_billing.C4820u0.f54172c
        L26:
            com.google.android.gms.internal.play_billing.i0 r1 = com.google.android.gms.internal.play_billing.m3.f54140f
            boolean r1 = r1.d(r5, r0, r6)
            if (r1 == 0) goto L3d
            b(r5)
            boolean r5 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            if (r5 != 0) goto L36
            return r2
        L36:
            com.google.android.gms.internal.play_billing.G2 r0 = (com.google.android.gms.internal.play_billing.G2) r0
            r0.getClass()
            r5 = 0
            throw r5
        L3d:
            java.lang.Object r0 = r5.f54142a
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            if (r1 != 0) goto L26
        L43:
            return r3
    }

    public final void e(com.google.android.gms.internal.play_billing.l3 r5) {
            r4 = this;
            r0 = 0
            r5.f54129a = r0
        L3:
            com.google.android.gms.internal.play_billing.l3 r5 = r4.f54144c
            com.google.android.gms.internal.play_billing.l3 r1 = com.google.android.gms.internal.play_billing.l3.f54128c
            if (r5 == r1) goto L28
            r1 = r0
        La:
            if (r5 == 0) goto L28
            com.google.android.gms.internal.play_billing.l3 r2 = r5.f54130b
            java.lang.Thread r3 = r5.f54129a
            if (r3 == 0) goto L14
            r1 = r5
            goto L26
        L14:
            if (r1 == 0) goto L1d
            r1.f54130b = r2
            java.lang.Thread r5 = r1.f54129a
            if (r5 != 0) goto L26
            goto L3
        L1d:
            com.google.android.gms.internal.play_billing.i0 r3 = com.google.android.gms.internal.play_billing.m3.f54140f
            boolean r5 = r3.e(r4, r5, r2)
            if (r5 != 0) goto L26
            goto L3
        L26:
            r5 = r2
            goto La
        L28:
            return
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L5f
            java.lang.Object r0 = r6.f54142a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = r2
            goto Lf
        Le:
            r3 = r1
        Lf:
            boolean r4 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            r4 = r4 ^ r2
            r3 = r3 & r4
            if (r3 == 0) goto L1a
            java.lang.Object r6 = f(r0)
            return r6
        L1a:
            com.google.android.gms.internal.play_billing.l3 r0 = r6.f54144c
            com.google.android.gms.internal.play_billing.l3 r3 = com.google.android.gms.internal.play_billing.l3.f54128c
            if (r0 == r3) goto L58
            com.google.android.gms.internal.play_billing.l3 r4 = new com.google.android.gms.internal.play_billing.l3
            r4.<init>()
        L25:
            com.google.android.gms.internal.play_billing.i0 r5 = com.google.android.gms.internal.play_billing.m3.f54140f
            r5.a(r4, r0)
            boolean r0 = r5.e(r6, r0, r4)
            if (r0 == 0) goto L54
        L30:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r6.f54142a
            if (r0 == 0) goto L3f
            r3 = r2
            goto L40
        L3f:
            r3 = r1
        L40:
            boolean r5 = r0 instanceof com.google.android.gms.internal.play_billing.G2
            r5 = r5 ^ r2
            r3 = r3 & r5
            if (r3 == 0) goto L30
            java.lang.Object r6 = f(r0)
            return r6
        L4b:
            r6.e(r4)
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
        L54:
            com.google.android.gms.internal.play_billing.l3 r0 = r6.f54144c
            if (r0 != r3) goto L25
        L58:
            java.lang.Object r6 = r6.f54142a
            java.lang.Object r6 = f(r6)
            return r6
        L5f:
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L167
            java.lang.Object r6 = r0.f54142a
            r8 = 1
            if (r6 == 0) goto L17
            r9 = r8
            goto L18
        L17:
            r9 = 0
        L18:
            boolean r10 = r6 instanceof com.google.android.gms.internal.play_billing.G2
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L23
            java.lang.Object r0 = f(r6)
            return r0
        L23:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L2f
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L30
        L2f:
            r11 = r9
        L30:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L8d
            com.google.android.gms.internal.play_billing.l3 r6 = r0.f54144c
            com.google.android.gms.internal.play_billing.l3 r15 = com.google.android.gms.internal.play_billing.l3.f54128c
            if (r6 == r15) goto L86
            com.google.android.gms.internal.play_billing.l3 r7 = new com.google.android.gms.internal.play_billing.l3
            r7.<init>()
            r16 = r8
        L43:
            com.google.android.gms.internal.play_billing.i0 r8 = com.google.android.gms.internal.play_billing.m3.f54140f
            r8.a(r7, r6)
            boolean r6 = r8.e(r0, r6, r7)
            if (r6 == 0) goto L82
        L4e:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L79
            java.lang.Object r4 = r0.f54142a
            if (r4 == 0) goto L5e
            r5 = r16
            goto L5f
        L5e:
            r5 = 0
        L5f:
            boolean r6 = r4 instanceof com.google.android.gms.internal.play_billing.G2
            r6 = r6 ^ 1
            r5 = r5 & r6
            if (r5 == 0) goto L6b
            java.lang.Object r0 = f(r4)
            return r0
        L6b:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L4e
            r0.e(r7)
            goto L8f
        L79:
            r0.e(r7)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L82:
            com.google.android.gms.internal.play_billing.l3 r6 = r0.f54144c
            if (r6 != r15) goto L43
        L86:
            java.lang.Object r0 = r0.f54142a
            java.lang.Object r0 = f(r0)
            return r0
        L8d:
            r16 = r8
        L8f:
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto Lba
            java.lang.Object r4 = r0.f54142a
            if (r4 == 0) goto L9a
            r5 = r16
            goto L9b
        L9a:
            r5 = 0
        L9b:
            boolean r6 = r4 instanceof com.google.android.gms.internal.play_billing.G2
            r6 = r6 ^ 1
            r5 = r5 & r6
            if (r5 == 0) goto La7
            java.lang.Object r0 = f(r4)
            return r0
        La7:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto Lb4
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L8f
        Lb4:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        Lba:
            java.lang.String r6 = r0.toString()
            java.lang.String r7 = r3.toString()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r11 = r3.toString()
            java.lang.String r8 = r11.toLowerCase(r8)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Waited "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r1 = " "
            r11.append(r1)
            r11.append(r8)
            java.lang.String r2 = r11.toString()
            long r11 = r4 + r13
            int r8 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r8 >= 0) goto L149
            java.lang.String r8 = " (plus "
            java.lang.String r2 = r2.concat(r8)
            long r4 = -r4
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r11 = r3.convert(r4, r8)
            long r17 = r3.toNanos(r11)
            long r4 = r4 - r17
            int r3 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r3 == 0) goto L10a
            int r8 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r8 <= 0) goto L108
            goto L10a
        L108:
            r16 = 0
        L10a:
            if (r3 <= 0) goto L12d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r11)
            r3.append(r1)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            if (r16 == 0) goto L129
            java.lang.String r3 = ","
            java.lang.String r2 = r2.concat(r3)
        L129:
            java.lang.String r2 = r2.concat(r1)
        L12d:
            if (r16 == 0) goto L143
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = " nanoseconds "
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L143:
            java.lang.String r1 = "delay)"
            java.lang.String r2 = r2.concat(r1)
        L149:
            boolean r0 = r0.isDone()
            if (r0 == 0) goto L15b
            java.lang.String r0 = " but future completed as timeout expired"
            java.lang.String r0 = r2.concat(r0)
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            r1.<init>(r0)
            throw r1
        L15b:
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            java.lang.String r1 = " for "
            java.lang.String r1 = J3.C1334e.a(r2, r1, r6)
            r0.<init>(r1)
            throw r0
        L167:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            java.lang.Object r0 = r0.f54142a
            boolean r0 = r0 instanceof com.google.android.gms.internal.play_billing.C4820u0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r2 = this;
            java.lang.Object r2 = r2.f54142a
            boolean r0 = r2 instanceof com.google.android.gms.internal.play_billing.G2
            r1 = 1
            if (r2 == 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = 0
        La:
            r0 = r0 ^ r1
            r2 = r2 & r0
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(java.lang.Runnable r5, java.util.concurrent.Executor r6) {
            r4 = this;
            r6.getClass()
            com.google.android.gms.internal.play_billing.z1 r0 = r4.f54143b
            com.google.android.gms.internal.play_billing.z1 r1 = com.google.android.gms.internal.play_billing.C4841z1.f54183d
            if (r0 == r1) goto L1d
            com.google.android.gms.internal.play_billing.z1 r2 = new com.google.android.gms.internal.play_billing.z1
            r2.<init>(r5, r6)
        Le:
            r2.f54186c = r0
            com.google.android.gms.internal.play_billing.i0 r3 = com.google.android.gms.internal.play_billing.m3.f54140f
            boolean r0 = r3.c(r4, r0, r2)
            if (r0 == 0) goto L19
            return
        L19:
            com.google.android.gms.internal.play_billing.z1 r0 = r4.f54143b
            if (r0 != r1) goto Le
        L1d:
            d(r5, r6)
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r4.f54142a
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.C4820u0
            java.lang.String r2 = "]"
            if (r1 == 0) goto L1f
            java.lang.String r4 = "CANCELLED"
            r0.append(r4)
            goto L5a
        L1f:
            boolean r1 = r4.isDone()
            if (r1 == 0) goto L29
            r4.c(r0)
            goto L5a
        L29:
            java.lang.String r1 = r4.a()     // Catch: java.lang.RuntimeException -> L2e
            goto L3d
        L2e:
            r1 = move-exception
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "Exception thrown from implementation: "
            java.lang.String r1 = r3.concat(r1)
        L3d:
            if (r1 == 0) goto L4b
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L4b
            java.lang.String r4 = "PENDING, info=["
            T1.a.a(r0, r4, r1, r2)
            goto L5a
        L4b:
            boolean r1 = r4.isDone()
            if (r1 == 0) goto L55
            r4.c(r0)
            goto L5a
        L55:
            java.lang.String r4 = "PENDING"
            r0.append(r4)
        L5a:
            r0.append(r2)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
