package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        MediaInfo mediaInfo = null;
        long[] jArrE = null;
        String strG = null;
        ArrayList arrayListJ = null;
        C3114c c3114c = null;
        C3130t c3130t = null;
        C3120i c3120i = null;
        C3124m c3124m = null;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        boolean zL = false;
        int iQ4 = 0;
        int iQ5 = 0;
        int iQ6 = 0;
        boolean zL2 = false;
        double dN = 0.0d;
        double dN2 = 0.0d;
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    mediaInfo = (MediaInfo) b.f(parcel, i10, MediaInfo.CREATOR);
                    break;
                case 3:
                    jS = b.s(parcel, i10);
                    break;
                case 4:
                    iQ = b.q(parcel, i10);
                    break;
                case 5:
                    dN = b.n(parcel, i10);
                    break;
                case 6:
                    iQ2 = b.q(parcel, i10);
                    break;
                case 7:
                    iQ3 = b.q(parcel, i10);
                    break;
                case '\b':
                    jS2 = b.s(parcel, i10);
                    break;
                case '\t':
                    jS3 = b.s(parcel, i10);
                    break;
                case '\n':
                    dN2 = b.n(parcel, i10);
                    break;
                case 11:
                    zL = b.l(parcel, i10);
                    break;
                case '\f':
                    jArrE = b.e(parcel, i10);
                    break;
                case '\r':
                    iQ4 = b.q(parcel, i10);
                    break;
                case 14:
                    iQ5 = b.q(parcel, i10);
                    break;
                case 15:
                    strG = b.g(parcel, i10);
                    break;
                case 16:
                    iQ6 = b.q(parcel, i10);
                    break;
                case 17:
                    arrayListJ = b.j(parcel, i10, C3125n.CREATOR);
                    break;
                case 18:
                    zL2 = b.l(parcel, i10);
                    break;
                case 19:
                    c3114c = (C3114c) b.f(parcel, i10, C3114c.CREATOR);
                    break;
                case 20:
                    c3130t = (C3130t) b.f(parcel, i10, C3130t.CREATOR);
                    break;
                case 21:
                    c3120i = (C3120i) b.f(parcel, i10, C3120i.CREATOR);
                    break;
                case 22:
                    c3124m = (C3124m) b.f(parcel, i10, C3124m.CREATOR);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3127p(mediaInfo, jS, iQ, dN, iQ2, iQ3, jS2, jS3, dN2, zL, jArrE, iQ4, iQ5, strG, iQ6, arrayListJ, zL2, c3114c, c3130t, c3120i, c3124m);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3127p[i10];
    }
}
