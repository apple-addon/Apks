package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        C5540o c5540o = null;
        int[] iArrC = null;
        int[] iArrC2 = null;
        boolean zL = false;
        boolean zL2 = false;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    c5540o = (C5540o) b.f(parcel, i10, C5540o.CREATOR);
                    break;
                case 2:
                    zL = b.l(parcel, i10);
                    break;
                case 3:
                    zL2 = b.l(parcel, i10);
                    break;
                case 4:
                    iArrC = b.c(parcel, i10);
                    break;
                case 5:
                    iQ = b.q(parcel, i10);
                    break;
                case 6:
                    iArrC2 = b.c(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C5530e(c5540o, zL, zL2, iArrC, iQ, iArrC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5530e[i10];
    }
}
