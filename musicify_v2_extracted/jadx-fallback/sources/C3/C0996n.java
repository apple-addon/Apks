package C3;

/* JADX INFO: renamed from: C3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0996n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.Q f1789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1790b;

    public C0996n() {
            r1 = this;
            C3.Q r0 = C3.InterfaceC0992j.f1768a
            r1.<init>(r0)
            return
    }

    public C0996n(C3.Q r1) {
            r0 = this;
            r0.<init>()
            r0.f1789a = r1
            return
    }

    public final synchronized void a() throws java.lang.InterruptedException {
            r1 = this;
            monitor-enter(r1)
        L1:
            boolean r0 = r1.f1790b     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L10
            C3.Q r0 = r1.f1789a     // Catch: java.lang.Throwable -> Le
            r0.getClass()     // Catch: java.lang.Throwable -> Le
            r1.wait()     // Catch: java.lang.Throwable -> Le
            goto L1
        Le:
            r0 = move-exception
            goto L12
        L10:
            monitor-exit(r1)
            return
        L12:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    public final synchronized void b() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
        L2:
            boolean r1 = r2.f1790b     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L13
            C3.Q r1 = r2.f1789a     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L11
            r2.wait()     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L11
            goto L2
        Lf:
            r0 = move-exception
            goto L1e
        L11:
            r0 = 1
            goto L2
        L13:
            if (r0 == 0) goto L1c
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lf
            r0.interrupt()     // Catch: java.lang.Throwable -> Lf
        L1c:
            monitor-exit(r2)
            return
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    public final synchronized boolean c(long r5) {
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto Ld
            boolean r5 = r4.f1790b     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r4)
            return r5
        Lb:
            r5 = move-exception
            goto L4c
        Ld:
            C3.Q r0 = r4.f1789a     // Catch: java.lang.Throwable -> Lb
            r0.getClass()     // Catch: java.lang.Throwable -> Lb
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lb
            long r5 = r5 + r0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L1f
            r4.b()     // Catch: java.lang.Throwable -> Lb
            goto L48
        L1f:
            r2 = 0
        L20:
            boolean r3 = r4.f1790b     // Catch: java.lang.Throwable -> Lb
            if (r3 != 0) goto L3f
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 >= 0) goto L3f
            C3.Q r3 = r4.f1789a     // Catch: java.lang.Throwable -> Lb java.lang.InterruptedException -> L33
            r3.getClass()     // Catch: java.lang.Throwable -> Lb java.lang.InterruptedException -> L33
            long r0 = r5 - r0
            r4.wait(r0)     // Catch: java.lang.Throwable -> Lb java.lang.InterruptedException -> L33
            goto L35
        L33:
            r0 = 1
            r2 = r0
        L35:
            C3.Q r0 = r4.f1789a     // Catch: java.lang.Throwable -> Lb
            r0.getClass()     // Catch: java.lang.Throwable -> Lb
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lb
            goto L20
        L3f:
            if (r2 == 0) goto L48
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lb
            r5.interrupt()     // Catch: java.lang.Throwable -> Lb
        L48:
            boolean r5 = r4.f1790b     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r4)
            return r5
        L4c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb
            throw r5
    }

    public final synchronized boolean d() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f1790b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L8
            monitor-exit(r1)
            r1 = 0
            return r1
        L8:
            r0 = 1
            r1.f1790b = r0     // Catch: java.lang.Throwable -> L10
            r1.notifyAll()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
