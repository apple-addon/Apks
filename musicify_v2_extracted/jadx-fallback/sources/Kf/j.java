package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f10984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Kf.f f10985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Kf.p f10986d;

    public j(Kf.p r1, Ve.l r2, Ve.l r3, Kf.f r4) {
            r0 = this;
            r0.f10984b = r3
            r0.f10985c = r4
            r0.f10986d = r1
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
            Ve.l r0 = r7.f10984b
            Kf.p r1 = r7.f10986d     // Catch: android.os.RemoteException -> L22
            Me.n r2 = r1.f11001c     // Catch: android.os.RemoteException -> L22
            Lf.b r2 = r2.f12483m     // Catch: android.os.RemoteException -> L22
            android.content.Context r3 = r1.f11000b     // Catch: android.os.RemoteException -> L22
            java.lang.String r3 = r3.getPackageName()     // Catch: android.os.RemoteException -> L22
            android.os.Bundle r4 = new android.os.Bundle     // Catch: android.os.RemoteException -> L22
            r4.<init>()     // Catch: android.os.RemoteException -> L22
            java.lang.String r5 = "playcore.version.code"
            r6 = 4
            r4.putInt(r5, r6)     // Catch: android.os.RemoteException -> L22
            Kf.o r5 = new Kf.o     // Catch: android.os.RemoteException -> L22
            r5.<init>(r1, r0)     // Catch: android.os.RemoteException -> L22
            r2.r2(r3, r4, r5)     // Catch: android.os.RemoteException -> L22
            return
        L22:
            r1 = move-exception
            Me.d r2 = Kf.p.f10998d
            Kf.f r7 = r7.f10985c
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r3 = "checkAgeSignals(%s)"
            r2.b(r1, r3, r7)
            Kf.c r7 = new Kf.c
            r1 = -100
            r7.<init>(r1)
            r0.c(r7)
            return
    }
}
