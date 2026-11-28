package Re;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements Parcelable.Creator<G> {
    @Override // android.os.Parcelable.Creator
    public final G createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = null;
        F f10 = null;
        String strG2 = null;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p304oe.b.g(parcel, i10);
            } else if (c10 == 3) {
                f10 = (F) p304oe.b.f(parcel, i10, F.CREATOR);
            } else if (c10 == 4) {
                strG2 = p304oe.b.g(parcel, i10);
            } else if (c10 != 5) {
                p304oe.b.u(parcel, i10);
            } else {
                jS = p304oe.b.s(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new G(strG, f10, strG2, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ G[] newArray(int i10) {
        return new G[i10];
    }
}
