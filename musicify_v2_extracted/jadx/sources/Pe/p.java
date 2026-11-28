package Pe;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import p245le.C5403h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends Le.p implements q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15426f = 0;

    @Override // Le.p
    public final boolean s(Parcel parcel, int i10) throws RemoteException {
        if (i10 == 1) {
            Le.i iVar = new Le.i((LocationResult) Le.u.a(parcel, LocationResult.CREATOR));
            C5403h<AbstractC1818b> c5403h = ((Le.k) this).f11697g;
            c5403h.getClass();
            c5403h.f64423a.execute(new O5.a(4, c5403h, iVar, false));
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        Le.j jVar = new Le.j();
        C5403h<AbstractC1818b> c5403h2 = ((Le.k) this).f11697g;
        c5403h2.getClass();
        c5403h2.f64423a.execute(new O5.a(4, c5403h2, jVar, false));
        return true;
    }
}
