package p082de;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends C4352a implements L {
    @Override // p082de.L
    public final ArrayList e() throws RemoteException {
        Parcel parcelA = A(s(), 3);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(C4926e.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p082de.L
    public final int[] h() throws RemoteException {
        Parcel parcelA = A(s(), 4);
        int[] iArrCreateIntArray = parcelA.createIntArray();
        parcelA.recycle();
        return iArrCreateIntArray;
    }
}
