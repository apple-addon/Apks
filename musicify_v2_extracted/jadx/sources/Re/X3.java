package Re;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X3 implements Parcelable.Creator<U3> {
    @Override // android.os.Parcelable.Creator
    public final U3 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        ArrayList<Integer> arrayListD = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p304oe.b.u(parcel, i10);
            } else {
                arrayListD = p304oe.b.d(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new U3(arrayListD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ U3[] newArray(int i10) {
        return new U3[i10];
    }
}
