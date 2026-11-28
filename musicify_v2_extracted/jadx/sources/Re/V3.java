package Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V3 implements Parcelable.Creator<R3> {
    @Override // android.os.Parcelable.Creator
    public final R3 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        long jS = 0;
        long jS2 = 0;
        byte[] bArrB = null;
        String strG = null;
        Bundle bundleA = null;
        String strG2 = null;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case 2:
                    bArrB = p304oe.b.b(parcel, i10);
                    break;
                case 3:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    bundleA = p304oe.b.a(parcel, i10);
                    break;
                case 5:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 6:
                    jS2 = p304oe.b.s(parcel, i10);
                    break;
                case 7:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new R3(jS, bArrB, strG, bundleA, iQ, jS2, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ R3[] newArray(int i10) {
        return new R3[i10];
    }
}
