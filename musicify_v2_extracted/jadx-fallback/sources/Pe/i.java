package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends Le.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ve.l f15421f;

    public i(Ve.l r1) {
            r0 = this;
            r0.f15421f = r1
            r0.<init>()
            return
    }

    @Override // Le.f
    public final void N0(Le.b r5) throws android.os.RemoteException {
            r4 = this;
            com.google.android.gms.common.api.Status r5 = r5.f11695a
            Ve.l r4 = r4.f15421f
            if (r5 != 0) goto L19
            ke.b r5 = new ke.b
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 8
            java.lang.String r2 = "Got null status from location service"
            r3 = 0
            r0.<init>(r1, r2, r3, r3)
            r5.<init>(r0)
            r4.c(r5)
            return
        L19:
            int r0 = r5.f52827a
            if (r0 != 0) goto L23
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.b(r5)
            return
        L23:
            ke.b r5 = O2.j.g(r5)
            r4.c(r5)
            return
    }

    @Override // Le.f
    public final void c() {
            r0 = this;
            return
    }
}
