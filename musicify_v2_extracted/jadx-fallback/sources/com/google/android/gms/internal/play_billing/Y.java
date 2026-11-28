package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y<V> extends com.google.android.gms.internal.play_billing.AbstractC4757e0<V> {
    public Y() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.Object c(java.lang.Object r2) throws java.util.concurrent.ExecutionException {
            boolean r0 = r2 instanceof com.google.android.gms.internal.play_billing.T
            if (r0 != 0) goto L18
            boolean r0 = r2 instanceof com.google.android.gms.internal.play_billing.V
            if (r0 != 0) goto Le
            java.lang.Object r0 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54093d
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            com.google.android.gms.internal.play_billing.V r2 = (com.google.android.gms.internal.play_billing.V) r2
            java.lang.Throwable r2 = r2.f54043a
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            r0.<init>(r2)
            throw r0
        L18:
            com.google.android.gms.internal.play_billing.T r2 = (com.google.android.gms.internal.play_billing.T) r2
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            java.lang.RuntimeException r2 = r2.f54034b
            r0.initCause(r2)
            throw r0
    }

    public static boolean f(java.lang.Object r0) {
            boolean r0 = r0 instanceof com.google.android.gms.internal.play_billing.U
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static java.lang.Object g(com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 r6) {
            java.lang.String r0 = "get() did not throw CancellationException, despite reporting isCancelled() == true: "
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.X
            r2 = 0
            if (r1 == 0) goto L27
            com.google.android.gms.internal.play_billing.Y r6 = (com.google.android.gms.internal.play_billing.Y) r6
            java.lang.Object r6 = r6.f54097a
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.T
            if (r0 == 0) goto L23
            r0 = r6
            com.google.android.gms.internal.play_billing.T r0 = (com.google.android.gms.internal.play_billing.T) r0
            boolean r1 = r0.f54033a
            if (r1 == 0) goto L23
            java.lang.RuntimeException r6 = r0.f54034b
            if (r6 == 0) goto L21
            com.google.android.gms.internal.play_billing.T r0 = new com.google.android.gms.internal.play_billing.T
            r0.<init>(r2, r6)
            r6 = r0
            goto L23
        L21:
            com.google.android.gms.internal.play_billing.T r6 = com.google.android.gms.internal.play_billing.T.f54032d
        L23:
            java.util.Objects.requireNonNull(r6)
            return r6
        L27:
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.AbstractC4816t0
            if (r1 == 0) goto L3b
            r1 = r6
            com.google.android.gms.internal.play_billing.t0 r1 = (com.google.android.gms.internal.play_billing.AbstractC4816t0) r1
            java.lang.Throwable r1 = r1.a()
            if (r1 != 0) goto L35
            goto L3b
        L35:
            com.google.android.gms.internal.play_billing.V r6 = new com.google.android.gms.internal.play_billing.V
            r6.<init>(r1)
            return r6
        L3b:
            boolean r1 = r6.isCancelled()
            boolean r3 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54095f
            r3 = r3 ^ 1
            r3 = r3 & r1
            if (r3 == 0) goto L4c
            com.google.android.gms.internal.play_billing.T r6 = com.google.android.gms.internal.play_billing.T.f54032d
            java.util.Objects.requireNonNull(r6)
            return r6
        L4c:
            java.lang.Object r3 = h(r6)     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            if (r1 == 0) goto L69
            com.google.android.gms.internal.play_billing.T r3 = new com.google.android.gms.internal.play_billing.T     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            java.lang.String r5 = r0.concat(r5)     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            r4.<init>(r5)     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            r3.<init>(r2, r4)     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            return r3
        L65:
            r0 = move-exception
            goto L77
        L67:
            r3 = move-exception
            goto L94
        L69:
            if (r3 != 0) goto L70
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54093d     // Catch: java.util.concurrent.CancellationException -> L65 java.util.concurrent.ExecutionException -> L67 java.lang.Throwable -> L6e
            return r6
        L6e:
            r6 = move-exception
            goto L71
        L70:
            return r3
        L71:
            com.google.android.gms.internal.play_billing.V r0 = new com.google.android.gms.internal.play_billing.V
            r0.<init>(r6)
            return r0
        L77:
            if (r1 != 0) goto L8e
            com.google.android.gms.internal.play_billing.V r1 = new com.google.android.gms.internal.play_billing.V
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r3 = "get() threw CancellationException, despite reporting isCancelled() == false: "
            java.lang.String r6 = r3.concat(r6)
            r2.<init>(r6, r0)
            r1.<init>(r2)
            return r1
        L8e:
            com.google.android.gms.internal.play_billing.T r6 = new com.google.android.gms.internal.play_billing.T
            r6.<init>(r2, r0)
            return r6
        L94:
            if (r1 == 0) goto La9
            com.google.android.gms.internal.play_billing.T r1 = new com.google.android.gms.internal.play_billing.T
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = r0.concat(r6)
            r4.<init>(r6, r3)
            r1.<init>(r2, r4)
            return r1
        La9:
            com.google.android.gms.internal.play_billing.V r6 = new com.google.android.gms.internal.play_billing.V
            java.lang.Throwable r0 = r3.getCause()
            r6.<init>(r0)
            return r6
    }

    public static java.lang.Object h(com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 r1) throws java.util.concurrent.ExecutionException {
            r0 = 0
        L1:
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L1b
            if (r0 == 0) goto Le
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        Le:
            return r1
        Lf:
            r1 = move-exception
            if (r0 != 0) goto L13
            goto L1a
        L13:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L1a:
            throw r1
        L1b:
            r0 = 1
            goto L1
    }

    public static void j(com.google.android.gms.internal.play_billing.Y r6) {
            r0 = 0
            r1 = r0
        L2:
            r6.getClass()
            com.google.android.gms.internal.play_billing.Z r2 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            com.google.android.gms.internal.play_billing.d0 r2 = r2.b(r6)
        Lb:
            if (r2 == 0) goto L19
            java.lang.Thread r3 = r2.f54090a
            if (r3 == 0) goto L16
            r2.f54090a = r0
            java.util.concurrent.locks.LockSupport.unpark(r3)
        L16:
            com.google.android.gms.internal.play_billing.d0 r2 = r2.f54091b
            goto Lb
        L19:
            r6.e()
            com.google.android.gms.internal.play_billing.W r2 = com.google.android.gms.internal.play_billing.W.f54044d
            com.google.android.gms.internal.play_billing.Z r3 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            com.google.android.gms.internal.play_billing.W r6 = r3.a(r6, r2)
            r5 = r1
            r1 = r6
            r6 = r5
        L27:
            if (r1 == 0) goto L30
            com.google.android.gms.internal.play_billing.W r2 = r1.f54047c
            r1.f54047c = r6
            r6 = r1
            r1 = r2
            goto L27
        L30:
            if (r6 == 0) goto L5f
            java.lang.Runnable r1 = r6.f54045a
            com.google.android.gms.internal.play_billing.W r2 = r6.f54047c
            java.util.Objects.requireNonNull(r1)
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.U
            if (r3 == 0) goto L55
            com.google.android.gms.internal.play_billing.U r1 = (com.google.android.gms.internal.play_billing.U) r1
            com.google.android.gms.internal.play_billing.Y<V> r6 = r1.f54037a
            java.lang.Object r3 = r6.f54097a
            if (r3 != r1) goto L5d
            com.google.android.gms.internal.play_billing.p0<? extends V> r3 = r1.f54038b
            java.lang.Object r3 = g(r3)
            com.google.android.gms.internal.play_billing.Z r4 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r1 = r4.f(r6, r1, r3)
            if (r1 == 0) goto L5d
            r1 = r2
            goto L2
        L55:
            java.util.concurrent.Executor r6 = r6.f54046b
            java.util.Objects.requireNonNull(r6)
            k(r1, r6)
        L5d:
            r6 = r2
            goto L30
        L5f:
            return
    }

    public static void k(java.lang.Runnable r6, java.util.concurrent.Executor r7) {
            r7.execute(r6)     // Catch: java.lang.Exception -> L4
            return
        L4:
            r0 = move-exception
            r5 = r0
            com.google.android.gms.internal.play_billing.o0 r0 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54094e
            java.util.logging.Logger r0 = r0.a()
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r2 = "RuntimeException while executing runnable "
            java.lang.String r3 = " with executor "
            java.lang.String r4 = J4.C1480w1.d(r2, r6, r3, r7)
            java.lang.String r2 = "com.google.common.util.concurrent.AbstractFuture"
            java.lang.String r3 = "executeListener"
            r0.logp(r1, r2, r3, r4, r5)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4816t0
    public final java.lang.Throwable a() {
            r1 = this;
            boolean r0 = r1 instanceof com.google.android.gms.internal.play_billing.X
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.f54097a
            boolean r0 = r1 instanceof com.google.android.gms.internal.play_billing.V
            if (r0 == 0) goto Lf
            com.google.android.gms.internal.play_billing.V r1 = (com.google.android.gms.internal.play_billing.V) r1
            java.lang.Throwable r1 = r1.f54043a
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r7) {
            r6 = this;
            java.lang.Object r0 = r6.f54097a
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.U
            r2 = 0
            r3 = 1
            if (r0 != 0) goto La
            r4 = r3
            goto Lb
        La:
            r4 = r2
        Lb:
            r1 = r1 | r4
            if (r1 == 0) goto L5e
            boolean r1 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54095f
            if (r1 == 0) goto L1f
            com.google.android.gms.internal.play_billing.T r1 = new com.google.android.gms.internal.play_billing.T
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r1.<init>(r7, r4)
            goto L29
        L1f:
            if (r7 == 0) goto L24
            com.google.android.gms.internal.play_billing.T r1 = com.google.android.gms.internal.play_billing.T.f54031c
            goto L26
        L24:
            com.google.android.gms.internal.play_billing.T r1 = com.google.android.gms.internal.play_billing.T.f54032d
        L26:
            java.util.Objects.requireNonNull(r1)
        L29:
            r4 = r2
        L2a:
            com.google.android.gms.internal.play_billing.Z r5 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r5 = r5.f(r6, r0, r1)
            if (r5 == 0) goto L55
            j(r6)
            boolean r6 = r0 instanceof com.google.android.gms.internal.play_billing.U
            if (r6 == 0) goto L54
            com.google.android.gms.internal.play_billing.U r0 = (com.google.android.gms.internal.play_billing.U) r0
            com.google.android.gms.internal.play_billing.p0<? extends V> r6 = r0.f54038b
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.X
            if (r0 == 0) goto L51
            com.google.android.gms.internal.play_billing.Y r6 = (com.google.android.gms.internal.play_billing.Y) r6
            java.lang.Object r0 = r6.f54097a
            if (r0 != 0) goto L49
            r4 = r3
            goto L4a
        L49:
            r4 = r2
        L4a:
            boolean r5 = r0 instanceof com.google.android.gms.internal.play_billing.U
            r4 = r4 | r5
            if (r4 == 0) goto L54
            r4 = r3
            goto L2a
        L51:
            r6.cancel(r7)
        L54:
            return r3
        L55:
            java.lang.Object r0 = r6.f54097a
            boolean r5 = f(r0)
            if (r5 == 0) goto L2a
            return r4
        L5e:
            return r2
    }

    public java.lang.String d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void e() {
            r0 = this;
            return
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L64
            java.lang.Object r0 = r6.f54097a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = r2
            goto Lf
        Le:
            r3 = r1
        Lf:
            boolean r4 = f(r0)
            r3 = r3 & r4
            if (r3 == 0) goto L1b
            java.lang.Object r6 = c(r0)
            return r6
        L1b:
            com.google.android.gms.internal.play_billing.d0 r0 = r6.f54099c
            com.google.android.gms.internal.play_billing.d0 r3 = com.google.android.gms.internal.play_billing.C4753d0.f54089c
            if (r0 == r3) goto L5a
            com.google.android.gms.internal.play_billing.d0 r4 = new com.google.android.gms.internal.play_billing.d0
            r4.<init>()
        L26:
            com.google.android.gms.internal.play_billing.Z r5 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            r5.c(r4, r0)
            boolean r0 = r5.g(r6, r0, r4)
            if (r0 == 0) goto L56
        L31:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4d
            java.lang.Object r0 = r6.f54097a
            if (r0 == 0) goto L40
            r3 = r2
            goto L41
        L40:
            r3 = r1
        L41:
            boolean r5 = f(r0)
            r3 = r3 & r5
            if (r3 == 0) goto L31
            java.lang.Object r6 = c(r0)
            return r6
        L4d:
            r6.b(r4)
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
        L56:
            com.google.android.gms.internal.play_billing.d0 r0 = r6.f54099c
            if (r0 != r3) goto L26
        L5a:
            java.lang.Object r6 = r6.f54097a
            java.util.Objects.requireNonNull(r6)
            java.lang.Object r6 = c(r6)
            return r6
        L64:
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
            if (r6 != 0) goto L178
            java.lang.Object r6 = r0.f54097a
            if (r6 == 0) goto L16
            r9 = 1
            goto L17
        L16:
            r9 = 0
        L17:
            boolean r10 = f(r6)
            r9 = r9 & r10
            if (r9 == 0) goto L23
            java.lang.Object r0 = c(r6)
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
            if (r6 < 0) goto L9e
            com.google.android.gms.internal.play_billing.d0 r6 = r0.f54099c
            com.google.android.gms.internal.play_billing.d0 r15 = com.google.android.gms.internal.play_billing.C4753d0.f54089c
            if (r6 == r15) goto L94
            com.google.android.gms.internal.play_billing.d0 r7 = new com.google.android.gms.internal.play_billing.d0
            r7.<init>()
        L41:
            com.google.android.gms.internal.play_billing.Z r8 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            r8.c(r7, r6)
            boolean r6 = r8.g(r0, r6, r7)
            if (r6 == 0) goto L8a
            r17 = r9
        L4e:
            r9 = 2147483647999999999(0x1dcd64ffffffffff, double:3.98785104510193E-165)
            long r4 = java.lang.Math.min(r4, r9)
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L81
            java.lang.Object r4 = r0.f54097a
            if (r4 == 0) goto L66
            r5 = 1
            goto L67
        L66:
            r5 = 0
        L67:
            boolean r6 = f(r4)
            r5 = r5 & r6
            if (r5 == 0) goto L73
            java.lang.Object r0 = c(r4)
            return r0
        L73:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L4e
            r0.b(r7)
            goto La0
        L81:
            r0.b(r7)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L8a:
            r17 = r9
            com.google.android.gms.internal.play_billing.d0 r6 = r0.f54099c
            if (r6 != r15) goto L91
            goto L94
        L91:
            r9 = r17
            goto L41
        L94:
            java.lang.Object r0 = r0.f54097a
            java.util.Objects.requireNonNull(r0)
            java.lang.Object r0 = c(r0)
            return r0
        L9e:
            r17 = r9
        La0:
            int r6 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r6 <= 0) goto Lca
            java.lang.Object r4 = r0.f54097a
            if (r4 == 0) goto Laa
            r5 = 1
            goto Lab
        Laa:
            r5 = 0
        Lab:
            boolean r6 = f(r4)
            r5 = r5 & r6
            if (r5 == 0) goto Lb7
            java.lang.Object r0 = c(r4)
            return r0
        Lb7:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto Lc4
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto La0
        Lc4:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        Lca:
            java.lang.String r6 = r0.toString()
            java.lang.String r7 = r3.toString()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r9 = r3.toString()
            java.lang.String r8 = r9.toLowerCase(r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Waited "
            r9.<init>(r10)
            r9.append(r1)
            java.lang.String r1 = " "
            r9.append(r1)
            r9.append(r8)
            java.lang.String r2 = r9.toString()
            long r8 = r4 + r13
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r8 >= 0) goto L15a
            java.lang.String r8 = " (plus "
            java.lang.String r2 = r2.concat(r8)
            long r4 = -r4
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = r3.convert(r4, r8)
            long r10 = r3.toNanos(r8)
            long r4 = r4 - r10
            int r3 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r3 == 0) goto L116
            int r10 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r10 <= 0) goto L119
        L116:
            r16 = 1
            goto L11b
        L119:
            r16 = 0
        L11b:
            if (r3 <= 0) goto L13e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r8)
            r3.append(r1)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            if (r16 == 0) goto L13a
            java.lang.String r3 = ","
            java.lang.String r2 = r2.concat(r3)
        L13a:
            java.lang.String r2 = r2.concat(r1)
        L13e:
            if (r16 == 0) goto L154
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = " nanoseconds "
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L154:
            java.lang.String r1 = "delay)"
            java.lang.String r2 = r2.concat(r1)
        L15a:
            boolean r0 = r0.isDone()
            if (r0 == 0) goto L16c
            java.lang.String r0 = " but future completed as timeout expired"
            java.lang.String r0 = r2.concat(r0)
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            r1.<init>(r0)
            throw r1
        L16c:
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            java.lang.String r1 = " for "
            java.lang.String r1 = J3.C1334e.a(r2, r1, r6)
            r0.<init>(r1)
            throw r0
        L178:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    public final void i(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            java.lang.Object r1 = h(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            java.lang.String r2 = "SUCCESS, result=["
            r4.append(r2)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            if (r1 != 0) goto L17
            java.lang.String r3 = "null"
            r4.append(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            goto L3a
        L13:
            r3 = move-exception
            goto L3e
        L15:
            r3 = move-exception
            goto L56
        L17:
            if (r1 != r3) goto L1f
            java.lang.String r3 = "this future"
            r4.append(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            goto L3a
        L1f:
            java.lang.Class r3 = r1.getClass()     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            r4.append(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            java.lang.String r3 = "@"
            r4.append(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            int r3 = java.lang.System.identityHashCode(r1)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            java.lang.String r3 = java.lang.Integer.toHexString(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            r4.append(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
        L3a:
            r4.append(r0)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
            return
        L3e:
            java.lang.String r0 = "UNKNOWN, cause=["
            r4.append(r0)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = " thrown from get()]"
            r4.append(r3)
            return
        L50:
            java.lang.String r3 = "CANCELLED"
            r4.append(r3)
            return
        L56:
            java.lang.String r1 = "FAILURE, cause=["
            r4.append(r1)
            java.lang.Throwable r3 = r3.getCause()
            r4.append(r3)
            r4.append(r0)
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            java.lang.Object r0 = r0.f54097a
            boolean r0 = r0 instanceof com.google.android.gms.internal.play_billing.T
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r1 = this;
            java.lang.Object r1 = r1.f54097a
            boolean r0 = f(r1)
            if (r1 == 0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            r1 = r1 & r0
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r3 = this;
            if (r5 == 0) goto L29
            boolean r0 = r3.isDone()
            if (r0 != 0) goto L25
            com.google.android.gms.internal.play_billing.W r0 = r3.f54098b
            com.google.android.gms.internal.play_billing.W r1 = com.google.android.gms.internal.play_billing.W.f54044d
            if (r0 == r1) goto L25
            com.google.android.gms.internal.play_billing.W r1 = new com.google.android.gms.internal.play_billing.W
            r1.<init>(r4, r5)
        L13:
            r1.f54047c = r0
            com.google.android.gms.internal.play_billing.Z r2 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r0 = r2.e(r3, r0, r1)
            if (r0 != 0) goto L24
            com.google.android.gms.internal.play_billing.W r0 = r3.f54098b
            com.google.android.gms.internal.play_billing.W r2 = com.google.android.gms.internal.play_billing.W.f54044d
            if (r0 != r2) goto L13
            goto L25
        L24:
            return
        L25:
            k(r4, r5)
            return
        L29:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Executor was null."
            r3.<init>(r4)
            throw r3
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r6.f54097a
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.T
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r6 = "CANCELLED"
            r0.append(r6)
            goto Le1
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.i(r0)
            goto Le1
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.f54097a
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.U
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L9d
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.android.gms.internal.play_billing.U r3 = (com.google.android.gms.internal.play_billing.U) r3
            com.google.android.gms.internal.play_billing.p0<? extends V> r3 = r3.f54038b
            if (r3 != r6) goto L7f
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L99
        L7d:
            r3 = move-exception
            goto L83
        L7f:
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L99
        L83:
            boolean r4 = r3 instanceof java.lang.Error
            if (r4 == 0) goto L8f
            boolean r4 = r3 instanceof java.lang.StackOverflowError
            if (r4 == 0) goto L8c
            goto L8f
        L8c:
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        L8f:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L99:
            r0.append(r2)
            goto Ld1
        L9d:
            java.lang.String r3 = r6.d()     // Catch: java.lang.Throwable -> Lb1
            if (r3 == 0) goto Lac
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> Lb1
            if (r4 == 0) goto Laa
            goto Lac
        Laa:
            r4 = 0
            goto Lad
        Lac:
            r4 = 1
        Lad:
            if (r4 == 0) goto Lca
            r3 = 0
            goto Lca
        Lb1:
            r3 = move-exception
            boolean r4 = r3 instanceof java.lang.Error
            if (r4 == 0) goto Lbe
            boolean r4 = r3 instanceof java.lang.StackOverflowError
            if (r4 == 0) goto Lbb
            goto Lbe
        Lbb:
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        Lbe:
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r5.concat(r3)
        Lca:
            if (r3 == 0) goto Ld1
            java.lang.String r4 = ", info=["
            T1.a.a(r0, r4, r3, r2)
        Ld1:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Le1
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.i(r0)
        Le1:
            r0.append(r2)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
