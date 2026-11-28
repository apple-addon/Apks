package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: renamed from: be.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3136z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        C3133w c3133w = null;
        C3133w c3133w2 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                c3133w = (C3133w) b.f(parcel, i10, C3133w.CREATOR);
            } else if (c10 != 3) {
                b.u(parcel, i10);
            } else {
                c3133w2 = (C3133w) b.f(parcel, i10, C3133w.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new C3135y(c3133w, c3133w2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3135y[i10];
    }
}
