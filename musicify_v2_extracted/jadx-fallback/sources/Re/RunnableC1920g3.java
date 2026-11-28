package Re;

/* JADX INFO: renamed from: Re.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1920g3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.G f17844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f17846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17847d;

    public RunnableC1920g3(Re.K2 r1, Re.G r2, java.lang.String r3, com.google.android.gms.internal.measurement.InterfaceC4665p0 r4) {
            r0 = this;
            r0.<init>()
            r0.f17844a = r2
            r0.f17845b = r3
            r0.f17846c = r4
            r0.f17847d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            com.google.android.gms.internal.measurement.p0 r0 = r5.f17846c
            Re.K2 r1 = r5.f17847d
            r2 = 0
            Re.U r3 = r1.f17447d     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            if (r3 != 0) goto L20
            Re.m0 r5 = r1.j()     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            java.lang.String r3 = "Discarding data. Failed to send event to service to bundle"
            r5.b(r3)     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            Re.o4 r5 = r1.e()
            r5.K(r0, r2)
            return
        L1c:
            r5 = move-exception
            goto L46
        L1e:
            r5 = move-exception
            goto L33
        L20:
            Re.G r4 = r5.f17844a     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            java.lang.String r5 = r5.f17845b     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            byte[] r2 = r3.m3(r4, r5)     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            r1.A()     // Catch: java.lang.Throwable -> L1c android.os.RemoteException -> L1e
            Re.o4 r5 = r1.e()
            r5.K(r0, r2)
            return
        L33:
            Re.m0 r3 = r1.j()     // Catch: java.lang.Throwable -> L1c
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L1c
            java.lang.String r4 = "Failed to send event to the service to bundle"
            r3.a(r5, r4)     // Catch: java.lang.Throwable -> L1c
            Re.o4 r5 = r1.e()
            r5.K(r0, r2)
            return
        L46:
            Re.o4 r1 = r1.e()
            r1.K(r0, r2)
            throw r5
    }
}
