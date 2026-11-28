package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        byte[] bArrB = null;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                bArrB = b.b(parcel, i10);
            } else if (c10 == 3) {
                strG = b.g(parcel, i10);
            } else if (c10 == 4) {
                strG2 = b.g(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                strG3 = b.g(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C7099o(strG, strG2, strG3, bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7099o[i10];
    }
}
