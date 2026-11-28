package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p146ge.C4992a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        C3121j c3121j = null;
        String strG = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                c3121j = (C3121j) b.f(parcel, i10, C3121j.CREATOR);
            } else if (c10 != 3) {
                b.u(parcel, i10);
            } else {
                strG = b.g(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C3128q(c3121j, C4992a.a(strG));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3128q[i10];
    }
}
