package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        boolean zL = false;
        boolean zL2 = false;
        C3118g c3118g = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                zL = b.l(parcel, i10);
            } else if (c10 == 3) {
                strG = b.g(parcel, i10);
            } else if (c10 == 4) {
                zL2 = b.l(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                c3118g = (C3118g) b.f(parcel, i10, C3118g.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new C3119h(zL, strG, zL2, c3118g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3119h[i10];
    }
}
