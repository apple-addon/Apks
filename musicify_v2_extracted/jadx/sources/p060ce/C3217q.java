package p060ce;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.F;

/* JADX INFO: renamed from: ce.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3217q extends C4352a implements InterfaceC3218s {
    @Override // p060ce.InterfaceC3218s
    public final Bundle d() throws RemoteException {
        Parcel parcelA = A(s(), 1);
        Bundle bundle = (Bundle) C4369c0.a(parcelA, Bundle.CREATOR);
        parcelA.recycle();
        return bundle;
    }

    @Override // p060ce.InterfaceC3218s
    public final InterfaceC3223x g() throws RemoteException {
        InterfaceC3223x c3222w;
        Parcel parcelA = A(s(), 6);
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            c3222w = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
            c3222w = iInterfaceQueryLocalInterface instanceof InterfaceC3223x ? (InterfaceC3223x) iInterfaceQueryLocalInterface : new C3222w(strongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager");
        }
        parcelA.recycle();
        return c3222w;
    }

    @Override // p060ce.InterfaceC3218s
    public final F h() throws RemoteException {
        F e10;
        Parcel parcelA = A(s(), 5);
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            e10 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
            e10 = iInterfaceQueryLocalInterface instanceof F ? (F) iInterfaceQueryLocalInterface : new E(strongBinder, "com.google.android.gms.cast.framework.ISessionManager");
        }
        parcelA.recycle();
        return e10;
    }

    @Override // p060ce.InterfaceC3218s
    public final void v1(F f10) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.c(parcelS, f10);
        j1(parcelS, 3);
    }
}
