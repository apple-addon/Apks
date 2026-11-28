package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import org.json.JSONException;
import p377s6.C6261e;
import p377s6.InterfaceC6262f;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4744b extends BinderC4772i {
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C4776j.a(parcel);
        BinderC4772i.A(parcel);
        com.android.billingclient.api.g gVar = (com.android.billingclient.api.g) this;
        InterfaceC6262f interfaceC6262f = gVar.f37714f;
        int i11 = gVar.f37716h;
        p377s6.T t9 = gVar.f37715g;
        if (bundle == null) {
            A2 a10 = A2.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            com.android.billingclient.api.d dVar = com.android.billingclient.api.i.f37735h;
            int i12 = p377s6.O.f75262a;
            t9.b(p377s6.O.b(a10, 13, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED), i11);
            interfaceC6262f.onBillingConfigResponse(dVar, null);
        } else {
            int iA = C.a("BillingClient", bundle);
            String strF = C.f("BillingClient", bundle);
            com.android.billingclient.api.d.a aVarA = com.android.billingclient.api.d.a();
            aVarA.f37675a = iA;
            aVarA.f37677c = strF;
            if (iA != 0) {
                Bi.e.m(iA, "getBillingConfig() failed. Response code: ");
                Log.isLoggable("BillingClient", 5);
                com.android.billingclient.api.d dVarA = aVarA.a();
                A2 a11 = A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                int i13 = p377s6.O.f75262a;
                t9.b(p377s6.O.b(a11, 13, dVarA, null, F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                interfaceC6262f.onBillingConfigResponse(dVarA, null);
            } else if (bundle.containsKey("BILLING_CONFIG")) {
                try {
                    interfaceC6262f.onBillingConfigResponse(aVarA.a(), new C6261e(bundle.getString("BILLING_CONFIG")));
                } catch (JSONException unused) {
                    C.h("BillingClient");
                    A2 a12 = A2.ERROR_DECODING_BILLING_CONFIG_DATA;
                    com.android.billingclient.api.d dVar2 = com.android.billingclient.api.i.f37735h;
                    int i14 = p377s6.O.f75262a;
                    t9.b(p377s6.O.b(a12, 13, dVar2, null, F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                    interfaceC6262f.onBillingConfigResponse(dVar2, null);
                }
            } else {
                Log.isLoggable("BillingClient", 5);
                aVarA.f37675a = 6;
                com.android.billingclient.api.d dVarA2 = aVarA.a();
                A2 a13 = A2.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
                int i15 = p377s6.O.f75262a;
                t9.b(p377s6.O.b(a13, 13, dVarA2, null, F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                interfaceC6262f.onBillingConfigResponse(dVarA2, null);
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
