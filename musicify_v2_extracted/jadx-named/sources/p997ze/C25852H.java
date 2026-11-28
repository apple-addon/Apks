package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25852H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        while (true) {
            byte[][] bArr = null;
            while (true) {
                if (parcel.dataPosition() >= iM28006v) {
                    C21207b.m27995k(parcel, iM28006v);
                    return new C25851G(bArr);
                }
                int i10 = parcel.readInt();
                if (((char) i10) != 1) {
                    C21207b.m28005u(parcel, i10);
                } else {
                    int iM28004t = C21207b.m28004t(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iM28004t == 0) {
                        break;
                    }
                    int i11 = parcel.readInt();
                    byte[][] bArr2 = new byte[i11][];
                    for (int i12 = 0; i12 < i11; i12++) {
                        bArr2[i12] = parcel.createByteArray();
                    }
                    parcel.setDataPosition(iDataPosition + iM28004t);
                    bArr = bArr2;
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25851G[i10];
    }
}
