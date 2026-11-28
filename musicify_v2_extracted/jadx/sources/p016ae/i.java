package p016ae;

import Ee.q;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p227ke.a;
import p227ke.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends l {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.a
    public final void l(a.b bVar) throws RemoteException {
        g gVar = (g) bVar;
        r rVar = (r) gVar.z();
        h hVar = new h(this);
        Parcel parcelS = rVar.s();
        int i10 = q.f3384a;
        parcelS.writeStrongBinder(hVar);
        q.c(parcelS, gVar.f29065f0);
        rVar.A(parcelS, 102);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ k d(Status status) {
        return status;
    }
}
