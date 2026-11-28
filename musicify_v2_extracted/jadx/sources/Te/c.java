package Te;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        Intent intent = null;
        int iQ = 0;
        int iQ2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                iQ2 = p304oe.b.q(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                intent = (Intent) p304oe.b.f(parcel, i10, Intent.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new b(iQ, iQ2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
