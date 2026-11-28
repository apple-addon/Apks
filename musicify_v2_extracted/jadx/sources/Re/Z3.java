package Re;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z3 implements Parcelable.Creator<W3> {
    @Override // android.os.Parcelable.Creator
    public final W3 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p304oe.b.u(parcel, i10);
            } else {
                arrayListJ = p304oe.b.j(parcel, i10, R3.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new W3(arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ W3[] newArray(int i10) {
        return new W3[i10];
    }
}
