package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.K2 f17558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Re.k4 f17559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Re.C1916g f17560c;

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.k4 r0 = r3.f17559b
            Re.g r1 = r3.f17560c
            Re.K2 r3 = r3.f17558a
            Re.U r2 = r3.f17447d
            if (r2 != 0) goto L16
            Re.m0 r3 = r3.j()
            java.lang.String r0 = "[sgtm] Discarding data. Failed to update batch upload status."
            Re.o0 r3 = r3.f17991f
            r3.b(r0)
            return
        L16:
            r2.J(r0, r1)     // Catch: android.os.RemoteException -> L1d
            r3.A()     // Catch: android.os.RemoteException -> L1d
            return
        L1d:
            r0 = move-exception
            Re.m0 r3 = r3.j()
            long r1 = r1.f17837a
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            Re.o0 r3 = r3.f17991f
            java.lang.String r2 = "[sgtm] Failed to update batch upload status, rowId, exception"
            r3.c(r2, r1, r0)
            return
    }
}
