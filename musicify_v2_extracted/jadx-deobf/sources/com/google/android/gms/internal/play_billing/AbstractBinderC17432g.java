package com.google.android.gms.internal.play_billing;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivity;
import java.util.concurrent.CancellationException;
import p868s6.BinderC23036F;
import p868s6.ResultReceiverC23031A;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17432g extends BinderC17442i {
    @Override // com.google.android.gms.internal.play_billing.BinderC17442i
    /* JADX INFO: renamed from: s */
    public final boolean mo22026s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C17447j.m22083a(parcel);
        BinderC17442i.m22080A(parcel);
        BinderC23036F binderC23036F = (BinderC23036F) this;
        ResultReceiverC23031A resultReceiverC23031A = binderC23036F.f76972g;
        if (resultReceiverC23031A == null) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
        } else if (bundle == null) {
            resultReceiverC23031A.send(0, null);
        } else {
            Activity activity = (Activity) binderC23036F.f76971f.get();
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("KEY_LAUNCH_INTENT");
            if (activity == null || pendingIntent == null) {
                resultReceiverC23031A.send(0, null);
                int i12 = C17307C.f55387a;
                Log.isLoggable("BillingClient", 5);
            } else {
                try {
                    Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                    intent.putExtra("in_app_message_result_receiver", resultReceiverC23031A);
                    intent.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent);
                    activity.startActivity(intent);
                } catch (CancellationException unused) {
                    resultReceiverC23031A.send(0, null);
                    C17307C.m21795h("BillingClient");
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
