package Re;

/* JADX INFO: renamed from: Re.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1915f3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17834b;

    public RunnableC1915f3(Re.K2 r1, Re.k4 r2) {
            r0 = this;
            r0.<init>()
            r0.f17833a = r2
            r0.f17834b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.k4 r0 = r2.f17833a
            Re.K2 r2 = r2.f17834b
            Re.U r1 = r2.f17447d
            if (r1 != 0) goto L14
            Re.m0 r2 = r2.j()
            java.lang.String r0 = "Failed to send measurementEnabled to service"
            Re.o0 r2 = r2.f17991f
            r2.b(r0)
            return
        L14:
            r1.V2(r0)     // Catch: android.os.RemoteException -> L1b
            r2.A()     // Catch: android.os.RemoteException -> L1b
            return
        L1b:
            r0 = move-exception
            Re.m0 r2 = r2.j()
            java.lang.String r1 = "Failed to send measurementEnabled to the service"
            Re.o0 r2 = r2.f17991f
            r2.a(r0, r1)
            return
    }
}
