package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        long jS = 0;
        long jS2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                jS = b.s(parcel, i10);
            } else if (c10 == 3) {
                jS2 = b.s(parcel, i10);
            } else if (c10 == 4) {
                zL = b.l(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                zL2 = b.l(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C3120i(jS, jS2, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3120i[i10];
    }
}
