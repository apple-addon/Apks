package Te;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        ArrayList<String> arrayListH = null;
        String strG = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListH = p304oe.b.h(parcel, i10);
            } else if (c10 != 2) {
                p304oe.b.u(parcel, i10);
            } else {
                strG = p304oe.b.g(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new g(strG, arrayListH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
