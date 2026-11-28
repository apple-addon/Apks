package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        byte[] bArrB = null;
        byte[] bArrB2 = null;
        byte[] bArrB3 = null;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jS = b.s(parcel, i10);
            } else if (c10 == 2) {
                bArrB = b.b(parcel, i10);
            } else if (c10 == 3) {
                bArrB2 = b.b(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                bArrB3 = b.b(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new b0(jS, bArrB, bArrB2, bArrB3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b0[i10];
    }
}
