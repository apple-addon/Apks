package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class W0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.V0 f17659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Re.k4 f17660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ android.os.Bundle f17661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Re.V f17662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.String f17663e;

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.V r0 = r4.f17662d
            Re.V0 r1 = r4.f17659a
            Re.c4 r2 = r1.f17654f
            r2.i0()
            Re.k4 r2 = r4.f17660b
            android.os.Bundle r3 = r4.f17661c
            Re.c4 r1 = r1.f17654f
            java.util.List r2 = r1.o(r2, r3)
            r0.H2(r2)     // Catch: android.os.RemoteException -> L17
            return
        L17:
            r0 = move-exception
            Re.m0 r1 = r1.j()
            Re.o0 r1 = r1.f17991f
            java.lang.String r4 = r4.f17663e
            java.lang.String r2 = "Failed to return trigger URIs for app"
            r1.c(r2, r4, r0)
            return
    }
}
