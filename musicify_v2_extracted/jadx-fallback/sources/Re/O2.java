package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class O2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.K2 f17500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.util.concurrent.atomic.AtomicReference f17501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Re.k4 f17502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ android.os.Bundle f17503d;

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            Re.K2 r0 = r5.f17500a
            java.util.concurrent.atomic.AtomicReference r1 = r5.f17501b
            Re.k4 r2 = r5.f17502c
            android.os.Bundle r5 = r5.f17503d
            monitor-enter(r1)
            Re.U r3 = r0.f17447d     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            if (r3 != 0) goto L1e
            Re.m0 r5 = r0.j()     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            java.lang.String r2 = "Failed to request trigger URIs; not connected to service"
            r5.b(r2)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            return
        L1a:
            r5 = move-exception
            goto L3a
        L1c:
            r5 = move-exception
            goto L2a
        L1e:
            Re.V2 r4 = new Re.V2     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            r3.y1(r2, r5, r4)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            r0.A()     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L1c
            goto L38
        L2a:
            Re.m0 r0 = r0.j()     // Catch: java.lang.Throwable -> L1a
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "Failed to request trigger URIs; remote exception"
            r0.a(r5, r2)     // Catch: java.lang.Throwable -> L1a
            r1.notifyAll()     // Catch: java.lang.Throwable -> L1a
        L38:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            return
        L3a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            throw r5
    }
}
