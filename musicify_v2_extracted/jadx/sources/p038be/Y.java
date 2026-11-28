package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p265me.a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        double dN = 0.0d;
        String strG = null;
        ArrayList arrayListJ = null;
        int iQ = 0;
        ArrayList arrayListJ2 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 3) {
                strG = b.g(parcel, i10);
            } else if (c10 == 4) {
                arrayListJ2 = b.j(parcel, i10, C3122k.CREATOR);
            } else if (c10 == 5) {
                arrayListJ = b.j(parcel, i10, a.CREATOR);
            } else if (c10 != 6) {
                b.u(parcel, i10);
            } else {
                dN = b.n(parcel, i10);
            }
        }
        b.k(parcel, iV);
        C3123l c3123l = new C3123l();
        c3123l.f36024a = iQ;
        c3123l.f36025b = strG;
        c3123l.f36026c = arrayListJ2;
        c3123l.f36027d = arrayListJ;
        c3123l.f36028e = dN;
        return c3123l;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3123l[i10];
    }
}
