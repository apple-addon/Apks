package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Xd.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7824q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        C7814g c7814g = null;
        String strM27991g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                c7814g = (C7814g) C21207b.m27990f(parcel, i10, C7814g.CREATOR);
            } else if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                iM28001q = C21207b.m28001q(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C7812e(c7814g, strM27991g, iM28001q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7812e[i10];
    }
}
