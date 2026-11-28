package p371Re;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.BinderC17076V;
import com.google.android.gms.internal.measurement.C17069U;
import java.util.ArrayList;

/* JADX INFO: renamed from: Re.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC5232Y extends BinderC17076V implements InterfaceC5217V {
    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(C5187O3.CREATOR);
        C17069U.m21331d(parcel);
        ((BinderC5220V2) this).mo7631H2(arrayListCreateTypedArrayList);
        return true;
    }
}
