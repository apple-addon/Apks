package Re;

/* JADX INFO: renamed from: Re.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1910e3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.D2 f17818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17819b;

    public RunnableC1910e3(Re.K2 r1, Re.D2 r2) {
            r0 = this;
            r0.<init>()
            r0.f17818a = r2
            r0.f17819b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            Re.K2 r1 = r8.f17819b
            Re.U r2 = r1.f17447d
            if (r2 != 0) goto L12
            Re.m0 r8 = r1.j()
            java.lang.String r0 = "Failed to send current screen to service"
            Re.o0 r8 = r8.f17991f
            r8.b(r0)
            return
        L12:
            Re.D2 r8 = r8.f17818a     // Catch: android.os.RemoteException -> L26
            if (r8 != 0) goto L29
            Re.R0 r8 = r1.f18141a     // Catch: android.os.RemoteException -> L26
            android.content.Context r8 = r8.f17583a     // Catch: android.os.RemoteException -> L26
            java.lang.String r7 = r8.getPackageName()     // Catch: android.os.RemoteException -> L26
            r3 = 0
            r5 = 0
            r6 = 0
            r2.B0(r3, r5, r6, r7)     // Catch: android.os.RemoteException -> L26
            goto L3a
        L26:
            r0 = move-exception
            r8 = r0
            goto L3e
        L29:
            long r3 = r8.f17227c     // Catch: android.os.RemoteException -> L26
            java.lang.String r5 = r8.f17225a     // Catch: android.os.RemoteException -> L26
            java.lang.String r6 = r8.f17226b     // Catch: android.os.RemoteException -> L26
            Re.R0 r8 = r1.f18141a     // Catch: android.os.RemoteException -> L26
            android.content.Context r8 = r8.f17583a     // Catch: android.os.RemoteException -> L26
            java.lang.String r7 = r8.getPackageName()     // Catch: android.os.RemoteException -> L26
            r2.B0(r3, r5, r6, r7)     // Catch: android.os.RemoteException -> L26
        L3a:
            r1.A()     // Catch: android.os.RemoteException -> L26
            return
        L3e:
            Re.m0 r0 = r1.j()
            java.lang.String r1 = "Failed to send current screen to the service"
            Re.o0 r0 = r0.f17991f
            r0.a(r8, r1)
            return
    }
}
