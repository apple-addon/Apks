package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: renamed from: ne.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5543s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        ArrayList arrayListJ = null;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = b.q(parcel, i10);
            } else if (c10 != 2) {
                b.u(parcel, i10);
            } else {
                arrayListJ = b.j(parcel, i10, C5536k.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new C5541p(iQ, arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5541p[i10];
    }
}
