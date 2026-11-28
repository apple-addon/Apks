package com.google.android.play.agesignals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class AgeSharingConsentWrapperActivity extends android.app.Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.ResultReceiver f55372a;

    public AgeSharingConsentWrapperActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r1, int r2, android.content.Intent r3) {
            r0 = this;
            super.onActivityResult(r1, r2, r3)
            if (r1 != 0) goto L31
            android.os.ResultReceiver r1 = r0.f55372a
            if (r1 == 0) goto L31
            r1 = -1
            if (r2 != r1) goto L26
            if (r3 == 0) goto L26
            android.os.Bundle r1 = r3.getExtras()
            java.lang.String r2 = "AGE_SHARING_USER_ACTION"
            boolean r1 = r1.getBoolean(r2)
            if (r1 == 0) goto L26
            android.os.ResultReceiver r1 = r0.f55372a
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r3 = 1
            r1.send(r3, r2)
            goto L31
        L26:
            android.os.ResultReceiver r1 = r0.f55372a
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r3 = 2
            r1.send(r3, r2)
        L31:
            r0.finish()
            return
    }

    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r12) {
            r11 = this;
            android.content.Intent r0 = r11.getIntent()
            java.lang.String r1 = "window_flags"
            r2 = 0
            int r0 = r0.getIntExtra(r1, r2)
            r2 = 0
            if (r0 == 0) goto L23
            android.view.Window r3 = r11.getWindow()
            android.view.View r3 = r3.getDecorView()
            r3.setSystemUiVisibility(r0)
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            r3.putExtra(r1, r0)
            r7 = r3
            goto L24
        L23:
            r7 = r2
        L24:
            super.onCreate(r12)
            java.lang.String r0 = "result_receiver"
            if (r12 != 0) goto L7f
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r0)
            android.os.ResultReceiver r12 = (android.os.ResultReceiver) r12
            r11.f55372a = r12
            android.content.Intent r12 = r11.getIntent()
            android.os.Bundle r12 = r12.getExtras()
            if (r12 == 0) goto L4a
            java.lang.String r0 = "confirmation_intent"
            java.lang.Object r0 = r12.get(r0)
            r2 = r0
            android.app.PendingIntent r2 = (android.app.PendingIntent) r2
        L4a:
            r0 = 3
            if (r12 == 0) goto L4f
            if (r2 != 0) goto L51
        L4f:
            r4 = r11
            goto L6f
        L51:
            android.content.IntentSender r5 = r2.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> L5e
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r4 = r11
            r4.startIntentSenderForResult(r5, r6, r7, r8, r9, r10)     // Catch: android.content.IntentSender.SendIntentException -> L5f
            return
        L5e:
            r4 = r11
        L5f:
            android.os.ResultReceiver r11 = r4.f55372a
            if (r11 == 0) goto L6b
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            r11.send(r0, r12)
        L6b:
            r4.finish()
            return
        L6f:
            android.os.ResultReceiver r11 = r4.f55372a
            if (r11 == 0) goto L7b
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            r11.send(r0, r12)
        L7b:
            r4.finish()
            return
        L7f:
            r4 = r11
            android.os.Parcelable r11 = r12.getParcelable(r0)
            android.os.ResultReceiver r11 = (android.os.ResultReceiver) r11
            r4.f55372a = r11
            return
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "result_receiver"
            android.os.ResultReceiver r1 = r1.f55372a
            r2.putParcelable(r0, r1)
            return
    }
}
