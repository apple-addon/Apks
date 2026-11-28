package Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.List;
import p283ne.C5528c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Parcelable.Creator<q> {
    @Override // android.os.Parcelable.Creator
    public final q createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        List<C5528c> listJ = q.f11703x;
        LocationRequest locationRequest = null;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        boolean zL5 = false;
        long jS = Long.MAX_VALUE;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 != 1) {
                switch (c10) {
                    case 5:
                        listJ = p304oe.b.j(parcel, i10, C5528c.CREATOR);
                        break;
                    case 6:
                        strG = p304oe.b.g(parcel, i10);
                        break;
                    case 7:
                        zL = p304oe.b.l(parcel, i10);
                        break;
                    case '\b':
                        zL2 = p304oe.b.l(parcel, i10);
                        break;
                    case '\t':
                        zL3 = p304oe.b.l(parcel, i10);
                        break;
                    case '\n':
                        strG2 = p304oe.b.g(parcel, i10);
                        break;
                    case 11:
                        zL4 = p304oe.b.l(parcel, i10);
                        break;
                    case '\f':
                        zL5 = p304oe.b.l(parcel, i10);
                        break;
                    case '\r':
                        strG3 = p304oe.b.g(parcel, i10);
                        break;
                    case 14:
                        jS = p304oe.b.s(parcel, i10);
                        break;
                    default:
                        p304oe.b.u(parcel, i10);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) p304oe.b.f(parcel, i10, LocationRequest.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new q(locationRequest, listJ, strG, zL, zL2, zL3, strG2, zL4, zL5, strG3, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ q[] newArray(int i10) {
        return new q[i10];
    }
}
