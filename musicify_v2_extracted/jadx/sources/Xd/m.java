package Xd;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        ArrayList<String> arrayListH = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 2:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    zL2 = p304oe.b.l(parcel, i10);
                    break;
                case 5:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case 6:
                    arrayListH = p304oe.b.h(parcel, i10);
                    break;
                case 7:
                    zL3 = p304oe.b.l(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new a.C0278a(zL, strG, strG2, zL2, strG3, arrayListH, zL3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a.C0278a[i10];
    }
}
