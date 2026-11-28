package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                b.u(parcel, i10);
            } else {
                arrayListJ = b.j(parcel, i10, b0.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new d0(arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d0[i10];
    }
}
