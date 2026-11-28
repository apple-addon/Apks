package p412Te;

import android.os.Parcel;
import android.os.Parcelable;
import je.C19512b;
import ne.C20812F;
import p799oe.C21207b;

/* JADX INFO: renamed from: Te.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6458l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C19512b c19512b = null;
        int iM28001q = 0;
        C20812F c20812f = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                c19512b = (C19512b) C21207b.m27990f(parcel, i10, C19512b.CREATOR);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                c20812f = (C20812F) C21207b.m27990f(parcel, i10, C20812F.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C6457k(iM28001q, c19512b, c20812f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C6457k[i10];
    }
}
