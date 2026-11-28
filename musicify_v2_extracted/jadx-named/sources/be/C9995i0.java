package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9995i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 3) {
                iM28001q2 = C21207b.m28001q(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                iM28001q3 = C21207b.m28001q(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10010t(iM28001q, iM28001q2, iM28001q3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10010t[i10];
    }
}
