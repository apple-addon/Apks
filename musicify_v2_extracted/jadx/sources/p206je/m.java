package p206je;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        PendingIntent pendingIntent = null;
        String strG = null;
        Integer numR = null;
        int iQ = 0;
        int iQ2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 2) {
                iQ2 = b.q(parcel, i10);
            } else if (c10 == 3) {
                pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 == 4) {
                strG = b.g(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                numR = b.r(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C5155b(iQ, iQ2, pendingIntent, strG, numR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5155b[i10];
    }
}
