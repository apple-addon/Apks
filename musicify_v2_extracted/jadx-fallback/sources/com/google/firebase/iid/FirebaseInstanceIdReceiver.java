package com.google.firebase.iid;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseInstanceIdReceiver extends p186ie.AbstractC5064b {
    public FirebaseInstanceIdReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p186ie.AbstractC5064b
    public final int a(android.content.Context r1, p186ie.C5063a r2) {
            r0 = this;
            com.google.firebase.messaging.FcmBroadcastProcessor r0 = new com.google.firebase.messaging.FcmBroadcastProcessor     // Catch: java.lang.Throwable -> L16
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L16
            android.content.Intent r1 = r2.f59787a     // Catch: java.lang.Throwable -> L16
            Ve.k r0 = r0.process(r1)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r0 = Ve.n.a(r0)     // Catch: java.lang.Throwable -> L16
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L16
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L16
            return r0
        L16:
            r0 = 500(0x1f4, float:7.0E-43)
            return r0
    }

    @Override // p186ie.AbstractC5064b
    public final void b(android.os.Bundle r2) {
            r1 = this;
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "com.google.firebase.messaging.NOTIFICATION_DISMISS"
            r1.<init>(r0)
            android.content.Intent r1 = r1.putExtras(r2)
            boolean r2 = com.google.firebase.messaging.MessagingAnalytics.shouldUploadScionMetrics(r1)
            if (r2 == 0) goto L14
            com.google.firebase.messaging.MessagingAnalytics.logNotificationDismiss(r1)
        L14:
            return
    }
}
