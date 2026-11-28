package androidx.credentials.playservices;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/credentials/playservices/IdentityCredentialApiHiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "credentials-play-services-auth_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class IdentityCredentialApiHiddenActivity extends android.app.Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.ResultReceiver f30548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30549b;

    public IdentityCredentialApiHiddenActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r3, int r4, android.content.Intent r5) {
            r2 = this;
            super.onActivityResult(r3, r4, r5)
            android.os.ResultReceiver r0 = r2.f30548a
            if (r0 == 0) goto Lc
            java.util.Set<java.lang.Integer> r1 = D2.a.f2539a
            D2.a.C0025a.b(r0, r3, r4, r5)
        Lc:
            r3 = 0
            r2.f30549b = r3
            r2.finish()
            return
    }

    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r9) {
            r8 = this;
            super.onCreate(r9)
            r0 = 0
            r8.overridePendingTransition(r0, r0)
            android.content.Intent r1 = r8.getIntent()
            java.lang.String r2 = "RESULT_RECEIVER"
            android.os.Parcelable r1 = r1.getParcelableExtra(r2)
            android.os.ResultReceiver r1 = (android.os.ResultReceiver) r1
            r8.f30548a = r1
            if (r1 != 0) goto L1a
            r8.finish()
        L1a:
            if (r9 == 0) goto L24
            java.lang.String r1 = "androidx.credentials.playservices.AWAITING_RESULT"
            boolean r9 = r9.getBoolean(r1, r0)
            r8.f30549b = r9
        L24:
            boolean r9 = r8.f30549b
            if (r9 == 0) goto L29
            return
        L29:
            android.content.Intent r9 = r8.getIntent()
            java.lang.String r0 = "EXTRA_GET_CREDENTIAL_INTENT"
            android.os.Parcelable r9 = r9.getParcelableExtra(r0)
            android.app.PendingIntent r9 = (android.app.PendingIntent) r9
            if (r9 == 0) goto L47
            android.content.IntentSender r1 = r9.getIntentSender()
            int r2 = D2.a.f2540b
            r4 = 0
            r5 = 0
            r3 = 0
            r6 = 0
            r7 = 0
            r0 = r8
            r0.startIntentSenderForResult(r1, r2, r3, r4, r5, r6, r7)
            return
        L47:
            r0 = r8
            android.os.ResultReceiver r8 = r0.f30548a
            if (r8 == 0) goto L55
            java.util.Set<java.lang.Integer> r9 = D2.a.f2539a
            java.lang.String r9 = "GET_UNKNOWN"
            java.lang.String r1 = "Internal error"
            D2.a.C0025a.a(r8, r9, r1)
        L55:
            r0.finish()
            return
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "androidx.credentials.playservices.AWAITING_RESULT"
            boolean r1 = r2.f30549b
            r3.putBoolean(r0, r1)
            super.onSaveInstanceState(r3)
            return
    }
}
