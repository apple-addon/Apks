package p206je;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        boolean zL5 = false;
        String strG = null;
        IBinder iBinderP = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = b.g(parcel, i10);
                    break;
                case 2:
                    zL = b.l(parcel, i10);
                    break;
                case 3:
                    zL2 = b.l(parcel, i10);
                    break;
                case 4:
                    iBinderP = b.p(parcel, i10);
                    break;
                case 5:
                    zL3 = b.l(parcel, i10);
                    break;
                case 6:
                    zL4 = b.l(parcel, i10);
                    break;
                case 7:
                default:
                    b.u(parcel, i10);
                    break;
                case '\b':
                    zL5 = b.l(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new A(strG, zL, zL2, iBinderP, zL3, zL4, zL5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new A[i10];
    }
}
