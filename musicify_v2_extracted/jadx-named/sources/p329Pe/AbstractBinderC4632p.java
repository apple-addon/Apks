package p329Pe;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import p247Le.BinderC3514k;
import p247Le.BinderC3519p;
import p247Le.C3512i;
import p247Le.C3513j;
import p247Le.C3524u;
import p299O5.RunnableC4394a;
import p750le.C20366h;

/* JADX INFO: renamed from: Pe.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4632p extends BinderC3519p implements InterfaceC4633q {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f15617f = 0;

    @Override // p247Le.BinderC3519p
    /* JADX INFO: renamed from: s */
    public final boolean mo5444s(Parcel parcel, int i10) throws RemoteException {
        if (i10 == 1) {
            C3512i c3512i = new C3512i((LocationResult) C3524u.m5456a(parcel, LocationResult.CREATOR));
            C20366h<AbstractC4618b> c20366h = ((BinderC3514k) this).f11832g;
            c20366h.getClass();
            c20366h.f66067a.execute(new RunnableC4394a(4, c20366h, c3512i, false));
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        C3513j c3513j = new C3513j();
        C20366h<AbstractC4618b> c20366h2 = ((BinderC3514k) this).f11832g;
        c20366h2.getClass();
        c20366h2.f66067a.execute(new RunnableC4394a(4, c20366h2, c3513j, false));
        return true;
    }
}
