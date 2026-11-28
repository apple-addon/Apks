package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K5<V> extends com.google.android.gms.internal.cast.T5<V> {
    public K5() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.Object e(java.lang.Object r2) throws java.util.concurrent.ExecutionException {
            boolean r0 = r2 instanceof com.google.android.gms.internal.cast.F5
            if (r0 != 0) goto L18
            boolean r0 = r2 instanceof com.google.android.gms.internal.cast.H5
            if (r0 != 0) goto Le
            java.lang.Object r0 = com.google.android.gms.internal.cast.T5.f52992e
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            com.google.android.gms.internal.cast.H5 r2 = (com.google.android.gms.internal.cast.H5) r2
            java.lang.Throwable r2 = r2.f52920a
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            r0.<init>(r2)
            throw r0
        L18:
            com.google.android.gms.internal.cast.F5 r2 = (com.google.android.gms.internal.cast.F5) r2
            java.lang.RuntimeException r2 = r2.f52905b
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            r0.initCause(r2)
            throw r0
    }

    public static boolean g(java.lang.Object r0) {
            boolean r0 = r0 instanceof com.google.android.gms.internal.cast.G5
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static java.lang.Object r(com.google.android.gms.internal.cast.K5 r1) throws java.util.concurrent.ExecutionException {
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

    public static void s(com.google.android.gms.internal.cast.K5 r4) {
            r4.getClass()
            com.google.android.gms.internal.cast.L5 r0 = com.google.android.gms.internal.cast.T5.f52995h
            com.google.android.gms.internal.cast.S5 r0 = r0.e(r4)
        L9:
            r1 = 0
            if (r0 == 0) goto L18
            java.lang.Thread r2 = r0.f52987a
            if (r2 == 0) goto L15
            r0.f52987a = r1
            java.util.concurrent.locks.LockSupport.unpark(r2)
        L15:
            com.google.android.gms.internal.cast.S5 r0 = r0.f52988b
            goto L9
        L18:
            r4.n()
            com.google.android.gms.internal.cast.I5 r0 = com.google.android.gms.internal.cast.I5.f52928d
            com.google.android.gms.internal.cast.L5 r2 = com.google.android.gms.internal.cast.T5.f52995h
            com.google.android.gms.internal.cast.I5 r4 = r2.f(r4, r0)
            r0 = r1
        L24:
            if (r4 == 0) goto L2d
            com.google.android.gms.internal.cast.I5 r2 = r4.f52931c
            r4.f52931c = r0
            r0 = r4
            r4 = r2
            goto L24
        L2d:
            if (r0 == 0) goto L47
            java.lang.Runnable r4 = r0.f52929a
            com.google.android.gms.internal.cast.I5 r2 = r0.f52931c
            java.util.Objects.requireNonNull(r4)
            boolean r3 = r4 instanceof com.google.android.gms.internal.cast.G5
            if (r3 != 0) goto L44
            java.util.concurrent.Executor r0 = r0.f52930b
            java.util.Objects.requireNonNull(r0)
            u(r4, r0)
            r0 = r2
            goto L2d
        L44:
            com.google.android.gms.internal.cast.G5 r4 = (com.google.android.gms.internal.cast.G5) r4
            throw r1
        L47:
            return
    }

    public static void u(java.lang.Runnable r6, java.util.concurrent.Executor r7) {
            r7.execute(r6)     // Catch: java.lang.Exception -> L4
            return
        L4:
            r0 = move-exception
            r5 = r0
            com.google.android.gms.internal.cast.a6 r0 = com.google.android.gms.internal.cast.T5.f52993f
            java.util.logging.Logger r0 = r0.a()
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            int r2 = r6.length()
            int r2 = r2 + 57
            int r3 = r7.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r2 = r2 + r3
            r4.<init>(r2)
            java.lang.String r2 = "RuntimeException while executing runnable "
            java.lang.String r3 = " with executor "
            java.lang.String r4 = I3.C1283d.e(r4, r2, r6, r3, r7)
            java.lang.String r2 = "com.google.common.util.concurrent.AbstractFuture"
            java.lang.String r3 = "executeListener"
            r0.logp(r1, r2, r3, r4, r5)
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r7) {
            r6 = this;
            java.lang.Object r0 = r6.f52996b
            boolean r1 = r0 instanceof com.google.android.gms.internal.cast.G5
            r2 = 1
            r3 = 0
            if (r0 != 0) goto La
            r4 = r2
            goto Lb
        La:
            r4 = r3
        Lb:
            r1 = r1 | r4
            if (r1 == 0) goto L4a
            boolean r1 = com.google.android.gms.internal.cast.T5.f52994g
            if (r1 == 0) goto L1f
            com.google.android.gms.internal.cast.F5 r1 = new com.google.android.gms.internal.cast.F5
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r1.<init>(r7, r4)
            goto L2b
        L1f:
            if (r7 == 0) goto L25
            com.google.android.gms.internal.cast.F5 r7 = com.google.android.gms.internal.cast.F5.f52902c
        L23:
            r1 = r7
            goto L28
        L25:
            com.google.android.gms.internal.cast.F5 r7 = com.google.android.gms.internal.cast.F5.f52903d
            goto L23
        L28:
            java.util.Objects.requireNonNull(r1)
        L2b:
            com.google.android.gms.internal.cast.L5 r7 = com.google.android.gms.internal.cast.T5.f52995h
            boolean r7 = r7.g(r6, r0, r1)
            if (r7 == 0) goto L42
            s(r6)
            boolean r6 = r0 instanceof com.google.android.gms.internal.cast.G5
            if (r6 != 0) goto L3b
            return r2
        L3b:
            com.google.android.gms.internal.cast.G5 r0 = (com.google.android.gms.internal.cast.G5) r0
            r0.getClass()
            r6 = 0
            throw r6
        L42:
            java.lang.Object r0 = r6.f52996b
            boolean r7 = g(r0)
            if (r7 == 0) goto L2b
        L4a:
            return r3
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L64
            java.lang.Object r0 = r6.f52996b
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = r2
            goto Lf
        Le:
            r3 = r1
        Lf:
            boolean r4 = g(r0)
            r3 = r3 & r4
            if (r3 == 0) goto L1b
            java.lang.Object r6 = e(r0)
            return r6
        L1b:
            com.google.android.gms.internal.cast.S5 r0 = r6.f52998d
            com.google.android.gms.internal.cast.S5 r3 = com.google.android.gms.internal.cast.S5.f52986c
            if (r0 == r3) goto L5a
            com.google.android.gms.internal.cast.S5 r4 = new com.google.android.gms.internal.cast.S5
            r4.<init>()
        L26:
            com.google.android.gms.internal.cast.L5 r5 = com.google.android.gms.internal.cast.T5.f52995h
            r5.b(r4, r0)
            boolean r0 = r5.c(r6, r0, r4)
            if (r0 == 0) goto L56
        L31:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4d
            java.lang.Object r0 = r6.f52996b
            if (r0 == 0) goto L40
            r3 = r2
            goto L41
        L40:
            r3 = r1
        L41:
            boolean r5 = g(r0)
            r3 = r3 & r5
            if (r3 == 0) goto L31
            java.lang.Object r6 = e(r0)
            return r6
        L4d:
            r6.a(r4)
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
        L56:
            com.google.android.gms.internal.cast.S5 r0 = r6.f52998d
            if (r0 != r3) goto L26
        L5a:
            java.lang.Object r6 = r6.f52996b
            java.util.Objects.requireNonNull(r6)
            java.lang.Object r6 = e(r6)
            return r6
        L64:
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r21, java.util.concurrent.TimeUnit r23) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
            r20 = this;
            r0 = r20
            r1 = r21
            r3 = r23
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L1c3
            java.lang.Object r6 = r0.f52996b
            if (r6 == 0) goto L16
            r9 = 1
            goto L17
        L16:
            r9 = 0
        L17:
            boolean r10 = g(r6)
            r9 = r9 & r10
            if (r9 == 0) goto L23
            java.lang.Object r0 = e(r6)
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
            if (r6 < 0) goto La1
            com.google.android.gms.internal.cast.S5 r6 = r0.f52998d
            com.google.android.gms.internal.cast.S5 r15 = com.google.android.gms.internal.cast.S5.f52986c
            if (r6 == r15) goto L97
            com.google.android.gms.internal.cast.S5 r7 = new com.google.android.gms.internal.cast.S5
            r7.<init>()
            r17 = 1
        L43:
            com.google.android.gms.internal.cast.L5 r8 = com.google.android.gms.internal.cast.T5.f52995h
            r8.b(r7, r6)
            boolean r6 = r8.c(r0, r6, r7)
            if (r6 == 0) goto L8d
            r18 = r9
        L50:
            r9 = 2147483647999999999(0x1dcd64ffffffffff, double:3.98785104510193E-165)
            long r4 = java.lang.Math.min(r4, r9)
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L84
            java.lang.Object r4 = r0.f52996b
            if (r4 == 0) goto L69
            r5 = r17
            goto L6a
        L69:
            r5 = 0
        L6a:
            boolean r6 = g(r4)
            r5 = r5 & r6
            if (r5 == 0) goto L76
            java.lang.Object r0 = e(r4)
            return r0
        L76:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L50
            r0.a(r7)
            goto La5
        L84:
            r0.a(r7)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L8d:
            r18 = r9
            com.google.android.gms.internal.cast.S5 r6 = r0.f52998d
            if (r6 != r15) goto L94
            goto L97
        L94:
            r9 = r18
            goto L43
        L97:
            java.lang.Object r0 = r0.f52996b
            java.util.Objects.requireNonNull(r0)
            java.lang.Object r0 = e(r0)
            return r0
        La1:
            r18 = r9
            r17 = 1
        La5:
            int r6 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r6 <= 0) goto Ld0
            java.lang.Object r4 = r0.f52996b
            if (r4 == 0) goto Lb0
            r5 = r17
            goto Lb1
        Lb0:
            r5 = 0
        Lb1:
            boolean r6 = g(r4)
            r5 = r5 & r6
            if (r5 == 0) goto Lbd
            java.lang.Object r0 = e(r4)
            return r0
        Lbd:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto Lca
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto La5
        Lca:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        Ld0:
            java.lang.String r6 = r0.toString()
            java.lang.String r7 = r3.toString()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r9 = r3.toString()
            java.lang.String r8 = r9.toLowerCase(r8)
            java.lang.String r9 = java.lang.String.valueOf(r1)
            int r9 = r9.length()
            java.lang.String r10 = java.lang.String.valueOf(r8)
            int r9 = r9 + 8
            int r10 = r10.length()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            int r9 = r9 + r10
            r11.<init>(r9)
            java.lang.String r9 = "Waited "
            java.lang.String r10 = " "
            J3.B.c(r11, r9, r1, r10)
            r11.append(r8)
            java.lang.String r1 = r11.toString()
            long r8 = r4 + r13
            int r2 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r2 >= 0) goto L191
            java.lang.String r2 = " (plus "
            java.lang.String r1 = r1.concat(r2)
            long r4 = -r4
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = r3.convert(r4, r2)
            long r2 = r3.toNanos(r8)
            long r4 = r4 - r2
            int r2 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r2 == 0) goto L12c
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 <= 0) goto L12f
        L12c:
            r16 = r17
            goto L131
        L12f:
            r16 = 0
        L131:
            if (r2 <= 0) goto L166
            int r2 = r1.length()
            java.lang.String r3 = java.lang.String.valueOf(r8)
            int r3 = r3.length()
            int r3 = r3 + r2
            int r3 = r3 + 1
            java.lang.String r2 = java.lang.String.valueOf(r7)
            int r2 = r2.length()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            int r3 = r3 + r2
            r11.<init>(r3)
            J3.B.c(r11, r1, r8, r10)
            r11.append(r7)
            java.lang.String r1 = r11.toString()
            if (r16 == 0) goto L162
            java.lang.String r2 = ","
            java.lang.String r1 = r1.concat(r2)
        L162:
            java.lang.String r1 = r1.concat(r10)
        L166:
            if (r16 == 0) goto L18b
            int r2 = r1.length()
            java.lang.String r3 = java.lang.String.valueOf(r4)
            int r3 = r3.length()
            int r3 = r3 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r3 + 13
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " nanoseconds "
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L18b:
            java.lang.String r2 = "delay)"
            java.lang.String r1 = r1.concat(r2)
        L191:
            boolean r0 = r0.isDone()
            if (r0 == 0) goto L1a3
            java.lang.String r0 = " but future completed as timeout expired"
            java.lang.String r0 = r1.concat(r0)
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            r1.<init>(r0)
            throw r1
        L1a3:
            int r0 = r1.length()
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = java.lang.String.valueOf(r6)
            int r0 = r0 + 5
            int r3 = r3.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r0 = r0 + r3
            r4.<init>(r0)
            java.lang.String r0 = " for "
            java.lang.String r0 = F9.k.c(r4, r1, r0, r6)
            r2.<init>(r0)
            throw r2
        L1c3:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            java.lang.Object r0 = r0.f52996b
            boolean r0 = r0 instanceof com.google.android.gms.internal.cast.F5
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r1 = this;
            java.lang.Object r1 = r1.f52996b
            boolean r0 = g(r1)
            if (r1 == 0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            r1 = r1 & r0
            return r1
    }

    public void n() {
            r0 = this;
            return
    }

    @Override // Zf.q
    public final void o(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r3 = this;
            java.lang.String r0 = "Executor was null."
            com.google.android.gms.internal.cast.W0.a(r5, r0)
            boolean r0 = r3.isDone()
            if (r0 != 0) goto L28
            com.google.android.gms.internal.cast.I5 r0 = r3.f52997c
            com.google.android.gms.internal.cast.I5 r1 = com.google.android.gms.internal.cast.I5.f52928d
            if (r0 == r1) goto L28
            com.google.android.gms.internal.cast.I5 r1 = new com.google.android.gms.internal.cast.I5
            r1.<init>(r4, r5)
        L16:
            r1.f52931c = r0
            com.google.android.gms.internal.cast.L5 r2 = com.google.android.gms.internal.cast.T5.f52995h
            boolean r0 = r2.d(r3, r0, r1)
            if (r0 != 0) goto L27
            com.google.android.gms.internal.cast.I5 r0 = r3.f52997c
            com.google.android.gms.internal.cast.I5 r2 = com.google.android.gms.internal.cast.I5.f52928d
            if (r0 != r2) goto L16
            goto L28
        L27:
            return
        L28:
            u(r4, r5)
            return
    }

    public java.lang.String q() {
            r3 = this;
            boolean r0 = r3 instanceof java.util.concurrent.ScheduledFuture
            if (r0 == 0) goto L2d
            java.util.concurrent.ScheduledFuture r3 = (java.util.concurrent.ScheduledFuture) r3
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r3.getDelay(r0)
            java.lang.String r3 = java.lang.String.valueOf(r0)
            int r3 = r3.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r3 + 21
            r2.<init>(r3)
            java.lang.String r3 = "remaining delay=["
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = " ms]"
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
        L2d:
            r3 = 0
            return r3
    }

    public final void t(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            java.lang.Object r1 = r(r3)     // Catch: java.lang.Exception -> L13 java.util.concurrent.ExecutionException -> L15 java.util.concurrent.CancellationException -> L50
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

    @Override // com.google.android.gms.internal.cast.AbstractC4362b1
    public final java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r7)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r7.f52996b
            boolean r1 = r1 instanceof com.google.android.gms.internal.cast.F5
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r7 = "CANCELLED"
            r0.append(r7)
            goto Ld5
        L50:
            boolean r1 = r7.isDone()
            if (r1 == 0) goto L5b
            r7.t(r0)
            goto Ld5
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r7.f52996b
            boolean r4 = r3 instanceof com.google.android.gms.internal.cast.G5
            java.lang.String r5 = "Exception thrown from implementation: "
            r6 = 0
            if (r4 == 0) goto L96
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.android.gms.internal.cast.G5 r3 = (com.google.android.gms.internal.cast.G5) r3
            r3.getClass()
            r0.append(r6)     // Catch: java.lang.Throwable -> L7b
            goto L92
        L7b:
            r3 = move-exception
            boolean r4 = r3 instanceof java.lang.Error
            if (r4 == 0) goto L88
            boolean r4 = r3 instanceof java.lang.StackOverflowError
            if (r4 == 0) goto L85
            goto L88
        L85:
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        L88:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L92:
            r0.append(r2)
            goto Lc5
        L96:
            java.lang.String r3 = r7.q()     // Catch: java.lang.Throwable -> La5
            if (r3 == 0) goto Lbe
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> La5
            if (r4 == 0) goto La3
            goto Lbe
        La3:
            r6 = r3
            goto Lbe
        La5:
            r3 = move-exception
            boolean r4 = r3 instanceof java.lang.Error
            if (r4 == 0) goto Lb2
            boolean r4 = r3 instanceof java.lang.StackOverflowError
            if (r4 == 0) goto Laf
            goto Lb2
        Laf:
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        Lb2:
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = r5.concat(r3)
        Lbe:
            if (r6 == 0) goto Lc5
            java.lang.String r3 = ", info=["
            T1.a.a(r0, r3, r6, r2)
        Lc5:
            boolean r3 = r7.isDone()
            if (r3 == 0) goto Ld5
            int r3 = r0.length()
            r0.delete(r1, r3)
            r7.t(r0)
        Ld5:
            r0.append(r2)
            java.lang.String r7 = r0.toString()
            return r7
    }
}
