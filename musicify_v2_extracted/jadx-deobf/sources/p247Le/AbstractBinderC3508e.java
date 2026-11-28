package p247Le;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: Le.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3508e extends BinderC3519p implements InterfaceC3509f {
    public AbstractBinderC3508e() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // p247Le.BinderC3519p
    /* JADX INFO: renamed from: s */
    public final boolean mo5444s(Parcel parcel, int i10) throws RemoteException {
        if (i10 == 1) {
            mo5445N0((C3505b) C3524u.m5456a(parcel, C3505b.CREATOR));
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        mo5446c();
        return true;
    }
}
