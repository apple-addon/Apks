package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5272f implements Parcelable.Creator<C5278g> {
    @Override // android.os.Parcelable.Creator
    public final C5278g createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        long jM28003s = 0;
        long jM28003s2 = 0;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 == 2) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                jM28003s2 = C21207b.m28003s(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5278g(jM28003s, iM28001q, jM28003s2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5278g[] newArray(int i10) {
        return new C5278g[i10];
    }
}
