package p248Lf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.Date;
import p228Kf.AbstractC3301g;
import p228Kf.BinderC3309o;
import p228Kf.C3297c;
import p228Kf.C3313s;
import p267Me.BinderC3706b;
import p267Me.C3707c;
import p267Me.C3718n;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Lf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3532c extends BinderC3706b {
    @Override // p267Me.BinderC3706b
    /* JADX INFO: renamed from: s */
    public final boolean mo5458s(Parcel parcel, int i10) throws RemoteException {
        if (i10 == 1) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) C3707c.m5725a(parcel);
            C3707c.m5726b(parcel);
            BinderC3309o binderC3309o = (BinderC3309o) this;
            C3718n c3718n = binderC3309o.f11122h.f11126c;
            C7202l c7202l = binderC3309o.f11121g;
            c3718n.m5735c(c7202l);
            binderC3309o.f11120f.m5730c("onCompleteCheckAgeSignals", new Object[0]);
            c7202l.m9688d(new C3313s(AbstractC3301g.m5188g("age.range.source", bundle), AbstractC3301g.m5188g("age.range.lower", bundle), AbstractC3301g.m5188g("age.range.upper", bundle), bundle.containsKey("significant.change.approval.date") ? new Date(bundle.getLong("significant.change.approval.date")) : null, AbstractC3301g.m5188g("significant.change.status", bundle), bundle.containsKey("install.id") ? bundle.getString("install.id") : null));
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        Parcelable.Creator creator2 = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C3707c.m5725a(parcel);
        C3707c.m5726b(parcel);
        BinderC3309o binderC3309o2 = (BinderC3309o) this;
        C3718n c3718n2 = binderC3309o2.f11122h.f11126c;
        C7202l c7202l2 = binderC3309o2.f11121g;
        c3718n2.m5735c(c7202l2);
        int i11 = bundle2.getInt("error.code");
        binderC3309o2.f11120f.m5728a(Integer.valueOf(i11));
        c7202l2.m9687c(new C3297c(i11));
        return true;
    }
}
