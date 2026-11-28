package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X2;
import java.util.Objects;
import p377s6.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f37752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37753b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f37754c;

    public k(T t9) {
        this.f37754c = t9;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        L2 l10;
        if (intent == null) {
            int i10 = C.f53942a;
            Log.isLoggable("ProxyBillingReceiver", 5);
            return;
        }
        C.g("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        boolean zEquals = Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
        T t9 = this.f37754c;
        if (zEquals) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                Log.isLoggable("ProxyBillingReceiver", 5);
                if (t9 != null) {
                    t9.f(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            d.a aVarA = d.a();
            aVarA.f37675a = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("DEBUG_MESSAGE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            aVarA.f37677c = stringExtra;
            d dVarA = aVarA.a();
            this.f37752a = dVarA;
            if (t9 != null) {
                t9.f(dVarA, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction()));
            Log.isLoggable("ProxyBillingReceiver", 5);
            return;
        }
        this.f37753b = true;
        if (t9 != null) {
            long longExtra = intent.getLongExtra("billingClientTransactionId", 0L);
            try {
                H2 h2T = J2.t();
                h2T.e();
                J2.y((J2) h2T.f54127b, 4);
                F2 f10 = F2.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
                h2T.e();
                J2.u((J2) h2T.f54127b, f10);
                J2 j10 = (J2) h2T.b();
                W2 w2V = X2.v();
                if (longExtra == 0) {
                    l10 = t9.f75264b;
                } else {
                    K2 k10 = (K2) t9.f75264b.l();
                    k10.i(longExtra);
                    l10 = (L2) k10.b();
                }
                w2V.g(l10);
                w2V.e();
                X2.z((X2) w2V.f54127b, j10);
                t9.f75265c.a((X2) w2V.b());
            } catch (Throwable unused) {
                C.h("BillingLogger");
            }
        }
    }
}
