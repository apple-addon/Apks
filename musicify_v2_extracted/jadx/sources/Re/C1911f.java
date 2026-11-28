package Re;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Re.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1911f implements Parcelable.Creator<C1916g> {
    @Override // android.os.Parcelable.Creator
    public final C1916g createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        long jS = 0;
        long jS2 = 0;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jS = p304oe.b.s(parcel, i10);
            } else if (c10 == 2) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                jS2 = p304oe.b.s(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new C1916g(jS, iQ, jS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1916g[] newArray(int i10) {
        return new C1916g[i10];
    }
}
