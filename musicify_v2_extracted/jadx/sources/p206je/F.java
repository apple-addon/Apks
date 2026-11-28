package p206je;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        String strG = null;
        IBinder iBinderP = null;
        boolean zL2 = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = b.g(parcel, i10);
            } else if (c10 == 2) {
                iBinderP = b.p(parcel, i10);
            } else if (c10 == 3) {
                zL = b.l(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                zL2 = b.l(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new E(strG, iBinderP, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E[i10];
    }
}
