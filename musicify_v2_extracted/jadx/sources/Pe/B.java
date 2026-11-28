package Pe;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements Parcelable.Creator<A> {
    @Override // android.os.Parcelable.Creator
    public final A createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        boolean zL = true;
        long jS = 50;
        float fO = 0.0f;
        long jS2 = Long.MAX_VALUE;
        int iQ = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                zL = p304oe.b.l(parcel, i10);
            } else if (c10 == 2) {
                jS = p304oe.b.s(parcel, i10);
            } else if (c10 == 3) {
                fO = p304oe.b.o(parcel, i10);
            } else if (c10 == 4) {
                jS2 = p304oe.b.s(parcel, i10);
            } else if (c10 != 5) {
                p304oe.b.u(parcel, i10);
            } else {
                iQ = p304oe.b.q(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new A(zL, jS, fO, jS2, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ A[] newArray(int i10) {
        return new A[i10];
    }
}
