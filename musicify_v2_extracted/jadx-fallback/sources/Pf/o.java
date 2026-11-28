package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pf.p f15444a;

    public /* synthetic */ o(Pf.p r1) {
            r0 = this;
            r0.<init>()
            r0.f15444a = r1
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
            r3 = this;
            Pf.p r0 = r3.f15444a
            Pf.g r1 = r0.f15447b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "ServiceConnectionImpl.onServiceConnected(%s)"
            r1.a(r2, r4)
            Pf.m r4 = new Pf.m
            r4.<init>(r3, r5)
            android.os.Handler r3 = r0.a()
            r3.post(r4)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r4) {
            r3 = this;
            Pf.p r0 = r3.f15444a
            Pf.g r1 = r0.f15447b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "ServiceConnectionImpl.onServiceDisconnected(%s)"
            r1.a(r2, r4)
            Pf.n r4 = new Pf.n
            r4.<init>(r3)
            android.os.Handler r3 = r0.a()
            r3.post(r4)
            return
    }
}
