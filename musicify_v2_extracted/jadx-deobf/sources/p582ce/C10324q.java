package p582ce;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16531F;
import com.google.android.gms.internal.cast.C16698a;
import com.google.android.gms.internal.cast.C16717c0;

/* JADX INFO: renamed from: ce.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10324q extends C16698a implements InterfaceC10326s {
    @Override // p582ce.InterfaceC10326s
    /* JADX INFO: renamed from: d */
    public final Bundle mo14809d() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 1);
        Bundle bundle = (Bundle) C16717c0.m20494a(parcelM20484A, Bundle.CREATOR);
        parcelM20484A.recycle();
        return bundle;
    }

    @Override // p582ce.InterfaceC10326s
    /* JADX INFO: renamed from: g */
    public final InterfaceC10331x mo14810g() throws RemoteException {
        InterfaceC10331x c10330w;
        Parcel parcelM20484A = m20484A(m20487s(), 6);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        if (strongBinder == null) {
            c10330w = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
            c10330w = iInterfaceQueryLocalInterface instanceof InterfaceC10331x ? (InterfaceC10331x) iInterfaceQueryLocalInterface : new C10330w(strongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager");
        }
        parcelM20484A.recycle();
        return c10330w;
    }

    @Override // p582ce.InterfaceC10326s
    /* JADX INFO: renamed from: h */
    public final InterfaceC10290F mo14811h() throws RemoteException {
        InterfaceC10290F c10289e;
        Parcel parcelM20484A = m20484A(m20487s(), 5);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        if (strongBinder == null) {
            c10289e = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
            c10289e = iInterfaceQueryLocalInterface instanceof InterfaceC10290F ? (InterfaceC10290F) iInterfaceQueryLocalInterface : new C10289E(strongBinder, "com.google.android.gms.cast.framework.ISessionManager");
        }
        parcelM20484A.recycle();
        return c10289e;
    }

    @Override // p582ce.InterfaceC10326s
    /* JADX INFO: renamed from: v1 */
    public final void mo14812v1(BinderC16531F binderC16531F) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC16531F);
        m20486j1(parcelM20487s, 3);
    }
}
