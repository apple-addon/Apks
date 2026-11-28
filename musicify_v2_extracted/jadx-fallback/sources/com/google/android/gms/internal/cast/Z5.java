package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Z5 extends java.util.concurrent.atomic.AtomicReference implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.Y5 f53048a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.Y5 f53049b = null;

    static {
            com.google.android.gms.internal.cast.Y5 r0 = new com.google.android.gms.internal.cast.Y5
            r0.<init>()
            com.google.android.gms.internal.cast.Z5.f53048a = r0
            com.google.android.gms.internal.cast.Y5 r0 = new com.google.android.gms.internal.cast.Y5
            r0.<init>()
            com.google.android.gms.internal.cast.Z5.f53049b = r0
            return
    }

    public final void a(java.lang.Thread r9) {
            r8 = this;
            java.lang.Object r0 = r8.get()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r1 = 0
            r2 = 0
            r3 = r2
            r4 = r3
        La:
            boolean r5 = r0 instanceof com.google.android.gms.internal.cast.X5
            com.google.android.gms.internal.cast.Y5 r6 = com.google.android.gms.internal.cast.Z5.f53049b
            if (r5 != 0) goto L19
            if (r0 != r6) goto L13
            goto L1c
        L13:
            if (r3 == 0) goto L18
            r9.interrupt()
        L18:
            return
        L19:
            r1 = r0
            com.google.android.gms.internal.cast.X5 r1 = (com.google.android.gms.internal.cast.X5) r1
        L1c:
            r5 = 1
            int r4 = r4 + r5
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r4 <= r7) goto L39
            if (r0 == r6) goto L2a
            boolean r0 = r8.compareAndSet(r0, r6)
            if (r0 == 0) goto L3c
        L2a:
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L32
            if (r3 == 0) goto L34
        L32:
            r3 = r5
            goto L35
        L34:
            r3 = r2
        L35:
            java.util.concurrent.locks.LockSupport.park(r1)
            goto L3c
        L39:
            java.lang.Thread.yield()
        L3c:
            java.lang.Object r0 = r8.get()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            goto La
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r1 = 0
            boolean r2 = r6.compareAndSet(r1, r0)
            if (r2 != 0) goto Ld
            goto L86
        Ld:
            r2 = r6
            com.google.android.gms.internal.cast.g6 r2 = (com.google.android.gms.internal.cast.C4407g6) r2
            com.google.android.gms.internal.cast.h6 r2 = r2.f53142d
            boolean r3 = r2.isDone()
            com.google.android.gms.internal.cast.Y5 r4 = com.google.android.gms.internal.cast.Z5.f53048a
            if (r3 != 0) goto L68
            r5 = r6
            com.google.android.gms.internal.cast.g6 r5 = (com.google.android.gms.internal.cast.C4407g6) r5     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.Callable r5 = r5.f53141c     // Catch: java.lang.Throwable -> L24
            java.lang.Object r5 = r5.call()     // Catch: java.lang.Throwable -> L24
            goto L69
        L24:
            r3 = move-exception
            boolean r5 = r3 instanceof java.lang.InterruptedException     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L33
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L31
            r5.interrupt()     // Catch: java.lang.Throwable -> L31
            goto L33
        L31:
            r3 = move-exception
            goto L4d
        L33:
            boolean r4 = r6.compareAndSet(r0, r4)
            if (r4 != 0) goto L3c
            r6.a(r0)
        L3c:
            com.google.android.gms.internal.cast.H5 r6 = new com.google.android.gms.internal.cast.H5
            r6.<init>(r3)
            com.google.android.gms.internal.cast.L5 r0 = com.google.android.gms.internal.cast.T5.f52995h
            boolean r6 = r0.g(r2, r1, r6)
            if (r6 == 0) goto L86
            com.google.android.gms.internal.cast.K5.s(r2)
            goto L86
        L4d:
            boolean r4 = r6.compareAndSet(r0, r4)
            if (r4 == 0) goto L54
            goto L57
        L54:
            r6.a(r0)
        L57:
            r2.getClass()
            java.lang.Object r6 = com.google.android.gms.internal.cast.T5.f52992e
            com.google.android.gms.internal.cast.L5 r0 = com.google.android.gms.internal.cast.T5.f52995h
            boolean r6 = r0.g(r2, r1, r6)
            if (r6 == 0) goto L67
            com.google.android.gms.internal.cast.K5.s(r2)
        L67:
            throw r3
        L68:
            r5 = r1
        L69:
            boolean r4 = r6.compareAndSet(r0, r4)
            if (r4 != 0) goto L72
            r6.a(r0)
        L72:
            if (r3 != 0) goto L86
            r2.getClass()
            if (r5 != 0) goto L7b
            java.lang.Object r5 = com.google.android.gms.internal.cast.T5.f52992e
        L7b:
            com.google.android.gms.internal.cast.L5 r6 = com.google.android.gms.internal.cast.T5.f52995h
            boolean r6 = r6.g(r2, r1, r5)
            if (r6 == 0) goto L86
            com.google.android.gms.internal.cast.K5.s(r2)
        L86:
            return
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final java.lang.String toString() {
            r4 = this;
            java.lang.Object r0 = r4.get()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            com.google.android.gms.internal.cast.Y5 r1 = com.google.android.gms.internal.cast.Z5.f53048a
            if (r0 != r1) goto Ld
            java.lang.String r0 = "running=[DONE]"
            goto L38
        Ld:
            boolean r1 = r0 instanceof com.google.android.gms.internal.cast.X5
            if (r1 == 0) goto L14
            java.lang.String r0 = "running=[INTERRUPTED]"
            goto L38
        L14:
            boolean r1 = r0 instanceof java.lang.Thread
            if (r1 == 0) goto L36
            java.lang.Thread r0 = (java.lang.Thread) r0
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 21
            r2.<init>(r1)
            java.lang.String r1 = "running=[RUNNING ON "
            java.lang.String r3 = "]"
            java.lang.String r0 = F9.k.c(r2, r1, r0, r3)
            goto L38
        L36:
            java.lang.String r0 = "running=[NOT STARTED YET]"
        L38:
            com.google.android.gms.internal.cast.g6 r4 = (com.google.android.gms.internal.cast.C4407g6) r4
            java.util.concurrent.Callable r4 = r4.f53141c
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = java.lang.String.valueOf(r4)
            int r2 = r0.length()
            int r2 = r2 + 2
            int r1 = r1.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + r1
            r3.<init>(r2)
            java.lang.String r1 = ", "
            java.lang.String r4 = F9.k.c(r3, r0, r1, r4)
            return r4
    }
}
