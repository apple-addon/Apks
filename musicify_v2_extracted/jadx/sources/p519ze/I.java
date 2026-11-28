package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        C7097m c7097m = null;
        C7099o c7099o = null;
        byte[] bArrB = null;
        ArrayList arrayListJ = null;
        Double dValueOf = null;
        ArrayList arrayListJ2 = null;
        C7089e c7089e = null;
        Integer numR = null;
        C7102s c7102s = null;
        String strG = null;
        C7088d c7088d = null;
        String strG2 = null;
        ResultReceiver resultReceiver = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    c7097m = (C7097m) b.f(parcel, i10, C7097m.CREATOR);
                    break;
                case 3:
                    c7099o = (C7099o) b.f(parcel, i10, C7099o.CREATOR);
                    break;
                case 4:
                    bArrB = b.b(parcel, i10);
                    break;
                case 5:
                    arrayListJ = b.j(parcel, i10, C7096l.CREATOR);
                    break;
                case 6:
                    int iT = b.t(parcel, i10);
                    if (iT != 0) {
                        b.x(parcel, iT, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                case 7:
                    arrayListJ2 = b.j(parcel, i10, C7095k.CREATOR);
                    break;
                case '\b':
                    c7089e = (C7089e) b.f(parcel, i10, C7089e.CREATOR);
                    break;
                case '\t':
                    numR = b.r(parcel, i10);
                    break;
                case '\n':
                    c7102s = (C7102s) b.f(parcel, i10, C7102s.CREATOR);
                    break;
                case 11:
                    strG = b.g(parcel, i10);
                    break;
                case '\f':
                    c7088d = (C7088d) b.f(parcel, i10, C7088d.CREATOR);
                    break;
                case '\r':
                    strG2 = b.g(parcel, i10);
                    break;
                case 14:
                    resultReceiver = (ResultReceiver) b.f(parcel, i10, ResultReceiver.CREATOR);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C7094j(c7097m, c7099o, bArrB, arrayListJ, dValueOf, arrayListJ2, c7089e, numR, c7102s, strG, c7088d, strG2, resultReceiver);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7094j[i10];
    }
}
