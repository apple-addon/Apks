package ke;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import je.C19512b;
import p799oe.C21207b;

/* JADX INFO: renamed from: ke.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19938s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        C19512b c19512b = null;
        int iM28001q = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 3) {
                pendingIntent = (PendingIntent) C21207b.m27990f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                c19512b = (C19512b) C21207b.m27990f(parcel, i10, C19512b.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new Status(iM28001q, strM27991g, pendingIntent, c19512b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
