package Rf;

/* JADX INFO: renamed from: Rf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC2017c implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rf.C2018d f18257a;

    public /* synthetic */ ServiceConnectionC2017c(Rf.C2018d r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f18257a = r1
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
            r3 = this;
            Rf.d r0 = r3.f18257a
            Rf.B r1 = r0.f18260b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "ServiceConnectionImpl.onServiceConnected(%s)"
            r1.b(r2, r4)
            Rf.a r4 = new Rf.a
            r4.<init>(r3, r5)
            android.os.Handler r3 = r0.a()
            r3.post(r4)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r4) {
            r3 = this;
            Rf.d r0 = r3.f18257a
            Rf.B r1 = r0.f18260b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "ServiceConnectionImpl.onServiceDisconnected(%s)"
            r1.b(r2, r4)
            Rf.b r4 = new Rf.b
            r4.<init>(r3)
            android.os.Handler r3 = r0.a()
            r3.post(r4)
            return
    }
}
