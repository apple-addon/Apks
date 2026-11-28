package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10016z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C10013w c10013w = null;
        C10013w c10013w2 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                c10013w = (C10013w) C21207b.m27990f(parcel, i10, C10013w.CREATOR);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                c10013w2 = (C10013w) C21207b.m27990f(parcel, i10, C10013w.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10015y(c10013w, c10013w2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10015y[i10];
    }
}
