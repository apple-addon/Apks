package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 extends java.lang.Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f17622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.AbstractQueue f17623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.O0 f17625d;

    public S0(Re.O0 r1, java.lang.String r2, java.util.concurrent.BlockingQueue<Re.P0<?>> r3) {
            r0 = this;
            r0.f17625d = r1
            r0.<init>()
            r1 = 0
            r0.f17624c = r1
            p283ne.C5538m.h(r3)
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f17622a = r1
            java.util.AbstractQueue r3 = (java.util.AbstractQueue) r3
            r0.f17623b = r3
            r0.setName(r2)
            return
    }

    public final void a(java.lang.InterruptedException r3) {
            r2 = this;
            Re.O0 r0 = r2.f17625d
            Re.m0 r0 = r0.j()
            java.lang.String r2 = r2.getName()
            java.lang.String r1 = " was interrupted"
            java.lang.String r2 = A.c.d(r2, r1)
            Re.o0 r0 = r0.f17994j
            r0.a(r3, r2)
            return
    }

    public final void b() {
            r4 = this;
            Re.O0 r0 = r4.f17625d
            java.lang.Object r0 = r0.f17496j
            monitor-enter(r0)
            boolean r1 = r4.f17624c     // Catch: java.lang.Throwable -> L37
            if (r1 != 0) goto L39
            Re.O0 r1 = r4.f17625d     // Catch: java.lang.Throwable -> L37
            java.util.concurrent.Semaphore r1 = r1.f17497k     // Catch: java.lang.Throwable -> L37
            r1.release()     // Catch: java.lang.Throwable -> L37
            Re.O0 r1 = r4.f17625d     // Catch: java.lang.Throwable -> L37
            java.lang.Object r1 = r1.f17496j     // Catch: java.lang.Throwable -> L37
            r1.notifyAll()     // Catch: java.lang.Throwable -> L37
            Re.O0 r1 = r4.f17625d     // Catch: java.lang.Throwable -> L37
            Re.S0 r2 = r1.f17490c     // Catch: java.lang.Throwable -> L37
            r3 = 0
            if (r4 != r2) goto L21
            r1.f17490c = r3     // Catch: java.lang.Throwable -> L37
            goto L33
        L21:
            Re.S0 r2 = r1.f17491d     // Catch: java.lang.Throwable -> L37
            if (r4 != r2) goto L28
            r1.f17491d = r3     // Catch: java.lang.Throwable -> L37
            goto L33
        L28:
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L37
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "Current scheduler thread is neither worker nor network"
            r1.b(r2)     // Catch: java.lang.Throwable -> L37
        L33:
            r1 = 1
            r4.f17624c = r1     // Catch: java.lang.Throwable -> L37
            goto L39
        L37:
            r4 = move-exception
            goto L3b
        L39:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            return
        L3b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            throw r4
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
            r5 = this;
            r0 = 0
        L1:
            if (r0 != 0) goto L11
            Re.O0 r1 = r5.f17625d     // Catch: java.lang.InterruptedException -> Lc
            java.util.concurrent.Semaphore r1 = r1.f17497k     // Catch: java.lang.InterruptedException -> Lc
            r1.acquire()     // Catch: java.lang.InterruptedException -> Lc
            r0 = 1
            goto L1
        Lc:
            r1 = move-exception
            r5.a(r1)
            goto L1
        L11:
            int r0 = android.os.Process.myTid()     // Catch: java.lang.Throwable -> L32
            int r0 = android.os.Process.getThreadPriority(r0)     // Catch: java.lang.Throwable -> L32
        L19:
            java.util.AbstractQueue r1 = r5.f17623b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L32
            Re.P0 r1 = (Re.P0) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L34
            boolean r2 = r1.f17552b     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L29
            r2 = r0
            goto L2b
        L29:
            r2 = 10
        L2b:
            android.os.Process.setThreadPriority(r2)     // Catch: java.lang.Throwable -> L32
            r1.run()     // Catch: java.lang.Throwable -> L32
            goto L19
        L32:
            r0 = move-exception
            goto L70
        L34:
            java.lang.Object r1 = r5.f17622a     // Catch: java.lang.Throwable -> L32
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L32
            java.util.AbstractQueue r2 = r5.f17623b     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r2 = r2.peek()     // Catch: java.lang.Throwable -> L4c
            if (r2 != 0) goto L52
            Re.O0 r2 = r5.f17625d     // Catch: java.lang.Throwable -> L4c
            r2.getClass()     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r2 = r5.f17622a     // Catch: java.lang.Throwable -> L4c java.lang.InterruptedException -> L4e
            r3 = 30000(0x7530, double:1.4822E-319)
            r2.wait(r3)     // Catch: java.lang.Throwable -> L4c java.lang.InterruptedException -> L4e
            goto L52
        L4c:
            r0 = move-exception
            goto L6e
        L4e:
            r2 = move-exception
            r5.a(r2)     // Catch: java.lang.Throwable -> L4c
        L52:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4c
            Re.O0 r1 = r5.f17625d     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.f17496j     // Catch: java.lang.Throwable -> L32
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L32
            java.util.AbstractQueue r2 = r5.f17623b     // Catch: java.lang.Throwable -> L68
            java.lang.Object r2 = r2.peek()     // Catch: java.lang.Throwable -> L68
            if (r2 != 0) goto L6a
            r5.b()     // Catch: java.lang.Throwable -> L68
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L68
            r5.b()
            return
        L68:
            r0 = move-exception
            goto L6c
        L6a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L68
            goto L19
        L6c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L68
            throw r0     // Catch: java.lang.Throwable -> L32
        L6e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4c
            throw r0     // Catch: java.lang.Throwable -> L32
        L70:
            r5.b()
            throw r0
    }
}
