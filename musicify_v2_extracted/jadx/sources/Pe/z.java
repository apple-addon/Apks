package Pe;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements Parcelable.Creator<y> {
    @Override // android.os.Parcelable.Creator
    public final y createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 1;
        int iQ2 = 1;
        long jS = -1;
        long jS2 = -1;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                iQ2 = p304oe.b.q(parcel, i10);
            } else if (c10 == 3) {
                jS = p304oe.b.s(parcel, i10);
            } else if (c10 != 4) {
                p304oe.b.u(parcel, i10);
            } else {
                jS2 = p304oe.b.s(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new y(jS, iQ, iQ2, jS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ y[] newArray(int i10) {
        return new y[i10];
    }
}
