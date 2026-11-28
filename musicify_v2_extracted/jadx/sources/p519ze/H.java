package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        while (true) {
            byte[][] bArr = null;
            while (true) {
                if (parcel.dataPosition() >= iV) {
                    b.k(parcel, iV);
                    return new G(bArr);
                }
                int i10 = parcel.readInt();
                if (((char) i10) != 1) {
                    b.u(parcel, i10);
                } else {
                    int iT = b.t(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iT == 0) {
                        break;
                    }
                    int i11 = parcel.readInt();
                    byte[][] bArr2 = new byte[i11][];
                    for (int i12 = 0; i12 < i11; i12++) {
                        bArr2[i12] = parcel.createByteArray();
                    }
                    parcel.setDataPosition(iDataPosition + iT);
                    bArr = bArr2;
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new G[i10];
    }
}
