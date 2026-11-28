package Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements Parcelable.Creator<F> {
    @Override // android.os.Parcelable.Creator
    public final F createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                p304oe.b.u(parcel, i10);
            } else {
                bundleA = p304oe.b.a(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new F(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ F[] newArray(int i10) {
        return new F[i10];
    }
}
