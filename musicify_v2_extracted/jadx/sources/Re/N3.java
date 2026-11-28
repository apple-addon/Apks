package Re;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N3 implements Parcelable.Creator<O3> {
    @Override // android.os.Parcelable.Creator
    public final O3 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = null;
        long jS = 0;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = p304oe.b.g(parcel, i10);
            } else if (c10 == 2) {
                jS = p304oe.b.s(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                iQ = p304oe.b.q(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new O3(iQ, jS, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ O3[] newArray(int i10) {
        return new O3[i10];
    }
}
