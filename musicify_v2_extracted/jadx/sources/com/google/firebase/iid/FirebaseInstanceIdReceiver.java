package com.google.firebase.iid;

import Ve.n;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.MessagingAnalytics;
import java.util.concurrent.ExecutionException;
import p186ie.AbstractC5064b;
import p186ie.C5063a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC5064b {
    @Override // p186ie.AbstractC5064b
    public final int a(Context context, C5063a c5063a) {
        try {
            return ((Integer) n.a(new FcmBroadcastProcessor(context).process(c5063a.f59787a))).intValue();
        } catch (InterruptedException | ExecutionException unused) {
            return 500;
        }
    }

    @Override // p186ie.AbstractC5064b
    public final void b(Bundle bundle) {
        Intent intentPutExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle);
        if (MessagingAnalytics.shouldUploadScionMetrics(intentPutExtras)) {
            MessagingAnalytics.logNotificationDismiss(intentPutExtras);
        }
    }
}
