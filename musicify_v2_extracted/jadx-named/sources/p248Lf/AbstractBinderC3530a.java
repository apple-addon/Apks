package p248Lf;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.play.agesignals.AgeSharingConsentWrapperActivity;
import p228Kf.BinderC3308n;
import p228Kf.C3297c;
import p228Kf.C3310p;
import p228Kf.C3312r;
import p228Kf.ResultReceiverC3306l;
import p267Me.BinderC3706b;
import p267Me.C3707c;
import p267Me.C3708d;
import p267Me.C3718n;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Lf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3530a extends BinderC3706b {
    @Override // p267Me.BinderC3706b
    /* JADX INFO: renamed from: s */
    public final boolean mo5458s(Parcel parcel, int i10) throws RemoteException {
        PendingIntent pendingIntent;
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) C3707c.m5725a(parcel);
            C3707c.m5726b(parcel);
            BinderC3308n binderC3308n = (BinderC3308n) this;
            C3718n c3718n = binderC3308n.f11119i.f11126c;
            C7202l c7202l = binderC3308n.f11117g;
            c3718n.m5735c(c7202l);
            int i11 = bundle.getInt("error.code");
            binderC3308n.f11116f.m5728a(Integer.valueOf(i11));
            c7202l.m9687c(new C3297c(i11));
            return true;
        }
        Parcelable.Creator creator2 = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C3707c.m5725a(parcel);
        C3707c.m5726b(parcel);
        BinderC3308n binderC3308n2 = (BinderC3308n) this;
        C3708d c3708d = binderC3308n2.f11116f;
        c3708d.m5730c("onCompleteRequestAgeSignalsAccess", new Object[0]);
        C3310p c3310p = binderC3308n2.f11119i;
        C3718n c3718n2 = c3310p.f11126c;
        C7202l c7202l2 = binderC3308n2.f11117g;
        c3718n2.m5735c(c7202l2);
        if (bundle2.containsKey("age.sharing.consent.intent")) {
            pendingIntent = Build.VERSION.SDK_INT >= 33 ? (PendingIntent) bundle2.getParcelable("age.sharing.consent.intent", PendingIntent.class) : (PendingIntent) bundle2.getParcelable("age.sharing.consent.intent");
        } else {
            pendingIntent = null;
        }
        if (pendingIntent == null) {
            c7202l2.m9688d(new C3312r(bundle2.containsKey("age.signals.status") ? Integer.valueOf(bundle2.getInt("age.signals.status")) : null));
            return true;
        }
        c3708d.m5730c("In-app age sharing consent", new Object[0]);
        Activity activity = binderC3308n2.f11118h;
        Intent intent = new Intent(activity, (Class<?>) AgeSharingConsentWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.putExtra("result_receiver", new ResultReceiverC3306l(c3310p, c3310p.f11124a, c7202l2));
        activity.startActivity(intent);
        return true;
    }
}
