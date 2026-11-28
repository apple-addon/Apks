package p146ge;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: renamed from: ge.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4996e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iQ = b.q(parcel, i10);
                    break;
                case 3:
                    zL = b.l(parcel, i10);
                    break;
                case 4:
                    zL2 = b.l(parcel, i10);
                    break;
                case 5:
                    strG = b.g(parcel, i10);
                    break;
                case 6:
                    strG2 = b.g(parcel, i10);
                    break;
                case 7:
                    strG3 = b.g(parcel, i10);
                    break;
                case '\b':
                    strG4 = b.g(parcel, i10);
                    break;
                case '\t':
                    strG5 = b.g(parcel, i10);
                    break;
                case '\n':
                    zL3 = b.l(parcel, i10);
                    break;
                case 11:
                    zL4 = b.l(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C4995d(iQ, zL, zL2, strG, strG2, strG3, strG4, strG5, zL3, zL4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4995d[i10];
    }
}
