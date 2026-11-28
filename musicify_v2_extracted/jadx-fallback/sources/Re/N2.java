package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class N2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.K2 f17489a;

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.K2 r2 = r2.f17489a
            Re.U r0 = r2.f17447d
            if (r0 != 0) goto L12
            Re.m0 r2 = r2.j()
            java.lang.String r0 = "Failed to send storage consent settings to service"
            Re.o0 r2 = r2.f17991f
            r2.b(r0)
            return
        L12:
            r1 = 0
            Re.k4 r1 = r2.B(r1)     // Catch: android.os.RemoteException -> L1e
            r0.K2(r1)     // Catch: android.os.RemoteException -> L1e
            r2.A()     // Catch: android.os.RemoteException -> L1e
            return
        L1e:
            r0 = move-exception
            Re.m0 r2 = r2.j()
            java.lang.String r1 = "Failed to send storage consent settings to the service"
            Re.o0 r2 = r2.f17991f
            r2.a(r0, r1)
            return
    }
}
