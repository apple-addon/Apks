package p060ce;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                b.u(parcel, i10);
            } else {
                zL = b.l(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new O(zL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new O[i10];
    }
}
