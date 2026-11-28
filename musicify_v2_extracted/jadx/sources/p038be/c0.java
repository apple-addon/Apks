package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                jS = b.s(parcel, i10);
            } else if (c10 == 3) {
                jS2 = b.s(parcel, i10);
            } else if (c10 == 4) {
                strG = b.g(parcel, i10);
            } else if (c10 == 5) {
                strG2 = b.g(parcel, i10);
            } else if (c10 != 6) {
                b.u(parcel, i10);
            } else {
                jS3 = b.s(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C3114c(jS, jS2, strG, strG2, jS3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3114c[i10];
    }
}
