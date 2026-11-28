package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import p210Ji.C2933e;
import p868s6.BinderC23051V;
import p868s6.C23045O;
import p868s6.C23049T;
import p868s6.C23061e;
import p868s6.EnumC23047Q;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17402a extends BinderC17442i {
    /* JADX WARN: Code duplicated, block: B:29:0x00ae A[Catch: Exception -> 0x00c1, TRY_LEAVE, TryCatch #1 {Exception -> 0x00c1, blocks: (B:27:0x00a8, B:29:0x00ae, B:33:0x00c3, B:34:0x00ca), top: B:40:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[Catch: Exception -> 0x00c1, TRY_ENTER, TryCatch #1 {Exception -> 0x00c1, blocks: (B:27:0x00a8, B:29:0x00ae, B:33:0x00c3, B:34:0x00ca), top: B:40:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.BinderC17442i
    /* JADX INFO: renamed from: s */
    public final boolean mo22026s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        C10476d c10476dM15038a;
        C10476d c10476d;
        byte[] byteArray;
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C17447j.m22083a(parcel);
        BinderC17442i.m22080A(parcel);
        BinderC23051V binderC23051V = (BinderC23051V) this;
        C23049T c23049t = binderC23051V.f76997g;
        int i11 = binderC23051V.f76998h;
        if (bundle == null) {
            EnumC17302A2 enumC17302A2 = EnumC17302A2.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            C10476d c10476d2 = C10481i.f38326h;
            C2933e.m4764j(enumC17302A2, c10476d2, c23049t, EnumC23047Q.zza.m29373e(), i11);
            binderC23051V.m29387j1(c10476d2);
            return true;
        }
        int iM29373e = EnumC23047Q.zza.m29373e();
        if (bundle.containsKey("BILLING_RESULT")) {
            try {
                byte[] byteArray2 = bundle.getByteArray("BILLING_RESULT");
                if (byteArray2 == null) {
                    throw new Exception("Billing result is null");
                }
                C17308C0 c17308c0M21797u = C17308C0.m21797u(byteArray2);
                C10476d.a aVarM15037a = C10476d.m15037a();
                aVarM15037a.f38266a = c17308c0M21797u.m21798t();
                aVarM15037a.f38268c = c17308c0M21797u.m21799v();
                c10476dM15038a = aVarM15037a.m15038a();
                if (c10476dM15038a.f38263a != 0) {
                    C2933e.m4764j(EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, c10476dM15038a, c23049t, iM29373e, i11);
                } else if (!bundle.containsKey("RESPONSE_DATA")) {
                    int i12 = C17307C.f55387a;
                    Log.isLoggable("GetBillingConfigDelegateToBackendCallback", 5);
                    EnumC17302A2 enumC17302A3 = EnumC17302A2.MISSING_RESPONSE_DATA_IN_DELEGATE_TO_BACKEND_RESPONSE;
                    c10476d = C10481i.f38326h;
                    C2933e.m4764j(enumC17302A3, c10476d, c23049t, iM29373e, i11);
                }
                if (c10476dM15038a.f38263a == 0) {
                    try {
                        byteArray = bundle.getByteArray("RESPONSE_DATA");
                        if (byteArray != null) {
                            throw new IllegalArgumentException("Response data is null");
                        }
                        binderC23051V.f76996f.onBillingConfigResponse(c10476dM15038a, new C23061e(C17509w0.m22169t(byteArray).m22170u(), 0));
                    } catch (Exception e10) {
                        C17307C.m21795h("GetBillingConfigDelegateToBackendCallback");
                        EnumC17302A2 enumC17302A4 = EnumC17302A2.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
                        C10476d c10476d3 = C10481i.f38326h;
                        c23049t.m29377b(C23045O.m29370b(enumC17302A4, EnumC23047Q.zza.m29373e(), c10476d3, C23045O.m29369a(e10), EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                        binderC23051V.m29387j1(c10476d3);
                    }
                } else {
                    binderC23051V.m29387j1(c10476dM15038a);
                }
                return true;
            } catch (Exception e11) {
                C17307C.m21795h("GetBillingConfigDelegateToBackendCallback");
                EnumC17302A2 enumC17302A5 = EnumC17302A2.ERROR_DECODING_DELEGATE_TO_BACKEND_BILLING_RESULT;
                C10476d c10476d4 = C10481i.f38326h;
                c23049t.m29377b(C23045O.m29370b(enumC17302A5, iM29373e, c10476d4, C23045O.m29369a(e11), EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
                c10476dM15038a = c10476d4;
            }
        } else {
            int i13 = C17307C.f55387a;
            Log.isLoggable("GetBillingConfigDelegateToBackendCallback", 5);
            EnumC17302A2 enumC17302A6 = EnumC17302A2.MISSING_BILLING_RESULT_IN_DELEGATE_TO_BACKEND_RESPONSE;
            c10476d = C10481i.f38326h;
            C2933e.m4764j(enumC17302A6, c10476d, c23049t, iM29373e, i11);
        }
        c10476dM15038a = c10476d;
        if (c10476dM15038a.f38263a == 0) {
            byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray != null) {
                throw new IllegalArgumentException("Response data is null");
            }
            binderC23051V.f76996f.onBillingConfigResponse(c10476dM15038a, new C23061e(C17509w0.m22169t(byteArray).m22170u(), 0));
        } else {
            binderC23051V.m29387j1(c10476dM15038a);
        }
        return true;
    }
}
