package p519ze;

import Je.K;
import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        byte[] bArrB = null;
        byte[] bArrB2 = null;
        byte[] bArrB3 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                bArrB = b.b(parcel, i10);
            } else if (c10 == 2) {
                bArrB2 = b.b(parcel, i10);
            } else if (c10 == 3) {
                bArrB3 = b.b(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                iQ = b.q(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new E(bArrB == null ? null : K.s(bArrB.length, bArrB), bArrB2 == null ? null : K.s(bArrB2.length, bArrB2), bArrB3 != null ? K.s(bArrB3.length, bArrB3) : null, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E[i10];
    }
}
