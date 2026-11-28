package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9983c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        long jM28003s = 0;
        long jM28003s2 = 0;
        long jM28003s3 = 0;
        String strM27991g = null;
        String strM27991g2 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 == 3) {
                jM28003s2 = C21207b.m28003s(parcel, i10);
            } else if (c10 == 4) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 5) {
                strM27991g2 = C21207b.m27991g(parcel, i10);
            } else if (c10 != 6) {
                C21207b.m28005u(parcel, i10);
            } else {
                jM28003s3 = C21207b.m28003s(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C9982c(jM28003s, jM28003s2, strM27991g, strM27991g2, jM28003s3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9982c[i10];
    }
}
