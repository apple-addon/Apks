package p227ke;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p206je.C5155b;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        C5155b c5155b = null;
        int iQ = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                c5155b = (C5155b) b.f(parcel, i10, C5155b.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new Status(iQ, strG, pendingIntent, c5155b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
