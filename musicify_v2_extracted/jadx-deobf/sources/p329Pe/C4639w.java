package p329Pe;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationResult;
import java.util.List;
import p799oe.C21207b;

/* JADX INFO: renamed from: Pe.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4639w implements Parcelable.Creator<LocationResult> {
    @Override // android.os.Parcelable.Creator
    public final LocationResult createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        List<Location> listM27994j = LocationResult.f55647b;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                C21207b.m28005u(parcel, i10);
            } else {
                listM27994j = C21207b.m27994j(parcel, i10, Location.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new LocationResult(listM27994j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationResult[] newArray(int i10) {
        return new LocationResult[i10];
    }
}
