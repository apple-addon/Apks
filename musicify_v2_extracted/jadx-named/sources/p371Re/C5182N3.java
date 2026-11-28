package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.N3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5182N3 implements Parcelable.Creator<C5187O3> {
    @Override // android.os.Parcelable.Creator
    public final C5187O3 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        long jM28003s = 0;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 2) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                iM28001q = C21207b.m28001q(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5187O3(iM28001q, jM28003s, strM27991g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5187O3[] newArray(int i10) {
        return new C5187O3[i10];
    }
}
