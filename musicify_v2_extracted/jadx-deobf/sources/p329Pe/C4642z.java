package p329Pe;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Pe.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4642z implements Parcelable.Creator<C4641y> {
    @Override // android.os.Parcelable.Creator
    public final C4641y createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 1;
        int iM28001q2 = 1;
        long jM28003s = -1;
        long jM28003s2 = -1;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                iM28001q2 = C21207b.m28001q(parcel, i10);
            } else if (c10 == 3) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                jM28003s2 = C21207b.m28003s(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C4641y(jM28003s, iM28001q, iM28001q2, jM28003s2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C4641y[] newArray(int i10) {
        return new C4641y[i10];
    }
}
