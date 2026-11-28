package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10014x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        float fM27999o = 0.0f;
        float fM27999o2 = 0.0f;
        float fM27999o3 = 0.0f;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                fM27999o = C21207b.m27999o(parcel, i10);
            } else if (c10 == 3) {
                fM27999o2 = C21207b.m27999o(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                fM27999o3 = C21207b.m27999o(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10013w(fM27999o, fM27999o2, fM27999o3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10013w[i10];
    }
}
