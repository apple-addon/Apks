package p283ne;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p206je.C5157d;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        Bundle bundleA = null;
        C5530e c5530e = null;
        int iQ = 0;
        C5157d[] c5157dArr = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                bundleA = b.a(parcel, i10);
            } else if (c10 == 2) {
                c5157dArr = (C5157d[]) b.i(parcel, i10, C5157d.CREATOR);
            } else if (c10 == 3) {
                iQ = b.q(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                c5530e = (C5530e) b.f(parcel, i10, C5530e.CREATOR);
            }
        }
        b.k(parcel, iV);
        Y y10 = new Y();
        y10.f65931a = bundleA;
        y10.f65932b = c5157dArr;
        y10.f65933c = iQ;
        y10.f65934d = c5530e;
        return y10;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Y[i10];
    }
}
