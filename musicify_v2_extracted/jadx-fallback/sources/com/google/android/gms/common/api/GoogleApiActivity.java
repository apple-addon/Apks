package com.google.android.gms.common.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.annotation.KeepName
public class GoogleApiActivity extends android.app.Activity implements android.content.DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f52818b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52819a;

    public GoogleApiActivity() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f52819a = r0
            return
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r4, int r5, android.content.Intent r6) {
            r3 = this;
            super.onActivityResult(r4, r5, r6)
            r0 = 0
            r1 = 1
            if (r4 != r1) goto L43
            android.content.Intent r4 = r3.getIntent()
            java.lang.String r2 = "notify_manager"
            boolean r4 = r4.getBooleanExtra(r2, r1)
            r3.f52819a = r0
            r3.setResult(r5, r6)
            if (r4 == 0) goto L4b
            le.e r4 = p245le.C5400e.d(r3)
            r6 = -1
            if (r5 == r6) goto L38
            if (r5 == 0) goto L22
            goto L4b
        L22:
            je.b r5 = new je.b
            r0 = 13
            r1 = 0
            r5.<init>(r0, r1, r1)
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "failing_client_id"
            int r6 = r0.getIntExtra(r1, r6)
            r4.h(r5, r6)
            goto L4b
        L38:
            Ge.f r4 = r4.f64403H
            r5 = 3
            android.os.Message r5 = r4.obtainMessage(r5)
            r4.sendMessage(r5)
            goto L4b
        L43:
            r1 = 2
            if (r4 != r1) goto L4b
            r3.f52819a = r0
            r3.setResult(r5, r6)
        L4b:
            r3.finish()
            return
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r1) {
            r0 = this;
            r1 = 0
            r0.f52819a = r1
            r0.setResult(r1)
            r0.finish()
            return
    }

    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r11) {
            r10 = this;
            super.onCreate(r11)
            if (r11 == 0) goto Ld
            java.lang.String r0 = "resolution"
            int r11 = r11.getInt(r0)
            r10.f52819a = r11
        Ld:
            int r11 = r10.f52819a
            r0 = 1
            if (r11 == r0) goto Laf
            android.content.Intent r11 = r10.getIntent()
            android.os.Bundle r11 = r11.getExtras()
            if (r11 != 0) goto L20
            r10.finish()
            return
        L20:
            java.lang.String r1 = "pending_intent"
            java.lang.Object r1 = r11.get(r1)
            android.app.PendingIntent r1 = (android.app.PendingIntent) r1
            java.lang.String r2 = "error_code"
            java.lang.Object r2 = r11.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r1 != 0) goto L39
            if (r2 == 0) goto L35
            goto L39
        L35:
            r10.finish()
            return
        L39:
            if (r1 == 0) goto La0
            android.content.IntentSender r4 = r1.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> L4b android.content.ActivityNotFoundException -> L50
            r9 = 0
            r5 = 1
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r10
            r3.startIntentSenderForResult(r4, r5, r6, r7, r8, r9)     // Catch: android.content.IntentSender.SendIntentException -> L4c android.content.ActivityNotFoundException -> L51
            r3.f52819a = r0     // Catch: android.content.IntentSender.SendIntentException -> L4c android.content.ActivityNotFoundException -> L51
            return
        L4b:
            r3 = r10
        L4c:
            r3.finish()
            goto Laf
        L50:
            r3 = r10
        L51:
            java.lang.String r10 = "notify_manager"
            boolean r10 = r11.getBoolean(r10, r0)
            if (r10 == 0) goto L74
            le.e r10 = p245le.C5400e.d(r3)
            je.b r11 = new je.b
            r1 = 22
            r2 = 0
            r11.<init>(r1, r2, r2)
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "failing_client_id"
            r4 = -1
            int r1 = r1.getIntExtra(r2, r4)
            r10.h(r11, r1)
            goto L9a
        L74:
            java.lang.String r10 = r1.toString()
            int r11 = r10.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r11 = r11 + 36
            r1.<init>(r11)
            java.lang.String r11 = "Activity not found while launching "
            java.lang.String r2 = "."
            java.lang.String r10 = F9.k.c(r1, r11, r10, r2)
            java.lang.String r11 = android.os.Build.FINGERPRINT
            java.lang.String r1 = "generic"
            boolean r11 = r11.contains(r1)
            if (r11 == 0) goto L9a
            java.lang.String r11 = " This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store."
            r10.concat(r11)
        L9a:
            r3.f52819a = r0
            r3.finish()
            goto Laf
        La0:
            r3 = r10
            p283ne.C5538m.h(r2)
            int r10 = r2.intValue()
            je.e r11 = p206je.C5158e.f61153d
            r11.c(r3, r10, r3)
            r3.f52819a = r0
        Laf:
            return
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "resolution"
            int r1 = r2.f52819a
            r3.putInt(r0, r1)
            super.onSaveInstanceState(r3)
            return
    }
}
