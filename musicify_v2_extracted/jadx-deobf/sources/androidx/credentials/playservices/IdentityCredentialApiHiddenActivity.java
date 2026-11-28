package androidx.credentials.playservices;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p068D2.C0772a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/credentials/playservices/IdentityCredentialApiHiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "credentials-play-services-auth_release"}, m26488k = 1, m26489mv = {1, 9, 0}, m26491xi = 48)
public class IdentityCredentialApiHiddenActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public ResultReceiver f31001a;

    /* JADX INFO: renamed from: b */
    public boolean f31002b;

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        ResultReceiver resultReceiver = this.f31001a;
        if (resultReceiver != null) {
            Set<Integer> set = C0772a.f2538a;
            C0772a.a.m1404b(resultReceiver, i10, i11, intent);
        }
        this.f31002b = false;
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws IntentSender.SendIntentException {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f31001a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f31002b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f31002b) {
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("EXTRA_GET_CREDENTIAL_INTENT");
        if (pendingIntent != null) {
            startIntentSenderForResult(pendingIntent.getIntentSender(), C0772a.f2539b, null, 0, 0, 0, null);
            return;
        }
        ResultReceiver resultReceiver2 = this.f31001a;
        if (resultReceiver2 != null) {
            Set<Integer> set = C0772a.f2538a;
            C0772a.a.m1403a(resultReceiver2, "GET_UNKNOWN", "Internal error");
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f31002b);
        super.onSaveInstanceState(outState);
    }
}
