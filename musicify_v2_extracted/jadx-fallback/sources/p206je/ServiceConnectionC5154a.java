package p206je;

/* JADX INFO: renamed from: je.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC5154a implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f61137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.LinkedBlockingQueue f61138b;

    public ServiceConnectionC5154a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f61137a = r0
            java.util.concurrent.LinkedBlockingQueue r0 = new java.util.concurrent.LinkedBlockingQueue
            r0.<init>()
            r1.f61138b = r0
            return
    }

    public final android.os.IBinder a() throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "BlockingServiceConnection.getServiceWithTimeout() called on main thread"
            p283ne.C5538m.g(r1)
            boolean r1 = r3.f61137a
            if (r1 != 0) goto L23
            r1 = 1
            r3.f61137a = r1
            java.util.concurrent.LinkedBlockingQueue r3 = r3.f61138b
            r1 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r3 = r3.poll(r1, r0)
            android.os.IBinder r3 = (android.os.IBinder) r3
            if (r3 == 0) goto L1b
            return r3
        L1b:
            java.util.concurrent.TimeoutException r3 = new java.util.concurrent.TimeoutException
            java.lang.String r0 = "Timed out waiting for the service connection"
            r3.<init>(r0)
            throw r3
        L23:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot call get on this connection more than once"
            r3.<init>(r0)
            throw r3
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r1, android.os.IBinder r2) {
            r0 = this;
            java.util.concurrent.LinkedBlockingQueue r0 = r0.f61138b
            r0.add(r2)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r1) {
            r0 = this;
            return
    }
}
