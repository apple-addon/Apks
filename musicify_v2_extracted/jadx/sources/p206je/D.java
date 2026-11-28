package p206je;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        long jS = -1;
        boolean zL = false;
        int iQ = 0;
        int iQ2 = 0;
        String strG = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                zL = b.l(parcel, i10);
            } else if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 4) {
                iQ2 = b.q(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                jS = b.s(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C(zL, strG, iQ, iQ2, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C[i10];
    }
}
