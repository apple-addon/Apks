package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25858N implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        byte[] bArrM27986b = null;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                bArrM27986b = C21207b.m27986b(parcel, i10);
            } else if (c10 == 3) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 4) {
                strM27991g2 = C21207b.m27991g(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                strM27991g3 = C21207b.m27991g(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C25893o(strM27991g, strM27991g2, strM27991g3, bArrM27986b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25893o[i10];
    }
}
