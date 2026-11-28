package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.MessagingAnalytics;
import ie.AbstractC19147b;
import ie.C19146a;
import java.util.concurrent.ExecutionException;
import p452Ve.C7204n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC19147b {
    @Override // ie.AbstractC19147b
    /* JADX INFO: renamed from: a */
    public final int mo23029a(Context context, C19146a c19146a) {
        try {
            return ((Integer) C7204n.m9689a(new FcmBroadcastProcessor(context).process(c19146a.f61355a))).intValue();
        } catch (InterruptedException | ExecutionException unused) {
            return 500;
        }
    }

    @Override // ie.AbstractC19147b
    /* JADX INFO: renamed from: b */
    public final void mo23030b(Bundle bundle) {
        Intent intentPutExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle);
        if (MessagingAnalytics.shouldUploadScionMetrics(intentPutExtras)) {
            MessagingAnalytics.logNotificationDismiss(intentPutExtras);
        }
    }
}
