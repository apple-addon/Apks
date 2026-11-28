package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Mf.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Mf.v f12499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f12500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f12501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ve.l f12502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12503g;

    public k(Mf.p r1, Ve.l r2, Mf.v r3, long r4, long r6, Ve.l r8) {
            r0 = this;
            r0.f12499c = r3
            r0.f12500d = r4
            r0.f12501e = r6
            r0.f12502f = r8
            java.util.Objects.requireNonNull(r1)
            r0.f12503g = r1
            r0.<init>(r1, r2)
            return
    }

    @Override // Rf.C
    public final void b() {
            r9 = this;
            Mf.v r2 = r9.f12499c
            Ve.l r7 = r9.f12502f
            Mf.p r1 = r9.f12503g
            boolean r0 = Mf.p.c(r1)
            r8 = 0
            if (r0 == 0) goto L17
            Mf.a r0 = new Mf.a
            r1 = -2
            r0.<init>(r1, r8)
            r9.a(r0)
            return
        L17:
            Ve.l r0 = r1.f12513c
            Ve.F r3 = r0.f24187a
            boolean r3 = r3.o()
            if (r3 == 0) goto L3d
            Ve.F r0 = r0.f24187a
            java.lang.Object r0 = r0.k()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3 = 83420000(0x4f8e360, float:5.851333E-36)
            if (r0 >= r3) goto L3d
            Mf.a r0 = new Mf.a
            r1 = -14
            r0.<init>(r1, r8)
            r9.a(r0)
            return
        L3d:
            Rf.d r0 = r1.f12515e     // Catch: android.os.RemoteException -> L52
            Rf.y r0 = r0.f18271n     // Catch: android.os.RemoteException -> L52
            long r3 = r9.f12500d     // Catch: android.os.RemoteException -> L52
            long r5 = r9.f12501e     // Catch: android.os.RemoteException -> L52
            android.os.Bundle r3 = Mf.p.a(r1, r2, r3, r5)     // Catch: android.os.RemoteException -> L52
            Mf.m r4 = new Mf.m     // Catch: android.os.RemoteException -> L52
            r4.<init>(r1, r7)     // Catch: android.os.RemoteException -> L52
            r0.C1(r3, r4)     // Catch: android.os.RemoteException -> L52
            return
        L52:
            r0 = move-exception
            long r3 = r9.f12500d
            java.lang.Long r9 = java.lang.Long.valueOf(r3)
            Rf.o r2 = r2.f12523a
            java.lang.Object[] r9 = new java.lang.Object[]{r8, r2, r9}
            java.lang.String r2 = "requestExpressIntegrityToken(%s, %s, %s)"
            Rf.B r1 = r1.f12511a
            r1.a(r0, r2, r9)
            Mf.a r9 = new Mf.a
            r1 = -100
            r9.<init>(r1, r0)
            r7.c(r9)
            return
    }
}
