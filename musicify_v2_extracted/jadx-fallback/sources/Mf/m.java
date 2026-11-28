package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends Mf.l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rf.B f12506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12507i;

    public m(Mf.p r1, Ve.l r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f12507i = r1
            r0.<init>(r1, r2)
            Rf.B r1 = new Rf.B
            java.lang.String r2 = "OnRequestIntegrityTokenCallback"
            r1.<init>(r2)
            r0.f12506h = r1
            return
    }

    @Override // Mf.l, Rf.A
    public final void k(android.os.Bundle r6) throws android.os.RemoteException {
            r5 = this;
            super.k(r6)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            Rf.B r1 = r5.f12506h
            java.lang.String r2 = "onRequestExpressIntegrityToken"
            r1.b(r2, r0)
            Mf.p r0 = r5.f12507i
            Kf.f r0 = r0.f12514d
            Mf.a r0 = r0.e(r6)
            Ve.l r5 = r5.f12504f
            if (r0 == 0) goto L1d
            r5.c(r0)
            return
        L1d:
            java.lang.String r0 = "request.token.sid"
            r6.getLong(r0)
            int r0 = android.os.Process.myUid()
            int r1 = android.os.Process.myPid()
            java.lang.String r2 = "UID: ["
            java.lang.String r3 = "]  PID: ["
            java.lang.String r4 = "] "
            java.lang.String r0 = B3.b.a(r2, r0, r3, r1, r4)
            java.lang.String r1 = "IntegrityDialogWrapper"
            r0.concat(r1)
            java.lang.String r0 = "token"
            java.lang.String r6 = r6.getString(r0)
            if (r6 == 0) goto L4a
            Mf.r r0 = new Mf.r
            r0.<init>(r6)
            r5.d(r0)
            return
        L4a:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null token"
            r5.<init>(r6)
            throw r5
    }
}
