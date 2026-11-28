package p283ne;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p206je.C5155b;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        boolean zL = false;
        boolean zL2 = false;
        IBinder iBinderP = null;
        C5155b c5155b = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 2) {
                iBinderP = b.p(parcel, i10);
            } else if (c10 == 3) {
                c5155b = (C5155b) b.f(parcel, i10, C5155b.CREATOR);
            } else if (c10 == 4) {
                zL = b.l(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                zL2 = b.l(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new F(iQ, iBinderP, c5155b, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new F[i10];
    }
}
