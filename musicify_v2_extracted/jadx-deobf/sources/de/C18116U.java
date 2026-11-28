package de;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: de.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18116U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        int iM28001q = 0;
        String strM27991g2 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 3) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                strM27991g2 = C21207b.m27991g(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C18124e(strM27991g, iM28001q, strM27991g2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C18124e[i10];
    }
}
