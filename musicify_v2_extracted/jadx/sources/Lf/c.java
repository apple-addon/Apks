package Lf;

import Kf.g;
import Kf.o;
import Kf.s;
import Me.n;
import Ve.l;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends Me.b {
    @Override // Me.b
    public final boolean s(Parcel parcel, int i10) throws RemoteException {
        if (i10 == 1) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) Me.c.a(parcel);
            Me.c.b(parcel);
            o oVar = (o) this;
            n nVar = oVar.f10997h.f11001c;
            l lVar = oVar.f10996g;
            nVar.c(lVar);
            oVar.f10995f.c("onCompleteCheckAgeSignals", new Object[0]);
            lVar.d(new s(g.g("age.range.source", bundle), g.g("age.range.lower", bundle), g.g("age.range.upper", bundle), bundle.containsKey("significant.change.approval.date") ? new Date(bundle.getLong("significant.change.approval.date")) : null, g.g("significant.change.status", bundle), bundle.containsKey("install.id") ? bundle.getString("install.id") : null));
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        Parcelable.Creator creator2 = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) Me.c.a(parcel);
        Me.c.b(parcel);
        o oVar2 = (o) this;
        n nVar2 = oVar2.f10997h.f11001c;
        l lVar2 = oVar2.f10996g;
        nVar2.c(lVar2);
        int i11 = bundle2.getInt("error.code");
        oVar2.f10995f.a(Integer.valueOf(i11));
        lVar2.c(new Kf.c(i11));
        return true;
    }
}
