package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        String strG = null;
        String[] strArr = null;
        long jS = 0;
        long jS2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    jS = b.s(parcel, i10);
                    break;
                case 3:
                    strG = b.g(parcel, i10);
                    break;
                case 4:
                    jS2 = b.s(parcel, i10);
                    break;
                case 5:
                    zL = b.l(parcel, i10);
                    break;
                case 6:
                    int iT = b.t(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iT != 0) {
                        String[] strArrCreateStringArray = parcel.createStringArray();
                        parcel.setDataPosition(iDataPosition + iT);
                        strArr = strArrCreateStringArray;
                    } else {
                        strArr = null;
                    }
                    break;
                case 7:
                    zL2 = b.l(parcel, i10);
                    break;
                case '\b':
                    zL3 = b.l(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3113b(jS, strG, jS2, zL, strArr, zL2, zL3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3113b[i10];
    }
}
