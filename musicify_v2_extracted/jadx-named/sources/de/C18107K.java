package de;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import java.util.ArrayList;

/* JADX INFO: renamed from: de.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18107K extends C16698a implements InterfaceC18108L {
    @Override // de.InterfaceC18108L
    /* JADX INFO: renamed from: e */
    public final ArrayList mo24086e() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 3);
        ArrayList arrayListCreateTypedArrayList = parcelM20484A.createTypedArrayList(C18124e.CREATOR);
        parcelM20484A.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // de.InterfaceC18108L
    /* JADX INFO: renamed from: h */
    public final int[] mo24087h() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 4);
        int[] iArrCreateIntArray = parcelM20484A.createIntArray();
        parcelM20484A.recycle();
        return iArrCreateIntArray;
    }
}
