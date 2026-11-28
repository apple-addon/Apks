package Lf;

import Kf.n;
import Kf.p;
import Kf.r;
import Me.d;
import Ve.l;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.play.agesignals.AgeSharingConsentWrapperActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Me.b {
    @Override // Me.b
    public final boolean s(Parcel parcel, int i10) throws RemoteException {
        PendingIntent pendingIntent;
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) Me.c.a(parcel);
            Me.c.b(parcel);
            n nVar = (n) this;
            Me.n nVar2 = nVar.f10994i.f11001c;
            l lVar = nVar.f10992g;
            nVar2.c(lVar);
            int i11 = bundle.getInt("error.code");
            nVar.f10991f.a(Integer.valueOf(i11));
            lVar.c(new Kf.c(i11));
            return true;
        }
        Parcelable.Creator creator2 = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) Me.c.a(parcel);
        Me.c.b(parcel);
        n nVar3 = (n) this;
        d dVar = nVar3.f10991f;
        dVar.c("onCompleteRequestAgeSignalsAccess", new Object[0]);
        p pVar = nVar3.f10994i;
        Me.n nVar4 = pVar.f11001c;
        l lVar2 = nVar3.f10992g;
        nVar4.c(lVar2);
        if (bundle2.containsKey("age.sharing.consent.intent")) {
            pendingIntent = Build.VERSION.SDK_INT >= 33 ? (PendingIntent) bundle2.getParcelable("age.sharing.consent.intent", PendingIntent.class) : (PendingIntent) bundle2.getParcelable("age.sharing.consent.intent");
        } else {
            pendingIntent = null;
        }
        if (pendingIntent == null) {
            lVar2.d(new r(bundle2.containsKey("age.signals.status") ? Integer.valueOf(bundle2.getInt("age.signals.status")) : null));
            return true;
        }
        dVar.c("In-app age sharing consent", new Object[0]);
        Activity activity = nVar3.f10993h;
        Intent intent = new Intent(activity, (Class<?>) AgeSharingConsentWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.putExtra("result_receiver", new Kf.l(pVar, pVar.f10999a, lVar2));
        activity.startActivity(intent);
        return true;
    }
}
