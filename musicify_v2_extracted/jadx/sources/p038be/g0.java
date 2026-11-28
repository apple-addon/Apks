package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        String strG2 = null;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        int iQ4 = 0;
        int iQ5 = 0;
        int iQ6 = 0;
        int iQ7 = 0;
        int iQ8 = 0;
        int iQ9 = 0;
        float fO = 0.0f;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    fO = b.o(parcel, i10);
                    break;
                case 3:
                    iQ = b.q(parcel, i10);
                    break;
                case 4:
                    iQ2 = b.q(parcel, i10);
                    break;
                case 5:
                    iQ3 = b.q(parcel, i10);
                    break;
                case 6:
                    iQ4 = b.q(parcel, i10);
                    break;
                case 7:
                    iQ5 = b.q(parcel, i10);
                    break;
                case '\b':
                    iQ6 = b.q(parcel, i10);
                    break;
                case '\t':
                    iQ7 = b.q(parcel, i10);
                    break;
                case '\n':
                    strG = b.g(parcel, i10);
                    break;
                case 11:
                    iQ8 = b.q(parcel, i10);
                    break;
                case '\f':
                    iQ9 = b.q(parcel, i10);
                    break;
                case '\r':
                    strG2 = b.g(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new r(fO, iQ, iQ2, iQ3, iQ4, iQ5, iQ6, iQ7, strG, iQ8, iQ9, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
