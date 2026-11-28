package Pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final LocationRequest createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 102;
        long jS = 3600000;
        long jS2 = 600000;
        boolean zL = false;
        long jS3 = 0;
        float fO = 0.0f;
        int iQ2 = Integer.MAX_VALUE;
        long jS4 = Long.MAX_VALUE;
        boolean zL2 = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            boolean z10 = zL2;
            switch ((char) i10) {
                case 1:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 2:
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case 3:
                    jS2 = p304oe.b.s(parcel, i10);
                    break;
                case 4:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 5:
                    jS4 = p304oe.b.s(parcel, i10);
                    break;
                case 6:
                    iQ2 = p304oe.b.q(parcel, i10);
                    break;
                case 7:
                    fO = p304oe.b.o(parcel, i10);
                    break;
                case '\b':
                    jS3 = p304oe.b.s(parcel, i10);
                    break;
                case '\t':
                    zL2 = p304oe.b.l(parcel, i10);
                    continue;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
            zL2 = z10;
        }
        p304oe.b.k(parcel, iV);
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.f54193a = iQ;
        locationRequest.f54194b = jS;
        locationRequest.f54195c = jS2;
        locationRequest.f54196d = zL;
        locationRequest.f54197e = jS4;
        locationRequest.f54198f = iQ2;
        locationRequest.f54199g = fO;
        locationRequest.f54200h = jS3;
        locationRequest.f54201j = zL2;
        return locationRequest;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
