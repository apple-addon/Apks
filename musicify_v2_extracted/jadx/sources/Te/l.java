package Te;

import android.os.Parcel;
import android.os.Parcelable;
import p206je.C5155b;
import p283ne.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        C5155b c5155b = null;
        int iQ = 0;
        F f10 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                c5155b = (C5155b) p304oe.b.f(parcel, i10, C5155b.CREATOR);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                f10 = (F) p304oe.b.f(parcel, i10, F.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new k(iQ, c5155b, f10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new k[i10];
    }
}
