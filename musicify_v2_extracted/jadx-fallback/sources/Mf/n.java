package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends Mf.l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rf.B f12508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12509i;

    public n(Mf.p r1, Ve.l r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f12509i = r1
            r0.<init>(r1, r2)
            Rf.B r1 = new Rf.B
            java.lang.String r2 = "OnWarmUpIntegrityTokenCallback"
            r1.<init>(r2)
            r0.f12508h = r1
            return
    }

    @Override // Mf.l, Rf.A
    public final void d3(android.os.Bundle r4) throws android.os.RemoteException {
            r3 = this;
            super.d3(r4)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            Rf.B r1 = r3.f12508h
            java.lang.String r2 = "onWarmUpExpressIntegrityToken"
            r1.b(r2, r0)
            Mf.p r0 = r3.f12509i
            Kf.f r0 = r0.f12514d
            Mf.a r0 = r0.e(r4)
            Ve.l r3 = r3.f12504f
            if (r0 == 0) goto L1d
            r3.c(r0)
            return
        L1d:
            java.lang.String r0 = "warm.up.sid"
            long r0 = r4.getLong(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r3.d(r4)
            return
    }
}
