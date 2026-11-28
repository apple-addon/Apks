package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4764g extends com.google.android.gms.internal.play_billing.BinderC4772i {
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int r7, android.os.Parcel r8, android.os.Parcel r9) throws android.os.RemoteException {
            r6 = this;
            r0 = 0
            r1 = 1
            if (r7 != r1) goto L62
            android.os.Parcelable$Creator r7 = android.os.Bundle.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.play_billing.C4776j.a(r8)
            android.os.Bundle r7 = (android.os.Bundle) r7
            com.google.android.gms.internal.play_billing.BinderC4772i.A(r8)
            s6.F r6 = (p377s6.F) r6
            r8 = 5
            java.lang.String r2 = "BillingClient"
            s6.A r3 = r6.f75244g
            if (r3 != 0) goto L1e
            int r6 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r2, r8)
            goto L5e
        L1e:
            r4 = 0
            if (r7 != 0) goto L25
            r3.send(r0, r4)
            goto L5e
        L25:
            java.lang.ref.WeakReference r6 = r6.f75243f
            java.lang.Object r6 = r6.get()
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.String r5 = "KEY_LAUNCH_INTENT"
            android.os.Parcelable r7 = r7.getParcelable(r5)
            android.app.PendingIntent r7 = (android.app.PendingIntent) r7
            if (r6 == 0) goto L56
            if (r7 != 0) goto L3a
            goto L56
        L3a:
            android.content.Intent r8 = new android.content.Intent     // Catch: java.util.concurrent.CancellationException -> L4f
            java.lang.Class<com.android.billingclient.api.ProxyBillingActivity> r5 = com.android.billingclient.api.ProxyBillingActivity.class
            r8.<init>(r6, r5)     // Catch: java.util.concurrent.CancellationException -> L4f
            java.lang.String r5 = "in_app_message_result_receiver"
            r8.putExtra(r5, r3)     // Catch: java.util.concurrent.CancellationException -> L4f
            java.lang.String r5 = "IN_APP_MESSAGE_INTENT"
            r8.putExtra(r5, r7)     // Catch: java.util.concurrent.CancellationException -> L4f
            r6.startActivity(r8)     // Catch: java.util.concurrent.CancellationException -> L4f
            goto L5e
        L4f:
            r3.send(r0, r4)
            com.google.android.gms.internal.play_billing.C.h(r2)
            goto L5e
        L56:
            r3.send(r0, r4)
            int r6 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r2, r8)
        L5e:
            r9.writeNoException()
            return r1
        L62:
            return r0
    }
}
