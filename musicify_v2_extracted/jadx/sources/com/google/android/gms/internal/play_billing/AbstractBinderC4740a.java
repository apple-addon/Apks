package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import p377s6.C6261e;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4740a extends BinderC4772i {
    /* JADX WARN: Code duplicated, block: B:29:0x00ae A[Catch: Exception -> 0x00c1, TRY_LEAVE, TryCatch #1 {Exception -> 0x00c1, blocks: (B:27:0x00a8, B:29:0x00ae, B:33:0x00c3, B:34:0x00ca), top: B:40:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[Catch: Exception -> 0x00c1, TRY_ENTER, TryCatch #1 {Exception -> 0x00c1, blocks: (B:27:0x00a8, B:29:0x00ae, B:33:0x00c3, B:34:0x00ca), top: B:40:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        com.android.billingclient.api.d dVarA;
        com.android.billingclient.api.d dVar;
        byte[] byteArray;
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C4776j.a(parcel);
        BinderC4772i.A(parcel);
        p377s6.V v9 = (p377s6.V) this;
        p377s6.T t9 = v9.f75269g;
        int i11 = v9.f75270h;
        if (bundle == null) {
            A2 a10 = A2.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            com.android.billingclient.api.d dVar2 = com.android.billingclient.api.i.f37735h;
            Ji.e.j(a10, dVar2, t9, p377s6.Q.zza.e(), i11);
            v9.j1(dVar2);
            return true;
        }
        int iE = p377s6.Q.zza.e();
        if (bundle.containsKey("BILLING_RESULT")) {
            try {
                byte[] byteArray2 = bundle.getByteArray("BILLING_RESULT");
                if (byteArray2 == null) {
                    throw new Exception("Billing result is null");
                }
                C0 c0U = C0.u(byteArray2);
                com.android.billingclient.api.d.a aVarA = com.android.billingclient.api.d.a();
                aVarA.f37675a = c0U.t();
                aVarA.f37677c = c0U.v();
                dVarA = aVarA.a();
                if (dVarA.f37672a != 0) {
                    Ji.e.j(A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, dVarA, t9, iE, i11);
                } else if (!bundle.containsKey("RESPONSE_DATA")) {
                    int i12 = C.f53942a;
                    Log.isLoggable("GetBillingConfigDelegateToBackendCallback", 5);
                    A2 a11 = A2.MISSING_RESPONSE_DATA_IN_DELEGATE_TO_BACKEND_RESPONSE;
                    dVar = com.android.billingclient.api.i.f37735h;
                    Ji.e.j(a11, dVar, t9, iE, i11);
                }
                if (dVarA.f37672a == 0) {
                    try {
                        byteArray = bundle.getByteArray("RESPONSE_DATA");
                        if (byteArray != null) {
                            throw new IllegalArgumentException("Response data is null");
                        }
                        v9.f75268f.onBillingConfigResponse(dVarA, new C6261e(C4828w0.t(byteArray).u(), 0));
                    } catch (Exception e10) {
                        C.h("GetBillingConfigDelegateToBackendCallback");
                        A2 a12 = A2.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
                        com.android.billingclient.api.d dVar3 = com.android.billingclient.api.i.f37735h;
                        t9.b(p377s6.O.b(a12, p377s6.Q.zza.e(), dVar3, p377s6.O.a(e10), F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                        v9.j1(dVar3);
                    }
                } else {
                    v9.j1(dVarA);
                }
                return true;
            } catch (Exception e11) {
                C.h("GetBillingConfigDelegateToBackendCallback");
                A2 a13 = A2.ERROR_DECODING_DELEGATE_TO_BACKEND_BILLING_RESULT;
                com.android.billingclient.api.d dVar4 = com.android.billingclient.api.i.f37735h;
                t9.b(p377s6.O.b(a13, iE, dVar4, p377s6.O.a(e11), F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                dVarA = dVar4;
            }
        } else {
            int i13 = C.f53942a;
            Log.isLoggable("GetBillingConfigDelegateToBackendCallback", 5);
            A2 a14 = A2.MISSING_BILLING_RESULT_IN_DELEGATE_TO_BACKEND_RESPONSE;
            dVar = com.android.billingclient.api.i.f37735h;
            Ji.e.j(a14, dVar, t9, iE, i11);
        }
        dVarA = dVar;
        if (dVarA.f37672a == 0) {
            byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray != null) {
                throw new IllegalArgumentException("Response data is null");
            }
            v9.f75268f.onBillingConfigResponse(dVarA, new C6261e(C4828w0.t(byteArray).u(), 0));
        } else {
            v9.j1(dVarA);
        }
        return true;
    }
}
