package ae;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import ke.C19920a;
import ke.InterfaceC19930k;
import p102Ee.C1085q;

/* JADX INFO: renamed from: ae.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8499i extends AbstractC8502l {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.AbstractC16481a
    /* JADX INFO: renamed from: l */
    public final void mo11019l(C19920a.b bVar) throws RemoteException {
        C8497g c8497g = (C8497g) bVar;
        C8508r c8508r = (C8508r) c8497g.m27411z();
        BinderC8498h binderC8498h = new BinderC8498h(this);
        Parcel parcelM1790s = c8508r.m1790s();
        int i10 = C1085q.f3392a;
        parcelM1790s.writeStrongBinder(binderC8498h);
        C1085q.m1801c(parcelM1790s, c8497g.f29479f0);
        c8508r.m1789A(parcelM1790s, 102);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ InterfaceC19930k mo11018d(Status status) {
        return status;
    }
}
