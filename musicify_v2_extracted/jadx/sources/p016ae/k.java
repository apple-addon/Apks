package p016ae;

import Ee.q;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p227ke.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends l {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.a
    public final void l(a.b bVar) throws RemoteException {
        g gVar = (g) bVar;
        r rVar = (r) gVar.z();
        j jVar = new j(this);
        Parcel parcelS = rVar.s();
        int i10 = q.f3384a;
        parcelS.writeStrongBinder(jVar);
        q.c(parcelS, gVar.f29065f0);
        rVar.A(parcelS, 103);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p227ke.k d(Status status) {
        return status;
    }
}
