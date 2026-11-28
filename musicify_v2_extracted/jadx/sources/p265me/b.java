package p265me;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 0;
        int iQ2 = 0;
        Uri uri = null;
        int iQ3 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                uri = (Uri) p304oe.b.f(parcel, i10, Uri.CREATOR);
            } else if (c10 == 3) {
                iQ3 = p304oe.b.q(parcel, i10);
            } else if (c10 != 4) {
                p304oe.b.u(parcel, i10);
            } else {
                iQ2 = p304oe.b.q(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new a(iQ, uri, iQ3, iQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
