package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        MediaInfo mediaInfo = null;
        long[] jArrE = null;
        String strG = null;
        double dN = 0.0d;
        double dN2 = 0.0d;
        double dN3 = 0.0d;
        int iQ = 0;
        boolean zL = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    mediaInfo = (MediaInfo) b.f(parcel, i10, MediaInfo.CREATOR);
                    break;
                case 3:
                    iQ = b.q(parcel, i10);
                    break;
                case 4:
                    zL = b.l(parcel, i10);
                    break;
                case 5:
                    dN = b.n(parcel, i10);
                    break;
                case 6:
                    dN2 = b.n(parcel, i10);
                    break;
                case 7:
                    dN3 = b.n(parcel, i10);
                    break;
                case '\b':
                    jArrE = b.e(parcel, i10);
                    break;
                case '\t':
                    strG = b.g(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3125n(mediaInfo, iQ, zL, dN, dN2, dN3, jArrE, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3125n[i10];
    }
}
