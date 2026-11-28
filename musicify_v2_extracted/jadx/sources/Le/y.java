package Le;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p283ne.C5528c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements Parcelable.Creator<x> {
    @Override // android.os.Parcelable.Creator
    public final x createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        Pe.A a10 = x.f11725e;
        List<C5528c> listJ = x.f11724d;
        String strG = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                a10 = (Pe.A) p304oe.b.f(parcel, i10, Pe.A.CREATOR);
            } else if (c10 == 2) {
                listJ = p304oe.b.j(parcel, i10, C5528c.CREATOR);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                strG = p304oe.b.g(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new x(a10, listJ, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ x[] newArray(int i10) {
        return new x[i10];
    }
}
