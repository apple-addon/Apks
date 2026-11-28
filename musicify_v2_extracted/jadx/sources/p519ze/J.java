package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        byte[] bArrB = null;
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                bArrB = b.b(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                arrayListJ = b.j(parcel, i10, Transport.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new C7095k(strG, bArrB, arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7095k[i10];
    }
}
