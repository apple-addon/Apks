package p038be;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p265me.a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        ArrayList arrayListJ = null;
        Bundle bundleA = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                arrayListJ = b.j(parcel, i10, a.CREATOR);
            } else if (c10 == 3) {
                bundleA = b.a(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                iQ = b.q(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C3122k(arrayListJ, bundleA, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3122k[i10];
    }
}
