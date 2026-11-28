package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = -1;
        int iQ2 = 0;
        int iQ3 = 0;
        int iQ4 = 0;
        int iQ5 = 0;
        String strG = null;
        String strG2 = null;
        long jS = 0;
        long jS2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iQ2 = b.q(parcel, i10);
                    break;
                case 2:
                    iQ3 = b.q(parcel, i10);
                    break;
                case 3:
                    iQ4 = b.q(parcel, i10);
                    break;
                case 4:
                    jS = b.s(parcel, i10);
                    break;
                case 5:
                    jS2 = b.s(parcel, i10);
                    break;
                case 6:
                    strG = b.g(parcel, i10);
                    break;
                case 7:
                    strG2 = b.g(parcel, i10);
                    break;
                case '\b':
                    iQ5 = b.q(parcel, i10);
                    break;
                case '\t':
                    iQ = b.q(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C5536k(iQ2, iQ3, iQ4, jS, jS2, strG, strG2, iQ5, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5536k[i10];
    }
}
