package com.google.android.gms.internal.play_billing;

import Gj.C1149a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4748c extends BinderC4772i {
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        H q2;
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C4776j.a(parcel);
        BinderC4772i.A(parcel);
        p377s6.E e10 = (p377s6.E) this;
        if (bundle == null) {
            int i11 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            e10.j1(e10.f75239f, com.android.billingclient.api.i.f37735h, A2.NULL_BUNDLE_RETURNED_BY_PHONESKY, e10.f75240g.booleanValue(), null, e10.f75241h);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            int i12 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            e10.j1(e10.f75239f, com.android.billingclient.api.i.f37735h, A2.RESPONSE_CODE_NOT_SET_IN_BUNDLE, e10.f75240g.booleanValue(), null, e10.f75241h);
            return true;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            e10.j1(e10.f75239f, com.android.billingclient.api.i.a(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", "")), A2.NON_OK_CODE_RETURNED_BY_PHONESKY, e10.f75240g.booleanValue(), F9.c.a(bundle.getInt("RESPONSE_CODE"), "Response code from Phonesky: "), e10.f75241h);
            return true;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            int i13 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            e10.j1(e10.f75239f, com.android.billingclient.api.i.f37735h, A2.BILLING_API_VERSION_NOT_SET_IN_BUNDLE, e10.f75240g.booleanValue(), null, e10.f75241h);
            return true;
        }
        int i14 = bundle.getInt("BILLING_API_VERSION_KEY");
        com.android.billingclient.api.b bVar = e10.f75242i;
        com.android.billingclient.api.b.p(bVar, i14);
        bVar.l = i14 >= 5;
        bVar.f37643k = i14 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                C1149a.f5511b = bundle2.getBoolean("DELEGATION_API_ENABLED_KEY");
            } catch (Throwable unused) {
                "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString());
                C.h("BillingClient");
            }
            try {
                bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused2) {
                "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString());
                C.h("BillingClient");
            }
            try {
                C1149a.f5512c = bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused3) {
                "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString());
                C.h("BillingClient");
            }
            try {
                C1149a.f5513d = bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY");
            } catch (Throwable unused4) {
                "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString());
                C.h("BillingClient");
            }
            try {
                C1149a.f5514e = bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK");
            } catch (Throwable unused5) {
                "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString());
                C.h("BillingClient");
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            Object[] objArrCopyOf = new Object[4];
            int i15 = 0;
            for (p377s6.Y y10 : p377s6.Y.values()) {
                if (bundle3.getBoolean(y10.name(), false)) {
                    int length = objArrCopyOf.length;
                    int i16 = i15 + 1;
                    int iH = Eg.b.h(length, i16);
                    if (iH > length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iH);
                    }
                    objArrCopyOf[i15] = y10;
                    i15 = i16;
                }
            }
            com.android.billingclient.api.b bVar2 = e10.f75242i;
            if (i15 == 0) {
                q2 = P.f54002k;
            } else if (i15 != 1) {
                q2 = H.y(i15, objArrCopyOf);
                q2.size();
            } else {
                Object obj = objArrCopyOf[0];
                Objects.requireNonNull(obj);
                q2 = new Q(obj);
            }
            bVar2.f37629E = q2;
            if (bVar2.f37638f != null) {
                bVar2.f37638f.f75282g = bVar2.f37629E;
            }
        }
        com.android.billingclient.api.b bVar3 = e10.f75242i;
        if (bVar3.f37644m < 3) {
            int i17 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            e10.j1(e10.f75239f, com.android.billingclient.api.i.f37729b, A2.ONE_TIME_PRODUCT_NOT_SUPPORTED, e10.f75240g.booleanValue(), null, e10.f75241h);
        } else {
            p377s6.D d10 = e10.f75239f;
            Boolean bool = e10.f75240g;
            int i18 = e10.f75241h;
            boolean zBooleanValue = bool.booleanValue();
            com.android.billingclient.api.b.q(bVar3, 0);
            synchronized (bVar3.f37633a) {
                try {
                    if (bVar3.f37634b != 3) {
                        d10.c(i18, zBooleanValue);
                        d10.d(com.android.billingclient.api.i.f37736i);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return true;
    }
}
