package Pe;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationResult;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements Parcelable.Creator<LocationResult> {
    @Override // android.os.Parcelable.Creator
    public final LocationResult createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        List<Location> listJ = LocationResult.f54202b;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p304oe.b.u(parcel, i10);
            } else {
                listJ = p304oe.b.j(parcel, i10, Location.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new LocationResult(listJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationResult[] newArray(int i10) {
        return new LocationResult[i10];
    }
}
