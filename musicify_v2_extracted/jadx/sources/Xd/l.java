package Xd;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        boolean zL = false;
        int iQ = 0;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 2:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 3:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    strG4 = p304oe.b.g(parcel, i10);
                    break;
                case 5:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 6:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new d(strG, strG2, strG3, strG4, zL, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d[i10];
    }
}
