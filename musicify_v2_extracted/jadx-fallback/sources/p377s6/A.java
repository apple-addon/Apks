package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends android.os.ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p377s6.InterfaceC6264h f75232a;

    public A(com.android.billingclient.api.b r1, android.os.Handler r2, p377s6.InterfaceC6264h r3) {
            r0 = this;
            r0.f75232a = r3
            r0.<init>(r2)
            return
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r3, android.os.Bundle r4) {
            r2 = this;
            s6.i r3 = new s6.i
            if (r4 != 0) goto L8
            r3.<init>()
            goto L1d
        L8:
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a
            java.lang.String r0 = "IN_APP_MESSAGE_RESPONSE_CODE"
            r1 = 0
            r4.getInt(r0, r1)
            java.lang.String r0 = "IN_APP_MESSAGE_PURCHASE_TOKEN"
            r4.getString(r0)
            java.lang.String r0 = "IN_APP_MESSAGE_PURCHASE_ID"
            r4.getString(r0)
            r3.<init>()
        L1d:
            s6.h r2 = r2.f75232a
            r2.onInAppMessageResponse(r3)
            return
    }
}
