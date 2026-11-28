package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q implements Ve.InterfaceC2599b {
    @Override // Ve.InterfaceC2599b
    public final java.lang.Object c(Ve.k r4) throws java.lang.Exception {
            r3 = this;
            java.lang.Object r3 = r4.k()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 0
            if (r3 == 0) goto Le
            return r4
        Le:
            ke.b r3 = new ke.b
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 13
            java.lang.String r2 = "listener already unregistered"
            r0.<init>(r1, r2, r4, r4)
            r3.<init>(r0)
            throw r3
    }
}
