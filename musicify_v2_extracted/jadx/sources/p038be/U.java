package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        String strG2 = null;
        C3122k c3122k = null;
        ArrayList arrayListJ = null;
        r rVar = null;
        String strG3 = null;
        ArrayList arrayListJ2 = null;
        ArrayList arrayListJ3 = null;
        String strG4 = null;
        C3129s c3129s = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        long jS = 0;
        long jS2 = 0;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    iQ = b.q(parcel, i10);
                    break;
                case 4:
                    strG2 = b.g(parcel, i10);
                    break;
                case 5:
                    c3122k = (C3122k) b.f(parcel, i10, C3122k.CREATOR);
                    break;
                case 6:
                    jS = b.s(parcel, i10);
                    break;
                case 7:
                    arrayListJ = b.j(parcel, i10, MediaTrack.CREATOR);
                    break;
                case '\b':
                    rVar = (r) b.f(parcel, i10, r.CREATOR);
                    break;
                case '\t':
                    strG3 = b.g(parcel, i10);
                    break;
                case '\n':
                    arrayListJ2 = b.j(parcel, i10, C3113b.CREATOR);
                    break;
                case 11:
                    arrayListJ3 = b.j(parcel, i10, C3112a.CREATOR);
                    break;
                case '\f':
                    strG4 = b.g(parcel, i10);
                    break;
                case '\r':
                    c3129s = (C3129s) b.f(parcel, i10, C3129s.CREATOR);
                    break;
                case 14:
                    jS2 = b.s(parcel, i10);
                    break;
                case 15:
                    strG5 = b.g(parcel, i10);
                    break;
                case 16:
                    strG6 = b.g(parcel, i10);
                    break;
                case 17:
                    strG7 = b.g(parcel, i10);
                    break;
                case 18:
                    strG8 = b.g(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new MediaInfo(strG, iQ, strG2, c3122k, jS, arrayListJ, rVar, strG3, arrayListJ2, arrayListJ3, strG4, c3129s, jS2, strG5, strG6, strG7, strG8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaInfo[i10];
    }
}
