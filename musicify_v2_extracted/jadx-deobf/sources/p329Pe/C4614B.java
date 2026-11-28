package p329Pe;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Pe.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4614B implements Parcelable.Creator<C4613A> {
    @Override // android.os.Parcelable.Creator
    public final C4613A createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = true;
        long jM28003s = 50;
        float fM27999o = 0.0f;
        long jM28003s2 = Long.MAX_VALUE;
        int iM28001q = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                zM27996l = C21207b.m27996l(parcel, i10);
            } else if (c10 == 2) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 == 3) {
                fM27999o = C21207b.m27999o(parcel, i10);
            } else if (c10 == 4) {
                jM28003s2 = C21207b.m28003s(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                iM28001q = C21207b.m28001q(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C4613A(zM27996l, jM28003s, fM27999o, jM28003s2, iM28001q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C4613A[] newArray(int i10) {
        return new C4613A[i10];
    }
}
