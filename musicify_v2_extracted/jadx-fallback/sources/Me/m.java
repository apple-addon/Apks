package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Me.n f12470a;

    public /* synthetic */ m(Me.n r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f12470a = r1
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
            r3 = this;
            Me.n r0 = r3.f12470a
            Me.d r1 = r0.f12473b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "ServiceConnectionImpl.onServiceConnected(%s)"
            r1.c(r2, r4)
            Me.k r4 = new Me.k
            r4.<init>(r3, r5)
            android.os.Handler r3 = r0.a()
            r3.post(r4)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r4) {
            r3 = this;
            Me.n r0 = r3.f12470a
            Me.d r1 = r0.f12473b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "ServiceConnectionImpl.onServiceDisconnected(%s)"
            r1.c(r2, r4)
            Me.l r4 = new Me.l
            r4.<init>(r3)
            android.os.Handler r3 = r0.a()
            r3.post(r4)
            return
    }
}
