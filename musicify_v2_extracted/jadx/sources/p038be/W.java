package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import p146ge.C4992a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        long jS = 0;
        long jS2 = 0;
        MediaInfo mediaInfo = null;
        C3124m c3124m = null;
        Boolean boolM = null;
        long[] jArrE = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        double dN = 0.0d;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    mediaInfo = (MediaInfo) b.f(parcel, i10, MediaInfo.CREATOR);
                    break;
                case 3:
                    c3124m = (C3124m) b.f(parcel, i10, C3124m.CREATOR);
                    break;
                case 4:
                    boolM = b.m(parcel, i10);
                    break;
                case 5:
                    jS = b.s(parcel, i10);
                    break;
                case 6:
                    dN = b.n(parcel, i10);
                    break;
                case 7:
                    jArrE = b.e(parcel, i10);
                    break;
                case '\b':
                    strG = b.g(parcel, i10);
                    break;
                case '\t':
                    strG2 = b.g(parcel, i10);
                    break;
                case '\n':
                    strG3 = b.g(parcel, i10);
                    break;
                case 11:
                    strG4 = b.g(parcel, i10);
                    break;
                case '\f':
                    strG5 = b.g(parcel, i10);
                    break;
                case '\r':
                    jS2 = b.s(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3121j(mediaInfo, c3124m, boolM, jS, dN, jArrE, C4992a.a(strG), strG2, strG3, strG4, strG5, jS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3121j[i10];
    }
}
