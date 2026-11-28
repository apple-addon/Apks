package je;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: je.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19523m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        PendingIntent pendingIntent = null;
        String strM27991g = null;
        Integer numM28002r = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                iM28001q2 = C21207b.m28001q(parcel, i10);
            } else if (c10 == 3) {
                pendingIntent = (PendingIntent) C21207b.m27990f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 == 4) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                numM28002r = C21207b.m28002r(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C19512b(iM28001q, iM28001q2, pendingIntent, strM27991g, numM28002r);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C19512b[i10];
    }
}
