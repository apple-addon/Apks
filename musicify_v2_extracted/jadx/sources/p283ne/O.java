package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        boolean zL = false;
        boolean zL2 = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 2) {
                zL = b.l(parcel, i10);
            } else if (c10 == 3) {
                zL2 = b.l(parcel, i10);
            } else if (c10 == 4) {
                iQ2 = b.q(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                iQ3 = b.q(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C5540o(iQ, iQ2, iQ3, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5540o[i10];
    }
}
