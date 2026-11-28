package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5158J implements Parcelable.Creator<C5143G> {
    @Override // android.os.Parcelable.Creator
    public final C5143G createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        C5138F c5138f = null;
        String strM27991g2 = null;
        long jM28003s = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 3) {
                c5138f = (C5138F) C21207b.m27990f(parcel, i10, C5138F.CREATOR);
            } else if (c10 == 4) {
                strM27991g2 = C21207b.m27991g(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                jM28003s = C21207b.m28003s(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5143G(strM27991g, c5138f, strM27991g2, jM28003s);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5143G[] newArray(int i10) {
        return new C5143G[i10];
    }
}
