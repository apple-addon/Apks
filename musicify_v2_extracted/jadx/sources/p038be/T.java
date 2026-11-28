package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import p146ge.C4992a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i10;
        int iV = b.v(parcel);
        String strG = null;
        long jS = 0;
        String strG2 = null;
        Integer numR = null;
        String strG3 = null;
        while (true) {
            long j10 = jS;
            while (true) {
                if (parcel.dataPosition() >= iV) {
                    b.k(parcel, iV);
                    return new MediaError(strG2, j10, numR, strG3, C4992a.a(strG));
                }
                i10 = parcel.readInt();
                char c10 = (char) i10;
                if (c10 == 2) {
                    strG2 = b.g(parcel, i10);
                } else if (c10 != 3) {
                    if (c10 == 4) {
                        numR = b.r(parcel, i10);
                    } else if (c10 == 5) {
                        strG3 = b.g(parcel, i10);
                    } else if (c10 != 6) {
                        b.u(parcel, i10);
                    } else {
                        strG = b.g(parcel, i10);
                    }
                }
            }
            jS = b.s(parcel, i10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaError[i10];
    }
}
