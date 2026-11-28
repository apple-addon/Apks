package Te;

import android.os.Parcel;
import android.os.Parcelable;
import p283ne.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        D d10 = null;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 != 2) {
                p304oe.b.u(parcel, i10);
            } else {
                d10 = (D) p304oe.b.f(parcel, i10, D.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new i(iQ, d10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new i[i10];
    }
}
