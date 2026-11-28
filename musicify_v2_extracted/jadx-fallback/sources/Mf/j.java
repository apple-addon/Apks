package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Mf.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f12496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ve.l f12497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12498e;

    public j(Mf.p r1, Ve.l r2, long r3, Ve.l r5) {
            r0 = this;
            r0.f12496c = r3
            r0.f12497d = r5
            java.util.Objects.requireNonNull(r1)
            r0.f12498e = r1
            r0.<init>(r1, r2)
            return
    }

    @Override // Rf.C
    public final void b() {
            r7 = this;
            Ve.l r0 = r7.f12497d
            long r1 = r7.f12496c
            Mf.p r3 = r7.f12498e
            boolean r4 = Mf.p.c(r3)
            r5 = 0
            if (r4 == 0) goto L17
            Mf.a r0 = new Mf.a
            r1 = -2
            r0.<init>(r1, r5)
            r7.a(r0)
            return
        L17:
            Ve.l r4 = r3.f12513c
            Ve.F r6 = r4.f24187a
            boolean r6 = r6.o()
            if (r6 == 0) goto L3d
            Ve.F r4 = r4.f24187a
            java.lang.Object r4 = r4.k()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r6 = 83420000(0x4f8e360, float:5.851333E-36)
            if (r4 >= r6) goto L3d
            Mf.a r0 = new Mf.a
            r1 = -14
            r0.<init>(r1, r5)
            r7.a(r0)
            return
        L3d:
            Rf.d r7 = r3.f12515e     // Catch: android.os.RemoteException -> L4e
            Rf.y r7 = r7.f18271n     // Catch: android.os.RemoteException -> L4e
            android.os.Bundle r4 = Mf.p.b(r3, r1)     // Catch: android.os.RemoteException -> L4e
            Mf.n r5 = new Mf.n     // Catch: android.os.RemoteException -> L4e
            r5.<init>(r3, r0)     // Catch: android.os.RemoteException -> L4e
            r7.c2(r4, r5)     // Catch: android.os.RemoteException -> L4e
            return
        L4e:
            r7 = move-exception
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "warmUpIntegrityToken(%s)"
            Rf.B r3 = r3.f12511a
            r3.a(r7, r2, r1)
            Mf.a r1 = new Mf.a
            r2 = -100
            r1.<init>(r2, r7)
            r0.c(r1)
            return
    }
}
