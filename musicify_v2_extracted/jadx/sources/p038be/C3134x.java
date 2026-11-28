package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: renamed from: be.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3134x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        float fO = 0.0f;
        float fO2 = 0.0f;
        float fO3 = 0.0f;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                fO = b.o(parcel, i10);
            } else if (c10 == 3) {
                fO2 = b.o(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                fO3 = b.o(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new C3133w(fO, fO2, fO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3133w[i10];
    }
}
