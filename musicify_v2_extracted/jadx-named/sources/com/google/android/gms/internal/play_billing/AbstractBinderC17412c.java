package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10481i;
import java.util.Arrays;
import java.util.Objects;
import p104Eg.C1097b;
import p118F9.C1357c;
import p149Gj.C1710a;
import p868s6.BinderC23035E;
import p868s6.EnumC23054Y;
import p868s6.ServiceConnectionC23034D;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17412c extends BinderC17442i {
    @Override // com.google.android.gms.internal.play_billing.BinderC17442i
    /* JADX INFO: renamed from: s */
    public final boolean mo22026s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        AbstractC17327H c17363q;
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C17447j.m22083a(parcel);
        BinderC17442i.m22080A(parcel);
        BinderC23035E binderC23035E = (BinderC23035E) this;
        if (bundle == null) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            binderC23035E.m29366j1(binderC23035E.f76967f, C10481i.f38326h, EnumC17302A2.NULL_BUNDLE_RETURNED_BY_PHONESKY, binderC23035E.f76968g.booleanValue(), null, binderC23035E.f76969h);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            int i12 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            binderC23035E.m29366j1(binderC23035E.f76967f, C10481i.f38326h, EnumC17302A2.RESPONSE_CODE_NOT_SET_IN_BUNDLE, binderC23035E.f76968g.booleanValue(), null, binderC23035E.f76969h);
            return true;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            binderC23035E.m29366j1(binderC23035E.f76967f, C10481i.m15050a(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", "")), EnumC17302A2.NON_OK_CODE_RETURNED_BY_PHONESKY, binderC23035E.f76968g.booleanValue(), C1357c.m2282a(bundle.getInt("RESPONSE_CODE"), "Response code from Phonesky: "), binderC23035E.f76969h);
            return true;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            int i13 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            binderC23035E.m29366j1(binderC23035E.f76967f, C10481i.f38326h, EnumC17302A2.BILLING_API_VERSION_NOT_SET_IN_BUNDLE, binderC23035E.f76968g.booleanValue(), null, binderC23035E.f76969h);
            return true;
        }
        int i14 = bundle.getInt("BILLING_API_VERSION_KEY");
        C10474b c10474b = binderC23035E.f76970i;
        C10474b.m15007p(c10474b, i14);
        c10474b.f38233l = i14 >= 5;
        c10474b.f38232k = i14 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                C1710a.f5557b = bundle2.getBoolean("DELEGATION_API_ENABLED_KEY");
            } catch (Throwable unused) {
                "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString());
                C17307C.m21795h("BillingClient");
            }
            try {
                bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused2) {
                "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString());
                C17307C.m21795h("BillingClient");
            }
            try {
                C1710a.f5558c = bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused3) {
                "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString());
                C17307C.m21795h("BillingClient");
            }
            try {
                C1710a.f5559d = bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY");
            } catch (Throwable unused4) {
                "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString());
                C17307C.m21795h("BillingClient");
            }
            try {
                C1710a.f5560e = bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK");
            } catch (Throwable unused5) {
                "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString());
                C17307C.m21795h("BillingClient");
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            Object[] objArrCopyOf = new Object[4];
            int i15 = 0;
            for (EnumC23054Y enumC23054Y : EnumC23054Y.values()) {
                if (bundle3.getBoolean(enumC23054Y.name(), false)) {
                    int length = objArrCopyOf.length;
                    int i16 = i15 + 1;
                    int iM1808h = C1097b.m1808h(length, i16);
                    if (iM1808h > length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM1808h);
                    }
                    objArrCopyOf[i15] = enumC23054Y;
                    i15 = i16;
                }
            }
            C10474b c10474b2 = binderC23035E.f76970i;
            if (i15 == 0) {
                c17363q = C17359P.f55447k;
            } else if (i15 != 1) {
                c17363q = AbstractC17327H.m21821y(i15, objArrCopyOf);
                c17363q.size();
            } else {
                Object obj = objArrCopyOf[0];
                Objects.requireNonNull(obj);
                c17363q = new C17363Q(obj);
            }
            c10474b2.f38218E = c17363q;
            if (c10474b2.f38227f != null) {
                c10474b2.f38227f.f77010g = c10474b2.f38218E;
            }
        }
        C10474b c10474b3 = binderC23035E.f76970i;
        if (c10474b3.f38234m < 3) {
            int i17 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            binderC23035E.m29366j1(binderC23035E.f76967f, C10481i.f38320b, EnumC17302A2.ONE_TIME_PRODUCT_NOT_SUPPORTED, binderC23035E.f76968g.booleanValue(), null, binderC23035E.f76969h);
        } else {
            ServiceConnectionC23034D serviceConnectionC23034D = binderC23035E.f76967f;
            Boolean bool = binderC23035E.f76968g;
            int i18 = binderC23035E.f76969h;
            boolean zBooleanValue = bool.booleanValue();
            C10474b.m15008q(c10474b3, 0);
            synchronized (c10474b3.f38222a) {
                try {
                    if (c10474b3.f38223b != 3) {
                        serviceConnectionC23034D.m29362c(i18, zBooleanValue);
                        serviceConnectionC23034D.m29363d(C10481i.f38327i);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return true;
    }
}
