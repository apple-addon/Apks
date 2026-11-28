package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1391e1 f8205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q f8206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8207c;

    public /* synthetic */ O(J4.C1391e1 r1, Zf.q r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f8205a = r1
            r0.f8206b = r2
            r0.f8207c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Zf.q r0 = r3.f8206b
            int r1 = r3.f8207c
            J4.e1 r3 = r3.f8205a
            r3.getClass()
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            J4.v4 r0 = (J4.v4) r0     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            java.lang.String r2 = "SessionResult must not be null"
            F3.m.u(r0, r2)     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            goto L30
        L15:
            r0 = move-exception
            goto L19
        L17:
            r0 = move-exception
            goto L25
        L19:
            java.lang.String r2 = "Session operation failed"
            C3.C1005x.h(r2, r0)
            J4.v4 r0 = new J4.v4
            r2 = -1
            r0.<init>(r2)
            goto L30
        L25:
            java.lang.String r2 = "Session operation cancelled"
            C3.C1005x.h(r2, r0)
            J4.v4 r0 = new J4.v4
            r2 = 1
            r0.<init>(r2)
        L30:
            J4.r r2 = r3.f8491D
            if (r2 != 0) goto L35
            goto L44
        L35:
            J4.z1 r3 = r3.f8499c     // Catch: android.os.RemoteException -> L3f
            android.os.Bundle r0 = r0.b()     // Catch: android.os.RemoteException -> L3f
            r2.z2(r3, r1, r0)     // Catch: android.os.RemoteException -> L3f
            goto L44
        L3f:
            java.lang.String r3 = "Error in sending"
            C3.C1005x.g(r3)
        L44:
            return
    }
}
