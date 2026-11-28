package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9970S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        C9990g c9990g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                zM27996l = C21207b.m27996l(parcel, i10);
            } else if (c10 == 3) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 4) {
                zM27996l2 = C21207b.m27996l(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                c9990g = (C9990g) C21207b.m27990f(parcel, i10, C9990g.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C9992h(zM27996l, strM27991g, zM27996l2, c9990g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9992h[i10];
    }
}
