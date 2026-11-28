package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.b3;
import com.google.android.gms.internal.play_billing.d3;
import p377s6.O;
import p377s6.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ResultReceiver f37602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f37608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T f37609h;

    public static A2 a(int i10, Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return A2.NULL_BUNDLE_IN_ACTIVITY_RESULT;
            }
            return i10 == 5 ? A2.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : A2.REASON_UNSPECIFIED;
        }
        if (i10 == -1) {
            return A2.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 == 0) {
            return A2.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 != 3) {
            return i10 != 4 ? A2.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : A2.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
        }
        return A2.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    public final Intent b(A2 a10, long j10, boolean z10) {
        d dVar;
        Intent intentC = c();
        if (z10) {
            k kVar = this.f37608g;
            if (kVar != null && (dVar = kVar.f37752a) != null) {
                intentC.putExtra("RESPONSE_CODE", dVar.f37672a);
                intentC.putExtra("DEBUG_MESSAGE", dVar.f37674c);
            } else if (kVar == null || kVar.f37753b) {
                intentC.putExtra("RESPONSE_CODE", 6);
                intentC.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                d.a aVarA = d.a();
                aVarA.f37675a = 6;
                aVarA.f37677c = "An internal error occurred.";
                d dVarA = aVarA.a();
                int i10 = O.f75262a;
                intentC.putExtra("FAILURE_LOGGING_PAYLOAD", O.b(a10, 2, dVarA, null, F2.BROADCAST_ACTION_UNSPECIFIED).b());
            } else {
                intentC.putExtra("RESPONSE_CODE", 3);
                intentC.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
                d.a aVarA2 = d.a();
                aVarA2.f37675a = 3;
                aVarA2.f37677c = "Play Store is blocked.";
                d dVarA2 = aVarA2.a();
                A2 a11 = A2.PLAY_STORE_APP_BLOCKED;
                int i11 = O.f75262a;
                intentC.putExtra("FAILURE_LOGGING_PAYLOAD", O.b(a11, 2, dVarA2, null, F2.BROADCAST_ACTION_UNSPECIFIED).b());
            }
        } else {
            intentC.putExtra("RESPONSE_CODE", 6);
            intentC.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            d.a aVarA3 = d.a();
            aVarA3.f37675a = 6;
            aVarA3.f37677c = "An internal error occurred.";
            d dVarA3 = aVarA3.a();
            int i12 = O.f75262a;
            intentC.putExtra("FAILURE_LOGGING_PAYLOAD", O.b(a10, 2, dVarA3, null, F2.BROADCAST_ACTION_UNSPECIFIED).b());
        }
        intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentC.putExtra("billingClientTransactionId", j10);
        intentC.putExtra("wasServiceAutoReconnected", this.f37607f);
        return intentC;
    }

    public final Intent c() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[PHI: r11
      0x005c: PHI (r11v1 int) = (r11v0 int), (r11v13 int) binds: [B:28:0x0057, B:30:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        boolean z10;
        int i12;
        int i13;
        String string;
        Intent intentC;
        boolean z11;
        int i14;
        ResultReceiver resultReceiver;
        Bundle extras;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 100) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            i12 = C.e("ProxyBillingActivity", intent).f37672a;
            i13 = -1;
            if (i11 != -1) {
                Log.isLoggable("ProxyBillingActivity", 5);
                i13 = i11;
            } else if (i12 != 0) {
                i11 = -1;
                Log.isLoggable("ProxyBillingActivity", 5);
                i13 = i11;
            }
            if (true == z10) {
                Log.isLoggable("ProxyBillingActivity", 5);
            } else {
                Log.isLoggable("ProxyBillingActivity", 5);
            }
            if (a(i13, intent).equals(A2.REASON_UNSPECIFIED)) {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent2 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent2.setPackage(getApplicationContext().getPackageName());
                    intent2.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent2.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentC = intent2;
                } else {
                    intentC = c();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.f37606e);
                intentC.putExtra("wasServiceAutoReconnected", this.f37607f);
            } else {
                A2 a2A = a(i13, intent);
                long j10 = this.f37606e;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentC = b(a2A, j10, z11);
            }
            if (i10 == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i10 == 110) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            i12 = C.e("ProxyBillingActivity", intent).f37672a;
            i13 = -1;
            if (i11 != -1) {
                Log.isLoggable("ProxyBillingActivity", 5);
                i13 = i11;
            } else if (i12 != 0) {
                i11 = -1;
                Log.isLoggable("ProxyBillingActivity", 5);
                i13 = i11;
            }
            if (true == z10 || intent.getExtras() == null) {
                Log.isLoggable("ProxyBillingActivity", 5);
            }
            if (a(i13, intent).equals(A2.REASON_UNSPECIFIED)) {
                A2 a2A2 = a(i13, intent);
                long j11 = this.f37606e;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentC = b(a2A2, j11, z11);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent3 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent3.setPackage(getApplicationContext().getPackageName());
                    intent3.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent3.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentC = intent3;
                } else {
                    intentC = c();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.f37606e);
                intentC.putExtra("wasServiceAutoReconnected", this.f37607f);
            }
            if (i10 == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i10 == 101) {
            int i15 = C.f53942a;
            if (intent == null) {
                Log.isLoggable("ProxyBillingActivity", 5);
                intent = null;
            } else {
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    Log.isLoggable("ProxyBillingActivity", 5);
                } else {
                    i14 = extras2.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                }
                resultReceiver = this.f37602a;
                if (resultReceiver != null) {
                    if (intent == null) {
                        extras = null;
                    } else {
                        extras = intent.getExtras();
                    }
                    resultReceiver.send(i14, extras);
                }
            }
            i14 = 0;
            resultReceiver = this.f37602a;
            if (resultReceiver != null) {
                if (intent == null) {
                    extras = null;
                } else {
                    extras = intent.getExtras();
                }
                resultReceiver.send(i14, extras);
            }
        } else {
            int i16 = C.f53942a;
            Log.isLoggable("ProxyBillingActivity", 5);
        }
        this.f37603b = false;
        k kVar = this.f37608g;
        if (kVar != null) {
            kVar.f37752a = null;
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zContainsKey;
        int i10;
        PendingIntent pendingIntent;
        ProxyBillingActivity proxyBillingActivity;
        Bundle bundle2;
        Bundle bundle3;
        super.onCreate(bundle);
        if (bundle == null) {
            zContainsKey = getIntent() == null ? false : getIntent().hasExtra("IN_APP_MESSAGE_INTENT");
        } else {
            zContainsKey = bundle.containsKey("in_app_message_result_receiver");
        }
        if (!zContainsKey) {
            try {
                i10 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                C.h("ProxyBillingActivity");
                i10 = -1;
            }
            if (this.f37609h == null) {
                Context applicationContext = getApplicationContext();
                K2 k2D = L2.D();
                k2D.l(getPackageName());
                k2D.n();
                k2D.h(i10);
                k2D.g(Build.VERSION.SDK_INT);
                k2D.j();
                this.f37609h = new T(applicationContext, (L2) k2D.b());
            }
            synchronized (this) {
                try {
                    this.f37608g = new k(this.f37609h);
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                    intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                    p235l2.a.c(this, this.f37608g, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", 2);
                } catch (NoSuchMethodError | RuntimeException e10) {
                    this.f37608g = null;
                    if (e10 instanceof NoSuchMethodError) {
                        T t9 = this.f37609h;
                        b3 b3VarT = d3.t();
                        b3VarT.e();
                        d3.u((d3) b3VarT.f54127b, 2);
                        t9.g((d3) b3VarT.b());
                    } else {
                        T t10 = this.f37609h;
                        b3 b3VarT2 = d3.t();
                        b3VarT2.e();
                        d3.u((d3) b3VarT2.f54127b, 1);
                        t10.g((d3) b3VarT2.b());
                    }
                    C.h("ProxyBillingActivity");
                }
            }
        }
        if (bundle != null) {
            C.g("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f37603b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f37602a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f37604c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f37605d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f37606e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f37607f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        C.g("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f37605d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f37604c = true;
                this.f37605d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f37602a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f37605d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f37606e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f37607f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f37603b = true;
            int i11 = Build.VERSION.SDK_INT;
            try {
                if (i11 < 36) {
                    if (i11 >= 34) {
                        bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                    } else {
                        bundle2 = null;
                    }
                    proxyBillingActivity = this;
                    proxyBillingActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f37605d, new Intent(), 0, 0, 0, bundle2);
                    return;
                }
                bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3).toBundle();
                proxyBillingActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f37605d, new Intent(), 0, 0, 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException unused2) {
                C.h("ProxyBillingActivity");
                ResultReceiver resultReceiver = proxyBillingActivity.f37602a;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                } else {
                    Intent intentB = proxyBillingActivity.b(A2.INTENT_SENDER_EXCEPTION, proxyBillingActivity.f37606e, false);
                    if (proxyBillingActivity.f37604c) {
                        intentB.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                    }
                    proxyBillingActivity.sendBroadcast(intentB);
                }
                proxyBillingActivity.f37603b = false;
                proxyBillingActivity.finish();
                return;
            }
            bundle2 = bundle3;
            proxyBillingActivity = this;
        } catch (IntentSender.SendIntentException unused3) {
            proxyBillingActivity = this;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        d dVar;
        super.onDestroy();
        k kVar = this.f37608g;
        if (kVar != null) {
            dVar = kVar.f37752a;
            try {
                unregisterReceiver(kVar);
            } catch (RuntimeException unused) {
                C.h("ProxyBillingActivity");
            }
        } else {
            dVar = null;
        }
        if (isFinishing() && this.f37603b) {
            Intent intentC = c();
            if (dVar != null) {
                intentC.putExtra("RESPONSE_CODE", dVar.f37672a);
                intentC.putExtra("DEBUG_MESSAGE", dVar.f37674c);
            } else {
                intentC.putExtra("RESPONSE_CODE", 1);
                intentC.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.f37604c) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i10 = this.f37605d;
            if (i10 == 110 || i10 == 100) {
                intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentC.putExtra("billingClientTransactionId", this.f37606e);
            }
            sendBroadcast(intentC);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f37602a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f37603b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f37604c);
        bundle.putInt("activity_code", this.f37605d);
        bundle.putLong("billingClientTransactionId", this.f37606e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f37607f);
    }
}
