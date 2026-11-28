package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17691b;

    public Z2(Re.K2 r1, Re.k4 r2) {
            r0 = this;
            r0.<init>()
            r0.f17690a = r2
            r0.f17691b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.k4 r0 = r3.f17690a
            Re.K2 r3 = r3.f17691b
            Re.U r1 = r3.f17447d
            if (r1 != 0) goto L14
            Re.m0 r3 = r3.j()
            java.lang.String r0 = "Failed to reset data on the service: not connected to service"
            Re.o0 r3 = r3.f17991f
            r3.b(r0)
            return
        L14:
            r1.K3(r0)     // Catch: android.os.RemoteException -> L18
            goto L24
        L18:
            r0 = move-exception
            Re.m0 r1 = r3.j()
            java.lang.String r2 = "Failed to reset data on the service: remote exception"
            Re.o0 r1 = r1.f17991f
            r1.a(r0, r2)
        L24:
            r3.A()
            return
    }
}
