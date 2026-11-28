package Pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.location.LocationAvailability;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final LocationAvailability createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        long jS = 0;
        y[] yVarArr = null;
        int iQ2 = 1;
        int iQ3 = 1;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ2 = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                iQ3 = p304oe.b.q(parcel, i10);
            } else if (c10 == 3) {
                jS = p304oe.b.s(parcel, i10);
            } else if (c10 == 4) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 != 5) {
                p304oe.b.u(parcel, i10);
            } else {
                yVarArr = (y[]) p304oe.b.i(parcel, i10, y.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        LocationAvailability locationAvailability = new LocationAvailability();
        locationAvailability.f54191d = iQ;
        locationAvailability.f54188a = iQ2;
        locationAvailability.f54189b = iQ3;
        locationAvailability.f54190c = jS;
        locationAvailability.f54192e = yVarArr;
        return locationAvailability;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
