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
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17342K2;
import com.google.android.gms.internal.play_billing.C17346L2;
import com.google.android.gms.internal.play_billing.C17411b3;
import com.google.android.gms.internal.play_billing.C17421d3;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import p742l2.C20117a;
import p868s6.C23045O;
import p868s6.C23049T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public ResultReceiver f38191a;

    /* JADX INFO: renamed from: b */
    public boolean f38192b;

    /* JADX INFO: renamed from: c */
    public boolean f38193c;

    /* JADX INFO: renamed from: d */
    public int f38194d;

    /* JADX INFO: renamed from: e */
    public long f38195e;

    /* JADX INFO: renamed from: f */
    public boolean f38196f;

    /* JADX INFO: renamed from: g */
    public C10483k f38197g;

    /* JADX INFO: renamed from: h */
    public C23049T f38198h;

    /* JADX INFO: renamed from: a */
    public static EnumC17302A2 m14993a(int i10, Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return EnumC17302A2.NULL_BUNDLE_IN_ACTIVITY_RESULT;
            }
            return i10 == 5 ? EnumC17302A2.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : EnumC17302A2.REASON_UNSPECIFIED;
        }
        if (i10 == -1) {
            return EnumC17302A2.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 == 0) {
            return EnumC17302A2.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 != 3) {
            return i10 != 4 ? EnumC17302A2.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : EnumC17302A2.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
        }
        return EnumC17302A2.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    /* JADX INFO: renamed from: b */
    public final Intent m14994b(EnumC17302A2 enumC17302A2, long j10, boolean z10) {
        C10476d c10476d;
        Intent intentM14995c = m14995c();
        if (z10) {
            C10483k c10483k = this.f38197g;
            if (c10483k != null && (c10476d = c10483k.f38345a) != null) {
                intentM14995c.putExtra("RESPONSE_CODE", c10476d.f38263a);
                intentM14995c.putExtra("DEBUG_MESSAGE", c10476d.f38265c);
            } else if (c10483k == null || c10483k.f38346b) {
                intentM14995c.putExtra("RESPONSE_CODE", 6);
                intentM14995c.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                C10476d.a aVarM15037a = C10476d.m15037a();
                aVarM15037a.f38266a = 6;
                aVarM15037a.f38268c = "An internal error occurred.";
                C10476d c10476dM15038a = aVarM15037a.m15038a();
                int i10 = C23045O.f76990a;
                intentM14995c.putExtra("FAILURE_LOGGING_PAYLOAD", C23045O.m29370b(enumC17302A2, 2, c10476dM15038a, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED).m21833b());
            } else {
                intentM14995c.putExtra("RESPONSE_CODE", 3);
                intentM14995c.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
                C10476d.a aVarM15037a2 = C10476d.m15037a();
                aVarM15037a2.f38266a = 3;
                aVarM15037a2.f38268c = "Play Store is blocked.";
                C10476d c10476dM15038a2 = aVarM15037a2.m15038a();
                EnumC17302A2 enumC17302A3 = EnumC17302A2.PLAY_STORE_APP_BLOCKED;
                int i11 = C23045O.f76990a;
                intentM14995c.putExtra("FAILURE_LOGGING_PAYLOAD", C23045O.m29370b(enumC17302A3, 2, c10476dM15038a2, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED).m21833b());
            }
        } else {
            intentM14995c.putExtra("RESPONSE_CODE", 6);
            intentM14995c.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            C10476d.a aVarM15037a3 = C10476d.m15037a();
            aVarM15037a3.f38266a = 6;
            aVarM15037a3.f38268c = "An internal error occurred.";
            C10476d c10476dM15038a3 = aVarM15037a3.m15038a();
            int i12 = C23045O.f76990a;
            intentM14995c.putExtra("FAILURE_LOGGING_PAYLOAD", C23045O.m29370b(enumC17302A2, 2, c10476dM15038a3, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED).m21833b());
        }
        intentM14995c.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentM14995c.putExtra("billingClientTransactionId", j10);
        intentM14995c.putExtra("wasServiceAutoReconnected", this.f38196f);
        return intentM14995c;
    }

    /* JADX INFO: renamed from: c */
    public final Intent m14995c() {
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
        Intent intentM14995c;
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
            i12 = C17307C.m21792e("ProxyBillingActivity", intent).f38263a;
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
            if (m14993a(i13, intent).equals(EnumC17302A2.REASON_UNSPECIFIED)) {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent2 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent2.setPackage(getApplicationContext().getPackageName());
                    intent2.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent2.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentM14995c = intent2;
                } else {
                    intentM14995c = m14995c();
                    intentM14995c.putExtras(intent.getExtras());
                    intentM14995c.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentM14995c.putExtra("billingClientTransactionId", this.f38195e);
                intentM14995c.putExtra("wasServiceAutoReconnected", this.f38196f);
            } else {
                EnumC17302A2 enumC17302A2M14993a = m14993a(i13, intent);
                long j10 = this.f38195e;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentM14995c = m14994b(enumC17302A2M14993a, j10, z11);
            }
            if (i10 == 110) {
                intentM14995c.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM14995c);
        } else if (i10 == 110) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            i12 = C17307C.m21792e("ProxyBillingActivity", intent).f38263a;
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
            if (m14993a(i13, intent).equals(EnumC17302A2.REASON_UNSPECIFIED)) {
                EnumC17302A2 enumC17302A2M14993a2 = m14993a(i13, intent);
                long j11 = this.f38195e;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentM14995c = m14994b(enumC17302A2M14993a2, j11, z11);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent3 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent3.setPackage(getApplicationContext().getPackageName());
                    intent3.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent3.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentM14995c = intent3;
                } else {
                    intentM14995c = m14995c();
                    intentM14995c.putExtras(intent.getExtras());
                    intentM14995c.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentM14995c.putExtra("billingClientTransactionId", this.f38195e);
                intentM14995c.putExtra("wasServiceAutoReconnected", this.f38196f);
            }
            if (i10 == 110) {
                intentM14995c.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM14995c);
        } else if (i10 == 101) {
            int i15 = C17307C.f55387a;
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
                resultReceiver = this.f38191a;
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
            resultReceiver = this.f38191a;
            if (resultReceiver != null) {
                if (intent == null) {
                    extras = null;
                } else {
                    extras = intent.getExtras();
                }
                resultReceiver.send(i14, extras);
            }
        } else {
            int i16 = C17307C.f55387a;
            Log.isLoggable("ProxyBillingActivity", 5);
        }
        this.f38192b = false;
        C10483k c10483k = this.f38197g;
        if (c10483k != null) {
            c10483k.f38345a = null;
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
                C17307C.m21795h("ProxyBillingActivity");
                i10 = -1;
            }
            if (this.f38198h == null) {
                Context applicationContext = getApplicationContext();
                C17342K2 c17342k2M21853D = C17346L2.m21853D();
                c17342k2M21853D.m21842l(getPackageName());
                c17342k2M21853D.m21843n();
                c17342k2M21853D.m21839h(i10);
                c17342k2M21853D.m21838g(Build.VERSION.SDK_INT);
                c17342k2M21853D.m21841j();
                this.f38198h = new C23049T(applicationContext, (C17346L2) c17342k2M21853D.m22110b());
            }
            synchronized (this) {
                try {
                    this.f38197g = new C10483k(this.f38198h);
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                    intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                    C20117a.m26663c(this, this.f38197g, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", 2);
                } catch (NoSuchMethodError | RuntimeException e10) {
                    this.f38197g = null;
                    if (e10 instanceof NoSuchMethodError) {
                        C23049T c23049t = this.f38198h;
                        C17411b3 c17411b3M22047t = C17421d3.m22047t();
                        c17411b3M22047t.m22112e();
                        C17421d3.m22048u((C17421d3) c17411b3M22047t.f55572b, 2);
                        c23049t.m29382g((C17421d3) c17411b3M22047t.m22110b());
                    } else {
                        C23049T c23049t2 = this.f38198h;
                        C17411b3 c17411b3M22047t2 = C17421d3.m22047t();
                        c17411b3M22047t2.m22112e();
                        C17421d3.m22048u((C17421d3) c17411b3M22047t2.f55572b, 1);
                        c23049t2.m29382g((C17421d3) c17411b3M22047t2.m22110b());
                    }
                    C17307C.m21795h("ProxyBillingActivity");
                }
            }
        }
        if (bundle != null) {
            C17307C.m21794g("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f38192b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f38191a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f38193c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f38194d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f38195e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f38196f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        C17307C.m21794g("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f38194d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f38193c = true;
                this.f38194d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f38191a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f38194d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f38195e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f38196f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f38192b = true;
            int i11 = Build.VERSION.SDK_INT;
            try {
                if (i11 < 36) {
                    if (i11 >= 34) {
                        bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                    } else {
                        bundle2 = null;
                    }
                    proxyBillingActivity = this;
                    proxyBillingActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f38194d, new Intent(), 0, 0, 0, bundle2);
                    return;
                }
                bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3).toBundle();
                proxyBillingActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f38194d, new Intent(), 0, 0, 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException unused2) {
                C17307C.m21795h("ProxyBillingActivity");
                ResultReceiver resultReceiver = proxyBillingActivity.f38191a;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                } else {
                    Intent intentM14994b = proxyBillingActivity.m14994b(EnumC17302A2.INTENT_SENDER_EXCEPTION, proxyBillingActivity.f38195e, false);
                    if (proxyBillingActivity.f38193c) {
                        intentM14994b.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                    }
                    proxyBillingActivity.sendBroadcast(intentM14994b);
                }
                proxyBillingActivity.f38192b = false;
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
        C10476d c10476d;
        super.onDestroy();
        C10483k c10483k = this.f38197g;
        if (c10483k != null) {
            c10476d = c10483k.f38345a;
            try {
                unregisterReceiver(c10483k);
            } catch (RuntimeException unused) {
                C17307C.m21795h("ProxyBillingActivity");
            }
        } else {
            c10476d = null;
        }
        if (isFinishing() && this.f38192b) {
            Intent intentM14995c = m14995c();
            if (c10476d != null) {
                intentM14995c.putExtra("RESPONSE_CODE", c10476d.f38263a);
                intentM14995c.putExtra("DEBUG_MESSAGE", c10476d.f38265c);
            } else {
                intentM14995c.putExtra("RESPONSE_CODE", 1);
                intentM14995c.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.f38193c) {
                intentM14995c.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i10 = this.f38194d;
            if (i10 == 110 || i10 == 100) {
                intentM14995c.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentM14995c.putExtra("billingClientTransactionId", this.f38195e);
            }
            sendBroadcast(intentM14995c);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f38191a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f38192b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f38193c);
        bundle.putInt("activity_code", this.f38194d);
        bundle.putLong("billingClientTransactionId", this.f38195e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f38196f);
    }
}
