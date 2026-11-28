package Xd;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 0;
        g gVar = null;
        String strG = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                gVar = (g) p304oe.b.f(parcel, i10, g.CREATOR);
            } else if (c10 == 2) {
                strG = p304oe.b.g(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                iQ = p304oe.b.q(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new e(gVar, strG, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new e[i10];
    }
}
