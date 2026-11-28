package Fe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p283ne.AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12451000(0xbdfcb8, float:1.7447567E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final /* synthetic */ android.os.IInterface s(android.os.IBinder r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            java.lang.String r1 = "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService"
            android.os.IInterface r1 = r2.queryLocalInterface(r1)
            boolean r0 = r1 instanceof Fe.e
            if (r0 == 0) goto L11
            Fe.e r1 = (Fe.e) r1
            return r1
        L11:
            Fe.e r1 = new Fe.e
            r1.<init>(r2)
            return r1
    }

    @Override // p283ne.AbstractC5527b
    public final p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = Fe.b.f4399b
            return r0
    }
}
