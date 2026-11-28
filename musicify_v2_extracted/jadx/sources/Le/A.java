package Le;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements Parcelable.Creator<z> {
    @Override // android.os.Parcelable.Creator
    public final z createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        x xVar = null;
        int iQ = 1;
        IBinder iBinderP = null;
        IBinder iBinderP2 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                xVar = (x) p304oe.b.f(parcel, i10, x.CREATOR);
            } else if (c10 == 3) {
                iBinderP = p304oe.b.p(parcel, i10);
            } else if (c10 != 4) {
                p304oe.b.u(parcel, i10);
            } else {
                iBinderP2 = p304oe.b.p(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new z(iQ, xVar, iBinderP, iBinderP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ z[] newArray(int i10) {
        return new z[i10];
    }
}
