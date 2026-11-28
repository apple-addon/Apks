package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f17643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17644d;

    public T2(Re.K2 r1, java.util.concurrent.atomic.AtomicReference r2, Re.k4 r3, android.os.Bundle r4) {
            r0 = this;
            r0.<init>()
            r0.f17641a = r2
            r0.f17642b = r3
            r0.f17643c = r4
            r0.f17644d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r5.f17641a
            monitor-enter(r0)
            Re.K2 r1 = r5.f17644d     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            Re.U r2 = r1.f17447d     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            if (r2 != 0) goto L21
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            java.lang.String r2 = "Failed to get trigger URIs; not connected to service"
            r1.b(r2)     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            java.util.concurrent.atomic.AtomicReference r5 = r5.f17641a     // Catch: java.lang.Throwable -> L1b
            r5.notify()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return
        L1b:
            r5 = move-exception
            goto L53
        L1d:
            r1 = move-exception
            goto L4d
        L1f:
            r1 = move-exception
            goto L39
        L21:
            Re.k4 r1 = r5.f17642b     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            java.util.concurrent.atomic.AtomicReference r3 = r5.f17641a     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            android.os.Bundle r4 = r5.f17643c     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            java.util.List r1 = r2.C(r1, r4)     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            r3.set(r1)     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            Re.K2 r1 = r5.f17644d     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            r1.A()     // Catch: java.lang.Throwable -> L1d android.os.RemoteException -> L1f
            java.util.concurrent.atomic.AtomicReference r5 = r5.f17641a     // Catch: java.lang.Throwable -> L1b
            r5.notify()     // Catch: java.lang.Throwable -> L1b
            goto L4b
        L39:
            Re.K2 r2 = r5.f17644d     // Catch: java.lang.Throwable -> L1d
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L1d
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = "Failed to get trigger URIs; remote exception"
            r2.a(r1, r3)     // Catch: java.lang.Throwable -> L1d
            java.util.concurrent.atomic.AtomicReference r5 = r5.f17641a     // Catch: java.lang.Throwable -> L1b
            r5.notify()     // Catch: java.lang.Throwable -> L1b
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return
        L4d:
            java.util.concurrent.atomic.AtomicReference r5 = r5.f17641a     // Catch: java.lang.Throwable -> L1b
            r5.notify()     // Catch: java.lang.Throwable -> L1b
            throw r1     // Catch: java.lang.Throwable -> L1b
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r5
    }
}
