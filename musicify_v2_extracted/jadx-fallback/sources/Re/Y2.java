package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17684c;

    public Y2(Re.K2 r1, java.util.concurrent.atomic.AtomicReference r2, Re.k4 r3) {
            r0 = this;
            r0.<init>()
            r0.f17682a = r2
            r0.f17683b = r3
            r0.f17684c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r4.f17682a
            monitor-enter(r0)
            Re.K2 r1 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.x0 r1 = r1.d()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.y1 r1 = r1.s()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.y1$a r2 = Re.C2007y1.a.zzb     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            boolean r1 = r1.i(r2)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            if (r1 != 0) goto L49
            Re.K2 r1 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.o0 r1 = r1.l     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.lang.String r2 = "Analytics storage consent denied; will not get app instance id"
            r1.b(r2)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.K2 r1 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.I1 r1 = r1.h()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r2 = 0
            r1.J(r2)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.K2 r1 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.x0 r1 = r1.d()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.A0 r1 = r1.f18202h     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r1.b(r2)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.util.concurrent.atomic.AtomicReference r1 = r4.f17682a     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r1.set(r2)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17682a     // Catch: java.lang.Throwable -> L43
            r4.notify()     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return
        L43:
            r4 = move-exception
            goto Laf
        L45:
            r1 = move-exception
            goto La9
        L47:
            r1 = move-exception
            goto L95
        L49:
            Re.K2 r1 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.U r2 = r1.f17447d     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            if (r2 != 0) goto L61
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.lang.String r2 = "Failed to get app instance id"
            r1.b(r2)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17682a     // Catch: java.lang.Throwable -> L43
            r4.notify()     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return
        L61:
            Re.k4 r1 = r4.f17683b     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.util.concurrent.atomic.AtomicReference r3 = r4.f17682a     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.lang.String r1 = r2.x0(r1)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r3.set(r1)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.util.concurrent.atomic.AtomicReference r1 = r4.f17682a     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            if (r1 == 0) goto L8a
            Re.K2 r2 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.I1 r2 = r2.h()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r2.J(r1)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.K2 r2 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.x0 r2 = r2.d()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            Re.A0 r2 = r2.f18202h     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r2.b(r1)     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
        L8a:
            Re.K2 r1 = r4.f17684c     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            r1.A()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L47
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17682a     // Catch: java.lang.Throwable -> L43
            r4.notify()     // Catch: java.lang.Throwable -> L43
            goto La7
        L95:
            Re.K2 r2 = r4.f17684c     // Catch: java.lang.Throwable -> L45
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L45
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "Failed to get app instance id"
            r2.a(r1, r3)     // Catch: java.lang.Throwable -> L45
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17682a     // Catch: java.lang.Throwable -> L43
            r4.notify()     // Catch: java.lang.Throwable -> L43
        La7:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return
        La9:
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17682a     // Catch: java.lang.Throwable -> L43
            r4.notify()     // Catch: java.lang.Throwable -> L43
            throw r1     // Catch: java.lang.Throwable -> L43
        Laf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            throw r4
    }
}
