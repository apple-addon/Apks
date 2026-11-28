package p371Re;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.BinderC17076V;
import com.google.android.gms.internal.measurement.C17069U;

/* JADX INFO: renamed from: Re.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC5237Z extends BinderC17076V implements InterfaceC5243a0 {
    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        C5226W3 c5226w3 = (C5226W3) C17069U.m21328a(parcel, C5226W3.CREATOR);
        C17069U.m21331d(parcel);
        ((BinderC5230X2) this).mo7638r1(c5226w3);
        return true;
    }
}
