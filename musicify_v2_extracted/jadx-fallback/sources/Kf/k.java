package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f10987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Kf.q f10988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Kf.p f10989d;

    public k(Kf.p r1, Ve.l r2, Ve.l r3, Kf.q r4) {
            r0 = this;
            r0.f10987b = r3
            r0.f10988c = r4
            r0.f10989d = r1
            r0.<init>(r2)
            return
    }

    @Override // Me.e
    public final void a(java.lang.Exception r2) {
            r1 = this;
            boolean r0 = r2 instanceof Me.o
            if (r0 == 0) goto Le
            Kf.c r2 = new Kf.c
            r0 = -5
            r2.<init>(r0)
            super.a(r2)
            return
        Le:
            super.a(r2)
            return
    }

    @Override // Me.e
    public final void b() {
            r7 = this;
            Ve.l r0 = r7.f10987b
            Kf.p r1 = r7.f10989d     // Catch: android.os.RemoteException -> L26
            Me.n r2 = r1.f11001c     // Catch: android.os.RemoteException -> L26
            Lf.b r2 = r2.f12483m     // Catch: android.os.RemoteException -> L26
            android.content.Context r3 = r1.f11000b     // Catch: android.os.RemoteException -> L26
            java.lang.String r3 = r3.getPackageName()     // Catch: android.os.RemoteException -> L26
            android.os.Bundle r4 = new android.os.Bundle     // Catch: android.os.RemoteException -> L26
            r4.<init>()     // Catch: android.os.RemoteException -> L26
            java.lang.String r5 = "playcore.version.code"
            r6 = 4
            r4.putInt(r5, r6)     // Catch: android.os.RemoteException -> L26
            Kf.n r5 = new Kf.n     // Catch: android.os.RemoteException -> L26
            Kf.q r7 = r7.f10988c     // Catch: android.os.RemoteException -> L26
            android.app.Activity r7 = r7.f11002a     // Catch: android.os.RemoteException -> L26
            r5.<init>(r1, r0, r7)     // Catch: android.os.RemoteException -> L26
            r2.E2(r3, r4, r5)     // Catch: android.os.RemoteException -> L26
            return
        L26:
            r7 = move-exception
            Me.d r1 = Kf.p.f10998d
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "requestAgeSignalsAccess failed."
            r1.b(r7, r3, r2)
            Kf.c r7 = new Kf.c
            r1 = -100
            r7.<init>(r1)
            r0.c(r7)
            return
    }
}
