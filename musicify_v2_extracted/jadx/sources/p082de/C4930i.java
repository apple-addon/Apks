package p082de;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: renamed from: de.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4930i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        String strG = null;
        String strG2 = null;
        IBinder iBinderP = null;
        C4928g c4928g = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    iBinderP = b.p(parcel, i10);
                    break;
                case 5:
                    c4928g = (C4928g) b.f(parcel, i10, C4928g.CREATOR);
                    break;
                case 6:
                    zL = b.l(parcel, i10);
                    break;
                case 7:
                    zL2 = b.l(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C4922a(strG, strG2, iBinderP, c4928g, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4922a[i10];
    }
}
