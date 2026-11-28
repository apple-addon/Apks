package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17330H2;
import com.google.android.gms.internal.play_billing.C17338J2;
import com.google.android.gms.internal.play_billing.C17342K2;
import com.google.android.gms.internal.play_billing.C17346L2;
import com.google.android.gms.internal.play_billing.C17389W2;
import com.google.android.gms.internal.play_billing.C17393X2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import java.util.Objects;
import p868s6.C23049T;

/* JADX INFO: renamed from: com.android.billingclient.api.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10483k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public C10476d f38345a;

    /* JADX INFO: renamed from: b */
    public boolean f38346b = false;

    /* JADX INFO: renamed from: c */
    public final C23049T f38347c;

    public C10483k(C23049T c23049t) {
        this.f38347c = c23049t;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C17346L2 c17346l2;
        if (intent == null) {
            int i10 = C17307C.f55387a;
            Log.isLoggable("ProxyBillingReceiver", 5);
            return;
        }
        C17307C.m21794g("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        boolean zEquals = Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
        C23049T c23049t = this.f38347c;
        if (zEquals) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                Log.isLoggable("ProxyBillingReceiver", 5);
                if (c23049t != null) {
                    c23049t.m29381f(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            C10476d.a aVarM15037a = C10476d.m15037a();
            aVarM15037a.f38266a = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("DEBUG_MESSAGE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            aVarM15037a.f38268c = stringExtra;
            C10476d c10476dM15038a = aVarM15037a.m15038a();
            this.f38345a = c10476dM15038a;
            if (c23049t != null) {
                c23049t.m29381f(c10476dM15038a, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction()));
            Log.isLoggable("ProxyBillingReceiver", 5);
            return;
        }
        this.f38346b = true;
        if (c23049t != null) {
            long longExtra = intent.getLongExtra("billingClientTransactionId", 0L);
            try {
                C17330H2 c17330h2M21827t = C17338J2.m21827t();
                c17330h2M21827t.m22112e();
                C17338J2.m21832y((C17338J2) c17330h2M21827t.f55572b, 4);
                EnumC17322F2 enumC17322F2 = EnumC17322F2.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
                c17330h2M21827t.m22112e();
                C17338J2.m21828u((C17338J2) c17330h2M21827t.f55572b, enumC17322F2);
                C17338J2 c17338j2 = (C17338J2) c17330h2M21827t.m22110b();
                C17389W2 c17389w2M21993v = C17393X2.m21993v();
                if (longExtra == 0) {
                    c17346l2 = c23049t.f76992b;
                } else {
                    C17342K2 c17342k2 = (C17342K2) c23049t.f76992b.m22136l();
                    c17342k2.m21840i(longExtra);
                    c17346l2 = (C17346L2) c17342k2.m22110b();
                }
                c17389w2M21993v.m21988g(c17346l2);
                c17389w2M21993v.m22112e();
                C17393X2.m21997z((C17393X2) c17389w2M21993v.f55572b, c17338j2);
                c23049t.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
            } catch (Throwable unused) {
                C17307C.m21795h("BillingLogger");
            }
        }
    }
}
