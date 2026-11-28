package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import java.util.ArrayList;
import p146ge.C4992a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        ArrayList<String> arrayListH = null;
        int iQ = 0;
        int iQ2 = 0;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    jS = b.s(parcel, i10);
                    break;
                case 3:
                    iQ = b.q(parcel, i10);
                    break;
                case 4:
                    strG2 = b.g(parcel, i10);
                    break;
                case 5:
                    strG3 = b.g(parcel, i10);
                    break;
                case 6:
                    strG4 = b.g(parcel, i10);
                    break;
                case 7:
                    strG5 = b.g(parcel, i10);
                    break;
                case '\b':
                    iQ2 = b.q(parcel, i10);
                    break;
                case '\t':
                    arrayListH = b.h(parcel, i10);
                    break;
                case '\n':
                    strG = b.g(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new MediaTrack(jS, iQ, strG2, strG3, strG4, strG5, iQ2, arrayListH, C4992a.a(strG));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaTrack[i10];
    }
}
