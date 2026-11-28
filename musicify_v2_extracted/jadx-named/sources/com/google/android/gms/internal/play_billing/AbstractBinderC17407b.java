package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.android.billingclient.api.BinderC10479g;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import org.json.JSONException;
import p040Bi.C0414e;
import p868s6.C23045O;
import p868s6.C23049T;
import p868s6.C23061e;
import p868s6.InterfaceC23062f;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17407b extends BinderC17442i {
    @Override // com.google.android.gms.internal.play_billing.BinderC17442i
    /* JADX INFO: renamed from: s */
    public final boolean mo22026s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C17447j.m22083a(parcel);
        BinderC17442i.m22080A(parcel);
        BinderC10479g binderC10479g = (BinderC10479g) this;
        InterfaceC23062f interfaceC23062f = binderC10479g.f38305f;
        int i11 = binderC10479g.f38307h;
        C23049T c23049t = binderC10479g.f38306g;
        if (bundle == null) {
            EnumC17302A2 enumC17302A2 = EnumC17302A2.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            C10476d c10476d = C10481i.f38326h;
            int i12 = C23045O.f76990a;
            c23049t.m29377b(C23045O.m29370b(enumC17302A2, 13, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
            interfaceC23062f.onBillingConfigResponse(c10476d, null);
        } else {
            int iM21788a = C17307C.m21788a("BillingClient", bundle);
            String strM21793f = C17307C.m21793f("BillingClient", bundle);
            C10476d.a aVarM15037a = C10476d.m15037a();
            aVarM15037a.f38266a = iM21788a;
            aVarM15037a.f38268c = strM21793f;
            if (iM21788a != 0) {
                C0414e.m744m(iM21788a, "getBillingConfig() failed. Response code: ");
                Log.isLoggable("BillingClient", 5);
                C10476d c10476dM15038a = aVarM15037a.m15038a();
                EnumC17302A2 enumC17302A3 = EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                int i13 = C23045O.f76990a;
                c23049t.m29377b(C23045O.m29370b(enumC17302A3, 13, c10476dM15038a, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                interfaceC23062f.onBillingConfigResponse(c10476dM15038a, null);
            } else if (bundle.containsKey("BILLING_CONFIG")) {
                try {
                    interfaceC23062f.onBillingConfigResponse(aVarM15037a.m15038a(), new C23061e(bundle.getString("BILLING_CONFIG")));
                } catch (JSONException unused) {
                    C17307C.m21795h("BillingClient");
                    EnumC17302A2 enumC17302A4 = EnumC17302A2.ERROR_DECODING_BILLING_CONFIG_DATA;
                    C10476d c10476d2 = C10481i.f38326h;
                    int i14 = C23045O.f76990a;
                    c23049t.m29377b(C23045O.m29370b(enumC17302A4, 13, c10476d2, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                    interfaceC23062f.onBillingConfigResponse(c10476d2, null);
                }
            } else {
                Log.isLoggable("BillingClient", 5);
                aVarM15037a.f38266a = 6;
                C10476d c10476dM15038a2 = aVarM15037a.m15038a();
                EnumC17302A2 enumC17302A5 = EnumC17302A2.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
                int i15 = C23045O.f76990a;
                c23049t.m29377b(C23045O.m29370b(enumC17302A5, 13, c10476dM15038a2, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                interfaceC23062f.onBillingConfigResponse(c10476dM15038a2, null);
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
