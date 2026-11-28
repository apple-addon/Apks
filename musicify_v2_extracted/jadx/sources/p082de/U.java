package p082de;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        int iQ = 0;
        String strG2 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                iQ = b.q(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                strG2 = b.g(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C4926e(strG, iQ, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4926e[i10];
    }
}
