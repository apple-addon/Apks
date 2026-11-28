package Re;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m4 implements Parcelable.Creator<i4> {
    @Override // android.os.Parcelable.Creator
    public final i4 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 0;
        String strG = null;
        Long lValueOf = null;
        Float fValueOf = null;
        String strG2 = null;
        String strG3 = null;
        Double dValueOf = null;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 2:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 3:
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case 4:
                    int iT = p304oe.b.t(parcel, i10);
                    if (iT != 0) {
                        p304oe.b.x(parcel, iT, 8);
                        lValueOf = Long.valueOf(parcel.readLong());
                    } else {
                        lValueOf = null;
                    }
                    break;
                case 5:
                    int iT2 = p304oe.b.t(parcel, i10);
                    if (iT2 != 0) {
                        p304oe.b.x(parcel, iT2, 4);
                        fValueOf = Float.valueOf(parcel.readFloat());
                    } else {
                        fValueOf = null;
                    }
                    break;
                case 6:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 7:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case '\b':
                    int iT3 = p304oe.b.t(parcel, i10);
                    if (iT3 != 0) {
                        p304oe.b.x(parcel, iT3, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new i4(iQ, strG, jS, lValueOf, fValueOf, strG2, strG3, dValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ i4[] newArray(int i10) {
        return new i4[i10];
    }
}
